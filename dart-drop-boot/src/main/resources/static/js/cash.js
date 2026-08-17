$(function () {
    var cashState=$("#cashState").text();
    if(cashState==""){
        $("#all").css("background-color","#597898");
    }
    if(cashState=="0"){
        $("#waiting").css("background-color","#597898");
    }
    if(cashState=="1"){
        $("#true").css("background-color","#597898");
    }
    if(cashState=="2"){
        $("#false").css("background-color","#597898");
    }
});

/**
 * 切换认证状态
 * @param id
 */
function changeTab(id) {
    var name = $("#uName").val();
    var cashState;
    // $("#"+id).css("background-color","blue");
    if(id=='all'){

        window.location.href="cash"+"?name="+name;
    }
    if(id=='waiting'){
        cashState=0;
        window.location.href="/cash?cashState="+cashState+"&pageNumber=0"+"&name="+name;
    }
    if(id=='true'){
        cashState=1;
        window.location.href="/cash?cashState="+cashState+"&pageNumber=0"+"&name="+name;
    }
    if(id=='false'){
        cashState=2;
        window.location.href="/cash?cashState="+cashState+"&pageNumber=0"+"&name="+name;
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
    var realName=$(as).parent().prev().prev().prev().prev().prev().prev().prev().prev().prev().prev().prev().text();
    var lastDate=$(as).parent().prev().prev().prev().prev().prev().prev().prev().prev().prev().prev().text();
    var cashId=$(as).parent().prev().prev().prev().prev().prev().prev().prev().prev().prev().text();
    var accountWay=$(as).parent().prev().prev().prev().prev().prev().prev().prev().prev().text();
    var cardNumber=$(as).parent().prev().prev().prev().prev().prev().prev().text();
    var aliNickName=$(as).parent().prev().prev().prev().prev().prev().text();
    var value=$(as).parent().prev().prev().prev().prev().text();
    var cashState=$(as).parent().prev().text();
    var createDate=$(as).parent().prev().prev().prev().text();
    // var lastDate=$(as).parent().prev().prev().text();
    var nickName=$(as).parent().prev().prev().text();
    // $.ajax({
    //     url:"/cash/findCashById",
    //     data:{cashId:id},
    //     type:"post",
    //     success:function (data) {
            $("#cashId").text(cashId);
            // $("#userPortrait").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.user.userPortrait);
            $("#aliNickName").text(aliNickName);
            $("#accountWay").text(accountWay);
            if(accountWay=='银行卡'){
                $("#cardNumOrZhifubao").text('银行卡号');
                $("#zhifubaoNickName").css('display','none');

            }else if(accountWay=='支付宝'){
                $("#cardNumOrZhifubao").text('支付宝号');
                $("#bankCardRealname").css('display','none');
            }
            if(cardNumber){
                $("#cardNumber").text(cardNumber);
            }

            if(nickName!=null){
                $("#nickName").text(nickName);
            }
            $("#realName").text(realName);
            $("#value").text(value);

            // if(cashState==0){
                $("#cashStats").text("待审核");
            // }
            // if(cashState==1){
            //     $("#cashStats").text("已通过");
            // }
            // if(cashState==2){
            //     $("#cashStats").text("已驳回");
            // }
            $("#createDate").text(new Date(createDate).Format("yyyy-MM-dd hh:mm:ss"));

            if(lastDate!=null){
                $("#lastDate").text(new Date(lastDate).Format("yyyy-MM-dd hh:mm:ss"));
            }

            // console.log(data);
    //     },
    //     error:function () {
    //         alert("服务器连接失败");
    //     }
    // });
}
function changeMessage(as) {
    var id=$(as).val();
    // $.ajax({
    //     url:"/cash/findCashById",
    //     data:{cashId:id},
    //     type:"post",
    //     success:function (data) {
            // $("#cid").text(data.cashId);
    // var lastDate=$(as).parent().prev().prev().prev().prev().prev().prev().prev().prev().prev().prev().prev().text();
    // var cashId=$(as).parent().prev().prev().prev().prev().prev().prev().prev().prev().prev().text();  //todo
    // var lastDate=$(as).parent().rev().text();prev().prev().prev().prev().prev().prev().prev().prev().prev().prev().p
    // var cashId=$(as).parent().prev().prev().prev().prev().prev().prev().prev().prev().prev().text();
    // var accountWay=$(as).parent().prev().prev().prev().prev().prev().prev().prev().prev().text();
    // var cardNumber=$(as).parent().prev().prev().prev().prev().prev().prev().text();
    // var aliNickName=$(as).parent().prev().prev().prev().prev().prev().text();
    // var value=$(as).parent().prev().prev().prev().prev().text();
    // var cashState=$(as).parent().prev().text();
    // var createDate=$(as).parent().prev().prev().prev().text();
    // var lastDate=$(as).parent().prev().prev().text();
    var nickName=$(as).parent().prev().prev().text();
    // var accountWay=$(as).parent().prev().prev().prev().prev().prev().prev().prev().text();
    // var cardNumber=$(as).parent().prev().prev().prev().prev().prev().text();
    var value=$(as).parent().prev().prev().prev().prev().text();
    // var realName=$(as).parent().prev().prev().prev().prev().prev().text();
    var createDate=$(as).parent().prev().prev().prev().text();
    $("#forwardName").text(nickName);
    $("#forwardValue").text(value);
    $("#cid").val(id);
    $("#forwardDate").text(new Date(createDate).Format("yyyy-MM-dd hh:mm:ss"));

            // console.log(data);
    //     },
    //     error:function () {
    //         alert("服务器连接失败");
    //     }
    // });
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
    var cashId=$("#cid").val();
    var cashState=1;
    var name = $("#uName").val();
    console.log(cashId)
    $.ajax({
        url:"/cash/updateCashState",
        data:{cashId:cashId,cashState:cashState},
        type:"post",
        success:function (data) {
            window.location.href="cash"+"?name="+name;
            console.log(data);
        },
        error:function () {
            alert("服务器连接失败");
            window.location.href="cash"+"?name="+name;
        }
    });
}
function disaggree(btn) {
    var name = $("#uName").val();
    var cashId=$("#cid").val();
    var name = $("#uName").val();
    var cashState=2;
    $.ajax({
        url:"/cash/updateCashState",
        data:{cashId:cashId,cashState:cashState},
        type:"post",
        success:function (data) {
            window.location.href="cash"+"?name="+name;
            console.log(data);
        },
        error:function () {
            alert("服务器连接失败");
            window.location.href="cash"+"?name="+name;
        }
    });
}

function pageSelect(num){
    var pageNum=$(num).text();
}

function pageLeft() {
    var name = $("#uName").val();
    var cashState=$("#cashState").text();
    var page=$("#page").text()-2;
    if(page<=-1){
        return ;
    }
    if(cashState==''){
        window.location.href="cash?pageNumber="+page+"&name="+name;
    }else{
        window.location.href="cash?cashState="+cashState+"&pageNumber="+page+"&name="+name;
    }
}

function pageRight() {
    var name = $("#uName").val();
    var cashState=$("#cashState").text();
    var page=parseInt($("#page").text());
    var pageSize=$("#count").text();
    pageSize=parseInt(pageSize.substring(1,pageSize.length-1));
    if(page>=pageSize) {
        return;
    }
    // }else{
    //     var pageNumber=parseInt(page);
    //     pageNumber=pageNumber+1;
    // }
    if(cashState==''){
        window.location.href="cash?pageNumber="+page+"&name="+name;
    }else{
        window.location.href="cash?cashState="+cashState+"&pageNumber="+page+"&name="+name;
    }


}

function optionChange(page) {
    var name = $("#uName").val();
    var cashState=$("#cashState").text();
    page=page-1;
    if(cashState==''){
        window.location.href="cash?pageNumber="+page+"&name="+name;
    }else{
        window.location.href="cash?cashState="+cashState+"&pageNumber="+page+"&name="+name;
    }
}

