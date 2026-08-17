<template>
	<view class="main">
		<image src="../../../static/login/bg.png" mode=""></image>
		<view class="biaodi">
			<image src="../../../static/login/biaodisuyun.png" mode=""></image>
		</view>
		<view class="quancheng">
			<image src="../../../static/login/yixiaoshidaoda.png" mode=""></image>
		</view>
		<view class="common">
			<view class="content">
				<view class="content-box">
					<view class="userName">
						<image src="../../../static/login/dadianhua.png" mode=""></image>
						<input type="text" value="" placeholder="请输入手机号" placeholder-style="color:#999999;" focus @blur="outPut" v-model="loginName"/>
					</view>
					<view class="passWord-box">
						<view class="passWord">
							<image src="../../../static/login/jiesuo.png" mode=""></image>
							<input type="text" value="" placeholder="请输入验证码" placeholder-style="color:#999999;" @blur='loseFocus'/>
						</view>
						<view class="passWord-yan" v-if="isDisplay" @tap="getCode">
							<text>获取验证码</text>
						</view>
						<view class="passWord-yan" v-else>
							重新获取<text>（{{time}}）</text>
						</view>
					</view>
					<view class="xieyi-box">
						<view class="xieyi-left" @tap='agreeWith'>
							<image src="../../../static/login/gou.png" v-if="isAgree" mode=""></image>
							<image src="../../../static/login/weigou.png" v-else mode=""></image>
						</view>
						<view class="xieyi-mid">
							<text>登录即表示您同意</text>
						</view>
						<view class="">
							<text>《镖滴速运用户协议》</text>
						</view>
					</view>
				</view>
			</view>
		</view>
		<view class="common">
			<view class="login-btn common">
				<image src="../../../static/login/denglu.png" mode=""></image>
			</view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				isAgree: true,
				loginName: '',
				time: '60',
				isDisplay: true,
				user_id: "",
				focus: true
			};
		},
		methods: {
			agreeWith() {
				if(this.isAgree){
					this.isAgree = false
				}else{
					this.isAgree = true
				}
				const APP_ID ='wx1d8932b5e69e892b';//输入小程序appid  
				const APP_SECRET ='02b593045d665eeb1b626388ddb29b81';//输入小程序app_secret  
				var OPEN_ID=''//储存获取到openid  
				var SESSION_KEY=''//储存获取到session_key  
				
			},
			loseFocus(event){
				var code = '';
				console.log(event.target.value)
				if(event.target.value != ''){
					code = event.target.value
				}
				if(code.length == 6){
					this.register(code)
				}else if(code == ''){
					uni.showToast({
						title: '请输入验证码',
						icon: 'none'
					})
				}else{
					uni.showToast({
						title: '验证码错误',
						icon: 'none'
					})
				}
			},
			getCode() { //获取验证码
				if (this.loginName == '') {
					uni.showToast({
						title: '请输入手机号',
						icon: 'none'
					})
				}else if(!(/^1[345789]\d{9}$/).test(this.loginName)){
					uni.showToast({
						title: '手机号格式错误',
						icon: 'none'
					})
				}else{
					this.sendTelCode();
				}
				
			},
			sendTelCode(type) { //发送手机验证码
				var data = {
					phone:this.loginName
				};
				var me = this;
				this.myAjaxNew({
					controllerName: 'getVerification',
					actionName: '',
					data: data,
					successBack: function(res) {
						console.log(res);
						if (res.data.data!=null) {
							me.user_id=res.data.data.data.user_id
							uni.setStorageSync('update_userId',me.user_id)
							uni.showToast({
								title: res.data.data.message,
								icon: 'none'
							})
						}else{
							uni.showToast({
								title: res.data.message,
								icon: 'none'
							})
						}
						if (res.data.code==0) {//返回成功
							me.showGetCode = false;
							me.computeTime();
						}
					},
				})
			},
			computeTime() {
				var me = this;
				clearInterval(interval);
				var interval=setInterval(function() {
					if (me.time > 0) {
						me.time-=1;
					} 
					me.isDisplay=false
					if(me.time <= 0){
						me.isDisplay=true
					}
				}, 1000)
			},
			register(code){//注册
				var me = this;
				var data = {
					phone: me.loginName,
					authCode: code,
					userId: me.user_id,
					registrationId: null
				};
				if(me.user_id==''){
					data.userId = null
				}
				console.log(data)
				this.myAjaxNewPost({
					controllerName: 'user',
					actionName: 'login',
					data: data,
					successBack: function(res) {
						console.log(res);
						if (res.data!=null) {
							me.user_id=res.data.data.userId
							uni.setStorageSync('user_id',me.user_id)
							uni.showToast({
								title: res.data.message,
								icon: 'none'
							})
							uni.navigateTo({
								url:'../../index/index'
							})
						}else{
							uni.showToast({
								title: res.data.message,
								icon: 'none'
							})
						}
					},
				})
			}
		},
	}
</script>

<style>
	.main {
		width: 750upx;
		position: relative;
	}
	.main > image {
		width: 750upx;
		height: 1200upx;
	}
	.biaodi > image {
		width: 504upx;
		height: 106upx;
		position: absolute;
		left: 124upx;
		top: 120upx;
	}
	.quancheng > image {
		width: 434upx;
		height: 54upx;
		position: absolute;
		top: 262upx;
		left: 158upx;
	}
	
	.content {
		width: 640upx;
		font-size: 26upx;
		position: absolute;
		top: 622upx;
	}
	.content-box image {
		width: 28upx;
		height: 30upx;
		margin-right: 30upx;
	}
	.userName {
		display: flex;
		justify-content: flex-start;
		align-items: center;
		height: 70upx;
		margin-bottom: 50upx;
		border-bottom: 1upx solid #AAAAAA;
		padding-left: 30upx;
	}
	.passWord-box {
		display: flex;
		justify-content: space-between;
		height: 70upx;
		margin-bottom: 40upx;
		border-bottom: 1upx solid #aaaaaa;
		padding-left: 30upx;
	}
	.passWord {
		display: flex;
		justify-content: flex-start;
		align-items: center;
	}
	.passWord-yan {
		padding-right: 30upx;
		display: flex;
		align-items: center;
		color: #009CFF;
		width: 150upx;
		white-space:nowrap;
	}
	.xieyi-box {
		display: flex;
		justify-content: flex-start;
		align-items: center;
		font-size: 20upx;
	}
	.xieyi-mid {
		/* margin-left: 2upx; */
		margin-right: 4upx;
	}
	.xieyi-left > image {
		width: 20upx;
		height: 20upx;
		margin-left: 30upx;
	}
	.login-btn {
		position: absolute;
		top: 910upx;
	}
	.login-btn > image {
		width: 680upx;
		height: 140upx;
	}
</style>
