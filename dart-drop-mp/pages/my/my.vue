<template>
	<view>
		<view class="main">
			<view class="common avatar-box">
				<view class="avatar" @tap="singleInfo">
					<view class="my-avatar">
						<image src="../../static/logo.jpg" mode=""></image>
					</view>
					<view class="common avatar-name">
						<view class="">
							<text>陈岩</text>
						</view>
					</view>
				</view>
			</view>
			
			<view class="common list" v-for="(item,index) in lists" :key="index">
				<view class="list-item" @tap="setInfo(index)">
					<view class="list-left">
						<view class="list-item-img">
							<image :src="item.url" mode=""></image>
						</view>
						<view class="list-item-content">
							<text v-text="item.value"></text>
						</view>
					</view>
					<view class="list-item-right">
						<image src="../../static/indexPage/jiantou.png" mode=""></image>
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
				lists:[
					// {url:'../../static/myAvatar/sousuo.png',value: '搜索司机'},
					{url:'../../static/myAvatar/wodedingdan.png',value: '我的订单'},
					{url:'../../static/myAvatar/wodeqianbao.png',value: '我的钱包'},
					{url:'../../static/myAvatar/lingshen-icon.png',value: '我的消息'},
					{url:'../../static/myAvatar/yaoqingyoujiang.png',value: '邀请有奖'},
					// {url:'../../static/myAvatar/chengweihezuoshanghu.png',value: '成为合作商户'},
					// {url:'../../static/myAvatar/tuiwujunrenjulebu.png',value: '退伍军人俱乐部(镖滴)'},
					// {url:'../../static/myAvatar/biaoyoujulebu.png',value: '镖友俱乐部'},
					{url:'../../static/myAvatar/gengduoshezhi.png',value: '更多设置'},
					{url:'../../static/myAvatar/kefuzhongxin.png',value: '客服中心'}
				]
			};
		},
		onShow() {
			var _this = this
			_this.myToLogin() //判断用户是否已登录
				
		},
		methods:{
			singleInfo(){//跳转个人设置页
				uni.navigateTo({
					url:'../singleInfo/singleInfo'
				})
			},
			setInfo(index){
				if(index == 0){
					uni.navigateTo({
						url:'../singleInfo/selectDriver/selectDriver'
					})
				}
				if(index == 1){
					uni.navigateTo({
						url:'../singleInfo/myWallet/myWallet'
					})
				}
				if(index == 3){
					uni.navigateTo({
						url:"../singleInfo/InvitePrizes/InvitePrizes"
					})
				}
				if(index == 4) {
					uni.navigateTo({
						url:'../singleInfo/moreSet/moreSet'
					})
				}
				if(index == 5) {
					uni.navigateTo({
						url:'../singleInfo/serviceCenter/serviceCenter'
					})
				}
				
			},
			
			upLoadHead() { //上传头像
				var me = this;
				uni.showActionSheet({
					itemList: ['拍照', '从手机相册选择'],
					itemColor: '#008AFF',
					success: function(res) {
						var index = res.tapIndex;
						if (index == 1) {
							uni.chooseImage({
								count: 1, //默认9
								sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
								sourceType: ['album'], //从相册选择
								success: function(res) {
									console.log(res)
									// console.log(JSON.stringify(res.tempFilePaths));
									me.imgList = res.tempFilePaths[0]
									console.log(me.imgList)
									if (res.tempFilePaths.length != 0) {
										me.realUpload()
									}
								}
							});
						} else if (index == 0) {
							uni.chooseImage({
								count: 1, //默认9
								sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
								sourceType: ['camera '], //相机
								success: function(res) {
									// console.log(JSON.stringify(res.tempFilePaths));
									me.imgList = res.tempFilePaths[0]
									if (res.tempFilePaths.length != 0) {
										me.realUpload()
									}
								}
							});
						}
					}
				});
			},
			realUpload() {
				var me = this;
				uni.uploadFile({
					url: 'https://www.huihejituan.com/guidetravel/uploadFile/uploadPicture.do',
					filePath: me.imgList,
					name: 'file',
					formData: {
						'user_id': uni.getStorageSync('user_id'),
						'type': 7
					},
					success: function(uploadFileRes) {
						console.log(uploadFileRes)
							if (me.userHeadImg.length == 0) {
								me.userHeadImg = JSON.parse(uploadFileRes.data);
							} else {
								me.userHeadImg.splice(0, 1, JSON.parse(uploadFileRes.data));
							}
						
					},
					fail: function(e) {
						uni.showToast({
							title: '图片上传失败，请重试',
							icon: 'none'
						})
						return;
					}
				});
			},
			selectUserInfor(){
				var data = {
					user_id:this.user_id,
				};
				var me = this;
				this.myAjaxNew({
					model:'user',
					controllerName: 'userInfo',
					actionName: 'query',
					data: data,
					successBack: function(res) {
						console.log(res);
						this.user_Info=res.data[0]
						uni.showToast({
							title: res.data.message,
							icon: 'none'
						})
					},
				})
			},
		}
	}
</script>

<style>
	.main {
		font-size: 28upx;
		color: #333333;
	}
	.common {
		display: flex;
		justify-content: center;
		align-items: center;
	}
	.avatar-box {
		width: 750upx;
		height: 230upx;
	}
	.my-avatar > image {
		width: 110upx;
		height: 110upx;
		border-radius: 50%;
	}
	.avatar-name {
		font-size: 32upx;
	}
	.list {
		width: 750upx;
	}
	.list-item {
		width: 690upx;
		height: 90upx;
		display: flex;
		justify-content: space-between;
		align-items: center;
		border-bottom: 1upx solid #eeeeee;
	}
	.list-left {
		display: flex;
		justify-content: flex-start;
		align-items: center;
		height: 90upx;
	}
	.list-item-content {
		margin-left: 30upx;
	}
	.list-item-content > text {
		line-height: 90upx;
	}
	.list-item-img > image {
		width: 30upx;
		height: 30upx;
	}
	.list-item-right > image {
		width: 12upx;
		height: 24upx;
	}
</style>
