<template>
	<view>
		<view class="main">
			<view class="content">
				<view class="openImg">
					<image src="../../../static/myAvatar/tupian.png" mode=""></image>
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
	.content {
		width: 100%;
		height: 1000upx;
		position: relative;
		display: flex;
		justify-content: center;
	}
	.openImg {
		position: absolute;
		top: 240upx;
	}
	.openImg > image {
		width: 736upx;
		height: 358upx;
	}
</style>
