<template>
	<view class="content">
		<view class="main-content">
			<view class="carry">
				<view class="carry-text">
					<text>是否需要搬运</text>
				</view>
				<view class="carry-or">
					<image src="../../static/truckOrder/xuyaode.png" mode=""></image>
				</view>
			</view>
		</view>
		<view class="main-content">
			<view class="carry car-follow">
				<view class="car-follow-left">
					<text>几人跟车</text>
				</view>
				<view class="car-follow-right">
					<view class="follow-num follow-numb" :class="{followActive:followNum==1}" @tap="followNumber">
						1
					</view>
					<view class="follow-num follow-numa" :class="{followActive:followNum==2}" @tap="followNumb">
						2
					</view>
				</view>
			</view>
		</view>
		<view class="order-cont">
			<view class="contacts">
				<text>订单联系人资料</text>
			</view>
		</view>
		<view class="main-content">
			<view class="order-detail ">
				<view class="order-img">
					<image src="../../static/truckOrder/shijian.png" mode=""></image>
				</view>
				<view class="order-date order-juli">
					<text>8月29日</text>
				</view>
				<view class="order-time order-juli">
					<text>11:12</text>
				</view>
			</view>
		</view>
		<view class="main-content">
			<view class="order-detail ">
				<view class="order-img">
					<image src="../../static/truckOrder/lianxiren.png" mode=""></image>
				</view>
				<view class="order-juli order-text">
					<input type="text" placeholder="联系人姓名" />
				</view>
			</view>
		</view>
		<view class="main-content">
			<view class="order-detail ">
				<view class="order-img">
					<image src="../../static/truckOrder/dadianhua.png" mode=""></image>
				</view>
				<view class="order-juli order-text">
					<input type="text" placeholder="联系电话" />
				</view>
			</view>
		</view>
		<view class="main-content xieyi-a">
			<view class="xieyi">
				<view class="xieyi-gouxuan">
					<image src="../../static/truckOrder/woyitongyi.png" mode=""></image>
				</view>
				<view class="xieyi-tong">
					我已同意镖滴速运<text @tap="agreeMent">《货物运服务协议》</text>
				</view>
			</view>
		</view>
		<view class="main-content">
			<view class="remarks">
				<view class="remark">
					<text>注：搬运费具体价格需要客户与司机商议确定。</text>
				</view>
				<view class="remark">
					<text>小推车免费上货卸货免费等候时长为60分钟，超时等候费每10分钟加收15元，不足10十分钟按十分钟计算。</text>
				</view>
				<view class="remark">
					<text>服务过程中实际产生的高速费，过路过桥费，停车费，由用户承担</text>
				</view>
			</view>
		</view>
		<view class="main-content">
			<view class="price-box">
				<view class="price">
					<view class="price-a">
						价格明细
					</view>
					<view class="price-b">
						¥ <text> 35</text>
					</view>
					<view class="price-c" @tap="priceDetail">
						价格明细
					</view>
				</view>
				<view class="go-pay" @tap="toPaay">
					<view>
						去支付
					</view>
				</view>
			</view>
		</view>

		<view class="popup-ku" v-show="isShowMask">
			<view class="popup-box">
				<view class="popup-price">
					<view class="jiage">
						<view class="jiage-text">
							¥ <text>35</text>
						</view>
					</view>
				</view>
			</view>
			<view class="popup-box">
				<view class="popup-xuan">
					<text>选择支付方式</text>
				</view>
			</view>
			<view class="popup-fang">
				<view class="popup-shi">
					<view class="popup-img">
						<image src="../../static/common/weixintubiao.png" mode=""></image>
					</view>
					<view class="popup-cont">
						<view class="popup-cont-top">
							<text>微信支付</text>
						</view>
						<view class="popup-cont-bottom">
							<text>搬运等额外费用可用在司机装货后支付</text>
						</view>
					</view>
					<view class="popup-right">
						<view class="popup-circle">
							<view class="popup-point">
								<image src="../../static/common/xuanzhong.png" mode=""></image>
							</view>
						</view>
					</view>
				</view>
			</view>

			<view class="popup-fang">
				<view class="popup-shi">
					<view class="popup-img">
						<image src="../../static/common/zhanghutyuede.png" mode=""></image>
					</view>
					<view class="popup-cont popup-mid">
						<view class="popup-cont-top">
							账户余额(¥：<text>1234</text>)
						</view>

					</view>
					<view class="popup-right">
						<view class="popup-circle">
							<view class="popup-point">
								<image src="../../static/common/xuanzhong.png" mode=""></image>
							</view>
						</view>
					</view>
				</view>
			</view>
			<view class="popup-button">
				<view class="popup-button-text">
					<text>去支付</text>
				</view>
			</view>
		</view>

		<mask :isShowMask="isShowMask" @closeMask="closeMask"></mask>
	</view>
</template>

