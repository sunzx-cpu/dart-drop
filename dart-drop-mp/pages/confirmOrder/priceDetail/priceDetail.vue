<template>
	<view>
		<view class="main-content">
			<view class="detail">
				<text>价格明细</text>
			</view>
			<view class="detail-price">
				<view class="detail-box" v-for="(item,index) in detailText" :key="index">
					<view class="detail-text">
						<text class="tip" v-text="item.name"></text>
						<text class="tips" v-text="item.value"></text>
					</view>
				</view>
			</view>
			
			<view class="friendly">
				<view class="friendly-tip">
					<view class=""><text>友情提示：</text></view>
					<view class=""><text>搬运费具体价格需要客户与司机商议确定</text></view>
					<view class=""><text>小推车：免费</text></view>
					<view class=""><text>上货卸货免费等候时长为60分钟，超时等候费每10分钟加收15元，不足10分钟按10分钟计算</text></view>
					<view class=""><text>服务过程中实际产生的高速费，过路过桥费，停车费由用户承担</text></view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				detailText:[
					{name:'小面包车',value:'起步价5公里以内33元，超里程，+3元/里程'},
					{name:'中面包车',value:'起步价5公里以内58元，超里程，+4元/里程'},
					{name:'大面包车',value:'起步价5公里以内60元，超里程，+4元/里程'},
					{name:'小 货 车',value:' 起步价5公里以内60元，超里程，+4元/里程'},
					{name:'中 货 车',value:' 起步价5公里以内100元，超里程，+6元/里程'},
					{name:'大 货 车',value:' 起步价5公里以内300元，超里程，+8元/里程'}
				],
			};
		}
	}
</script>

<style>
	.detail {
		font-size: 30upx;
		display: flex;
		justify-content: center;
		align-items: center;
		width: 100%;
		height: 110upx;
	}
	.detail-price {
		margin-left: 20upx;
		width: 710upx;
		border: 2upx solid #DDDDDD;
	}
	.detail-box {
		display: flex;
		justify-content: center;
		align-items: center;
		width: 710upx;
		height: 86upx;
		border-bottom: 1upx solid #DDDDDD;
	}
	
	.detail-text {
		height: 86upx;
	}
	.detail-text > text {
		line-height: 86upx;
	}
	.tips {
		font-size: 26upx;
		margin-left: 20upx;
	}
	.friendly {
		width: 710upx;
		height: 320upx;
		font-size: 28upx;
		color: #FFB11C;
		margin-left: 20upx;
		margin-top: 38upx;
	}
	.friendly-tip text {
		line-height: 40upx;
	}
</style>
