<template>
	<view>
		<view class="main">
			<view class="content">
				<view class="alter">
					<text>昵称</text>
				</view>
				<view class="alter-in">
					<input type="text" placeholder="起个名字吧">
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
		display: flex;
		justify-content: center;
	}
	.content {
		width: 710upx;
		display: flex;
		justify-content: flex-start;
		align-items: center;
		font-size: 28upx;
		color: #333333;
		margin-left: 30upx;
		margin-top: 30upx;
	}
	.alter-in {
		margin-left: 20upx;
		padding-left: 22upx;
		color: #999999;
	}
</style>
