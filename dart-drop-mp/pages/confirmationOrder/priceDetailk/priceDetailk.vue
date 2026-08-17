<template>
	<view class="main uni-text-color">
		<view class="main-content" >
			<view class="common" v-for="(item,index) in lists" :key="index">
				<view class="content">
					<view class="title">
						<text v-text="item.title"></text>
					</view>
					<view class="mid">
						<view class="mid-text">
							<text v-text="item.value1"></text>
						</view>
						<view class="mid-text">
							<text v-text="item.value2"></text>
						</view>
						<view class="mid-text">
							<text v-text="item.value3"></text>
						</view>
						<view class="mid-text mid-text-bottom">
							<text v-text="item.value4"></text>
						</view>
					</view>
					
				</view>
			</view>
			<view class="content-bottom-box">
				<view class="common " v-for="(item,index) in texts" :key='index'>
					<view class="content-bottom">
						<view class="bottom-tip">
							<view class="tip uni-font-size-base">
								<text v-text="item"></text>
							</view>
						</view>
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
					{title:'快车',value1:'5公里以内，5公斤以下，26元',value2:'5-20公里每增加1km,加收2.5元',value3:'20公里后每增加1km,加收2.8元',value4:'5公斤以上每增加1kg,加收2元'},
					{title:'专车',value1:'5公里以内，5公斤以下，38元',value2:'5-20公里每增加1km,加收2.5元',value3:'20公里后每增加1km,加收2.8元',value4:'5公斤以上每增加1kg,加收2元'},
					{title:'顺风车',value1:'5公里以内，5公斤以下，16元',value2:'5-20公里每增加1km,加收1.8元',value3:'20公里后每增加1km,加收1.6元',value4:'5公斤以上每增加1kg,加收2元'}
				],
				texts:['友情提示：','夜间费：22:00:00至次日07:00:00下单或此时间段内的预约单，需支付夜间费5元','建议物品要20kg以内，不得超于0.5立方','10公里内60分钟，超过5公里每加5公里加30分钟','超过20kg，建议使用本软件的货运板块']
			};
		}
	}
</script>

<style scoped>
	.main {
		width: 750upx;
		font-size: 26upx;
		background: #fafafa;
	}
	.content {
		width: 710upx;
		
	}
	.title {
		font-size: 30upx;
		font-weight: 600;
		height: 60upx;
		display: flex;
		align-items: center;
	}
	.mid-text {
		width: 710upx;
		height: 50upx;
		display: flex;
		align-items: center;
		border-top: 1upx solid #DDDDDD;
		border-left: 1upx solid #DDDDDD;
		border-right: 1upx solid #DDDDDD;
	}
	.mid-text > text {
		text-indent: 24upx;
	}
	.mid-text-bottom {
		border-bottom: 1upx solid #DDDDDD;
	}
	
	.content-bottom-box {
		margin-top: 28upx;
	}
	.content-bottom {
		width: 710upx;
		/* height: 280upx; */
		color: #009CFF;
	}
	.tip {
		/* height: 40upx; */
		line-height: 50upx;
	}
</style>
