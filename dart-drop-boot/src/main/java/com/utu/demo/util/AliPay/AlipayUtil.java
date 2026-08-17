package com.utu.demo.util.AliPay;

import com.alipay.api.AlipayClient;
import com.alipay.api.AlipayConstants;
import com.alipay.api.DefaultAlipayClient;

/**
 * 创建时间：2016年11月10日 下午7:09:08
 * 
 * alipay支付
 * 
 * @author andy
 * @version 2.2
 */

public class AlipayUtil {

	public static final String SERVER_URL = "https://openapi.alipay.com/gateway.do";//支付宝网关 沙箱https://openapi.alipaydev.com/gateway.do

	public static final String ALIPAY_APPID = "2018091761462257"; // appid 沙箱2016092100564295

	public static final String ALIPAY_NOTIFYURL = "http://biaodi.zecna.com/alipay/getPayNotifyUrl";//回调地址
//	public static final String ALIPAY_NOTIFYURL = "http://nj6meh.natappfree.cc/alipay/getPayNotifyUrl";//回调地址

	public static String APP_PRIVATE_KEY = "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQCiop9OWZwSGooS\n" +
			"tjvNJoIUItU8TkWvYdrWCl5/YOB/hPRAqD98p57lSZaLc3nNq74ds39c4bD82KY9\n" +
			"hOK+p8cybYSjyWuMhZV2ePkhNmlpJA74mNe2UicTVT/6eu3ajAiHYd26adtQXMRm\n" +
			"HuN+/NyHn8/8hZ8OmE8yAYKyHj9gUN/buWPSkfAQ2DcXQEzA2bhKO/qBv93gLKBP\n" +
			"s2U6sYNonU36WhCedgcKILxUW915kSVTEc5gmUjMPXg0vO0kQph7ZgDI0tV8BjTu\n" +
			"34nV7cOyJN2CU00+LzBhYYXY7gjzcNNhqCpiinjajQLqUd3K6UwHBn9A4+1RdbdG\n" +
			"90/EK3IjAgMBAAECggEAECFY84hntlPzhc+VNs+u7xhVVdndh3uJHNmCbdfJ7Fvf\n" +
			"bdpCEbb+R3d4+vPFDOUPwhpfc3Le/vTt6AQaCRbS5ul90lDT3egR3uI4s1aWNdth\n" +
			"sL5YBrk3Lu+xnMI8fQSOg/7s4uRE4D+TKx29KochyEHNexo1oFjy4d7Me6YMWx0B\n" +
			"0osqmdyYE5FfIx9y6xS/fijjKpolrCphXi/S/Wdr0d935RizO9t2j2ytVkvHgSvY\n" +
			"Vxw1aDCkIh0q0WcureiyqY1wBXsfOlXT/FlJHLh7hXzgTArm09C4J+W8TfKJ3Ftk\n" +
			"r78sW3wMDh3O+HQi72KaQHdgOAjM8fVBjQ74w7aL4QKBgQDVg1UVaeer9fT4UQyi\n" +
			"elgdZ+82cxvNWXMB759+41ULmTp+h6pCBOpwm3FJf7uBaoGPtjQh9MGDEMh0RBXn\n" +
			"2PRtElXsdVw71jCpM4lHQri5uzhimhNtywNF4l0wb0DF71e/1pXXsvAazAH8gJMF\n" +
			"m/daCVFZrLNajzMTkHq3dIuWlQKBgQDC/4BNlKZopceRxwuR6jOt/TlWHY4n6I3r\n" +
			"i/voV0QorMFr3Id21DNtrHhwCQrxNddInhrHL+XH1EwEyLdmxHoZrW45tIpsD9Di\n" +
			"w8tA665VgWJn92ed9uQ8tPpmmNONGkLwwtiAlR7gGS6qKfpCsr6F9NJDsSL8hBp8\n" +
			"jVk8C5hP1wKBgQDRh1Kl8woxDOvcC920TQ/Pu8Fa09eCy7c7PSZuZTV+bl6i8Qu6\n" +
			"Qgy3eTPRhxJBTH3cxFegwwpsTroIrxA4OAaWSxobNIjRB781LKgZUHbrfbk1ujI6\n" +
			"2rFZkW0WLPeJxvl7/1+JD8bk5TNF0f91z7sLln1I3VwdEM508qIbCro5iQKBgQC1\n" +
			"nuZw3AB2vdn4xGzZVksWRiHOPK74Ktlsx7A0gntgay+od/nQSusvvpFawIFpkx1W\n" +
			"bLRCTDF4Axte5Vg1JtEW83sT0j2PUtfbLkQ0zo9M4rq2XTAsaBXDGUmUn8mCxjAN\n" +
			"MV4XvUzJq4rUQU7wKq3b9OCW3fjZO220Dq9Lhv0xdwKBgDpfx/W2lRRRUk9LptK7\n" +
			"VEEbT6/7Qsywx2HA0o9qrs34k8bRYmsBt3aPbERZ4FcSt1p2aDireeua9w/G3EXE\n" +
			"xmXbkubrK09e+y4w+DPL52LAfAj9jHz5ZlNqi+/ZYYnsZohGlgx0I+qXfr/L6Dna\n" +
			"xH6Rce/LvH4gf8hEHWno5Lmb"; // app支付私钥

	public static String ALIPAY_PUBLIC_KEY = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAkSFaSVsCgP+Aj/3LCgHsJLmPMdX97f9QFc4JGzgSlN/nJmouOPxyBqZS2UiiEIiMuH7aMYAlSBOK3po1tJ+4yTip9DPatriRCOsye+4yqrQODdIX0s9HAR3jgdXcSJCwf4bv23mZc8XjvdUOwwMU2Uo7GDqKUPIPO7Vu/n4fWD+v0tUX8bKSOj44Y8YRafl1D4cyEnB8H1zeLKzaQQ++wRPagB3m22RIFO/i1CfPkgXArRCvv2UIjFGYmevzr3AUps1KCsIfYIJly+xD8vWELDG6qEOHoAawU+LYKr/FRXaR+bCpv2ncMOpi1HtjUMWuSBHinBcfoR7a0PHzFIH51QIDAQAB"; // 支付宝公钥


	// 统一收单交易创建接口
	private static AlipayClient alipayClient = null;

	public static AlipayClient getAlipayClient() {
		if (alipayClient == null) {
			synchronized (AlipayUtil.class) {
				if (null == alipayClient) {

					alipayClient = new DefaultAlipayClient(SERVER_URL, ALIPAY_APPID,
							APP_PRIVATE_KEY, AlipayConstants.FORMAT_JSON, AlipayConstants.CHARSET_UTF8,
							ALIPAY_PUBLIC_KEY, "RSA2");
				}
			}
		}
		return alipayClient;
	}
}
