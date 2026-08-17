<template>
	<view class="main">
		<view class="wai">
			<view class="content-box common">
				<view class="content" @tap="userCode">
					<text>用户守则</text>
					<image src="../../../static/indexPage/jiantou.png" mode=""></image>
				</view>
			</view>
		</view>
		
		<view class="nei">
			<view class="content-box common">
				<view class="content" @tap="serviceAgreement">
					<text>法律条款与隐私政策</text>
					<image src="../../../static/indexPage/jiantou.png" mode=""></image>
				</view>
			</view>
			<view class="content-box common">
				<view class="content content-tp" @tap="aboutSoft">
					<text>关于软件</text>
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
			userCode(){
				uni.navigateTo({
					url:'userCode/userCode'
				})
			},
			aboutSoft(){
				uni.navigateTo({
					url:'aboutSoft/aboutSoft'
				})
			},
			serviceAgreement(){
				uni.navigateTo({
					url:'serviceAgreement/serviceAgreement'
				})
			}
		}
	}
</script>

<style scoped>
	.main {
		font-size: 28upx;
		color: #333333;
		width: 100%;
		height: 1210upx;
		background: #f4f4f4;
		position: relative;
	}
	.wai {
		position: absolute;
		top: 20upx;
	}
	.content-box {
		width: 750upx;
		background: #FFFFFF;
	}
	.content {
		width: 640upx;
		height: 100upx;
		display: flex;
		justify-content: space-between;
		align-items: center;
	}
	.nei {
		position: absolute;
		top: 140upx;
	}
	.content-tp {
		border-top: 1upx solid #e5e5e5;
	}
	.content > image {
		width: 12upx;
		height: 24upx;
	}
</style>
