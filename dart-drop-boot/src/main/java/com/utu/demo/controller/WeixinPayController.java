package com.utu.demo.controller;


import com.utu.demo.domain.InterReqResData;
import com.utu.demo.domain.Payorder;
import com.utu.demo.domain.User;
import com.utu.demo.repository.InterReqResDataRepository;
import com.utu.demo.repository.OrderRepository;
import com.utu.demo.repository.PayorderRepository;
import com.utu.demo.repository.UserRepository;
import com.utu.demo.service.WeixinPayService;
import com.utu.demo.util.weixinpay.common.Signature;
import com.utu.demo.util.weixinpay.common.XMLParser;
import org.dom4j.DocumentException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.xml.sax.SAXException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.parsers.ParserConfigurationException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


@RestController
public class WeixinPayController {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private InterReqResDataRepository interReqResDataRepository;
    @Autowired
    private PayorderRepository payorderRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private WeixinPayService weixinPayService;

    private final static Logger logger = LoggerFactory.getLogger(WeixinPayController.class);

    /**
     * 微信支付结果通知
     *
     * @param request
     * @param response
     */
    @RequestMapping("/wxpay/wx_pay_result")
    public void notyfier(HttpServletRequest request, HttpServletResponse response) throws ParserConfigurationException, SAXException, DocumentException, IOException {
        Map<String, String> result = new HashMap<String, String>(2);
        response.setContentType("text/plain");
        response.setHeader("Cache-Control", "no-cache");
        response.setCharacterEncoding("UTF-8");
        String line = "";
        StringBuffer strBuf = new StringBuffer();
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(request.getInputStream(), "UTF-8"));
            while ((line = in.readLine()) != null) {
                strBuf.append(line).append("\n");
            }
            in.close();
            Map<String, Object> xml = XMLParser.getMapFromXML(strBuf.toString().trim());
            PrintWriter write = response.getWriter();
            String returnStr = "";
            Map<String, Object> map = new HashMap<String, Object>();
            if ("SUCCESS".equals(xml.get("return_code").toString())) {
                if (!Signature.checkIsSignValidFromResponseString(strBuf.toString().trim())) {
                    // 如果接收到的数据验证签名错误,则代表数据被篡改,直接返回,
                    return;
                }
                if ("SUCCESS".equals(xml.get("result_code").toString())) {
                    int total_fee = Integer.parseInt((String) xml.get("total_fee"));
                    String orderNo = (String) xml.get("out_trade_no");
                    returnStr = "<xml><return_code><![CDATA[SUCCESS]]></return_code><return_msg><![CDATA[OK]]></return_msg></xml>";
                    String tid = (String) xml.get("transaction_id");
                    //更新相关信息
                    weixinPayService.updateInfor(orderNo,tid,total_fee);
                }else{
                    returnStr = "<xml><return_code><![CDATA[FAIL]]></return_code><return_msg><![CDATA[ERROR]]></return_msg></xml>";
                    String orderNo = (String) xml.get("out_trade_no");
                    Payorder payorder = payorderRepository.findByOrderid(orderNo);
                    payorder.setPaystatus("FAIL");
                    payorder.setErrMsg((String)xml.get("err_code_des"));
                    // 修改订单支付状态
                    payorderRepository.save(payorder);
                }
            } else {
                returnStr = "<xml><return_code><![CDATA[FAIL]]></return_code><return_msg><![CDATA[ERROR]]></return_msg></xml>";
            }
            InterReqResData data=new InterReqResData("wxpay", "支付结果通知", strBuf.toString().trim(), returnStr);
            interReqResDataRepository.save(data);// 保存接口调用原始数据
            write.print(returnStr);
            write.close();
        } catch (ParserConfigurationException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (SAXException e) {
            e.printStackTrace();
        } catch (DocumentException e) {
            e.printStackTrace();
        }
    }
}
