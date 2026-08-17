<template>
	<view>
		<view class="main common">
			<view class="content">
				<image src="../../../static/personInfo/beij.png" mode=""></image>
				<view class="erweima">
					<image src="../../../static/personInfo/erweima.png" mode=""></image>
					<view class="saomiao">
						<image src="../../../static/personInfo/xiazai.png" mode=""></image>
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data(){
			return{
				
			}
		},
		methods:{
			
		}
	}
</script>

<style scoped>
	.content {
		background: #f7ac5c;
		position: relative;
	}
	.content > image {
		width: 750upx;
		height: 1210upx;
		overflow: hidden;
	}
	.erweima {
		position: absolute;
		top: 320upx;
		z-index: 300;
		left: 166upx;
	}
	.erweima > image {
		width: 420upx;
		height: 420upx;
	}
	.saomiao {
		position: absolute;
		top: 440upx;
		left: -5upx;
	}
	.saomiao > image {
		width: 432upx;
		height: 64upx;
	}
</style>