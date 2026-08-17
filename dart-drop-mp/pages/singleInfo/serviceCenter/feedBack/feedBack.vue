<template>
	<view class="main">
		<view class="common">
			<view class="content">
				<view class="content-text">
					<textarea value="" placeholder="请您反馈对镖滴速运的意见和建议" />
				</view>
				
				<view class="mid-text">
					<text>添加图片说明</text>
				</view>
				<view class="add-img-box">
					<view class="">
						<image src="../../../../static/indexPage/tupian.png" mode=""></image>
					</view>
					<view class="">
						<image src="../../../../static/indexPage/tupian.png" mode=""></image>
					</view>
					<view class="">
						<image src="../../../../static/indexPage/tupian.png" mode=""></image>
					</view>
				</view>
				<view class="fasong common">
					<view class="button">
						<text>发送</text>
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
	}
	.content {
		margin-top: 22upx;
	}
	.content > text {
		width: 640upx;
		height: 480upx;
	}
	.add-img-box {
		width: 640upx;
		display: flex;
		justify-content: space-between;
		align-items: center;
	}
	.add-img-box image {
		width: 200upx;
		height: 200upx;
	}
	.mid-text {
		color: #a7a7a7;
		height: 60upx;
	}
	.fasong {
		margin-top: 100upx;
		width: 710upx;
		height: 100upx;
		background: #009CFF;
		border-radius: 10upx;
		font-size: 32upx;
		color: #FFFFFF;
	}
</style>
