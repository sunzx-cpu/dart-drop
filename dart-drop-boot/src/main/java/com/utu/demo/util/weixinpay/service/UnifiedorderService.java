package com.utu.demo.util.weixinpay.service;


import com.utu.demo.util.weixinpay.common.Configure;
import com.utu.demo.util.weixinpay.protocol.unifiedorder_protocol.UnifiedorderReqData;

/**
 * Created by Administrator on 2017/10/11.
 */
public class UnifiedorderService extends BaseService {
    public UnifiedorderService() throws ClassNotFoundException, IllegalAccessException, InstantiationException {
        super(Configure.UNIFIEDORDER_API);
    }
    /**
     * 请求支付服务
     * @param reqData 这个数据对象里面包含了API要求提交的各种数据字段
     * @return API返回的数据
     * @throws Exception
     */
    public String request(UnifiedorderReqData reqData) throws Exception {

        //--------------------------------------------------------------------
        //发送HTTPS的Post请求到API地址
        //--------------------------------------------------------------------
        String responseString = sendPost(reqData);

        return responseString;
    }
}
