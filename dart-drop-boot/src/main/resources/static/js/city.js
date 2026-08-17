$(function () {
    var isSelectAll=$("#isSelectAll").text();
    if(isSelectAll=='true'){
        $("#selectAll").attr("checked",'true');
    }

    var provinceName=$("#pid").text();
        $("#"+provinceName+"").css("background-image","url(../images/selection.png)");

    /**
     * 图片放大查看
     */
    $("body").on("click","img",function () {
        console.log(this);
        $.openPhotoGallery(this);
    })
});

function changeType(data) {
    var provinceName=data.innerHTML;
    var name = $("#uName").val();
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

            console.log(data);
        },
        error:function () {
            alert("服务器连接失败");
        }
    });
    window.location="/city?name="+name+"&provinceName="+provinceName;
}

function selectAll(data) {
    if(data.checked) {
        $("input[type=checkbox]").each(function(){
            $(this).attr('checked', 'true');
            var pid=$("#pid").text();
            $.ajax({
                url:"/selectAllCity",
                data:{pid:pid},
                type:"post",
                success:function (data2) {
                    location.reload()
                    // alert("开通成功！")
                },
                error:function () {
                    // alert("系统繁忙，请稍后重试")
                }
            });
        });

    } else {
        $("input[type=checkbox]").each(function(){
            $(this).removeAttr('checked');
            var pid=$("#pid").text();
            $.ajax({
                url:"/unSelectAllCity",
                data:{pid:pid},
                type:"post",
                success:function (data2) {
                    location.reload()
                    // alert("开通成功！")
                },
                error:function () {
                    // alert("系统繁忙，请稍后重试")
                }
            });
        });
    }
}

function onSelect(data) {
    console.log(data);
    // $.each($('input:checkbox:checked'),function(){
        var city=$(data).val();
        $.ajax({
                url:"/selectCity",
                data:{city:city},
                type:"post",
                success:function (data2) {
                    location.reload()
                    alert("开通成功！")
                },
                error:function () {
                    alert("系统繁忙，请稍后重试")
                }
            });
    // });

    // $.each($("input[name='checkbox']:not(:checked)")),function(){
    //     var city=$(this).val();
    //     $.ajax({
    //         url:"/unSelectCity",
    //         data:{city:city},
    //         type:"post",
    //         success:function (data) {
    //             // if(data.success){
    //             //     window.location="/manage/index";
    //             // }else{
    //             //     alert(data.msg);
    //             //     location.reload();
    //             // }
    //
    //         },
    //         error:function () {
    //         }
    //     });
    // }

}




