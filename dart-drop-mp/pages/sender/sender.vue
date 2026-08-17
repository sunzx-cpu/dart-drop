<template>
	<view class="content">
		<view class="address">
			<view class="address-map" @tap="takeF">
				<view class="map-text">
					<text v-if="hasChoose">点击选择附近位置</text>
					<text v-else v-text="sendAddress"></text>
				</view>
				<view class="map-pic">
					<image src="../../static/indexPage/dingweiicon.png"></image>
				</view>
			</view>
			<view class="address-map address-detail">
				<view class="detail-input">
					<input type="text" placeholder="单元、楼层、门牌号" placeholder-style="color:#b0b0b0" @input="onKeyinput" @blur="outBlur"/>
				</view>
			</view>
			<view class="address-name">
				<view class="name-left">
					<view class="input-box">
						<text>
							姓名
						</text>
						<input class="input-shu" type="text" value="" @input="onUserName"/>
					</view>
				</view>
				<view class="name-right input-box">
					<text>
						电话
					</text>
					<input type="text" value="" @input="inPhoneNum"/>
				</view>
			</view>
			
		</view>
		<view class="button-sub" @tap="sendMess">
			<button>确 定</button>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				hasChoose: true,
				sendAddress: '',
				sendLatitude: '',
				sendLongitude: '',
				
				addressDetail: "",
				userName: "",
				phoneNum: "",
				isEmpotyf: false,
				addressDetailff: "",
				userNameff: "",
				phoneNumff: "",
				isEmpoty: false,
				addressDetailss: "",
				userNamess: "",
				phoneNumss: ""
			};
		},
		onLoad(option) {
			// console.log('收件人已提交的option'+option);
			this.isEmpoty = option.isEmpoty
			this.addressDetailss = option.addressDetails
			this.userNamess = option.userNames
			this.phoneNumss = option.phoneNums
			console.log(this.phoneNumss)
			console.log(this.userNamess)
			console.log(this.addressDetailss)
		},
		methods:{
			onKeyinput: function(event){
				this.addressDetail = event.target.value;
			},
			onUserName: function(event){
				this.userName = event.target.value
			},
			inPhoneNum: function(event){
				this.phoneNum = event.target.value
			},
			takeF(){//获取发件人位置、经纬度
				var that = this
				uni.chooseLocation({
					success:function(res){
						console.log(res)
						if(res.name != ''){
							that.hasChoose = false
							that.addressDetail = res.name
							// that.addressDetail = res.address
							that.sendLatitude = res.latitude
							that.sendLongitude = res.longitude
						}
					}
				})
			},
			outBlur(event){
				if(event.target.value != ''){
					this.addressDetail = this.addressDetail+event.target.value
				}
			},
			sendMess(){
				var that= this;
				if(that.addressDetail == ""){//判断input value值，如果不符合要求，不允许跳转
					uni.showToast({
						title: '地址不能为空'
					})
				}else if(that.userName == ""){
					uni.showToast({
						title: '姓名不能为空'
					})
				}else if(that.phoneNum == ''){
					uni.showToast({
						title: '号码不能为空'
					})
				}else if (that.phoneNum.length != '11') { 
					uni.showToast({
						title: '号码格式有误'
					})
				}else if(that.phoneNum.length == '11'){
					if (!(/^1[345789]\d{9}$/).test(that.phoneNum)) { 
						uni.showToast({
							title: '号码不符合要求'
						})
					}
				}
				if(that.isEmpoty == 'true'){
					uni.navigateTo({
						url:"../confirmationOrder/confirmationOrder?addressDetails="+that.addressDetailss+"&userNames="+that.userNamess+"&phoneNums="+that.phoneNumss+"&addressDetailf="+that.addressDetail+"&userNamef="+that.userName+"&phoneNumf="+that.phoneNum+"&isEmpoty="+that.isEmpoty+"&sendLatitude="+that.sendLatitude+"&sendLongitude="+that.sendLongitude
					})
				}else {
					that.isEmpotyf = true;
					// that.$emit("sendMess",addressDetail,userName,phoneNum,isEmpoty);
					uni.navigateTo({
						url:'../index/index?addressDetailF='+that.addressDetail+"&userNameF="+that.userName+"&phoneNumF="+that.phoneNum+"&isEmpotyF="+that.isEmpotyf+"&sendLatitude="+that.sendLatitude+"&sendLongitude="+that.sendLongitude
					})
				}
				
			},

		}
	}
</script>

<style>
	.address {
		width: 100%;
		margin-left: 30upx;
		font-size: 24upx;
	}
	.address-map {
		width: 700upx;
		height: 110upx;
		display: flex;
		align-items: center;
		justify-content: space-between;
		border-bottom: 2upx dashed #DDDDDD;
	}
	.map-pic > image {
		width: 36upx;
		height: 36upx;
	}
	.address-detail {
		border-bottom: 2upx solid #EEEEEE;
	}
	
	.detail-input {
		color: #333333;
	}
	.detail-input > input {
		width: 660upx;
	}
	.address-name {
		width: 700upx;
		height: 110upx;
		display: flex;
		align-items: center;
		/* border-bottom: 2upx solid #EEEEEE; */
	}
	.name-left {
		border-right: 2upx dashed #DDDDDD;
	}
	.input-box {
		display: flex;
		align-items: center;
		height: 24upx;
	}
	.input-box > text {
		color: #b0b0b0;
		line-height: 24upx;
	}
	.input-box > input {
		font-size: 24upx;
		margin-left: 18upx;
		border-bottom: 1upx dashed #DDDDDD;
	}
	.input-shu {
		
	}
	.name-left > .input-box > input {
		width: 150upx;
	}
	
	.name-right {
		margin-left: 30upx;
	}
	.name-right > input {
		width: 380upx;
	}
	.button-sub {
		margin-top: 14upx;
	}
	.button-sub > button {
		border-radius: 10upx;
		width: 600upx;
		height: 80upx;
		font-size: 24upx;
		color: #FFFFFF;
		background: #009CFF;
		line-height: 80upx;
	}
</style>
