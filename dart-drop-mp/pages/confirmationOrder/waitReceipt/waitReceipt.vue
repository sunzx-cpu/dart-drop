<template>
	<view>
		<view class="main">
			<view class="common">
				<view class="wait-img">
					<image src="../../../static/common/tupian.png" mode=""></image>
				</view>
			</view>
			<view class="common">
				<view class="wait-text common">
					<text>正在为您寻找...</text>
				</view>
			</view>
			<view class="common">
				<view class="waiting">
					<text>已等待</text>
				</view>
			</view>
			<view class="common">
				<view class="wait-butt common">
					<view class="jishiqi" v-text="jiShi">
						
					</view>
					<image src="../../../static/common/dumiaode.png" mode=""></image>
				</view>
			</view>
			<view class="common">
				<view class="wait-btn">
					<view class="btn-cancle common">
						<text>取 消</text>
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
				timer: null,
				jiShi: '00:00'
			};
		},
		onLoad:function() {
			var that = this
			var hour, minute, second; /*时 分 秒*/
			hour = minute = second = 0; //初始化
			var millisecond = 0; //毫秒
			that.timer = setInterval(() => {
				second += 1;
				if(second>=60){
					second=0;
					minute=minute+1;
				}
				if(minute>=60){
					minute=0;
					hour=hour+1;
				}
// 				if(second<10){
// 					second = '0' + second
// 				}
// 				if(minute<10){
// 					minute = '0' + minute
// 				}
				that.jiShi = (minute<10?('0' + minute):minute)+':'+(second<10?('0' + second):second)
			}, 1000);
		},
		methods: {
			
		},
	}
</script>

<style>
	.main {
		width: 750upx;
		font-size: 28upx;
	}
	.wait-img {
		height: 480upx;
		display: flex;
		justify-content: center;
		align-items: flex-end;
	}
	.wait-img > image {
		width: 500upx;
		height: 340upx;
	}
	.wait-text {
		width: 750upx;
		height: 70upx;
		color: #FF9E47;
	}
	.waiting {
		width: 750upx;
		height: 80upx;
		display: flex;
		justify-content: center;
		align-items: flex-end;
		color: #666666;
	}
	.wait-butt {
		width: 750upx;
		height: 232upx;
		position: relative;
	}
	.jishiqi {
		position: absolute;
		top: 92upx;
		left: 324upx;
		width: 114upx;
		height: 34upx;
		color: #FFFFFF;
		font-size: 44upx;
	}
	.wait-butt > image {
		width: 180upx;
		height: 180upx;
	}
	.wait-btn {
		width: 710upx;
		height: 320upx;
		display: flex;
		justify-content: center;
		align-items: flex-end;
	}
	.btn-cancle {
		height: 100upx;
		width: 710upx;
		background: #009CFF;
		color: #FFFFFF;
		font-size: 32upx;
		border-radius: 10upx;
	}
</style>
