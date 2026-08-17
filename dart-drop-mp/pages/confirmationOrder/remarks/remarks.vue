<template>
	<view class="main">
		<view class="common">
			<view class="text-box">
				<textarea value="" placeholder="请输入少于150字" placeholder-style="color:#999999" maxlength="150" focus="true" @confirm="compAll"/>
			</view>
		</view>
		<!-- <view class="common">
			<view class="kuaisu">
				<view class="shuru">
					<text>快捷输入</text>
				</view>
				<view class="kuaijie">
					<view class="kuaijie-text" v-for="(item,index) in lists" :key="index" @tap="quickTip(index)">
						<view class="text-item" v-text="item">
						</view>
					</view>
				</view>
			</view>
		</view> -->
	</view>
</template>

<script>
	export default {
		data() {
			return {
				list: '',
				isList: false,
				lists:['请轻拿轻放','请尽快送达','易碎品','上门前请电话联系']
			};
		},
		methods: {
			compAll:function(e){
				// console.log(e.detail.value)
				uni.navigateTo({
					url:'../confirmationOrder?remark='+e.detail.value
				})
			},
			quickTip(index){
				if(index == 0){
					this.list = this.list+this.lists[index]
					this.isList = true
				}
				if(index == 1){
					this.list = this.list+this.lists[index]
					this.isList = true
				}
				if(index == 2){
					this.list = this.list+this.lists[index]
					this.isList = true
				}
				if(index == 3){
					this.list = this.list+this.lists[index]
					this.isList = true
				}
			}
		},
	}
</script>

<style scoped>
	.main {
		width: 750upx;
		font-size: 24upx;
		color: #999999;
	}
	.text-box {
		margin-top: 20upx;
		width: 710upx;
		height: 280upx;
		border: 1upx solid #999999;
	}
	.kuaisu {
		width: 710upx;
		margin-top: 40upx;
		
	}
	.kuaijie {
		margin-top: 30upx;
	}
	.kuaijie-text {
		display: inline-block;
		margin: 10upx 20upx;
		border: 1upx dashed #999999;
	}
	.text-item {
		padding: 10upx 20upx;
	}
</style>
