$(function () {
    var driverState=$("#driverState").text();
    if(driverState==""){
        $("#all").css("background-color","#597898");
    }
    if(driverState=="0"){
        $("#waiting").css("background-color","#597898");
    }
    if(driverState=="1"){
        $("#true").css("background-color","#597898");
    }
    if(driverState=="2"){
        $("#false").css("background-color","#597898");
    }

    /**
     * 图片放大查看
     */
    $("body").on("click","img",function () {
        $.openPhotoGallery(this);
    })
});



function changeTab(id) {
    var driverState;
    var name = $("#uName").val();
    // $("#"+id).css("background-color","blue");
    if(id=='all'){
        window.location.href="driver"+"?name="+name;
    }
    if(id=='waiting'){
        driverState=0;
        window.location.href="driver?driverState="+driverState+"&pageNumber=0"+"&name="+name;;
    }
    if(id=='true'){
        driverState=1;
        window.location.href="driver?driverState="+driverState+"&pageNumber=0"+"&name="+name;;
    }
    if(id=='false'){
        driverState=2;
        window.location.href="driver?driverState="+driverState+"&pageNumber=0"+"&name="+name;;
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
function findByCondition() {
    var driverName=$("#driverName").val();
    var driverTel=$("#driverTel").val();
    var driverCity=$("#driverCity").val();
    var licenseType=$("#licenseType").val();
    var driverState=$("#driverState").text();
    var userId=$("#userId").val();
    var name = $("#uName").val();
    var carType=$("#search_os").val();

    window.location.href="driver?driverState="+driverState+"&pageNumber=0"+"&name="+name+"&driverName="+driverName+"&driverTel="+driverTel+"&driverCity="+driverCity+"&licenseType="+licenseType+"&userId="+userId+"&carType="+carType;
}

function showMessage(as) {
    //
    // var id=$(as).val();
    // $.ajax({
    //     url:"/driver/findDriverById",
    //     data:{driverId:id},
    //     type:"post",
    //     success:function (data) {
            var carType=$(as).parent().prev().text();
            var driverId=$(as).parent().prev().prev().prev().prev().prev().prev().prev().prev().prev().prev().prev().text();
            var realName=$(as).parent().prev().prev().prev().prev().prev().prev().prev().prev().prev().prev().text();
            var userPhone=$(as).parent().prev().prev().prev().prev().prev().prev().prev().prev().prev().text();
            var createDate=$(as).parent().prev().prev().prev().prev().prev().prev().prev().prev().text();
            // var driverId=$(as).parent().prev().prev().prev().prev().prev().text();
            var carNum=$(as).parent().prev().prev().prev().prev().prev().text();
            var city=$(as).parent().prev().prev().prev().prev().text();
            $("#driverId").text(driverId);
            // $("#realName").text(data.user.realName);

            $("#realName").text(realName);
            $("#city").text(city);
            $("#userPhone").text(userPhone);
            // $("#emergencyContact").text(data.emergencyContact);
            // $("#emergencyContactTelephone").text(data.emergencyContactTelephone);
            $("#carNum").text(carNum);
            if(carType==1){
                $("#carType").text('专车');
            }
            if(carType==2){
                $("#carType").text('小面包车');
            }
            if(carType==3){
                $("#carType").text('中面包车');
            }
            if(carType==4){
                $("#carType").text('小货车');
            }
            if(carType==5){
                $("#carType").text('中货车');
            }
            if(carType==6){
                $("#carType").text('大货车');
            }
            if(carType==7){
                $("#carType").text('大面包车');
            }
            if(carType==8){
                $("#carType").text('快车');
            }
            if(carType==9){
                $("#carType").text('顺风车');
            }
            $("#createDate").text(createDate);
            // $("#emergencyContact").text(data.emergencyContact);

            // console.log(data);
    //     },
    //     error:function () {
    //         alert("服务器连接失败");
    //     }
    // });
}
function changeMessage(as) {
    var id=$(as).val();
    $.ajax({
        url:"/driver/findDriverById",
        data:{driverId:id},
        type:"post",
        success:function (data) {
            $("#did").text(data.driverId);
            $("#idCardPicture").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.idCardPicture);
            $("#handIdCardPicture").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.handIdCardPicture);
            $("#driverLicense").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.driverLicense);
            $("#VehicleLicense").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.vehicleLicense);
            $("#carPicture").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.carPicture);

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
            // debugger
            $("#idCardPicture").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.idCardPicture);
            $("#handIdCardPicture").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.handIdCardPicture);
            $("#driverLicense").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.driverLicense);
            $("#VehicleLicense").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.vehicleLicense);
            $("#carPicture").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.carPicture);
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
    var driverId=$("#did").text();
    var driverState=1;
    var name = $("#uName").val();
    $.ajax({
        url:"/driver/updateDriverState",
        data:{driverId:driverId,driverState:driverState},
        type:"post",
        success:function (data) {
            window.location.href="driver"+"?name="+name;
        },
        error:function () {
            alert("服务器连接失败");
            window.location.href="driver"+"?name="+name;
        }
    });
    alert("通过成功！")
}
function disaggree(btn) {
    var driverId=$("#did").text();
    var driverState=2;
    var name = $("#uName").val();
    $.ajax({
        url:"/driver/updateDriverState",
        data:{driverId:driverId,driverState:driverState},
        type:"post",
        success:function (data) {
            window.location.href="driver"+"?name="+name;
            console.log(data);
        },
        error:function () {
            alert("服务器连接失败");
            window.location.href="driver"+"?name="+name;
        }
    });
    alert("驳回成功！");
}

