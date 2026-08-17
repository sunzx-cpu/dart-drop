<template>
	<view class="content">
		<view class="address">
			<view class="address-map">
				<view class="map-text">
					<text>华联星光二期</text>
				</view>
				<view class="map-pic">
					<image src="../../static/indexPage/dingweiicon.png"></image>
				</view>
			</view>
			<view class="address-map address-detail">
				<view class="detail-input">
					<input type="text" placeholder="单元、楼层、门牌号">
				</view>
			</view>
			<view class="address-name">
				<view class="name-left">
					<view class="input-box">
						<text>
							姓名
						</text>
						<input class="input-shu" type="text" value=""/>
					</view>
				</view>
				<view class="name-right input-box">
					<text>
						电话
					</text>
					<input type="text" value=""/>
				</view>
			</view>
			
		</view>
		<view class="button-sub">
			<button>确 定</button>
		</view>
	</view>
</template>

<script>
	export default {
		props:["isAddresser","isEmpoty","isFa","isShou"],
		data() {
			return {
				
			};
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
		color: #b0b0b0;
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
	}
	.input-shu {
		
	}
	.name-left > .input-box > input {
		width: 150upx;
	}
	
	.name-right {
		margin-left: 30upx;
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