<script>
	import toPay from "../../components/toPay.vue"
	import mask from "../../components/mask.vue"
	export default {
		components: {
			toPay,
			mask
		},
		data() {
			return {
				followNum: '0',
				gotoPay: false,
				isShowMask: false
			};
		},
		methods: {
			followNumber() { //跟车人数 1
				if (this.followNum != 1) {
					this.followNum = 1
				} else {
					this.followNum = 0
				}
			},
			followNumb() { //跟车人数 2
				if (this.followNum != 2) {
					this.followNum = 2
				} else {
					this.followNum = 0
				}
			},
			priceDetail() { //跳转价格明细页面
				uni.navigateTo({
					url: "./priceDetail/priceDetail"
				})
			},
			agreeMent() {
				uni.navigateTo({
					url: "./agreeConsig/agreeConsig"
				})
			},
			toPaay() {
				if (this.isShowMask == false) {
					this.isShowMask = true
					this.gotoPay = true
				}
			},
			closeMask() {
				this.isShowMask = false
				this.gotoPay = false
			}
		}
	}
</script>

<style>
	.content {
		width: 100%;
		color: #333333;
		font-size: 28upx;
	}

	.main-content {
		display: flex;
		justify-content: center;
	}

	.carry {
		display: flex;
		width: 660upx;
		margin-top: 20upx;
		height: 100upx;
		align-items: center;
		justify-content: space-between;
	}

	.carry-or {
		margin-right: 30upx;
		width: 34upx;
		height: 34upx;
		border: 2upx solid #bfbfbf;
		display: flex;
		justify-content: center;
	}

	.carry-or>image {
		width: 24upx;
		height: 18upx;
		margin-top: 8upx;
	}

	.car-follow {
		display: flex;
		justify-content: space-between;
		width: ;
	}

	.car-follow-right {
		display: flex;
		justify-content: center;
	}

	.follow-num {
		width: 60upx;
		height: 40upx;
		background: #d8d8d8;
		text-align: center;
	}

	.follow-numb {
		margin-right: 20upx;
	}

	.follow-numa {
		margin-right: 30upx;
	}

	.followActive {
		background: #FFB11C;
		color: #FFFFFF;
	}

	.order-cont {
		width: 168upx;
		height: 76upx;
		display: flex;
		align-items: center;
		margin-left: 20upx;
	}

	.contacts {
		font-size: 24upx;
	}

	.order-detail {
		width: 660upx;
		height: 100upx;
		display: flex;
		justify-content: flex-start;
		align-items: center;
	}

	.order-img {}

	.order-img>image {
		width: 28upx;
		height: 30upx;
	}

	.order-juli {
		margin-left: 20upx;
	}

	.order-text {
		color: #222222;
		font-size: 26upx;
	}

	.xieyi {
		display: flex;
		width: 710upx;
		align-items: center;
		font-size: 22upx;
	}

	.xieyi-a {
		margin-top: 22upx;
	}

	.xieyi-gouxuan {
		width: 22upx;
		height: 22upx;
		border: 2upx solid #bfbfbf;
		margin-right: 4upx;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.xieyi-gouxuan>image {
		width: 14upx;
		height: 10upx;
	}

	.xieyi-tong>text {
		color: #FFB11C;
		border-bottom: 1upx solid #FFB11C;
	}

	.remarks {
		width: 710upx;
		font-size: 24upx;
		color: #666666;
	}

	.remark>text {
		line-height: 35upx;
	}

	.price-box {
		margin-top: 156upx;
	}

	.price {
		width: 660upx;
		height: 100upx;
		display: flex;
		justify-content: space-between;
		align-items: center;
	}

	.price-a {
		color: #FFFFFF;
	}

	.price-b {
		font-size: 26upx;
	}

	.price-b>text {
		font-size: 50upx;
		margin-left: 6upx;
	}

	.price-c {
		font-size: 28upx;
		color: #FFB11C;
	}

	.go-pay {
		display: flex;
		justify-content: center;
		align-items: center;
		background: #FFB11C;
		font-size: 32upx;
		color: #FFFFFF;
		height: 100upx;
	}

	/* 弹出框 */
	.popup-ku {
		position: fixed;
		bottom: 0;
		z-index: 1100;
		background: #FFFFFF;
		color: #333333;
	}

	.popup-box {
		display: flex;
		justify-content: center;
		width: 750upx;
	}

	.popup-price {
		width: 640upx;
		height: 164upx;
	}

	.jiage {
		display: flex;
		width: 640upx;
		height: 164upx;
		justify-content: center;
		align-items: center;
		font-size: 26upx;
	}

	.jiage-text>text {
		font-size: 52upx;
	}

	.popup-xuan {
		width: 640upx;
		height: 80upx;
		display: flex;
		justify-content: flex-start;
		align-items: center;
	}

	.popup-img>image {
		width: 74upx;
		height: 74upx;
	}

	.popup-fang {
		width: 750upx;
		display: flex;
		justify-content: center;
		height: 160upx;
	}

	.popup-shi {
		width: 640upx;
		display: flex;
		justify-content: flex-start;
	}

	.popup-cont {
		width: 500upx;
		height: 80upx;
		margin-left: 18upx;
	}

	.popup-mid {
		display: flex;
		align-items: center;
	}

	.popup-right {
		display: flex;
		align-items: center;
		height: 80upx;
	}

	.popup-circle {
		width: 38upx;
		height: 38upx;
		border: 2upx solid #999999;
		border-radius: 50%;
	}

	.popup-point {
		width: 40upx;
		height: 40upx;
	}

	.popup-button {
		width: 750upx;
		height: 100upx;
		color: #FFFFFF;
		background: #FFB11C;
		font-size: 32upx;
		display: flex;
		justify-content: center;
		align-items: center;
	}
</style>
