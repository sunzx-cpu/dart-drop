function verificationCode() {
    var phone=$("#phone").val();
    $.ajax({
        url:"/getVerification",
        data:{phone:phone},
        type:"post",
        success:function (data) {
            console.log(data);
        },
        error:function () {
            alert("服务器连接失败");
        }
    });
}

function large() {
    $.openPhotoGallery($("#qrcode"));
}

function register() {
    var phone=$("#phone").val();
    var verificationCode=$("#verificationCode").val();
    var str=location.href;
    var num=str.indexOf("=")
    str=str.substr(num+1,6);
    $.ajax({
        url:"/QRCode/login",
        data:{phone:phone,authCode:verificationCode,userId:str},
        dataType : 'text',
        type:"post",
        success:function (data) {
            alert(data)
        },
        error:function () {
            alert("服务器连接失败");
        }
    });
}

function activity() {
    // window.location="http://192.168.0.105:8080/activityRole.html"
    window.location="http://biaodi.zecna.com/activityRole.html"
}




