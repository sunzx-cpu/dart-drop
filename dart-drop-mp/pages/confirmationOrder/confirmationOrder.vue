<template>
	<view>
		<!-- 订单确认页 -->
		<view class="orderMap">
			<map :latitude="latitude" :longitude="longitude" :markers="covers"></map>
		</view>
		<view class="order-box">
			<view class="common">
				<view class="add-box">
					<view class="add">
						<view class="add-fa">
							<view class="add-img">
								<image src="../../static/indexPage/lanyuan.png" mode=""></image>
							</view>
							<view class="add-content">
								<view class="add-content-add add-content-com">
									<text>星光二期UDC时代大厦</text>
								</view>
								<view class="add-content-tel add-content-com">
									<text v-text="phoneNumf"></text>
								</view>
							</view>
						</view>
						<view class="add-mid">
							<view class="add-content add-shou">

							</view>
							<view class="add-shou-img">
								<image src="../../static/common/zhuanhuaanniu.png" mode=""></image>
							</view>
						</view>
						<view class="add-fa">
							<view class="add-img">
								<image src="../../static/indexPage/huangyuan.png" mode=""></image>
							</view>
							<view class="add-content">
								<view class="add-content-add add-content-com">
									<text>星光二期UDC时代大厦</text>
								</view>
								<view class="add-content-tel add-content-com">
									<text v-text="phoneNums"></text>
								</view>
							</view>
						</view>
					</view>
				</view>
			</view>

			<!-- 物品列循环 -->
			<view class="common" v-for="(item,index) in lists" :key="index">
				<view class="item-box">
					<view class="item-content">
						<view class="item-left">
							<view class="item-left-img">
								<image :src='item.img1' mode=""></image>
							</view>
							<view class="item-left-text">
								<text v-text="item.value1"></text>
							</view>
						</view>
						<view class="item-right">
							<view class="item-right-text" @tap="perfectWuPin(index)" :class="{liJi:index==1}">
								<text v-text="item.value2" v-if="index != 2" :class="{redColor:index==0}"></text>
								<picker mode="selector" :range="myArray" @change="bindPickerChange" :value="subscript"
									v-if="index == 2">
									<text>{{myArray[subscript]}}</text>
									<text v-if='subscript'> 元</text>
								</picker>
							</view>
							<view class="item-right-img">
								<image :src='item.img2' mode=""></image>
							</view>
						</view>
					</view>
				</view>
			</view>
			<view class="common">
				<view class="aggre-box" @tap="agreeXiYi">
					<view class="aggre-img">
						<image src="../../static/common/tongyi.png" mode="" v-if="agreeXiyi"></image>
						<image src="../../static/common/weigouxuan.png" mode="" v-if="!agreeXiyi"></image>
					</view>
					<view class="aggre-text">
						我已阅读并同意 <text @tap="dianziClause">《电子运单契约条款》</text>
					</view>
				</view>
			</view>
			<view class="common">
				<view class="sub-box commoon">
					<view class="price-box common">
						<view class="price">
							3396 <text> 元</text>
						</view>
						<view class="price-detail" @tap="priceDetailk">
							<text>价格明细>> </text>
						</view>
					</view>
					<view class="sub">
						<view class="sub-button common" @tap="subOrder">
							<text>提交订单</text>
						</view>
					</view>
				</view>
			</view>

			<!-- 提交订单 -->
			<view class="popup-ku" v-show="isSupOrder">
				<view class="popup-box">
					<view class="popup-price">
						<view class="jiage">
							<view class="jiage-text">
								¥ <text>35</text>
							</view>
						</view>
					</view>
				</view>
				<view class="popup-box">
					<view class="popup-xuan">
						<text>选择支付方式</text>
					</view>
				</view>
				<view class="popup-fang">
					<view class="popup-shi">
						<view class="popup-img">
							<image src="../../static/common/weixintubiao.png" mode=""></image>
						</view>
						<view class="popup-cont">
							<view class="popup-cont-top">
								<text>微信支付</text>
							</view>
							<view class="popup-cont-bottom">
								<text>搬运等额外费用可用在司机装货后支付</text>
							</view>
						</view>
						<view class="popup-right">
							<view class="popup-circle">
								<view class="popup-point">
									<!-- <image src="../../static/common/xuanzhong.png" mode=""></image> -->
								</view>
							</view>
						</view>
					</view>
				</view>

				<view class="popup-fang">
					<view class="popup-shi">
						<view class="popup-img">
							<image src="../../static/common/zhanghutyuede.png" mode=""></image>
						</view>
						<view class="popup-cont popup-mid">
							<view class="popup-cont-top">
								账户余额(¥：<text>1234</text>)
							</view>

						</view>
						<view class="popup-right">
							<view class="popup-circle">
								<view class="popup-point">
									<!-- <image src="../../static/common/xuanzhong.png" mode=""></image> -->
								</view>
							</view>
						</view>
					</view>
				</view>
				<view class="popup-button" @tap="payMoney">
					<view class="popup-button-text">
						<text>去支付</text>
					</view>
				</view>
			</view>

			<!-- 物品信息 -->
			<view class="wupin" v-show="isWuPin">
				<view class="common">
					<view class="wupin-box common">
						<view class="wupin-top">
							<view class="wupin-cancle">
								<text>取消</text>
							</view>
							<view class="wupin-info">
								<text>物品信息</text>
							</view>
							<view class="wupin-quren">
								<text>确认</text>
							</view>
						</view>
					</view>
				</view>

				<view class="paishe">
					<view class="paishe-box">
						<view class="paishe-top">
							<image src="../../static/indexPage/zhaoxiangji.png" mode=""></image>
							<text>（拍摄）</text>
						</view>
						<view class="pashe-ch">
							<view class="pashe-ch-img" @tap="addImage" v-for="(item,index) in imgPath" :key="index">
								<image :src="imgPath" mode=""></image>
							</view>
							<view class="" v-show="imgCount" @tap="addImage">
								<image src="../../static/indexPage/tupian.png" mode=""></image>
							</view>
							<!-- <view class="" @tap="addImage">
								<image :src="imgPath[2].img3" mode=""></image>
							</view> -->
						</view>
					</view>
				</view>

				<view class="common">
					<view class="jiliang-box">
						<view class="jiliang-left">
							<text>重量</text>
						</view>
						<view class="jiliang-right">
							<view class="left-img">
								<image src="../../static/common/jianshaozhongl.png" v-show="reducePoint"
									@tap="reduceHeight" mode=""></image>
								<image src="../../static/common/jianshaozhonglhui.png" v-show="!reducePoint" mode="">
								</image>
							</view>
							<view class="mid-text">
								<text v-text="height">
									公斤
								</text>
							</view>
							<view class="right-img">
								<image src="../../static/common/zengjiazhongliang.png" v-show="addPoint"
									@tap="addHeight" mode=""></image>
								<image src="../../static/common/zengjiazhonglianghui.png" v-show="!addPoint" mode="">
								</image>
							</view>
						</view>
					</view>
				</view>
			</view>
			<!-- 取件时间 -->
			<view class="wupin common" v-show="isQuJian">
				<view class="choose-date">
					<view class="common date-box">
						<view class="date-tip">
							<text>选择日期</text>
						</view>
						<view class="date-choose">
							<picker mode="selector" :range="myDateArr" @change="bindPickerDate" :value="dateChange">
								<text>{{myDateArr[dateChange]}}</text>
							</picker>
						</view>
					</view>
					<view class="common date-box">
						<view class="date-tip">
							<text>选择时间</text>
						</view>
						<view class="date-choose">
							<picker mode="time" :value="time" start="00:00" end="23:59" @change="bindTimeChange">
								<view class="uni-input">{{time}}</view>
							</picker>
						</view>
					</view>
					<view class="common date-button">
						<view class="date-btn common" @tap="closeQujian">
							<text>确 定</text>
						</view>
					</view>

				</view>

			</view>

			<!-- 夜间费 -->
			<view class="night-box" v-show='isNight'>
				<view class="night-con common">
					<text>22:00:00至次日07:00:00下单或此时间段内
						的预约单，需支付夜间费 </text>
				</view>
				<view class="night-btn common">
					<view class="night-left common" @tap='cancleNight'>
						<text>取消</text>
					</view>
					<view class="night-left night-right common" @tap="orderNight">
						<text>确认</text>
					</view>
				</view>
			</view>

			<!-- 电子条款 -->
			<view class="dianZi-box" v-show="isDianZi">
				<view class="dianZi-title common">
					<view class="dian-title common">
						<text>《电子运单契约条款》</text>
					</view>
				</view>
				<view class="dianZi-content">
					<view class="dianzi-content common">
						<view class="dianzi-mid">
							<text>
								1、本条款的缔约主体是您与寄件地的镖滴速运有限公司的子公司、分公司或关联公司（以下简称镖滴）。
							</text>
						</view>
					</view>
					<view class="dianzi-content common">
						<view class="dianzi-mid blueColor">
							<text>
								2、您同意遵守镖滴官方网站所公示的隐私政策
								(http://bidihz.com)及其不时修订的内容，同意镖滴按照法律法规和隐私政策的规定处理您提供的运单信息。
							</text>
						</view>
					</view>
					<view class="dianzi-content common">
						<view class="dianzi-mid blueColor">
							<text>
								3、赔偿条款
							</text>
						</view>
					</view>
					<view class="dianzi-content common">
						<view class="dianzi-mid blueColor">
							<text>
								您已知悉并同意，镖滴是按托寄物的重量收费，并非按托寄物的价值、预期收益收费，本着公平合理的原则，双方遵守以下赔偿约定：
							</text>
						</view>
					</view>
					<view class="dianzi-content common">
						<view class="dianzi-mid blueColor">
							<text>
								3.1若因镖滴原因造成托寄物灭失、破损、短少的，镖滴将按以下标准赔偿：
							</text>
						</view>
					</view>
					<view class="dianzi-content common">
						<view class="dianzi-mid blueColor">
							<text>
								3.1.1若您未选择保价，则镖滴在三倍运费的限额内向您赔偿托寄物的实际损失，双方另有约定的按约定执行。如您认为该赔偿标准不足以弥补您的损失，应根据托寄物的实际价值选择等值保价服务。
							</text>
						</view>

					</view>
				</view>
				<view class="dianZi-button">
					<view class="dianzi-end">
						<view class="end-button common">
							<image src="../../static/common/btn_tongyi_normal.png" mode=""></image>
						</view>
					</view>
				</view>
			</view>

			<mask :isShowMask="isShowMask" @closeMask="closeMask"></mask>
		</view>
	</view>
</template>

<script>
	import mask from '../../components/mask.vue'

	export default {
		components: {
			mask
		},
		computed: {},
		onLoad(option) {
			this.addressDetails = option.addressDetails
			this.userNames = option.userNames
			this.phoneNums = option.phoneNums
			this.addressDetailf = option.addressDetailf
			this.userNamef = option.userNamef
			this.phoneNumf = option.phoneNumf
			this.isEmpoty = option.isEmpoty
			this.sendLatitude = option.sendLatitude
			this.sendLongitude = option.sendLongitude
			this.collectLatitude = option.collectLatitude
			this.collectLongitude = option.collectLongitude
		},
		data() {
			return {
				user_id: uni.getStorageSync('user_id'),
				latitude: 30.212375002155326,
				longitude: 120.20599354718016,
				covers: [{
					latitude: 30.212375002155326,
					longitude: 120.20599354718016,
					iconPath: '../../static/indexPage/dingwei-icon.png'
				}],
				isShowMask: false,
				isSupOrder: false,
				isWuPin: false,
				isXiaoFei: false,
				isQuJian: false,
				isDianZi: false,
				addressDetails: '',
				userNames: '',
				phoneNums: '',
				addressDetailf: '',
				userNamef: '',
				phoneNumf: '',
				sendLatitude: '',
				sendLongitude: '',
				collectLatitude: '',
				collectLongitude: '',
				orderType: 1,
				isEmpoty: false,
				dateb: false,
				timeb: false,
				agreeXiyi: false, //是否同意协议
				isNight: false, //是否为夜间

				height: 5, //加减 5
				reducePoint: false,
				addPoint: true,

				imgPath: [ //相机选择图片路径
				],
				imgCount: true,

				lists: [{
						img1: '../../static/common/wupinicon.png',
						img2: '../../static/indexPage/jiantou.png',
						value1: '物品信息',
						value2: '请填写物品信息'
					},
					{
						img1: '../../static/common/qujianshijiananniu.png',
						img2: '../../static/indexPage/jiantou.png',
						value1: '取件时间',
						value2: '立即取件'
					},
					{
						img1: '../../static/common/xiaofeiicon.png',
						img2: '../../static/indexPage/jiantou.png',
						value1: '加小费',
						value2: '可以更快被抢单哦'
					},
					{
						img1: '../../static/common/baojiaicon.png',
						img2: '../../static/indexPage/jiantou.png',
						value1: '保价',
						value2: '未保价物品最高赔3倍运费，建议保价'
					},
					{
						img1: '../../static/common/beizhuicon.png',
						img2: '../../static/indexPage/jiantou.png',
						value1: '备注',
						value2: '请备注物品的详细信息'
					}
				],
				timeChange: '12:00',
				dateChanges: '今天',
				myArray: ['不加了', '1', '2', '3', '4', '5', '6', '7', '8', '9', '10', '11', '12', '13', '14', '15', '16',
					'17', '18', '19', '20', '21', '22', '23', '24', '25', '26', '27', '28', '29', '30', '31', '32',
					'33', '34', '35', '36', '37', '38', '39', '40', '41', '42', '43', '44', '45', '46', '47', '48',
					'49', '50', '51', '52', '53', '54', '55', '56', '57', '58', '59', '60', '61', '62', '63', '64',
					'65', '66', '67', '68', '69', '70', '71', '72', '73', '74', '75', '76', '77', '78', '79', '80',
					'81', '82', '83', '84', '85', '86', '87', '88', '89', '90', '91', '92', '93', '94', '95', '96',
					'97', '98', '99', '100'
				],
				subscript: 0,
				myDateArr: ['今天', '明天'],
				dateChange: 0,
				toDay: null,
				time: '12:00'
			};
		},
		methods: {

			subOrder() { //去支付
				if (this.agreeXiyi) {
					if (this.isShowMask == false) {
						this.isShowMask = true
						this.isSupOrder = true
					}
				}
			},
			perfectWuPin(index) { //跳转弹窗详情页
				if (index == 0) {
					this.isShowMask = true
					this.isWuPin = true
				}
				if (index == 1) {
					this.isShowMask = true
					this.isQuJian = true
				}
				if (index == 3) {
					uni.navigateTo({
						url: 'insuredPrice/insuredPrice'
					})
				}
				if (index == 4) {
					uni.navigateTo({
						url: 'remarks/remarks'
					})
				}
				//判断都不为空后调用接口
				me.orderPrice()
			},
			orderPrice() { //价格明细
				var data = {
					distance: '10',
					userId: me.userId,
					orderType: 1
				};
				console.log(data)
				var me = this;
				this.myAjaxNewPost({
					model: 'user',
					controllerName: 'order',
					actionName: 'orderPrice',
					data: data,
					successBack: function(res) {
						console.log(res);

					},
				})
			},
			closeMask() { //关闭mask
				this.isShowMask = false
				this.isSupOrder = false
				this.isWuPin = false
				this.isXiaoFei = false
				this.isQuJian = false
				this.isDianZi = false
				this.isNight = false
			},
			bindPickerChange: function(e) {
				console.log('picker发送选择改变，携带值为', e.target.value)
				this.subscript = e.target.value
			},
			bindPickerDate: function(e) { //日期选择
				console.log(e.target.value)
				this.dateChanges = this.myDateArr[e.target.value]
				this.lists[1].value2 = this.dateChanges
				this.dateb = true
				if (this.timeb) {
					this.lists[1].value2 = this.dateChanges + " " + this.timeChange
				}
			},
			bindTimeChange: function(e) { //时间选择
				this.time = e.target.value
				this.timeChange = e.target.value
				this.lists[1].value2 = e.target.value
				var numDay = this.time.substring(0, 2)

				numDay = parseInt(numDay)
				if ((numDay < 7) || (numDay >= 22)) {
					this.isNight = true
					this.isQuJian = false
					this.isShowMask = true
				}
				this.timeb = true
				if (this.dateb) {
					this.lists[1].value2 = this.dateChanges + " " + e.target.value
				}
			},
			dianziClause() { //弹出电子条款框
				this.isShowMask = true
				this.isDianZi = true
			},
			priceDetailk() { //进入价格明细页
				uni.navigateTo({
					url: "priceDetailk/priceDetailk"
				})
			},
			reduceHeight() { //减减
				if (this.height < 10) {
					this.reducePoint = false
					this.addPoint = true
				} else if (10 <= this.height < 20) {
					this.height -= 5
					this.reducePoint = true
					this.addPoint = true
				} else if (this.height == 20) {
					this.reducePoint = true
					this.addPoint = false
				}
				if (this.height == 5) {
					this.reducePoint = false
				}
			},
			addHeight() { //加加
				if (this.height == 20) {
					this.addPoint = false
					this.reducePoint = true
				} else if (5 < this.height < 20) {
					this.height += 5
					this.reducePoint = true
					this.addPoint = true
				} else if (this.height == 5) {
					this.reducePoint = false
					this.addPoint == true
				}
				if (this.height == 20) {
					this.addPoint = false
				}
			},
			closeQujian() { //关闭取件窗口
				this.isShowMask = false
				this.isQuJian = false
				this.lists[1].value2 = this.dateChanges + " " + this.timeChange
			},
			addImage() {
				var that = this
				uni.chooseImage({
					count: 3, //图片数量
					sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
					sourceType: ['album', 'camera'], //从相册选择
					success: function(res) {
						// console.log(res)
						console.log(JSON.stringify(res.tempFilePaths));
						for (var i = 0; i < res.tempFilePaths.length; i++) {
							that.imgPath[i] = res.tempFilePaths[i]
						}
						console.log(that.imgPath)
						if (that.imgPath.length == 3) {
							that.imgCount = false
						}
					}
				});
			},
			agreeXiYi() {
				if (this.agreeXiyi == false) {
					this.agreeXiyi = true
				} else {
					this.agreeXiyi = false
				}
			},
			cancleNight() {
				this.isShowMask = false
				this.isNight = false
			},
			orderNight() { //确认后往总价上加五元
				this.isShowMask = false
				this.isNight = false
			},
			payMoney() { //去支付   ready
				var me = this;
				var data = {
					mailId: me.user_id,
					sendAddress: me.addressDetailf, //寄件人地址
					sendLongitude: me.sendLongitude, //发件人经度
					sendLatitude: me.sendLatitude, //发件人维度
					recipientName: me.userNames, //收件人姓名
					recipientPhone: me.phoneNums, //收件人电话
					recipientLongitude: me.collectLongitude, //收件人经度
					recipientLatitude: me.collectLatitude, //收件人纬度
					recipientAddress: me.addressDetails, //收件人地址
					orderType: me.orderType,
					orderMoney: '20',
					payType: '0',
					sendCity: '杭州',
					sendCounty: '滨江区',
					sendPhone: me.phoneNumf,
					sendHouseNum: '100号',
					recipientHouseNum: '0',
					orderDistance: '10km',
					sendName: me.userNamef
				};
				console.log(data)
				this.myAjaxNewPost({
					controllerName: 'order',
					actionName: 'createOrder',
					data: data,
					successBack: function(res) {
						console.log(res);
						// 							if (res.data!=null) {
						// 								me.user_id=res.data.data.userId
						// 								uni.setStorageSync('update_userId',me.user_id)
						// 								uni.showToast({
						// 									title: res.data.message,
						// 									icon: 'none'
						// 								})
						// 								uni.navigateTo({
						// 									url:'../../index/index'
						// 								})
						// 							}else{
						// 								uni.showToast({
						// 									title: res.data.message,
						// 									icon: 'none'
						// 								})
						// 							}
					},
				})
				uni.navigateTo({
					url: 'waitReceipt/waitReceipt'
				})

			},

		}
	}
</script>

<style scoped>
	.orderMap>map {
		width: 750upx;
		height: 460upx;
	}

	.order-box {
		width: 750upx;
		height: 1060upx;
		position: relative;
		font-size: 26upx;
		color: #333333;
	}

	.order-box>view {
		width: 750upx;

	}

	.add-img>image {
		width: 12upx;
		height: 12upx;
	}

	.add-box {
		width: 730upx;
		height: 300upx;
		display: flex;
		justify-content: center;
	}

	.add {
		width: 640upx;
	}

	.add-fa {
		width: 730upx;
		height: 130upx;
		display: flex;
		justify-content: flex-start;
		align-items: center;
	}

	.add-content {
		width: 640upx;
		margin-left: 26upx;
	}

	.add-content-tel {
		color: #999999;
	}

	.add-content-com {
		height: 50upx;
	}

	.add-content-com>text {
		line-height: 50upx;
	}

	.add-mid {
		display: flex;
		justify-content: flex-start;
		align-items: center;
		height: ;
	}

	.add-shou {
		width: 530upx;
		border-top: 3upx dashed #999999;
	}

	.add-shou-img {
		margin-left: 44upx;
	}

	.add-shou-img>image {
		width: 28upx;
		height: 32upx;
	}

	.item-box {}

	.item-content {
		width: 640upx;
		height: 110upx;
		display: flex;
		justify-content: space-between;
		align-items: center;
	}

	.item-left {
		display: flex;
		justify-content: flex-start;
		align-items: center;
	}

	.item-left-img>image {
		width: 22upx;
		height: 26upx;
	}

	.item-left-text {
		margin-left: 20upx;
	}

	.item-right {
		display: flex;
		justify-content: flex-end;
		align-items: center;
	}

	.item-right-img>image {
		width: 12upx;
		height: 24upx;
	}

	.item-right-text {
		margin-right: 20upx;
		color: #999999;
		width: 430upx;
		display: flex;
		justify-content: flex-end;
	}

	.redColor {
		color: #FF4444;
	}

	.liJi {
		color: #333333;
	}

	.aggre-box {
		width: 640upx;
		height: 80upx;
		display: flex;
		justify-content: center;
		align-items: center;
	}

	.aggre-img>image {
		margin-top: 8upx;
		margin-right: 8upx;
		width: 24upx;
		height: 24upx;
	}

	.aggre-text {
		color: #666666;
	}

	.aggre-text>text {
		color: #333333;
	}

	.sub-box {
		width: 750upx;
		display: flex;
		justify-content: center;
		align-items: center;
		color: #FFAE00;
	}

	.price-box {
		width: 448upx;
		height: 110upx;
	}

	.price {
		font-size: 46upx;
		/* width: 220upx; */
	}

	.price>text {
		font-size: 34upx;
	}

	.price-detail {
		height: 46upx;
		font-size: 24upx;
		display: flex;
		align-items: flex-end;
		margin-left: 30upx;
	}

	.sub-button {
		width: 326upx;
		height: 110upx;
		background: #009cff;
		font-size: 30upx;
		color: #FFFFFF;
	}

	.popup-ku {
		position: fixed;
		bottom: 0;
		z-index: 1100;
		background: #FFFFFF;
		color: #333333;
	}

	.popup-box {
		display: flex;
		justify-content: center;
		width: 750upx;
	}

	.popup-price {
		width: 640upx;
		height: 164upx;
	}

	.jiage {
		display: flex;
		width: 640upx;
		height: 164upx;
		justify-content: center;
		align-items: center;
		font-size: 26upx;
	}

	.jiage-text>text {
		font-size: 52upx;
	}

	.popup-xuan {
		width: 640upx;
		height: 80upx;
		display: flex;
		justify-content: flex-start;
		align-items: center;
	}

	.popup-img>image {
		width: 74upx;
		height: 74upx;
	}

	.popup-fang {
		width: 750upx;
		display: flex;
		justify-content: center;
		height: 160upx;
	}

	.popup-shi {
		width: 640upx;
		display: flex;
		justify-content: flex-start;
	}

	.popup-cont {
		width: 500upx;
		height: 80upx;
		margin-left: 18upx;
	}

	.popup-mid {
		display: flex;
		align-items: center;
	}

	.popup-right {
		display: flex;
		align-items: center;
		height: 80upx;
	}

	.popup-circle {
		width: 38upx;
		height: 38upx;
		border: 2upx solid #999999;
		border-radius: 50%;
	}

	.popup-point {
		width: 40upx;
		height: 40upx;
	}

	.popup-button {
		width: 750upx;
		height: 100upx;
		color: #FFFFFF;
		background: #FFB11C;
		font-size: 32upx;
		display: flex;
		justify-content: center;
		align-items: center;
	}

	.wupin {
		width: 750upx;
		height: 500upx;
		position: fixed;
		bottom: 0;
		z-index: 1100;
		background: #FFFFFF;
		color: #333333;
	}

	.wupin-box {
		width: 710upx;
		display: ;
	}

	.wupin-top {
		width: 640upx;
		height: 106upx;
		display: flex;
		justify-content: space-between;
		align-items: center;
	}

	.wupin-quren {
		color: #009CFF;
	}

	.night-box {
		width: 750upx;
		height: 500upx;
		position: fixed;
		top: 290upx;
		z-index: 1100;
		background: #FFFFFF;
		color: #222222;
		font-size: 34upx;
	}

	.night-con {
		width: 750upx;
		height: 400upx;
	}

	.night-btn {
		width: 750upx;
		height: 100upx;
	}

	.night-left {
		width: 375upx;
		background: #45b7ff;
		color: #FFFFFF;
		height: 102upx;
	}

	.night-right {
		width: 375upx;
		background: #009CFF;
	}

	.paishe {
		display: flex;
		justify-content: center;
		align-items: center;
		width: 750upx;
	}

	.paishe-box {
		width: 660upx;
	}

	.paishe-top>image {
		width: 32upx;
		height: 28upx;
	}

	.paishe-top>text {
		font-size: 26upx;
		color: #7f7f7f;
	}

	.pashe-ch {
		display: flex;
		justify-content: flex-start;
		margin-top: 30upx;
	}

	.pashe-ch image {
		width: 120upx;
		height: 120upx;
		margin-left: 45upx;
	}

	.jiliang-box {
		margin-top: 20upx;
		display: flex;
		width: 710upx;
		justify-content: space-between;
		align-items: center;
		height: 148upx;
	}

	.jiliang-right {
		display: flex;
		justify-content: space-between;
		align-items: center;
		width: 210upx;
	}

	.jiliang-right image {
		width: 44upx;
		height: 44upx;
	}

	.mid-text {
		/* display: flex;
		justify-content: center; */
		width: 70upx;
		font-size: 24upx;
		/* line-height: 120upx; */
		/* margin-left: 20upx;
		margin-right: 20upx; */
	}

	.mid-text>text {
		white-space: nowrap;
		line-height: 40upx;
	}

	.jiliang-left {
		padding-left: 70upx;
	}

	.dianZi-box {
		position: fixed;
		bottom: 0;
		z-index: 1100;
		height: 880upx;
		background: #FFFFFF;
		color: #333333;
		font-size: 26upx;
	}

	.dian-title {
		height: 116upx;
		font-size: 32upx;
	}

	.dianZi {
		width: 710upx;
	}

	.dianzi-content {
		/* width: 710upx; */
	}

	.dianzi-mid {
		width: 710upx;
		line-height: 40upx;
	}

	.blueColor {
		color: #009CFF;
	}

	.end-button {
		width: 710upx;
		height: 150upx;
	}

	.end-button>image {
		width: 500upx;
		height: 80upx;
	}

	.choose-date {
		width: 640upx;
		height: 300upx;
	}

	.date-box {
		width: 640upx;
		height: 140upx;
	}

	.date-tip {
		width: 320upx;
		height: 140upx;
		display: flex;
		justify-content: center;
	}

	.date-choose {
		width: 320upx;
		height: 140upx;
		display: flex;
		justify-content: center;
	}

	.date-button {
		width: 640upx;
		margin-bottom: ;
	}

	.date-btn {
		width: 300upx;
		height: 100upx;
		font-size: 32upx;
		background: #009CFF;
		color: #FFFFFF;
		border-radius: 10upx;
	}
</style>
