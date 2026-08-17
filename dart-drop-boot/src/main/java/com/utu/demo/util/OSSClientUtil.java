package com.utu.demo.util;

import cn.jiguang.common.utils.StringUtils;
import com.aliyun.oss.OSSClient;
import com.aliyun.oss.model.ObjectMetadata;
import com.aliyun.oss.model.PutObjectResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.net.URL;
import java.util.Date;
import java.util.Random;


/**
 * 阿里云 OSS文件类
 *
 * @author lingchengshu
 */
public class OSSClientUtil {

        Logger log = LoggerFactory.getLogger(OSSClientUtil.class);
        // endpoint以杭州为例，其它region请按实际情况填写
        private String endpoint = "http://oss-cn-beijing.aliyuncs.com";
        // accessKey
        private String accessKeyId = "";
        private String accessKeySecret = "";
        // 空间
        private String bucketName = "biaodi";
        // 文件存储目录
        // private String filedir = "data/";

        private OSSClient ossClient;

        public OSSClientUtil() {
            ossClient = new OSSClient(endpoint, accessKeyId, accessKeySecret);
        }

        /**
         * 初始化
         */
        public void init() {
            ossClient = new OSSClient(endpoint, accessKeyId, accessKeySecret);
        }

        /**
         * 销毁
         */
        // public void destory() {
        // ossClient.shutdown();
        // }

        /**
         * 根据key删除OSS服务器上的文件
         *
         *            模拟文件夹名 如"qj_nanjing/"
         * @param key
         *            Bucket下的文件的路径名+文件名 如："upload/cake.jpg"
         */
        public void deleteFile(String key) {
            ossClient.deleteObject(bucketName, key);
            log.info("删除" + bucketName + "下的文件" + key + "成功");
        }

        /**
         * 上传图片
         *
         * @param url
         * @throws Exception
         */
        public void uploadImg2Oss(String url, String filedir) throws Exception {
            File fileOnServer = new File(url);
            FileInputStream fin;
            try {
                fin = new FileInputStream(fileOnServer);
                String[] split = url.split("/");
                this.uploadFile2OSS(fin, split[split.length - 1], filedir);
            } catch (FileNotFoundException e) {
                throw new Exception("图片上传失败");
            }
        }

        public String uploadImg2Oss(MultipartFile file, String filedir, String name) throws Exception {

            // String originalFilename = file.getOriginalFilename();
            // String substring =
            // originalFilename.substring(originalFilename.lastIndexOf(".")).toLowerCase();
            Random random = new Random();
            // String name = random.nextInt(10000) + System.currentTimeMillis() +
            // substring;
            try {
                InputStream inputStream = file.getInputStream();
                this.uploadFile2OSS(inputStream, name, filedir);
                return name;
            } catch (Exception e) {
                throw new Exception("图片上传失败");
            }
        }

        /**
         * 获得图片路径
         *
         * @param fileUrl
         * @return
         */
        public String getImgUrl(String fileUrl, String filedir) {
            if (!StringUtils.isEmpty(fileUrl)) {
                String[] split = fileUrl.split("/");
                return this.getUrl(filedir + split[split.length - 1]);
            }
            return null;
        }

        /**
         * 上传到OSS服务器 如果同名文件会覆盖服务器上的
         *
         * @param instream
         *            文件流
         * @param fileName
         *            文件名称 包括后缀名
         * @return 出错返回"" ,唯一MD5数字签名
         */
        public  String uploadFile2OSS(InputStream instream, String fileName, String filedir) throws Exception{
            String ret = "";
            try {
                // 创建上传Object的Metadata
                ObjectMetadata objectMetadata = new ObjectMetadata();
                objectMetadata.setContentLength(instream.available());
                objectMetadata.setCacheControl("no-cache");
                objectMetadata.setHeader("Pragma", "no-cache");
                objectMetadata.setContentType(getcontentType(fileName.substring(fileName.lastIndexOf("."))));
                objectMetadata.setContentDisposition("inline;filename=" + fileName);
                // 上传文件
                PutObjectResult putResult = ossClient.putObject(bucketName, filedir + fileName, instream, objectMetadata);
                ret = putResult.getETag();

            }catch (IOException e) {
                log.error(e.getMessage(), e);
                //黄
                throw new Exception("图片上传失败");

            }finally {
                try {
                    if (instream != null) {
                        instream.close();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return ret;
        }

        /**
         * Description: 判断OSS服务文件上传时文件的contentType
         *
         * @param FilenameExtension
         *            文件后缀
         * @return String
         */
        public static String getcontentType(String FilenameExtension) {
            if (FilenameExtension.equalsIgnoreCase(".bmp")) {
                return "image/bmp";
            }
            if (FilenameExtension.equalsIgnoreCase(".gif")) {
                return "image/gif";
            }
            if (FilenameExtension.equalsIgnoreCase(".jpeg") || FilenameExtension.equalsIgnoreCase(".jpg")
                    || FilenameExtension.equalsIgnoreCase(".png")) {
                return "image/jpeg";
            }
            if (FilenameExtension.equalsIgnoreCase(".html")) {
                return "text/html";
            }
            if (FilenameExtension.equalsIgnoreCase(".txt")) {
                return "text/plain";
            }
            if (FilenameExtension.equalsIgnoreCase(".vsd")) {
                return "application/vnd.visio";
            }
            if (FilenameExtension.equalsIgnoreCase(".pptx") || FilenameExtension.equalsIgnoreCase(".ppt")) {
                return "application/vnd.ms-powerpoint";
            }
            if (FilenameExtension.equalsIgnoreCase(".docx") || FilenameExtension.equalsIgnoreCase(".doc")) {
                return "application/msword";
            }
            if (FilenameExtension.equalsIgnoreCase(".xml")) {
                return "text/xml";
            }
            return "image/jpeg";
        }

        /**
         * 获得url链接
         *
         * @param key
         * @return
         */
        public String getUrl(String key) {
            // 设置URL过期时间为10年 3600l* 1000*24*365*10
            Date expiration = new Date(new Date().getTime() + 3600l * 1000 * 24 * 365 * 10);
            // 生成URL
            URL url = ossClient.generatePresignedUrl(bucketName, key, expiration);
            if (url != null) {
                return url.toString();
            }
            return null;
        }


    public  String uploadImages(MultipartFile filedata) throws Exception {
        String imgUrl="";
        String path = "image/bdsy/";
        if (filedata != null && !filedata.isEmpty()) {
            // 获取图片的文件名
            String fileName = filedata.getOriginalFilename();
            // 获取图片的扩展名
            String extensionName = fileName.substring(fileName.lastIndexOf(".") + 1);
            // 新的图片文件名 =随机数+获取时间戳+"."图片扩展名
            String newsFileName = (int) (Math.random() * 1000) + String.valueOf(System.currentTimeMillis())
                    + "." + extensionName;


            imgUrl =this.uploadImg2Oss(filedata, path, newsFileName);


        }
        return imgUrl;
    }

}
