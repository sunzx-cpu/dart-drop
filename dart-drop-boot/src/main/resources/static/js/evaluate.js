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


function showMessage(as) {
    var id=$(as).val();
    $.ajax({
        url:"/evaluate/findById",
        data:{evaluateId:id},
        type:"post",
        success:function (data) {
            $("#evaluateId").text(data.evaluateId);
            if(data.driver.driverName){
                $("#driverName").text(data.driver.driverName);
            }else{
                $("#driverName").text('无');
            }

            $("#evaluateInfo").text(data.evaluateInfo);

            $("#createTime").text(new Date(data.createTime).Format("yyyy-MM-dd hh:mm:ss"));
            console.log(data);
        },
        error:function () {
            alert("服务器连接失败");
        }
    });
}
function delMessage(as) {
    var id=$(as).val();
    var name = $("#uName").val();
    $.ajax({
        url:"/evaluate/save",
        data:{evaluateId:id},
        type:"post",
        success:function (data) {
            window.location.href="/evaluate"+"?name="+name;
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
    var page=$("#page").text()-2;
    var name = $("#uName").val();
    if(page<=-1){
        return ;
    }
    window.location.href="evaluate?pageNumber="+page+"&name="+name;

}

function pageRight() {
    var page=parseInt($("#page").text());
    var pageSize=$("#count").text();
    var name = $("#uName").val();
    pageSize=parseInt(pageSize.substring(1,pageSize.length-1));
    if(page>=pageSize) {
        return;
    }

    window.location.href="evaluate?pageNumber="+page+"&name="+name;


}

function optionChange(page) {
    var name = $("#uName").val();
    page=page-1;

    window.location.href="evaluate?pageNumber="+page+"&name="+name;
}


function findByCondition() {
    var name = $("#uName").val();
    var driverName=$("#driverName").val();

    window.location.href="evaluate?driverName="+driverName+"&name="+name;
}

//修改
function updateEvaluate(){

    var name = $("#uName").val();

    var evaluateId = $("#evaluateId").text();
    var evaluateInfo = $("#evaluateInfo").val();

    if(evaluateInfo == '' || evaluateInfo == null){
        alert("修改的评论不能为空！");
    }

    $.ajax({
        url:"/evaluate/update",
        data:{
            evaluateId:evaluateId,
            evaluateInfo:evaluateInfo
        },
        type:"post",
        success:function (data) {
            window.location.href="/evaluate"+"?name="+name;
            console.log(data);
        },
        error:function () {
            alert("服务器连接失败");
        }
    });

}