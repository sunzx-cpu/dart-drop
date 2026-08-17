<template>
	<view class="content">
		<view class="main-content">
			<view class="lianxiren-row">
				<image class="logo" src="../../static/indexPage/lianxiren.png" @tap="wode"></image>
				<view class="lianxiren-qie" :class="{biaoSuyun:isBiaodi == true}" @tap="biaodiTransport">
					<text>镖滴速运</text>
				</view>
				<view class="lianxiren-qie" :class="{huoSuyun:isTransport == true}" @tap="huoyunTransport">
					<text>货运搬家</text>
				</view>
			</view>

			<!-- 主页1 ：镖滴速运 -->
			<view v-if="isBiaodi">
				<view class="index-ditu">
					<map id="myMap" :latitude="latitude" :longitude="longitude" :markers="covers" :controls="controls"
						@markertap="getMyAdd">
					</map>
				</view>
				<!-- 收发地址输入框 -->
				<cover-view class="index-bottom">
					<cover-view class="bottom-top-box">
						<cover-view class="bottom-xu">
							<cover-view class="bottom-kuai bottom-che" v-for="(item,index) in carKinds" :key='index'
								:class="{faActive:index==carIndex}" @tap="biaoCar(index)">
								<cover-view v-text="item"></cover-view>
							</cover-view>

						</cover-view>
					</cover-view>

					<cover-view class="bottom-fa">
						<cover-view class="bottom-fa-box">
							<cover-view class="bottom-fa-left">
								<cover-image class="imga" src="../../static/indexPage/lanyuan.png"></cover-image>
							</cover-view>
							<cover-view class="bottom-fa-add">
								<cover-view class="bottom-fa-mid">
									<cover-view class="bottom-fa-top" @tap="getFaAdd">
										<cover-view class="text-overflow" v-show="!hasFaLocation" v-text="addressName">
										</cover-view>
										<cover-view class="text-overflow" v-show="hasFaLocation"
											v-text="locationFaAddress"></cover-view>
									</cover-view>
									<cover-view class="bottom-fa-bottom" @tap="sendMess" :isEmpoty="isEmpotyf"
										:addressDetailf='addressDetail' :userNamef='userName' :phoneNumf='phoneNum'>
										<cover-view class="text-overflow" v-show="!isEmpotyf">请完善发件人信息</cover-view>
										<cover-view class="text-overflow" v-show="isEmpotyf" v-text="addressDetailf">
										</cover-view>
									</cover-view>
								</cover-view>
							</cover-view>
							<cover-view class="bottom-fa-right">
								<cover-image class="imgb" src="../../static/indexPage/jiantou.png"></cover-image>
							</cover-view>
						</cover-view>
					</cover-view>

					<cover-view class="bottom-shou">
						<cover-view class="bottom-shou-box">
							<cover-view class="bottom-fa-left">
								<cover-image class="imga" src="../../static/indexPage/huangyuan.png"></cover-image>
							</cover-view>
							<cover-view class="bottom-fa-add" @tap="addressMsee" :isEmpoty="isEmpotys">
								<cover-view class="bottom-size bottom-fa-mid">
									<cover-view class="text-overflow" v-show="!isEmpotys">请选择收货人地址</cover-view>
									<cover-view class="text-overflow" v-show="isEmpotys" v-text="addressDetails">
									</cover-view>
								</cover-view>
							</cover-view>
							<cover-view class="bottom-fa-right">
								<cover-image class="imgb" src="../../static/indexPage/jiantou.png"></cover-image>
							</cover-view>
						</cover-view>
					</cover-view>
				</cover-view>
			</view>


			<!-- 主页2 ：货运搬家 -->
			<view class="" v-if="isTransport">
				<view class="huo-main">
					<view class="huo-nav">
						<view class="huo-nav-item" v-for="(item,index) in vehiclType" :key="index"
							:class="{navActive:indexMenu==index}">
							<text v-text="item" @tap="navSwitch(index)"></text>

						</view>
						<view class="huo-nav-pic">
							<view class="nav-kong"></view>
							<view class="huo-nav-img" v-show="indexMenu==0">
								<image class="nav-aa" src="" mode=""></image>
								<image class="nav-ba" src="../../static/indexPage/xiaomianbao.png" mode=""></image>
								<image class="nav-ca" src="../../static/indexPage/wangyou.png" mode=""></image>
							</view>
							<view class="car-detail" v-show="indexMenu==0">
								<view class="car-detail-a">
									<view class="car-detail-aa">
										<text>500公斤</text>
									</view>
									<view class="car-detail-ba car-detail-color">
										<text>载重</text>
									</view>
								</view>
								<view class="car-detail-a">
									<view class="car-detail-ab">
										<text>1.8*1.3*1.1米</text>
									</view>
									<view class="car-detail-bb car-detail-color">
										<text>长*宽*高</text>
									</view>
								</view>
								<view class="car-detail-a">
									<view class="car-detail-ac">
										<text>2.6方</text>
									</view>
									<view class="car-detail-bc car-detail-color">
										<text>载货体积</text>
									</view>
								</view>
							</view>
							<view class="huo-nav-img" v-show="indexMenu==1">
								<image class="nav-aa" src="../../static/indexPage/fanhui.png" mode=""></image>
								<image class="nav-bb" src="../../static/indexPage/zhongmianbao.png" mode=""></image>
								<image class="nav-ca" src="../../static/indexPage/wangyou.png" mode=""></image>
							</view>
							<view class="car-detail" v-show="indexMenu==1">
								<view class="car-detail-a">
									<view class="car-detail-aa">
										<text>1吨</text>
									</view>
									<view class="car-detail-ba car-detail-color">
										<text>载重</text>
									</view>
								</view>
								<view class="car-detail-a">
									<view class="car-detail-ab">
										<text>2.7*1.4*1.2米</text>
									</view>
									<view class="car-detail-bb car-detail-color">
										<text>长*宽*高</text>
									</view>
								</view>
								<view class="car-detail-a">
									<view class="car-detail-ac">
										<text>4.5方</text>
									</view>
									<view class="car-detail-bc car-detail-color">
										<text>载货体积</text>
									</view>
								</view>
							</view>
							<view class="huo-nav-img" v-show="indexMenu==2">
								<image class="nav-aa" src="../../static/indexPage/fanhui.png" mode=""></image>
								<image class="nav-bc" src="../../static/indexPage/damianbao.png" mode=""></image>
								<image class="nav-ca" src="../../static/indexPage/wangyou.png" mode=""></image>
							</view>
							<view class="car-detail" v-show="indexMenu==2">
								<view class="car-detail-a">
									<view class="car-detail-aa">
										<text>1.5吨</text>
									</view>
									<view class="car-detail-ba car-detail-color">
										<text>载重</text>
									</view>
								</view>
								<view class="car-detail-a">
									<view class="car-detail-ab">
										<text>2.7*1.8*1.7米</text>
									</view>
									<view class="car-detail-bb car-detail-color">
										<text>长*宽*高</text>
									</view>
								</view>
								<view class="car-detail-a">
									<view class="car-detail-ac">
										<text>8.3方</text>
									</view>
									<view class="car-detail-bc car-detail-color">
										<text>载货体积</text>
									</view>
								</view>
							</view>
							<view class="huo-nav-img" v-show="indexMenu==3">
								<image class="nav-aa" src="../../static/indexPage/fanhui.png" mode=""></image>
								<image class="nav-bd" src="../../static/indexPage/xiaohuoche.png" mode=""></image>
								<image class="nav-ca" src="../../static/indexPage/wangyou.png" mode=""></image>
							</view>
							<view class="car-detail" v-show="indexMenu==3">
								<view class="car-detail-a">
									<view class="car-detail-aa">
										<text>1.5吨</text>
									</view>
									<view class="car-detail-ba car-detail-color">
										<text>载重</text>
									</view>
								</view>
								<view class="car-detail-a">
									<view class="car-detail-ab">
										<text>2.7*1.9*1.7米</text>
									</view>
									<view class="car-detail-bb car-detail-color">
										<text>长*宽*高</text>
									</view>
								</view>
								<view class="car-detail-a">
									<view class="car-detail-ac">
										<text>8.7方</text>
									</view>
									<view class="car-detail-bc car-detail-color">
										<text>载货体积</text>
									</view>
								</view>
							</view>
							<view class="huo-nav-img" v-show="indexMenu==4">
								<image class="nav-aa" src="../../static/indexPage/fanhui.png" mode=""></image>
								<image class="nav-be" src="../../static/indexPage/zhonghuoche.png" mode=""></image>
								<image class="nav-ca" src="../../static/indexPage/wangyou.png" mode=""></image>
							</view>
							<view class="car-detail" v-show="indexMenu==4">
								<view class="car-detail-a">
									<view class="car-detail-aa">
										<text>1.8吨</text>
									</view>
									<view class="car-detail-ba car-detail-color">
										<text>载重</text>
									</view>
								</view>
								<view class="car-detail-a">
									<view class="car-detail-ab">
										<text>4.2*2*2米</text>
									</view>
									<view class="car-detail-bb car-detail-color">
										<text>长*宽*高</text>
									</view>
								</view>
								<view class="car-detail-a">
									<view class="car-detail-ac">
										<text>16.8方</text>
									</view>
									<view class="car-detail-bc car-detail-color">
										<text>载货体积</text>
									</view>
								</view>
							</view>
							<view class="huo-nav-img" v-show="indexMenu==5">
								<image class="nav-aa" src="../../static/indexPage/fanhui.png" mode=""></image>
								<image class="nav-bf" src="../../static/indexPage/dahuoche.png" mode=""></image>
								<image class="nav-ca" src="" mode=""></image>
							</view>
							<view class="car-detail" v-show="indexMenu==5">
								<view class="car-detail-a">
									<view class="car-detail-aa">
										<text>6吨</text>
									</view>
									<view class="car-detail-ba car-detail-color">
										<text>载重</text>
									</view>
								</view>
								<view class="car-detail-a">
									<view class="car-detail-ab">
										<text>6.8*2.3*2.4米</text>
									</view>
									<view class="car-detail-bb car-detail-color">
										<text>长*宽*高</text>
									</view>
								</view>
								<view class="car-detail-a">
									<view class="car-detail-ac">
										<text>37.5方</text>
									</view>
									<view class="car-detail-bc car-detail-color">
										<text>载货体积</text>
									</view>
								</view>
							</view>

							<!-- 收发地址 -->
							<view class="huo-add">
								<view class="huo-fa">
									<view class="huo-fa-img">
										<image src="../../static/indexPage/yuan.png" mode=""></image>
									</view>
									<view class="huo-fa-img huo-fa-text" @tap="supFaInfo">
										<text>发件地址</text>
									</view>
								</view>
								<view class="huo-fa huo-shou">
									<view class="huo-fa-img huo-shou-img">
										<image src="../../static/indexPage/yuan2.png" mode=""></image>
									</view>
									<view class="huo-fa-img huo-fa-text" @tap="supShouInfo">
										<text>发件地址</text>
									</view>
								</view>

								<!-- 拍摄 -->
								<view class="paishe">
									<view class="paishe-top">
										<image src="../../static/indexPage/zhaoxiangji.png" mode=""></image>
										<text>（拍摄）</text>
									</view>
									<view class="pashe-ch">
										<view class="pashe-ch-img">
											<image src="../../static/indexPage/tupian.png" mode=""></image>
										</view>
										<view class="">
											<image src="../../static/indexPage/tupian.png" mode=""></image>
										</view>
										<view class="">
											<image src="../../static/indexPage/tupian.png" mode=""></image>
										</view>
									</view>
									<!-- 确定按钮 -->
									<view class="anniu">
										<view class="anniu-left" @tap="confirmOrder">
											<image src="../../static/indexPage/yongche.png" mode=""></image>
										</view>
										<view class="anniu-right">
											<image src="../../static/indexPage/yuyue.png" mode=""></image>
										</view>
									</view>
								</view>
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	var util = require('../../common/util.js');
	var formatLocation = util.formatLocation;
	// import amap from '../../common/amap-wx.js'
	var QQMapWX = require('../../common/qqmap-wx-jssdk.min.js');
	const wxMap = new QQMapWX({
		key: '6C2BZ-KKQWG-IIIQ3-ICKTM-7MZH3-W5FVB'
	});

	export default {
		data() {
			return {
				title: 'Hello',
				orderType: 1,
				latitude: '',
				longitude: '', //经纬度
				location: '',
				locationAddress: '', //本地地址
				addressName: '', //我的位置
				locationFaAddress: '', //choose选择的发件人地址
				locationShouAddress: '', //choose选择的收件人地址
				hasShouLocation: false,
				collectLatitude: '',
				collectLongitude: '',
				sendLatitude: '',
				sendLongitude: '',
				mapCtx: null,
				covers: [{
					id: 0,
					latitude: '',
					longitude: '',
					iconPath: '../../static/indexPage/dingwei-icon.png',
					callout: {
						padding: 2, //callout 文本边缘留白
						fontSize: 15, //callout  文字大小
						bgColor: 'blue', //callout 背景颜色
						color: '#6B8E23', //callout 文字颜色
						borderRadius: 5, //边框圆角
						display: 'ALWAYS', //callout 'BYCLICK':点击显示; 'ALWAYS':常显
						content: '出发点' //地理位置名称
					},
					// 					 label:{
					//                         content:'文本1',
					//                         color:'#F76350',
					//                         bgColor:'#fff',
					//                         padding:5,
					//                         borderRadius:4
					//                     },
				}],
				isBiaodi: true,
				isTransport: false,
				indexMenu: 0,
				vehiclType: ['小面包车', '中面包车', '大面包车', '小货车', '中货车', '大货车'],
				isEmpotyf: false,
				isEmpotys: false,
				addressDetails: "",
				userNames: "",
				phoneNums: "",
				addressDetailf: "",
				userNamef: "",
				phoneNumf: "",
				carKinds: ['镖快车', '镖专车', '镖顺风车'],
				carIndex: 0,
				amapPlugin: {}
			}
		},
		onShow() {
			/**经纬度逆解析 */
			this.reverseGeocoder()

		},
		onReady() {
			// getMyAdd()
		},
		onLoad(option) {
			console.log('onLond了');
			// this.amapPlugin = new amap.AMapWX({
			// 	key: this.key
			// });

			uni.getLocation({ //获取当前位置和速度
				success: (res) => {
					var that = this
					type: 'gcj02',
						this.hasLocation = true,
						console.log(res)
					location = formatLocation(res.longitude, res.latitude)
					// console.log(location)
					this.longitude = location.longitude[0] + '.' + location.longitude[1]
					this.latitude = location.latitude[0] + '.' + location.latitude[1]
					this.covers[0].longitude = this.longitude
					this.covers[0].latitude = this.latitude
				}
			});
			//加载显示起始位置信息
			this.mapCtx = uni.createMapContext('myMap');
			console.log(this.mapCtx);
			console.log(option);
			if (option.addressDetailS) {
				this.addressDetails = option.addressDetailS
				this.userNames = option.userNameS
				this.phoneNums = option.phoneNumS
				this.isEmpotys = option.isEmpotyS
				this.collectLatitude = option.collectLatitude
				this.collectLongitude = option.collectLongitude
			}
			if (option.addressDetailF) {
				this.addressDetailf = option.addressDetailF
				this.userNamef = option.userNameF
				this.phoneNumf = option.phoneNumF
				this.isEmpotyf = option.isEmpotyF
				this.sendLatitude = option.sendLatitude
				this.sendLongitude = option.sendLongitude
			}
		},
		methods: {
			reverseGeocoder() {
				var that = this;
				uni.getLocation({
					type: 'gcj02',
					success: function(res) {
						var latitude = res.latitude
						var longitude = res.longitude
						console.log('121')
						console.log(latitude)
						wxMap.reverseGeocoder({
							location: {
								latitude: latitude,
								longitude: longitude
							},
							success: function(res) {
								const {
									city
								} = res.result.address_component
								// console.log(res);
								that.addressName = res.result.address
								// console.log(that.addressName);
							},
						});
					},
					fail(res) {
						console.log(res)
					}
				})
			},
			biaoCar(index) {
				this.carIndex = index;
				if (index == 0) {
					this.orderType = 8
				} else if (index == 1) {
					this.orderType = 1
				} else {
					this.orderType = 9
				}
			},
			sendMess() { //跳转发件人详情
				var that = this;
				if (that.isEmpotys == false) {
					uni.navigateTo({
						url: "../sender/sender?isEmpoty=" + that.isEmpotys
					})
				} else {
					console.log("收件地址是" + that.addressDetails)
					uni.navigateTo({
						url: "../sender/sender?isEmpoty=" + that.isEmpotys + "&addressDetails=" + that
							.addressDetails + "&userNames=" + that.userNames + "&phoneNums=" + that.phoneNums +
							"&collectLatitude=" + that.collectLatitude + "&collectLongitude=" + that
							.collectLongitude
					})
				}
			},
			supFaInfo() {
				uni.navigateTo({
					url: "../senderInfo/senderInfo"
				})
			},
			addressMsee() { //跳转收件人详情
				var that = this;
				if (that.isEmpotyf == false) {
					uni.navigateTo({
						url: "../addressee/addressee?isEmpoty=" + that.isEmpotyf
					})
				} else {
					uni.navigateTo({
						url: "../addressee/addressee?isEmpoty=" + that.isEmpotyf + "&addressDetailf=" + that
							.addressDetailf + "&userNamef=" + that.userNamef + "&phoneNumf=" + that.phoneNumf +
							"&sendLatitude=" + that.sendLatitude + "&sendLongitude=" + that.sendLongitude
					})
				}

			},
			supShouInfo() {
				uni.navigateTo({
					url: "../addreInfo/addreInfo"
				})
			},
			biaodiTransport() { //首页加载镖滴速运
				this.isBiaodi = true,
					this.isTransport = false
			},
			huoyunTransport() { //首页加载货运搬家
				this.isBiaodi = false,
					this.isTransport = true
			},
			navSwitch(index) {
				this.indexMenu = index
				if (index == 0) {
					this.orderType = 2
				} else if (index == 1) {
					this.orderType = 3
				} else if (index == 2) {
					this.orderType = 7
				} else if (index == 3) {
					this.orderType = 4
				} else if (index == 4) {
					this.orderType = 5
				} else if (index == 5) {
					this.orderType = 6
				}
			},
			confirmOrder() {
				uni.navigateTo({
					url: "../confirmOrder/confirmOrder"
				})
			},
			wode() {
				uni.navigateTo({
					url: "../my/my"
				})
			},
			getControltips() { //点击图标选择附近地址
				uni.chooseLocation({
					success: (res) => {
						this.hasLocation = true,
							this.location = formatLocation(res.longitude, res.latitude),
							this.locationAddress = res.address
					}
				})
			},
			getFaAdd() {
				uni.navigateTo({
					url: '../sender/sender'
				})
			},
			//获取当前地图中心的经纬度
			getMyAdd: function() {
				// uni.showLoading({
				// 	title: '获取信息中'
				// });
				// this.amapPlugin.getRegeo({
				// 	success: (data) => {
				// 		console.log('2')
				// 		console.log(data)
				// 		this.addressName = data[0].name;
				// 		uni.hideLoading();
				// 	}
				// });
			},
			getCenterLocal(e) {
				// if (e.type == 'end') {
				// 	let latitude = e.detail.centerLocation.latitude
				// 	let longitude = e.detail.centerLocation.longitude
				// 	this.mapCtx.moveToLocation({
				// 		latitude: latitude,
				// 		longitude: longitude,
				// 		success: function(res) {
				// 			wxMap.reverseGeocoder({
				// 				location: {
				// 					latitude: latitude,
				// 					longitude: longitude
				// 				},
				// 				success: function(res) {
				// 					const {
				// 						city
				// 					} = res.result.address_component
				// 					this.addressName = res.result.address
				// 					console.log(this.addressName)
				// 				},
				// 			});
				// 		}
				// 	});
				// }
			}
		},
	}
