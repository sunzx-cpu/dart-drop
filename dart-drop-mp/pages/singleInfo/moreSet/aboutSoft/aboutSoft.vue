<template>
	<view class="main">
		<view class="content">
			<view class="discribe common">
				<view class="discribe-text">
					<text>镖滴速运，一种全新的同城快递模式，为用户提供专人专车专送，限时送达的同城快送服务。即，客户无论在城市的什么位置，需要递送何种物品，都可以发起镖滴送镖服务请求。只要客户在App成功下单，系统就会把订单推送到客户周围的专车接镖员手机上，镖滴接镖员就近进行抢单。从取件到送达，全程只由唯一的镖滴接镖员专门完成，10公里以内，镖滴一下，1小时送达。将货物安全快速的送到收件人手中，同时避免传统快递服务的中转、分拣，配送过程中存在的诸多安全性问题。快速，安全，保障体系，确保配送物品第一时间安全送达。</text>
				</view>
			</view>
			<view class="common">
				<view class="erweima">
					<view class="img common">
						<image src="../../../../static/personInfo/erweima.png" mode=""></image>
					</view>
					<view class="wenzi common">
						<text>扫一扫二维码下载</text>
					</view>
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

<style scoped>
	.main {
		font-size: 28upx;
		color: #333333;
		line-height: 44upx;
	}
	.discribe-text {
		width: 686upx;
		margin-top: 26upx;
		text-indent: 24upx;
	}
	.discribe-text > text {
		text-indent: 40upx;
	}
	
	.erweima {
		margin-top: 100upx;
	}
	.img > image {
		width: 142upx;
		height: 142upx;
	}
	.wenzi {
		color: #222222;
	}
</style>
