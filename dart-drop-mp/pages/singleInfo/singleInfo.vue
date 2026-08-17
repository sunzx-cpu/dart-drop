<template>
	<view class="main">
		<!-- 个人资料（性别） -->
		<view class="common avatar-box">
			<view class="avatar">
				<view class="my-avatar">
					<image src="../../static/logo.jpg" mode=""></image>
				</view>
				<view class="common avatar-name">
					<view class="">
						<text>陈岩</text>
					</view>
					<image src="../../static/myAvatar/VIP.png" mode=""></image>
				</view>
			</view>
		</view>
		<view class="common list">
			<view class="list-item" @tap="makeName">
				<view class="list-left">
					<view class="list-item-img">
						<text>名称</text>
					</view>
					<view class="list-item-content">
						<text>陈岩</text>
					</view>
				</view>
				<view class="list-item-right">
					<image src="../../static/indexPage/jiantou.png" mode=""></image>
				</view>
			</view>
		</view>
		<view class="common list">
			<view class="list-item">
				<view class="list-left" @tap="makeSex">
					<view class="list-item-img">
						<text>性别</text>
					</view>
					<view class="list-item-content">
						<text>男</text>
					</view>
				</view>
				<view class="list-item-right">
					<image src="../../static/indexPage/jiantou.png" mode=""></image>
				</view>
			</view>
		</view>
		<view class="common list">
			<view class="list-item">
				<view class="list-left">
					<view class="list-item-img">
						<text>手机号</text>
					</view>
				</view>
				<view class="list-item-right">
					<text>18888888888</text>
				</view>
			</view>
		</view>
		<view class="common" v-show="isShowMask">
			<view class="sex-box">
				<view class="sex-item">
					<view class="common sex-c sex-nan">
						男
					</view>
					<view class="common sex-c">
						女
					</view>
				</view>
				<view class="common cancle-bottom">
					取消
				</view>
			</view>
		</view>
		<mask :isShowMask="isShowMask" @closeMask="closeMask"></mask>
	</view>
</template>

<script>
	import mask from "../../components/mask.vue"
	export default {
		components:{
			mask
		},
		data() {
			return {
				isShowMask: false,
				tipName: false,
				tipSex: false
			};
		},
		methods: {
			closeMask(){
				this.isShowMask = false
				this.tipName = false
				this.tipSex = false
			},
			makeName(){
				uni.navigateTo({
					url:"modifyName/modifyName"
				})
			},
			makeSex(){
				this.isShowMask = true
				this.tipSex = true
			}
		}
	}
</script>

<style>
	.main {
		font-size: 28upx;
		color: #333333;
		background: #f7f7f7;
	}
	.common {
		display: flex;
		justify-content: center;
		align-items: center;
	}
	.avatar-box {
		width: 750upx;
		height: 340upx;
		background: #DDDDDD url(../../static/myAvatar/beijingtu.png) no-repeat;
		background-size: cover;
	}
	.my-avatar > image {
		width: 128upx;
		height: 128upx;
		border-radius: 50%;
	}
	.avatar-name {
		font-size: 32upx;
	}
	.avatar-name > image {
		width: 26upx;
		height: 26upx;
	}
	
	.list {
		width: 750upx;
		font-size: 32upx;
		color: #333;
		margin-top: 20upx;
		background: #FFFFFF;
	}
	.list-item {
		width: 690upx;
		height: 100upx;
		display: flex;
		justify-content: space-between;
		align-items: center;
		border-bottom: 1upx solid #eeeeee;
	}
	.list-left {
		width: 620upx;
		display: flex;
		justify-content: space-between;
		align-items: center;
		height: 100upx;
	}
	.list-item-content {
		margin-left: 30upx;
		font-size: 22upx;
	}
	.list-item-content > text {
		line-height: 100upx;
	}
	.list-item-right {
		font-size: 22upx;
	}
	.list-item-right > image {
		width: 15upx;
		height: 30upx;
	}
	
	.sex-box {
		width: 710upx;
		height: 320upx;
		position: fixed;
		bottom: 50upx;
		z-index: 1100;
		color: #009CFF;
		font-size: 30upx;
	}
	.sex-c {
		width: 710upx;
		height: 100upx;
		background: #FFFFFF;
	}
	.sex-nan {
		border-bottom: 1upx solid #DDDDDD;
	}
	.cancle-bottom {
		height: 104upx;
		margin-top: 12upx;
		background: #FFFFFF;
	}
</style>
