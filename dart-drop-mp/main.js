import Vue from 'vue'
import App from './App'

import {
	myAjaxNew,
	myAjaxNewPost,
	myToLogin
} from 'common/commond.js'
Vue.prototype.myAjaxNew = myAjaxNew //get请求
Vue.prototype.myAjaxNewPost = myAjaxNewPost //post请求 
Vue.prototype.myToLogin = myToLogin //登录判断

Vue.config.productionTip = false

App.mpType = 'app'

const app = new Vue({
    ...App
})
app.$mount()
