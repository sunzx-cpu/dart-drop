//判断登录
export var myToLogin = function(back) {
	if (uni.getStorageSync('user_id') == '') {
		uni.navigateTo({
			url: '/pages/my/loginChoose/loginChoose'
		})
	} else {
		if (back != undefined) {
			back();
		}
	}
}

const baseUrl = 'https://biaodi.zecna.com/'

// get 请求
export var myAjaxNew = function(params) {
	var model = params.model
	var controName = params.controllerName
	var actionName = params.actionName
	var data = params.data
	console.log(data)
	uni.request({
		url: baseUrl + controName + '/' + actionName,
		// url:'http://192.168.6.6:8768/eg-api/'+model+'/'+controName+'/'+actionName,
		method: 'GET',
		data: data,
		success(res) {
			params.successBack(res);
		},
		fail() {
			uni.showToast({
				title: '请求数据失败',
				icon: "none"
			});

			if (params.hasOwnProperty('failBack')) {
				params.failBack();
			}
		},
		complete() {
			if (params.hasOwnProperty('completeBack')) {
				params.completeBack();
			}
		},
	})
}

//post请求
export var myAjaxNewPost = function(params) {
	var model = params.model
	var controName = params.controllerName
	var actionName = params.actionName
	var data = params.data
	console.log(data)
	uni.request({
		url: baseUrl + controName + '/' + actionName,
		// url:'http://192.168.6.6:8768/eg-api/'+model+'/'+controName+'/'+actionName,//周伟祥,
		method: 'POST',
		data: data,
		success(res) {
			params.successBack(res);
		},
		fail() {
			uni.showToast({
				title: '请求数据失败',
				icon: "none"
			});

			if (params.hasOwnProperty('failBack')) {
				params.failBack();
			}
		},
		complete() {
			if (params.hasOwnProperty('completeBack')) {
				params.completeBack();
			}
		},
	})
}
