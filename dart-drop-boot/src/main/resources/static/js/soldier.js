$(function () {
    var soldierState=$("#soldierState").text();
    if(soldierState==""){
        $("#all").css("background-color","#597898");
    }
    if(soldierState=="0"){
        $("#waiting").css("background-color","#597898");
    }
    if(soldierState=="1"){
        $("#true").css("background-color","#597898");
    }
    if(soldierState=="2"){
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



function changeTab(id) {
    var soldierState;
    var name = $("#uName").val();
    // $("#"+id).css("background-color","blue");
    if(id=='all'){
        window.location.href="soldier"+"?name="+name;
    }
    if(id=='waiting'){
        soldierState=0;
        window.location.href="soldier?soldierState="+soldierState+"&pageNumber=0"+"&name="+name;;
    }
    if(id=='true'){
        soldierState=1;
        window.location.href="soldier?soldierState="+soldierState+"&pageNumber=0"+"&name="+name;;
    }
    if(id=='false'){
        soldierState=2;
        window.location.href="soldier?soldierState="+soldierState+"&pageNumber=0"+"&name="+name;;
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
    var driverName=$("#driverName").val()
    var driverTel=$("#driverTel").val()
    var driverCity=$("#driverCity").val()
    var driverState=$("#driverState").text();
    var name = $("#uName").val();
    window.location.href="driver?driverState="+driverState+"&pageNumber=0"+"&name="+name+"&driverName="+driverName+"&driverTel="+driverTel+"&driverCity="+driverCity;
}

function showMessage(as) {
    var id=$(as).val();
    $.ajax({
        url:"/driver/findDriverById",
        data:{driverId:id},
        type:"post",
        success:function (data) {
            $("#driverId").text(data.driverId);
            // $("#realName").text(data.user.realName);
            if(data.driverName){
                $("#realName").text(data.driverName);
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
            $("#emergencyContact").text(data.emergencyContact);
            $("#emergencyContactTelephone").text(data.emergencyContactTelephone);
            $("#carNum").text(data.carNum);
            if(data.carType==1){
                $("#carType").text('专车');
            }
            if(data.carType==2){
                $("#carType").text('小面包车');
            }
            if(data.carType==3){
                $("#carType").text('中面包车');
            }
            if(data.carType==4){
                $("#carType").text('小货车');
            }
            if(data.carType==5){
                $("#carType").text('中货车');
            }
            if(data.carType==6){
                $("#carType").text('大货车');
            }
            if(data.carType==7){
                $("#carType").text('大面包车');
            }
            if(data.carType==8){
                $("#carType").text('快车');
            }
            if(data.carType==9){
                $("#carType").text('顺风车');
            }
            $("#createDate").text(new Date(data.createDate).Format("yyyy-MM-dd hh:mm:ss"));
            $("#emergencyContact").text(data.emergencyContact);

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
        url:"/soldier/findSoldierById",
        data:{soldierId:id},
        type:"post",
        success:function (data) {
            $("#sid").text(data.soldierId);
            $("#soldierIdCardPositive").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.soldierIdCardPositive);
            $("#soldierIdCardOther").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.soldierIdCardOther);
            $("#iDPhoto").attr("src","http://biaodi.oss-cn-beijing.aliyuncs.com/image/bdsy/"+data.idphoto);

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
    var soldierId=$("#sid").text();
    var soldierState=1;
    var name = $("#uName").val();
    $.ajax({
        url:"/soldier/updateSoldierState",
        data:{soldierId:soldierId,soldierState:soldierState},
        type:"post",
        success:function (data) {
            window.location.href="soldier"+"?name="+name;
            console.log(data);
        },
        error:function () {
            alert("服务器连接失败");
            window.location.href="soldier"+"?name="+name;
        }
    });

}
function disaggree(btn) {
    var soldierId=$("#sid").text();
    var soldierState=2;
    var name = $("#uName").val();
    $.ajax({
        url:"/soldier/updateSoldierState",
        data:{soldierId:soldierId,soldierState:soldierState},
        type:"post",
        success:function (data) {
            window.location.href="soldier"+"?name="+name;
            console.log(data);
        },
        error:function () {
            alert("服务器连接失败");
            window.location.href="soldier"+"?name="+name;
        }
    });
}

function pageSelect(num){
    var pageNum=$(num).text();
}

function pageLeft() {
    var name = $("#uName").val();
    var driverState=$("#driverState").text();
    var page=$("#page").text()-2;
    if(page<=-1){
        return ;
    }
    if(driverState==''){
        window.location.href="driver?pageNumber="+page+"&name="+name;
    }else{
        window.location.href="driver?driverState="+driverState+"&pageNumber="+page+"&name="+name;
    }
}

function pageRight() {
    var name = $("#uName").val();
    var driverState=$("#driverState").text();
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
    if(driverState==''){
        window.location.href="driver?pageNumber="+page+"&name="+name;;
    }else{
        window.location.href="driver?driverState="+driverState+"&pageNumber="+page+"&name="+name;;
    }


}

function optionChange(page) {
    var driverState=$("#driverState").text();
    var name = $("#uName").val();
    page=page-1;
    if(driverState==''){
        window.location.href="driver?pageNumber="+page+"&name="+name;
    }else{
        window.location.href="driver?driverState="+driverState+"&pageNumber="+page+"&name="+name;
    }
}

