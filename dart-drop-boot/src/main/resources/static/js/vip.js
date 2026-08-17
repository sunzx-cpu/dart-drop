$(function () {
    var vipState=$("#vipState").text();
    if(vipState==""){
        $("#all").css("background-color","#597898");
    }
    if(vipState=="0"){
        $("#waiting").css("background-color","#597898");
    }
    if(vipState=="1"){
        $("#true").css("background-color","#597898");
    }
    if(vipState=="2"){
        $("#false").css("background-color","#597898");
    }


    /**
     * 图片放大查看
     */
    $("body").on("click","img",function () {
        console.log(this);
        $.openPhotoGallery(this);
    })
});

/**
 * 切换认证状态
 * @param id
 */
function changeTab(id) {
    var vipState;
    var name = $("#uName").val();
    // $("#"+id).css("background-color","blue");
    if(id=='all'){
        window.location.href="vip"+"?name="+name;
    }
    if(id=='waiting'){
        vipState=0;
        window.location.href="/vip?vipState="+vipState+"&pageNumber=0"+"&name="+name;
    }
    if(id=='true'){
        vipState=1;
        window.location.href="/vip?vipState="+vipState+"&pageNumber=0"+"&name="+name;
    }
    if(id=='false'){
        vipState=2;
        window.location.href="/vip?vipState="+vipState+"&pageNumber=0"+"&name="+name;
    }

    // $.ajax({
    //     url:"/driver",
    //     data:{driverState:driverState},
    //     type:"post",
    //     success:function (data) {
    //             alert("成功！");
    //             window.location.href="routeclassmanage.action";
    //     },
    //     error:function () {
    //         closeLoading();
    //         layer.msg("服务器连接失败");
    //     }
    // });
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
function changeMessage(as) {
    var id=$(as).val();
    $.ajax({
        url:"/vip/findVipById",
        data:{vipUserId:id},
        type:"post",
        success:function (data) {
            $("#vid").text(data.vipUserId);
            $("#businessLicense").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.businessLicense);
            $("#IdCardFront").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.idCardFront);
            $("#IdCardBack").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.idCardBack);

            console.log(data);
        },
        error:function () {
            alert("服务器连接失败");
        }
    });
}

function change(as) {
    var id=$(as).val();
    $.ajax({
        url:"/driver/findDriverById",
        data:{driverId:id},
        type:"post",
        success:function (data) {
            $("#idCardPicture").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.idCardPicture);
            $("#handIdCardPicture").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.handIdCardPicture);
            $("#driverLicense").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.driverLicense);
            $("#VehicleLicense").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.vehicleLicense);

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

function aggree(btn) {
    var vipUserId=$("#vid").text();
    var vipState=1;
    var name = $("#uName").val();
    $.ajax({
        url:"/vip/updateVipState",
        data:{vipUserId:vipUserId,vipState:vipState},
        type:"post",
        success:function (data) {
            window.location.href="vip"+"?name="+name;
            console.log(data);
        },
        error:function () {
            alert("服务器连接失败");
            window.location.href="vip"+"?name="+name;
        }
    });

}
function disaggree(btn) {
    var vipUserId=$("#vid").text();
    var vipState=2;
    var name = $("#uName").val();
    $.ajax({
        url:"/vip/updateVipState",
        data:{vipUserId:vipUserId,vipState:vipState},
        type:"post",
        success:function (data) {
            window.location.href="vip"+"?name="+name;
            console.log(data);
        },
        error:function () {
            alert("服务器连接失败");
            window.location.href="vip"+"?name="+name;
        }
    });
}

function pageSelect(num){
    var pageNum=$(num).text();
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

function pageRight() {
    var vipState=$("#vipState").text();
    var page=parseInt($("#page").text());
    var pageSize=$("#count").text();
    var name = $("#uName").val();
    pageSize=parseInt(pageSize.substring(1,pageSize.length-1));
    if(page>=pageSize) {
        return;
    }
    // }else{
    //     var pageNumber=parseInt(page);
    //     pageNumber=pageNumber+1;
    // }
    if(vipState==''){
        window.location.href="vip?pageNumber="+page+"&name="+name;
    }else{
        window.location.href="vip?vipState="+vipState+"&pageNumber="+page+"&name="+name;
    }


}

function optionChange(page) {
    var vipState=$("#vipState").text();
    var name = $("#uName").val();
    page=page-1;
    if(vipState==''){
        window.location.href="vip?pageNumber="+page+"&name="+name;
    }else{
        window.location.href="vip?vipState="+vipState+"&pageNumber="+page+"&name="+name;
    }
}

