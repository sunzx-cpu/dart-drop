<script>
	export default {
		data() {
			return {
				user_info: '', //登录用户信息
			}
		},
		onLaunch: function () {
			console.log('App Launch')
			
		},
		onShow: function () {
			console.log('App Show')
		},
		onHide: function () {
			console.log('App Hide')
		}
	}
</script>

<style>
	/*每个页面公共css */
	.common {
		display: flex;
		justify-content: center;
		align-items: center;
	}
</style>
