<template>
	<view class="main">
		<view class="common">
			<view class="border-b">
				<view class="smallLcon">
					<image src="../../../static/personInfo/shouhoufuwu.png" mode=""></image>
				</view>
				<view class="">
                    售后服务热线：400-7755-005
				</view>
			</view>
		</view>
		<view class="common">
			<view class="content space" @tap="feedBack">
				<view class="left-img">
					<view class="smallLcon">
						<image src="../../../static/personInfo/fankui.png" mode=""></image>
					</view>
					<view class="">
					    反馈与意见
					</view>
				</view>
				<view class="right-img">
					<image src="../../../static/indexPage/jiantou.png" mode=""></image>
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
		},
		methods:{
			feedBack(){
				uni.navigateTo({
					url:'feedBack/feedBack'
				})
			}
		}
	}
</script>

<style scoped>
	.main {
		font-size: 32upx;
		color: #333333;
		font-weight: 400;
	}
	.content {
		height: 100upx;
		width: 640upx;
		display: flex;
		align-items: center;
	}
	.smallLcon {
		margin-right: 20upx;
	}
	.smallLcon > image {
		width: 30upx;
		height: 32upx;
	}
	.right-img > image {
		width: 12upx;
		height: 24upx;
	}
	.space {
		justify-content: space-between;
	}
	.left-img {
		display: flex;
		align-items: center;
	}
	.border-b {
		height: 100upx;
		width: 640upx;
		display: flex;
		align-items: center;
		border-bottom: 2upx solod #000000;
	}
</style>
