
/**
 * pagination分页插件
 * @version 1.5.0
 * @author mss
 * @url https://github.com/Maxiaoxiang
 *
 * @调用方法
 * $(selector).pagination(option, callback);
 * -此处callback是初始化调用，option里的callback才是点击页码后调用
 *
 * -- example --
 * $(selector).pagination({
 *     ...
 *     callback: function(api){
 *         console.log('点击页码调用该回调'); //把请求接口函数放在这儿，每次点击请求一次
 *     }
 * }, function(){
 *     console.log('初始化'); //插件初始化时调用该回调，比如请求第一次接口来初始化分页配置
 * });
 */
;
(function (factory) {
    if (typeof define === "function" && (define.amd || define.cmd) && !jQuery) {
        // AMD或CMD
        define(["jquery"], factory);
    } else if (typeof module === 'object' && module.exports) {
        // Node/CommonJS
        module.exports = function (root, jQuery) {
            if (jQuery === undefined) {
                if (typeof window !== 'undefined') {
                    jQuery = require('jquery');
                } else {
                    jQuery = require('jquery')(root);
                }
            }
            factory(jQuery);
            return jQuery;
        };
    } else {
        //Browser globals
        factory(jQuery);
    }
}(function ($) {
    //配置参数
    var defaults = {
        totalData: 0, //数据总条数
        showData: 20, //每页显示的条数
        pageCount: 3, //总页数,默认为9
        current: 1, //当前第几页
        prevCls: 'prev_btn', //上一页class
        nextCls: 'next_btn', //下一页class
        prevContent: '<', //上一页内容
        nextContent: '>', //下一页内容
        activeCls: 'selected', //当前页选中状态
        coping: false, //首页和尾页
        isHide: false, //当前页数为0页或者1页时不显示分页
        homePage: '', //首页节点内容
        endPage: '', //尾页节点内容
        keepShowPN: true, //是否一直显示上一页下一页
        count: 1, //当前页前后分页个数
        jump: false, //跳转到指定页数
        jumpIptCls: 'page_num_input', //文本框内容
        jumpBtnCls: 'ok_btn', //跳转按钮
        callback: function () {} //回调
    };

    var Pagination = function (element, options) {
        //全局变量
        var opts = options, //配置
            current, //当前页
            $document = $(document),
            $obj = $(element); //容器

        /**
         * 获取每页加载数据条数
         */
        this.getShowData=function(){
            return opts.showData;
        }
        /**
         * 设置总页数
         * @param {int} page 页码
         * @return opts.pageCount 总页数配置
         */
        this.setPageCount = function (total) {
            opts.totalData=total;
            opts.pageCount = Math.ceil(parseInt(opts.totalData) / opts.showData);
            // console.log("total:"+total +"__totalData:"+opts.totalData+"__pageCount:"+opts.pageCount+"__current:"+opts.current);
            this.filling();
        };

        /**
         * 获取总页数
         * 如果配置了总条数和每页显示条数，将会自动计算总页数并略过总页数配置，反之
         * @return {int} 总页数
         */
        this.getPageCount = function () {
            return opts.totalData && opts.showData ? Math.ceil(parseInt(opts.totalData) / opts.showData) : opts.pageCount;
        };

        /**
         * 获取当前页
         * @return {int} 当前页码
         */
        this.getCurrent = function () {
            return current;
        };
        this.setCurrent=function (value) {
            opts.current=parseInt(value);
        }
        /**
         * 填充数据
         * @param {int} 页码
         */
        this.filling = function () {
            // console.log(opts.totalData);
            console.log("totalData>>>>>>>>>>>>>>>>>>>>>"+opts.totalData);
            console.log("pageCount>>>>>>>>>>>>>>>>>>>>>"+opts.pageCount);
            current = parseInt(opts.current); //当前页码
            console.log("current>>>>>>>>>>>>>>>>>>>>>"+current);
            opts.pageCount = opts.totalData && opts.showData ? Math.ceil(parseInt(opts.totalData) / opts.showData) : opts.pageCount; //获取的总页数
            var page=opts.pageCount;
            $obj.find(".selected").removeClass("selected");
            $obj.find(".1st_btn").show();
            $obj.find(".2nd_btn").show();
            $obj.find(".3rd_btn").show();
            $obj.find(".page_btn_span").show();
            if(current < page){
                if(current>=2){
                    $obj.find(".1st_btn").removeClass("selected").text(current-1);
                    $obj.find(".2nd_btn").addClass("selected").text(current);
                    $obj.find(".3rd_btn").removeClass("selected").text(current+1);
                }else if(current==1){
                    $obj.find(".1st_btn").addClass("selected").text(1);
                    $obj.find(".2nd_btn").removeClass("selected").text(2);
                    $obj.find(".3rd_btn").removeClass("selected").text(3);
                }
                //控制页码的按键显示与否
                if(page==1){
                    $obj.find(".2nd_btn").hide();
                    $obj.find(".3rd_btn").hide();
                    $obj.find(".page_btn_span").hide();
                }else if(page==2){
                    $obj.find(".3rd_btn").hide();
                    $obj.find(".page_btn_span").hide();
                }else if(page==3){
                    $obj.find(".page_btn_span").hide();
                }else{
                    $obj.find(".1st_btn").show();
                    $obj.find(".2nd_btn").show();
                    $obj.find(".3rd_btn").show();
                    $obj.find(".page_btn_span").show();
                }
            }else if(current>=page){
                current=page;
                if(current>=3){
                    $obj.find(".1st_btn").removeClass("selected").text(page-2);
                    $obj.find(".2nd_btn").removeClass("selected").text(page-1);
                    $obj.find(".3rd_btn").addClass("selected").text(page);
                }else if(current==2){
                    $obj.find(".1st_btn").removeClass("selected").text(1);
                    $obj.find(".2nd_btn").addClass("selected").text(2);
                    $obj.find(".3rd_btn").hide();
                }else if(current==1){
                    $obj.find(".1st_btn").addClass("selected").text(1);
                    $obj.find(".2nd_btn").hide();
                    $obj.find(".3rd_btn").hide();
                }
                $obj.find(".page_btn_span").hide();
            }
        };

        //绑定事件
        this.eventBind = function () {
            var that = this;
            var pageCount = opts.totalData && opts.showData ? Math.ceil(parseInt(opts.totalData) / opts.showData) : opts.pageCount; //总页数
            var index = 1;
            $obj.off().on('click', '.page_btn ', function () {
                if ($(this).hasClass(opts.nextCls)) {
                    if ($obj.find('.' + opts.activeCls).text() > pageCount) {
                        $(this).addClass('disabled');
                        return false;
                    } else {
                        index = parseInt($obj.find('.' + opts.activeCls).text()) + 1;
                    }
                } else if ($(this).hasClass(opts.prevCls)) {
                    if ($obj.find('.' + opts.activeCls).text() <= 1) {
                        $(this).addClass('disabled');
                        return false;
                    } else {
                        index = parseInt($obj.find('.' + opts.activeCls).text()) - 1;
                    }
                } else if ($(this).hasClass(opts.jumpBtnCls)) {
                    if ($obj.find('.' + opts.jumpIptCls).val() !== '') {
                        index = parseInt($obj.find('.' + opts.jumpIptCls).val());
                    } else {
                        return;
                    }
                } else {
                    index = parseInt($(this).text());
                }
                that.setCurrent(index);
                that.filling(index);
                typeof opts.callback === 'function' && opts.callback(that);
            });
            //输入跳转的页码
            $obj.on('input propertychange', '.' + opts.jumpIptCls, function () {
                var $this = $(this);
                var val = $this.val();
                var reg = /[^\d]/g;
                if (reg.test(val)) $this.val(val.replace(reg, ''));
                (parseInt(val) > pageCount) && $this.val(pageCount);
                if (parseInt(val) === 0) $this.val(1); //最小值为1
            });
            //回车跳转指定页码
            $document.keydown(function (e) {
                if (e.keyCode == 13 && $obj.find('.' + opts.jumpIptCls).val()) {
                    var index = parseInt($obj.find('.' + opts.jumpIptCls).val());
                    that.filling(index);
                    typeof opts.callback === 'function' && opts.callback(that);
                }
            });
        };

        //初始化
        this.init = function () {
            this.filling(opts.current);
            this.eventBind();
            // if (opts.isHide && this.getPageCount() == '1' || this.getPageCount() == '0') $obj.hide();
        };
        this.init();
    };

    $.fn.pagination = function (parameter, callback) {
        if (typeof parameter == 'function') { //重载
            callback = parameter;
            parameter = {};
        } else {
            parameter = parameter || {};
            callback = callback || function () {};
        }
        var options = $.extend({}, defaults, parameter);
        return this.each(function () {
            var pagination = new Pagination(this, options);
            callback(pagination);
        });
    };

}));