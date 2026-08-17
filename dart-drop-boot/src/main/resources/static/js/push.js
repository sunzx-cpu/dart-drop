

/**
 * 切换认证状态
 * @param id
 */
function pushdriver() {
    var content=$("#pushcontent").val();
    $.ajax({
        url:"/push/pushContentToDrivers",
        data:{pushContent:content},
        type:"post",
        success:function () {
            alert("推送成功");
        },
        error:function () {
            alert("服务器连接失败");
        }

    })
}

function pushdriverbycity() {
    var content=$("#pushcontent").val();
    var driverCity=$("#city").val();
    console.log(driverCity)
    $.ajax({
        url:"/push/pushContentToCityDrivers",
        data:{pushContent:content,driverCity:driverCity},
        type:"post",
        success:function () {
            alert("推送成功");
        },
        error:function () {
            alert("服务器连接失败");
        }

    })
}

function pushuser() {
    var content=$("#pushcontent").val();
    $.ajax({
        url:"/push/pushContentToUsers",
        data:{pushContent:content},
        type:"post",
        success:function () {
            alert("推送成功");
        },
        error:function () {
            alert("服务器连接失败");
        }

    })
}

function showMessage(as) {
    var id=$(as).val();
    $.ajax({
        url:"/vip/findVipById",
        data:{vipUserId:id},
        type:"post",
        success:function (data) {
            $("#vipUserId").text(data.vipUserId);
            if(data.user.realName){
                $("#realName").text(data.user.realName);
            }else{
                $("#realName").text('无');
            }

            $("#nickName").text(data.user.nickName);
            if(data.user.sex==0){
                $("#sex").text("未知");
            }
            if(data.user.sex==1){
                $("#sex").text("男");
            }
            if(data.user.sex==2){
                $("#sex").text("女");
            }
            $("#userPhone").text(data.user.userPhone);
            $("#createDate").text(new Date(data.createDate).Format("yyyy-MM-dd hh:mm:ss"));
            $("#userPortrait").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.user.userPortrait);
            console.log(data);
        },
        error:function () {
            alert("服务器连接失败");
        }
    });
}



Date.prototype.Format = function (fmt) { //author: meizz
    var o = {
        "M+": this.getMonth() + 1, //月份
        "d+": this.getDate(), //日
        "h+": this.getHours(), //小时
        "m+": this.getMinutes(), //分
        "s+": this.getSeconds(), //秒
        "q+": Math.floor((this.getMonth() + 3) / 3), //季度
        "S": this.getMilliseconds() //毫秒
    };
    if (/(y+)/.test(fmt)) fmt = fmt.replace(RegExp.$1, (this.getFullYear() + "").substr(4 - RegExp.$1.length));
    for (var k in o)
        if (new RegExp("(" + k + ")").test(fmt)) fmt = fmt.replace(RegExp.$1, (RegExp.$1.length == 1) ? (o[k]) : (("00" + o[k]).substr(("" + o[k]).length)));
    return fmt;
};


function changeType(data) {
    var provinceName=data
    var name = $("#uName").val();
    $.ajax({
        url:"/push",
        data:{provinceName:provinceName},
        type:"post",
        success:function (cities) {
            $("#city").empty();
            var cityData=cities.data;
            for(var i=0;i<cityData.length;i++){
                var row=cityData[i];
                var str='<option >' +cityData[i].city+'</option >'
                $("#city").append(str);
            }
            // console.log(data1);
        },
        error:function () {
            alert("服务器连接失败");
        }
    });
    // window.location="/manage/push?name="+name+"&provinceName="+provinceName;

}


function pageLeft() {
    var vipState=$("#vipState").text();
    var page=$("#page").text()-2;
    var name = $("#uName").val();
    if(page<=-1){
        return ;
    }
    if(vipState==''){
        window.location.href="vip?pageNumber="+page+"&name="+name;
    }else{
        window.location.href="vip?vipState="+vipState+"&pageNumber="+page+"&name="+name;
    }
}