function pageSelect(num){
    var pageNum=$(num).text();
}

function pageLeft() {
    var name = $("#uName").val();
    var driverState=$("#driverState").text();
    var carType=$("#carType").text();
    var page=$("#page").text()-2;
    var driverName=$("#driverName").val();
    var driverTel=$("#driverTel").val();
    var driverCity=$("#driverCity").val();
    var licenseType=$("#licenseType").val();
    if(page<=-1){
        return ;
    }
    if(driverState==''){
        window.location.href="driver?pageNumber="+page+"&name="+name+"&driverName="+driverName+"&driverTel="+driverTel+"&driverCity="+driverCity+"&licenseType="+licenseType+"&carType="+carType;
    }else{
        window.location.href="driver?driverState="+driverState+"&pageNumber="+page+"&driverName="+driverName+"&driverTel="+driverTel+"&driverCity="+driverCity+"&licenseType="+licenseType+"&carType="+carType;
    }
}

function pageRight() {
    var name = $("#uName").val();
    var driverState=$("#driverState").text();
    var page=parseInt($("#page").text());
    var pageSize=$("#count").text();
    var driverName=$("#driverName").val();
    var driverTel=$("#driverTel").val();
    var driverCity=$("#driverCity").val();
    var licenseType=$("#licenseType").val();
    var carType=$("#carType").text();
    pageSize=parseInt(pageSize.substring(1,pageSize.length-1));
    if(page>=pageSize) {
        return;
    }
    // }else{
    //     var pageNumber=parseInt(page);
    //     pageNumber=pageNumber+1;
    // }
    if(driverState==''){
        window.location.href="driver?pageNumber="+page+"&name="+name+"&driverName="+driverName+"&driverTel="+driverTel+"&driverCity="+driverCity+"&licenseType="+licenseType+"&carType="+carType;
    }else{
        window.location.href="driver?driverState="+driverState+"&pageNumber="+page+"&name="+name+"&driverName="+driverName+"&driverTel="+driverTel+"&driverCity="+driverCity+"&licenseType="+licenseType+"&carType="+carType;
    }


}

function optionChange(page) {
    var driverState=$("#driverState").text();
    var name = $("#uName").val();
    var driverName=$("#driverName").val();
    var driverTel=$("#driverTel").val();
    var driverCity=$("#driverCity").val();
    var licenseType=$("#licenseType").val();
    var carType=$("#carType").text();
    page=page-1;
    if(driverState==''){
        window.location.href="driver?pageNumber="+page+"&name="+name+"&driverName="+driverName+"&driverTel="+driverTel+"&driverCity="+driverCity+"&licenseType="+licenseType+"&carType="+carType;
    }else{
        window.location.href="driver?driverState="+driverState+"&pageNumber="+page+"&name="+name+"&driverName="+driverName+"&driverTel="+driverTel+"&driverCity="+driverCity+"&licenseType="+licenseType+"&carType="+carType;
    }
}

