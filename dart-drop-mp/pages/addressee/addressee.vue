<template>
	<view class="content">
		<view class="address">
			<view class="address-map" @tap="takeS">
				<view class="map-text">
					<text>华联星光二期</text>
				</view>
				<view class="map-pic">
					<image src="../../static/indexPage/dingweiicon.png"></image>
				</view>
			</view>
			<view class="address-map address-detail">
				<view class="detail-input">
					<input type="text" placeholder="单元、楼层、门牌号" value="" @input="onKeyinput" @blur="outBlur"/>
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
		<view class="button-sub" @tap="addressMsee">
			<button>确 定</button>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				hasChoose: true,
				collectAddress: '',
				collectLatitude: '',
				collectlongitude: '',
				
				addressDetail: "",
				userName: "",
				phoneNum: "",
				isEmpotys: false,
				addressDetailss: "",
				userNamess: "",
				phoneNumss: "",
				isEmpoty: false,
				addressDetailff: "",
				userNameff: "",
				phoneNumff: "",
			};
		},
		onLoad(option) {
			console.log('发件人已提交的option'+option);
			this.isEmpoty = option.isEmpoty;
			this.addressDetailff = option.addressDetailf
			this.userNameff = option.userNamef
			this.phoneNumff = option.phoneNumf
			console.log('**---'+option.userNamef)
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
			takeS(){
				var that = this
				uni.chooseLocation({
					success:function(res){
						console.log(res)
						if(res.name != ''){
							that.hasChoose = false
							that.addressDetail = res.name
							// that.addressDetail = res.address
							that.collectLatitude = res.latitude
							that.collectlongitude = res.longitude
						}
					}
				})
			},
			outBlur(event){
				if(event.target.value != ''){
					this.addressDetail = this.addressDetail+event.target.value
				}
			},
			addressMsee(){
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
						url:"../confirmationOrder/confirmationOrder?addressDetailf="+that.addressDetailff+"&userNamef="+that.userNameff+'&phoneNumf='+that.phoneNumff+'&addressDetails='+that.addressDetail+'&userNames='+that.userName+'&phoneNums='+that.phoneNum+"&isEmpoty="+that.isEmpoty+"&collectLatitude="+that.collectLatitude+"&collectLongitude="+that.collectLongitude
					})
				}else{
					console.log("内部"+that.isEmpoty)
					that.isEmpotys = true;
					uni.navigateTo({
						url:'../index/index?addressDetailS='+that.addressDetail+"&userNameS="+that.userName+"&phoneNumS="+that.phoneNum+"&isEmpotyS="+that.isEmpotys+"&collectLatitude="+that.collectLatitude+"&collectLongitude="+that.collectLongitude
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
