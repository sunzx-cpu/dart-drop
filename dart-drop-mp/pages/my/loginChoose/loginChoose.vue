<template>
	<view class="main">
		<view class="common">
			<view class="img">
				<image src="../../../static/login/tuoian.png" mode=""></image>
			</view>
		</view>
		<view class="common">
			<view class="btn-box">
				<view class="btn common" @tap="weixintap">
					<text>微信授权登录</text>
				</view>
				<view class="btn btn-ph common" @tap="phonetap">
					<text>手机号登录</text>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				providerList: []
			};
		},
		onLoad() {
			
		},
		methods: {
			phonetap(){
				uni.navigateTo({
					url: '../login/login'
				})
			},
			weixintap(){
				uni.getProvider({
					service: 'oauth',
					success: function (res) {
						console.log(res)
						
					}
				})
				
// 				uni.login({
// 					provider: provider.id,
// 					success: (res) => {
// 						console.log('login success:', res);
// 						// 更新保存在 store 中的登录状态
// 						this.login(provider.id);
// 					},
// 					fail: (err) => {
// 						console.log('login fail:', err);
// 					}
// 				});
			}
		},
	}
</script>

<style scoped>
	.main {
		width: 750upx;
		position: relative;
	}
	.img > image {
		width: 548upx;
		height: 380upx;
		margin-top: 64upx;
	}
	.btn-box {
		width: 624upx;
		height: 190upx;
	}
	.btn {
		height: 80upx;
		background: #009CFF;
		border-radius: 10upx;
		color: #FFFFFF;
		font-size: 30upx;
		margin-top: 30upx;
	}
	.btn-ph {
		background: #FFFFFF;
		color: #009CFF;
		border: 1upx solid #009CFF;
	}
</style>
