package com.utu.demo.controller;




import com.utu.demo.service.AliPayService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

@RestController
public class AliPayController {
    @Autowired
    private AliPayService aliPayService;

    private final static Logger logger = LoggerFactory.getLogger(AliPayController.class);

    /**
     * 接收支付宝post过来的信息
     *
     * @param request
     * @return
     */
    @PostMapping("/alipay/getPayNotifyUrl")
    @ResponseBody
    public String payNotifyUrl(HttpServletRequest request) {
        try {
            logger.info("request={}",request.toString());
            // 获取支付宝POST过来反馈信息
            // 先校验是否支付成功
            if ("TRADE_SUCCESS".equals(request.getParameter("trade_status"))) {
                Map<String, String> params = new HashMap<String, String>();
                Map requestParams = request.getParameterMap();
                for (Iterator iter = requestParams.keySet().iterator(); iter.hasNext();) {
                    String name = (String) iter.next();
                    String[] values = (String[]) requestParams.get(name);
                    String valueStr = "";
                    for (int i = 0; i < values.length; i++) {
                        valueStr = (i == values.length - 1) ? valueStr + values[i] : valueStr + values[i] + ",";
                    }
                    params.put(name, valueStr);
                }
                // 商户订单号
                String out_trade_no = new String(request.getParameter("out_trade_no").getBytes("ISO-8859-1"), "UTF-8");
                // 支付宝交易号
                String trade_no = new String(request.getParameter("trade_no").getBytes("ISO-8859-1"), "UTF-8");
                // 交易状态
                String trade_status = new String(request.getParameter("trade_status").getBytes("ISO-8859-1"), "UTF-8");
                aliPayService.updateInform(trade_no,out_trade_no);

                logger.info("订单支付成功");
                return "success";
            } else {
                logger.error("订单支付失败");
                return "error";

            }
        } catch (Exception e) {

            return null;
        }

    }

}
