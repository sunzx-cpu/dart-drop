package com.utu.demo.util;

import com.swetake.util.Qrcode;
import org.apache.http.entity.ContentType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;

public class QRCodeUtil {
    //加密： 文字->二维码
    public String encoderQRCode(String content,String imgPath,String imgType,int size) throws Exception{
        //代表内存中的一张图片
        BufferedImage bufferedImage=qRcodeCommon(content,imgType,size);
        File file=new File(imgPath);
        ImageIO.write(bufferedImage,imgType,file);
        OSSClientUtil ossClientUtil=new OSSClientUtil();
        FileInputStream fileInputStream = new FileInputStream(file);

        MultipartFile multipartFile = new MockMultipartFile("copy"+file.getName(),file.getName(), ContentType.APPLICATION_OCTET_STREAM.toString(),fileInputStream);

        String path=ossClientUtil.uploadImages((MultipartFile) multipartFile);



        return path;
    }

    /**
     * 生成一个BufferedImage
     * @return
     */
    public BufferedImage qRcodeCommon(String content,String imgType,int size) throws Exception{
        BufferedImage bufferedImage=null;
        Qrcode qrcodeHandler=new Qrcode();
        //设置二维码排错率：L M Q H
        qrcodeHandler.setQrcodeErrorCorrect('M');
        //设置二维码可存放的信息B基本都支持
        qrcodeHandler.setQrcodeEncodeMode('B');
        //设置尺寸1-40
        qrcodeHandler.setQrcodeVersion(size);
        byte[] contentBytes=content.getBytes();
        boolean[][]codeOut=qrcodeHandler.calQrcode(contentBytes);
        int imgSize=67+12*(size-1);
//        qrcodeHandler.se
        bufferedImage=new BufferedImage(imgSize,imgSize,BufferedImage.TYPE_INT_RGB);
        //创建2d画板
        Graphics2D graphics2D=bufferedImage.createGraphics();
        //背景色为白色
        graphics2D.setBackground(Color.white);
        //初始化
        graphics2D.clearRect(0,0,imgSize,imgSize);
        //设置二维码颜色
        graphics2D.setColor(Color.BLACK);
        int pixoff=2;
        for (int i=0;i<codeOut.length;i++){
            for (int j=0;j<codeOut.length;j++){
                if (codeOut[i][j]){
                    graphics2D.fillRect(j*3+pixoff,i*3+pixoff,3,3);
                }
            }
        }
        graphics2D.dispose();
        bufferedImage.flush();
        return bufferedImage;
    }
}
