<template>
	<view>
		<view class="main">
			<view class="content common">
				<view class="reCharge-box">
					<view class="reCharge">
						<view class="balance">
							<view class="balance-text">
								¥ <text>2654</text>
							</view>
						</view>
						<view class="chongZhi">
							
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
				
			};
		}
	}
</script>

<style scoped>
	.main {
		width: 100%;
	}
	.reCharge-box {
		width: 710upx;
		height: 580upx;
		position: relative;
	}
	.reCharge {
		width: 710upx;
		height: 240upx;
		position: absolute;
		top: 104upx;
		left: 18upx;
		color: #009CFF;
	}
	.balance-text > text {
		font-size: 74upx;
		
	}
</style>
