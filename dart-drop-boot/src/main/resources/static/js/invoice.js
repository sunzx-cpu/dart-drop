$(function () {
    var invoiceState=$("#invoiceState").text();
    if(invoiceState==""){
        $("#all").css("background-color","#597898");
    }
    if(invoiceState=="0"){
        $("#waiting").css("background-color","#597898");
    }
    if(invoiceState=="1"){
        $("#true").css("background-color","#597898");
    }
    if(invoiceState=="2"){
        $("#false").css("background-color","#597898");
    }
});

/**
 * 切换认证状态
 * @param id
 */
function changeTab(id) {
    var invoiceState;
    var name = $("#uName").val();
    // $("#"+id).css("background-color","blue");
    if(id=='all'){
        window.location.href="invoice"+"?name="+name;
    }
    if(id=='waiting'){
        invoiceState=0;
        window.location.href="/invoice?invoiceState="+invoiceState+"&pageNumber=0"+"&name="+name;
    }
    if(id=='true'){
        invoiceState=1;
        window.location.href="/invoice?invoiceState="+invoiceState+"&pageNumber=0"+"&name="+name;
    }
    if(id=='false'){
        invoiceState=2;
        window.location.href="/invoice?invoiceState="+invoiceState+"&pageNumber=0"+"&name="+name;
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
        url:"/invoice/findInvoiceByInvoiceId",
        data:{invoiceId:id},
        type:"post",
        success:function (data) {
            $("#oid").text(data.invoiceId);
            $("#invoiceId").text(data.invoiceId);
            $("#invoiceTitle").text(data.invoiceTitle);
            $("#invoiceContent").text(data.invoiceContent);
            if(data.taxNum==null){
                $("#taxNum").text("无");
            }else{
                $("#taxNum").text(data.taxNum);
            }

            $("#invoiceValue").text(data.invoiceValue+"元");
            // if(data.remarks){
            //     $("#remarks").text(data.remarks);
            // }
            if(data.addressee){
                $("#addressee").text(data.addressee);
            }
            if(data.phone){
                $("#phone").text(data.phone);
            }
            if(data.province){
                $("#province").text(data.province);
            }
            if(data.city){
                $("#city").text(data.city);
            }
            if(data.area){
                $("#area").text(data.area);
            }
            if(data.address){
                $("#address").text(data.address);
            }
            if(data.email){
                $("#email").text(data.email);
                // $("#invoiceType").text(data.invoiceType);
            }

            if(data.invoiceType==0){
                $("#invoiceType").text("电子发票");
            }
            if(data.invoiceType==1){
                $("#invoiceType").text("纸质发票");
            }
            // $("#invoiceStates").text(data.invoiceStates);
            if(data.invoiceState==0){
                $("#invoiceStates").text("未完成");
            }
            if(data.invoiceState==1){
                $("#invoiceStates").text("已完成");
            }
            if(data.invoiceState==2){
                $("#invoiceStates").text("已驳回");
            }

            if(data.titleType==0){
                $("#titleType").text("企业单位");
            }
            if(data.titleType==1){
                $("#titleType").text("非企业单位");
            }

            if(data.invoiceState==0){
                $("#invoiceState").text("未完成");
            }
            if(data.invoiceState==1){
                $("#invoiceState").text("已完成");
            }
            if(data.invoiceState==2){
                $("#invoiceState").text("已驳回");
            }

            $("#createDate").text(new Date(data.createDate).Format("yyyy-MM-dd hh:mm:ss"));
            if(data.lastDate) {
                $("#lastDate").text(new Date(data.lastDate).Format("yyyy-MM-dd hh:mm:ss"));
            }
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
        url:"/invoice/findInvoiceByInvoiceId",
        data:{invoiceId:id},
        type:"post",
        success:function (data) {
            $("#oid").text(data.invoiceId);
            $("#sure_invoiceTitle").text(data.invoiceTitle);
            $("#sure_invoiceContent").text(data.invoiceContent);
            if(data.taxNum==null){
                $("#sure_taxNum").text("无");
            }else {
                $("#sure_taxNum").text(data.taxNum);
            }

            $("#sure_invoiceValue").text(data.invoiceValue+"元");
            if(data.invoiceType==0){
                $("#sure_invoiceType").text("电子发票");
            }
            if(data.invoiceType==1){
                $("#sure_invoiceType").text("纸质发票");
            }
            // $("#invoiceStates").text(data.invoiceStates);
            if(data.invoiceState==0){
                $("#sure_invoiceStates").text("未完成");
            }
            if(data.invoiceState==1){
                $("#sure_invoiceStates").text("已完成");
            }
            if(data.invoiceState==2){
                $("#sure_invoiceStates").text("已驳回");
            }

            if(data.titleType==0){
                $("#sure_titleType").text("企业单位");
            }
            if(data.titleType==1){
                $("#sure_titleType").text("非企业单位");
            }
            $("#sure_createDate").text(new Date(data.createDate).Format("yyyy-MM-dd hh:mm:ss"));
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
    var invoiceId=$("#oid").text();
    var invoiceState=1;
    var name = $("#uName").val();
    $.ajax({
        url:"/invoice/updateInvoiceState",
        data:{invoiceId:invoiceId,invoiceState:invoiceState},
        type:"post",
        success:function (data) {
            window.location.href="invoice"+"?name="+name;
            console.log(data);
        },
        error:function () {
            alert("服务器连接失败");
            window.location.href="invoice"+"?name="+name;
        }
    });

}
function disaggree(btn) {
    var invoiceId=$("#oid").text();
    var invoiceState=2;
    var name = $("#uName").val();
    $.ajax({
        url:"/invoice/updateInvoiceState",
        data:{invoiceId:invoiceId,invoiceState:invoiceState},
        type:"post",
        success:function (data) {
            window.location.href="invoice"+"?name="+name;
            console.log(data);
        },
        error:function () {
            alert("服务器连接失败");
            window.location.href="invoice"+"?name="+name;
        }
    });
}

function pageSelect(num){
    var pageNum=$(num).text();
}

function pageLeft() {
    var name = $("#uName").val();
    var invoiceState=$("#invoiceState").text();
    var page=$("#page").text()-2;
    if(page<=-1){
        return ;
    }
    if(invoiceState==''){
        window.location.href="invoice?pageNumber="+page+"&name="+name;
    }else{
        window.location.href="invoice?invoiceState="+invoiceState+"&pageNumber="+page+"&name="+name;
    }
}

function pageRight() {
    var name = $("#uName").val();
    var invoiceState=$("#invoiceState").text();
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
    if(invoiceState==''){
        window.location.href="invoice?pageNumber="+page+"&name="+name;
    }else{
        window.location.href="invoice?invoiceState="+invoiceState+"&pageNumber="+page+"&name="+name;
    }


}

function optionChange(page) {
    var name = $("#uName").val();
    var invoiceState=$("#invoiceState").text();
    page=page-1;
    if(invoiceState==''){
        window.location.href="invoice?pageNumber="+page+"&name="+name;
    }else{
        window.location.href="invoice?invoiceState="+invoiceState+"&pageNumber="+page+"&name="+name;
    }
}