</script>

<style>
	.main-content {
		position: relative;
		color: #333333;
	}

	.lianxiren-row {
		display: flex;
		text-align: center;
		align-items: center;
	}

	.lianxiren-row>image {
		width: 80upx;
		height: 80upx;
		margin-left: 6upx;
	}

	.lianxiren-qie {
		width: 164upx;
		hieght: 56upx;
		font-size: 28upx;
	}

	.lianxiren-qie>text {
		line-height: 56upx;
	}

	.index-ditu>map {
		width: 100%;
		height: 980upx;
		background: #f0f0f0;
	}

	.index-bottom {
		position: fixed;
		bottom: 0upx;
		justify-content: center;
		width: 750upx;
		height: 390upx;
		background: #fff;
	}

	.bottom-top-box {
		display: flex;
		justify-content: center;
	}

	.bottom-xu {
		display: flex;
		box-sizing: border-box;
		border-bottom: 2upx solid #EEEEEE;
		justify-content: space-between;
		width: 570upx;
		height: 100upx;
		align-items: center;
	}

	.bottom-kuai {
		width: 84upx;
	}

	.bottom-che {
		display: flex;
		font-size: 28upx;
		height: 98upx;
		align-items: center;
		z-index: 500;
	}

	.bottom-zhuan {
		width: 84upx;
	}

	.bottom-shun {
		width: 110upx;
	}

	.bottom-active {
		color: #009cff;
		border-bottom-color: #009cff;
	}

	.bottom-fa {
		width: 750upx;
		height: 145upx;
	}

	.bottom-fa-box {
		display: flex;
		justify-content: center;
	}

	.bottom-fa-left {
		display: flex;
		width: 70upx;
		justify-content: center;
		height: 145upx;
		align-items: center;
	}

	.imga {
		width: 12upx;
		height: 12upx;
	}

	.bottom-fa-add {
		display: flex;
		align-items: center;
		width: 570upx;
		height: 145upx;
		font-size: 28upx;
		border-bottom: 2upx solid #EEEEEE;
	}

	.bottom-fa-right {
		display: flex;
		width: 70upx;
		justify-content: center;
		height: 145upx;
		align-items: center;
	}

	.imgb {
		width: 12upx;
		height: 24upx;
	}

	.bottom-fa-mid {
		height: 90upx;
	}

	.bottom-size {
		display: flex;
		align-items: center;
	}

	.bottom-fa-top {
		margin-bottom: 20upx;
	}

	.text-overflow {
		width: 570upx;
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
	}

	.bottom-fa-bottom {
		color: #b0b0b0;
	}

	.bottom-fa-bottom>cover-view {
		width: 570upx;
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
	}

	.bottom-shou {
		box-sizing: border-box;
		height: 145upx;
	}

	.bottom-shou-box {
		display: flex;
		justify-content: center;
		border-bottom: 2upx solid #EEEEEE;
		color: #b0b0b0;
	}

	.biaoSuyun {
		background: #009CFF;
		border-radius: 56upx;
		color: #FFFFFF;
	}

	.huoSuyun {
		background: #fba01d;
		border-radius: 56upx;
		color: #FFFFFF;
	}

	/* 货车界面 */
	.huo-main {
		position: relative;
	}

	.huo-nav {
		position: absolute;
		left: 20upx;
		display: flex;
		justify-content: space-between;
		width: 710upx;
		height: 80upx;
		font-size: 26upx;
		border-bottom: 2upx solid #e5e5e5;
		align-items: center;
	}

	.navActive {
		color: #fba01d;
		border-bottom: 4upx solid #fba01d;
		border-radius: 3upx;
	}

	.nav-kong {
		width: 100%;
		height: 75upx;
	}

	.huo-nav-item {
		display: flex;
		height: 80upx;
		align-items: center;
		color: #666666;
	}

	.huo-nav-pic {
		position: absolute;
		top: 100upx;
		width: 710upx;
		height: 380upx;
	}

	.huo-nav-img {
		display: flex;
		justify-content: space-between;
		align-items: center;
	}

	.nav-aa {
		width: 26upx;
		height: 40upx;
	}

	.nav-ba {
		width: 300upx;
		height: 150upx;
	}

	.nav-bb {
		width: 340upx;
		height: 150upx;
	}

	.nav-bc {
		width: 360upx;
		height: 150upx;
	}

	.nav-bd {
		width: 338upx;
		height: 150upx;
	}

	.nav-be {
		width: 272upx;
		height: 150upx;
	}

	.nav-bf {
		width: 306upx;
		height: 150upx;
	}

	.nav-ca {
		width: 26upx;
		height: 40upx;
	}

	.car-detail {
		margin-left: 33upx;
		width: 630upx;
		height: 160upx;
		margin-top: 20upx;
		display: flex;
		justify-content: space-between;
		align-items: center;
	}

	.car-detail text {
		text-align: center;
	}

	.car-detail-a {
		text-align: center;
	}

	.car-detail-color {
		color: #999999;
	}

	.huo-add {
		position: absolute;
		width: 630upx;
		height: 220upx;
		margin-left: 33upx;
	}

	.huo-fa {
		width: 710upx;
		height: 110upx;
		display: flex;
		justify-content: flex-start;

	}

	.huo-fa-img {
		display: flex;
		align-items: center;
		width: 50upx;
		height: 110upx;
		vertical-align: middle;
	}

	.huo-fa-text {
		width: 630upx;
		font-size: 30upx;
		border-bottom: 2upx solid #e5e5e5;
	}

	.huo-fa-img>image {
		width: 16upx;
		height: 16upx;
	}

	.huo-shou-img>image {
		width: 16upx;
		height: 16upx;
	}

	.paishe {
		position: absolute;
		margin-top: 40upx;
	}

	.paishe-top>image {
		width: 30upx;
		height: 22upx;
	}

	.paishe-top>text {
		font-size: 26upx;
		color: #7f7f7f;
	}

	.pashe-ch {
		display: flex;
		justify-content: center;
		margin-top: 60upx;
	}

	.pashe-ch image {
		width: 120upx;
		height: 120upx;
		margin-left: 45upx;
	}

	.anniu {
		position: absolute;
		display: flex;
		width: 710upx;
		height: 100upx;
		margin-left: -30upx;
		margin-top: 30upx;
	}

	.anniu-left>image {
		width: 480upx;
		height: 100upx;
	}

	.anniu-right>image {
		width: 230upx;
		height: 100upx;
	}

	.myAdd {
		position: fixed;
		top: 20upx;
		left: 20upx;
	}

	.faActive {
		color: #009CFF;
		border-bottom: 2upx solid #009CFF;
	}
</style>
