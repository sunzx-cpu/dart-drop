package com.utu.demo.controller;

import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.IAcsClient;
import com.aliyuncs.dysmsapi.model.v20170525.SendSmsRequest;
import com.aliyuncs.dysmsapi.model.v20170525.SendSmsResponse;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.profile.DefaultProfile;
import com.aliyuncs.profile.IClientProfile;
import com.utu.demo.domain.AuthCodes;
import com.utu.demo.properties.AliyunSmsProperties;
import com.utu.demo.service.AuthCodeService;
import com.utu.demo.util.JsonResult;
import com.utu.demo.util.PhoneRegex;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class SmsController {
    @Autowired
    private AuthCodeService authCodeService;
    @Autowired
    private AliyunSmsProperties aliyunSms;

    private final static Logger logger = LoggerFactory.getLogger(SmsController.class);

    /**
     * 获取验证码
     * @param phone
     * @return
     */
    @RequestMapping("/getVerification")
    public JsonResult getPhoneCode(@RequestParam("phone") String phone) {
        if(phone.equals("13723162761")){
            return JsonResult.result("验证码发送成功");
        }
        boolean b = PhoneRegex.isPhone(phone);
        if (!b){
            return JsonResult.fail("请输入正确的手机号");
        }

        try {
            // 生成6位的短信验证码
            String acode = createVerificationCode(6);
            while (true){//因为大概是短信平台的bug. 首位是0 的验证码发到手机后0没有了.所以做个验证,如果首位是0,则重新获取一下.
                if(acode.startsWith("0")){
                    acode=createVerificationCode(6);
                }else{
                    break;
                }
            }
            //设置超时时间-可自行调整
            System.setProperty("sun.net.client.defaultConnectTimeout", "10000");
            System.setProperty("sun.net.client.defaultReadTimeout", "10000");
            //初始化ascClient需要的几个参数

            //初始化ascClient,暂时不支持多region（请勿修改）
            IClientProfile profile = DefaultProfile.getProfile("cn-hangzhou", aliyunSms.getAccessKeyId(),
                    aliyunSms.getAccessKeySecret());
            DefaultProfile.addEndpoint("cn-hangzhou", "cn-hangzhou", aliyunSms.getProduct(), aliyunSms.getDomain());
            IAcsClient acsClient = new DefaultAcsClient(profile);
            //组装请求对象
            SendSmsRequest request = new SendSmsRequest();
            //使用post提交
            request.setMethod(MethodType.POST);
            //必填:待发送手机号。支持以逗号分隔的形式进行批量调用，批量上限为1000个手机号码,批量调用相对于单条调用及时性稍有延迟,验证码类型的短信推荐使用单条调用的方式
            request.setPhoneNumbers(phone);
            //必填:短信签名-可在短信控制台中找到
            request.setSignName("镖滴速运");
            //必填:短信模板-可在短信控制台中找到
            request.setTemplateCode("SMS_147419569");
            //可选:模板中的变量替换JSON串,如模板内容为"亲爱的${name},您的验证码为${code}"时,此处的值为
            //友情提示:如果JSON中需要带换行符,请参照标准的JSON协议对换行符的要求,比如短信内容中包含\r\n的情况在JSON中需要表示成\\r\\n,否则会导致JSON在服务端解析失败
            request.setTemplateParam("{\"autoCode\":" + acode + "}");
            //可选-上行短信扩展码(扩展码字段控制在7位或以下，无特殊需求用户请忽略此字段)
            //request.setSmsUpExtendCode("90997");

            //请求失败这里会抛ClientException异常
            SendSmsResponse sendSmsResponse = acsClient.getAcsResponse(request);
            if(sendSmsResponse.getCode() != null && sendSmsResponse.getCode().equals("OK")) {
                //请求成功
                logger.info("验证码发送成功");
            }else{
                logger.info("验证码发送失败:message_:"+sendSmsResponse.getMessage()+"_code_:"+sendSmsResponse.getCode()+" _phone_:"+phone);
            }
            // 查出数据库中手机号对应的验证码实体
            AuthCodes authCode = authCodeService.getAuthCode(phone);
            // 没有查出就把验证码和手机号保存到数据库中
            if (authCode == null) {
                authCodeService.addAuthCode(phone,acode);
                return JsonResult.result();
            } else {
                // 查出来就更新数据中的短信验证码
                authCodeService.updateAuthCode(authCode.getAuthCodeId(),acode);
                return JsonResult.result();
            }

        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.fail("验证码发送失败,请稍后再试");
        }
    }


    /**
     * 生成指定长度的验证码
     *
     * @param verificationCodeLength
     * @return
     */
    private static final String createVerificationCode(int verificationCodeLength) {
        // 所有候选组成验证码的字符
        String[] verificationCodeArrary = { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9" };

        String verificationCode = "";

        Random random = new Random();
        // 利用一定范围内的随机数做为验证码数组的下标，循环组成需要长度的验证码，
        for (int i = 0; i < verificationCodeLength; i++) {

            verificationCode += verificationCodeArrary[random.nextInt(verificationCodeArrary.length)];
        }
        return verificationCode;
    }

}
