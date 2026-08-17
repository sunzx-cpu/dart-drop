package com.utu.demo.util.weixinpay.protocol.unifiedorder_protocol;

import com.utu.demo.util.weixinpay.common.Configure;
import com.utu.demo.util.weixinpay.common.RandomStringGenerator;
import com.utu.demo.util.weixinpay.common.Signature;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/**
 * 统一下单接口请求数据
 * Created by wanghong on 2017/10/10.
 */
public class UnifiedorderReqData {
    /**
     * 公众账号ID
     */
    private String appid = "";
    /**
     * 商户号
     */
    private String mch_id = "";
    /**
     * 随机字符串
     */
    private String nonce_str = "";
    /**
     * 签名
     */
    private String sign = "";

    /**
     * 商户订单号
     * 商户系统内部的订单号,32个字符内、可包含字母
     */
    private String out_trade_no = "";

    /**
     * 商品描述
     * 商品简单描述，该字段须严格按照规范传递
     *  线上电商，商家名称必须为实际销售商品的商家
     *  微信浏览器内公众号支付	        店名-销售商品类目                           小张南山店-超市
        PC网站	扫码支付	        浏览器打开的网站主页title名 -商品概述	        腾讯充值中心-QQ会员充值
     *          H5支付         浏览器打开的移动网页的主页title名-商品概述        腾讯充值中心-QQ会员充值
     */
    private String body="";
    /**
     * 总金额
     * 订单总金额，单位为分
     */
    private Integer total_fee=0;
    /**
     * 终端IP
     * 必须传正确的用户端IP  h5支付需要使用该字段
     */
    private String spbill_create_ip="";
    /**
     * 通知地址
     * 接收微信支付异步通知回调地址，通知url必须为直接可访问的url，不能携带参数。
     */
    private String notify_url="";
    /**
     * 交易类型
     * H5支付的交易类型为 MWEB
     * JSAPI--公众号支付、NATIVE--原生扫码支付、APP--app支付，统一下单接口trade_type的传参可参考这里     *
     */
    private String trade_type="";

    /**
     * 如果是扫码支付,此参数必传
     */
    private String product_id;
    /**
     * 场景信息
     * 该字段用于上报支付的场景信息,针对H5支付有以下三种场景,请根据对应场景上报
     * H5支付不建议在APP端使用，针对场景1，2请接入APP支付，不然可能会出现兼容性问题
     * 1，IOS移动应用
     {"h5_info": //h5支付固定传 "h5_info" {"type": "",  //场景类型"app_name": "",  //应用名"bundle_id": ""  //bundle_id} }
     {"h5_info": {"type":"IOS","app_name": "王者荣耀","bundle_id": "com.tencent.wzryIOS"}}
     2，安卓移动应用
     {"h5_info": //h5支付固定传"h5_info" {"type": "",  //场景类型"app_name": "",  //应用名"package_name": ""  //包名}}
     {"h5_info": {"type":"Android","app_name": "王者荣耀","package_name": "com.tencent.tmgp.sgame"}}
     3，WAP网站应用
     {"h5_info": //h5支付固定传"h5_info" {"type": "",  //场景类型"wap_url": "",//WAP网站URL地址"wap_name": ""  //WAP 网站名}}
     {"h5_info": {"type":"Wap","wap_url": "https://pay.qq.com","wap_name": "腾讯充值"}}
     */
//    private String scene_info="";
    /**
     * openid
     * trade_type=JSAPI，此参数必传，用户在商户appid下的唯一标识。
     */
    private String openid="";

    public UnifiedorderReqData(String orderno,int total_fee,String body,String ipAddress,String trade_type,String product_id, String wapUrl,String wapName){
        setOut_trade_no(orderno);
        setTotal_fee(total_fee);
        setBody(body);
        setSpbill_create_ip(ipAddress);
        setTrade_type(trade_type);
//        setScene_info(wapUrl,wapName);
        setNotify_url(Configure.getNotifyUrl());
        setAppid(Configure.getAppid());
        setMch_id(Configure.getMchid());
        setProduct_id(product_id);
        setNonce_str(RandomStringGenerator.getRandomStringByLength(32));
        String sign = Signature.getSign(toMap());
        setSign(sign);
    }
    public UnifiedorderReqData(String xcx_appid, String orderno,int total_fee,String body,String ipAddress,String trade_type,String openid){
        setOut_trade_no(orderno);
        setTotal_fee(total_fee);
        setBody(body);
        setSpbill_create_ip(ipAddress);
        setTrade_type(trade_type);
        setNotify_url(Configure.getNotifyUrl());
        setOpenid(openid);
        if(xcx_appid==null || "".equals(xcx_appid))
            setAppid(Configure.getAppid());
        else
            setAppid(xcx_appid);
        setMch_id(Configure.getMchid());
        setProduct_id(product_id);
        setNonce_str(RandomStringGenerator.getRandomStringByLength(32));
        String sign = Signature.getSign(toMap());
        setSign(sign);
    }

    public String getOpenid() {
        return openid;
    }

    public void setOpenid(String openid) {
        this.openid = openid;
    }

    public String getAppid() {
        return appid;
    }

    public void setAppid(String appid) {
        this.appid = appid;
    }

    public String getMch_id() {
        return mch_id;
    }

    public void setMch_id(String mch_id) {
        this.mch_id = mch_id;
    }

    public String getNonce_str() {
        return nonce_str;
    }

    public void setNonce_str(String nonce_str) {
        this.nonce_str = nonce_str;
    }

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    public String getOut_trade_no() {
        return out_trade_no;
    }

    public void setOut_trade_no(String out_trade_no) {
        this.out_trade_no = out_trade_no;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public Integer getTotal_fee() {
        return total_fee;
    }

    public void setTotal_fee(Integer total_fee) {
        this.total_fee = total_fee;
    }

    public String getSpbill_create_ip() {
        return spbill_create_ip;
    }

    public void setSpbill_create_ip(String spbill_create_ip) {
        this.spbill_create_ip = spbill_create_ip;
    }

    public String getNotify_url() {
        return notify_url;
    }

    public void setNotify_url(String notify_url) {
        this.notify_url = notify_url;
    }

    public String getTrade_type() {
        return trade_type;
    }

    public void setTrade_type(String trade_type) {
        this.trade_type = trade_type;
    }

    public String getProduct_id() {
        return product_id;
    }

    public void setProduct_id(String product_id) {
        this.product_id = product_id;
    }

//    public String getScene_info() {
//        return scene_info;
//    }
//
//    public void setScene_info(String scene_info) {
//        this.scene_info = scene_info;
//    }
//    public void setScene_info(String wapUrl,String wapName) {
//        if(wapUrl!=null && !"".equals(wapUrl) && wapName!=null && !"".equals(wapName))
//            this.scene_info = "{\"h5_info\": {\"type\":\"Wap\",\"wap_url\": \"" + wapUrl + "\",\"wap_name\": \"" + wapName + "\"}}";
//        else
//            this.scene_info="";
//    }

    public Map<String,Object> toMap(){
        Map<String,Object> map = new HashMap<String, Object>();
        Field[] fields = this.getClass().getDeclaredFields();
        for (Field field : fields) {
            Object obj;
            try {
                obj = field.get(this);
                if(obj!=null){
                    map.put(field.getName(), obj);
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        return map;
    }
}
