<template>
	<view class="main">
		<!-- 保价页面 -->
		<view class="common content">
			<view class="baojia-box">
				<view class="baojia-left">
					<text>物品价值</text>
				</view>
				<view class="baojia-right">
					<view class="baojia-kong">
						
					</view>
					<view class="baojia-input">
						<input type="text" value="" placeholder="1-500000的整数" placeholder-style="color:#666666;text-align:center"/>
					</view>
					<view class="baojia-yuan">
						<text>元</text>
					</view>
				</view>
			</view>
		</view>
		<view class="common content">
			<view class="feiyong-box">
				<view class="feiyong">
					<text>费用：</text>
					<text> -- </text>
					<text>元</text>
				</view>
			</view>
		</view>
		<view class="common content">
			<view class="shuoming-box">
				<view class="item">
					说明
				</view>
				<view class="item">
					1、您交寄贵重物品的，请事先声明，否则视为价值不超过1000元。
				</view>
				<view class="item">
					2、贵重物品请保价。若您为选择保价，则在三倍运费的限额内向您赔偿托寄物的实际损失。
				</view>
				<view class="item">
					3、若您已选择保价切支付保价费用的，则本公司按照保价金额和损失的比例向您赔偿，最高不超过托寄物的实际损失金额。
				</view>
				<view class="item">
					4、如果保价金额大于50万，请以司机上门确认的保价金额为准。
				</view>
			</view>
		</view>
		<view class="common content">
			<view class="btn-box">
				<view class="btn-left common">
					<text>不保价</text>
				</view>
				<view class="btn-left btn-right common">
					<text>确认保价</text>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				
			};
		}
	}
</script>

<style>
	.main {
		width: 750upx;
		font-size: 28upx;
		color: #333333;
	}
	.content {
		width: 750upx;
	}
	.baojia-box {
		width: 640upx;
		height: 172upx;
		font-size: 32upx;
		color: #333333;
		display: flex;
		justify-content: space-between;
		align-items: center;
	}
	.baojia-left {
		width: 140upx;
	}
	.baojia-mid {
		margin-left: ;
	}
	.baojia-right {
		display: flex;
		justify-content: space-between;
		align-items: center;
		border: 1upx dashed #666666;
		height: 88upx;
	}
	.baojia-right input {
		padding: 10upx;
	}
	.feiyong-box {
		width: 640upx;
		display: flex;
		justify-content: flex-end;
	}
	.shuoming-box {
		width: 640upx;
		font-size: 26upx;
	}
	.item {
		display: flex;
		align-items: center;
		line-height: 46upx;
	}
	.btn-box {
		width: 600upx;
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-top: 110upx;
	}
	.btn-left {
		width: 270upx;
		height: 88upx;
		background: #FFFFFF;
		color: #009CFF;
		font-size: 32upx;
		border-radius: 44upx;
		border: 2upx solid #009CFF;
	}
	.btn-right {
		background: #009CFF;
		color: #FFFFFF;
	}
</style>
