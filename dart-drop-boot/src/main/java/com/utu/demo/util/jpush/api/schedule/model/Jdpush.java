package com.utu.demo.util.jpush.api.schedule.model;



import cn.jiguang.common.resp.APIConnectionException;
import cn.jiguang.common.resp.APIRequestException;

import com.utu.demo.util.jpush.api.JPushClient;
import com.utu.demo.util.jpush.api.push.PushResult;
import com.utu.demo.util.jpush.api.push.model.Message;
import com.utu.demo.util.jpush.api.push.model.Options;
import com.utu.demo.util.jpush.api.push.model.Platform;
import com.utu.demo.util.jpush.api.push.model.PushPayload;
import com.utu.demo.util.jpush.api.push.model.audience.Audience;
import com.utu.demo.util.jpush.api.push.model.audience.AudienceTarget;
import com.utu.demo.util.jpush.api.push.model.notification.AndroidNotification;
import com.utu.demo.util.jpush.api.push.model.notification.IosNotification;
import com.utu.demo.util.jpush.api.push.model.notification.Notification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Jdpush {
	/*
	 * protected static final Logger LOG =
	 * LoggerFactory.getLogger(Jdpush.class);
	 */
	private final static Logger logger = LoggerFactory.getLogger(Jdpush.class);
	// demo App defined in resources/jpush-api.conf

	public static final String TITLE = "申通快递";
	public static final String ALERT = "祝大家新春快乐";
	public static final String MSG_CONTENT = "申通快递祝新老客户新春快乐";
	public static final String REGISTRATION_ID = "99000986473035";
	public static final String TAG = "tag_api";
	/* public static JPushClient jpushClient = null; */
	public static JPushClient jpushClient = new JPushClient("3b1cf9c169b375e9b7967dbb", "e386c52c29cefc04cb430c8b");

	public static void testSendPush() {

		// HttpProxy proxy = new HttpProxy("localhost",8);
		// Can use this https proxy: https://github.com/Exa-Networks/exaproxy

		// For push, all you need do is to build PushPayload object.
		// PushPayload payload = buildPushObject_all_all_alert();
		// 生成推送的内容，这里我们先测试全部推送
		PushPayload payload = buildPushObject_all_alias_alert();

		try {
			System.out.println(payload.toString());
			PushResult result = jpushClient.sendPush(payload);
			System.out.println(result + "................................");

			logger.info("Got result - " + result);

		} catch (APIConnectionException e) {
			logger.error("Connection error. Should retry later. ", e);

		} catch (APIRequestException e) {
			logger.error("Error response from JPush server. Should review and fix it. ", e);
			logger.info("HTTP Status: " + e.getStatus());
			logger.info("Error Code: " + e.getErrorCode());
			logger.info("Error Message: " + e.getErrorMessage());
			logger.info("Msg ID: " + e.getMsgId());
		}
	}

	public static PushPayload buildPushObject_all_all_alert() {
		return PushPayload.alertAll(ALERT);
	}

	public static PushPayload buildPushObject_all_alias_alert() {
		return PushPayload.newBuilder().setPlatform(Platform.all())// 设置接受的平台
				.setAudience(Audience.alias(REGISTRATION_ID))// Audience设置为all，说明采用广播方式推送，所有用户都可以接收到
				.setNotification(Notification.alert(ALERT)).setMessage(Message.content(MSG_CONTENT)).build();
	}

	public static PushPayload buildPushObject_android_tag_alertWithTitle() {
		return PushPayload.newBuilder().setPlatform(Platform.android()).setAudience(Audience.all())
				.setNotification(Notification.android(ALERT, TITLE, null)).build();
	}

	public static PushPayload buildPushObject_android_and_ios() {
		return PushPayload.newBuilder().setPlatform(Platform.android_ios()).setAudience(Audience.tag("tag1"))
				.setNotification(Notification.newBuilder().setAlert("alert content")
						.addPlatformNotification(AndroidNotification.newBuilder().setTitle("Android Title").build())
						.addPlatformNotification(
								IosNotification.newBuilder().incrBadge(1).addExtra("extra_key", "extra_value").build())
						.build())
				.build();
	}

	public static PushPayload buildPushObject_ios_tagAnd_alertWithExtrasAndMessage() {
		return PushPayload.newBuilder().setPlatform(Platform.ios()).setAudience(Audience.tag_and("tag1", "tag_all"))
				.setNotification(Notification.newBuilder()
						.addPlatformNotification(IosNotification.newBuilder().setAlert(ALERT).setBadge(5)
								.setSound("happy").addExtra("from", "JPush").build())
						.build())
				.setMessage(Message.content(MSG_CONTENT))
				.setOptions(Options.newBuilder().setApnsProduction(true).build()).build();
	}

	public static PushPayload buildPushObject_ios_audienceMore_messageWithExtras() {
		return PushPayload.newBuilder().setPlatform(Platform.android_ios())
				.setAudience(Audience.newBuilder().addAudienceTarget(AudienceTarget.tag("tag1", "tag2"))
						.addAudienceTarget(AudienceTarget.alias("alias1", "alias2")).build())
				.setMessage(Message.newBuilder().setMsgContent(MSG_CONTENT).addExtra("from", "JPush").build()).build();
	}

	public static void main(String[] args) {
		Jdpush.testSendPush();
	}
}
