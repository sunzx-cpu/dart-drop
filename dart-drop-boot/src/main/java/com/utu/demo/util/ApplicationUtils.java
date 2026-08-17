package com.utu.demo.util;

import org.apache.commons.codec.digest.DigestUtils;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/**
 * ApplicationUtils : 程序工具类，提供大量的便捷方法
 *
 * @author limingming
 * @since 2019-1-16 22:31
 */
public class ApplicationUtils {

    /**
     * 产生一个32个字符的UUID
     *
     * @return UUID
     */
    public static String getUUID() {
        return UUID.randomUUID().toString().replace("-", "").toUpperCase();
    }
    public static String get32UUID() {
        return UUID.randomUUID().toString().trim().replaceAll("-", "").toUpperCase();
    }

    /**
     * 队列比较
     * @param <T>
     * @param a
     * @param b
     * @return
     */
    public static <T extends Comparable<T>> boolean compareList(List<T> a, List<T> b) {
        if(a.size() != b.size())
            return false;
        Collections.sort(a);
        Collections.sort(b);
        for(int i=0;i<a.size();i++){
            if(!a.get(i).equals(b.get(i)))
                return false;
        }
        return true;
    }

    /**
     * 判断字符串是否为空
     * @param arr
     * @return
     */
    public static boolean isEmpty(String arr){
        if(!(null == arr || arr.length()==0)){
            return false;
        }
        return true;
    }

    /**
     * 判断字符串是否非空
     * @param arr
     * @return
     */
    public static boolean isNotEmpty(String arr){
        return !isEmpty(arr);
    }

    /**
     * 将字符串数组转化为字符串
     * @param array
     * @return
     */
    public static String convertString(String[] array){
        StringBuffer sb = new StringBuffer();
        if(array.length>0){
            for(String arr:array){
                if(isNotEmpty(arr)){
                    sb.append(arr).append(",");
                }
            }
        }
        if(sb.length()>0){
            sb = sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    /**
     * 1、查询条件中的关键词校验，对里面包含的 "%","_"进行转义，防止 sql 注入
     * 2、去除首尾的空格
     *
     * @param keyWord 需要过滤的字符串
     * @return 过滤完成后的新字符串
     */
    public static String validateKeyWord(String keyWord){
        if(isNotEmpty(keyWord)){
            keyWord = keyWord.replaceAll("%", "\\\\%").replaceAll("_", "\\\\_").trim();
        }
        return keyWord;
    }

    /**
      * @Description:判断集合是否为空
      * @author limingming
      */
    public static boolean CollectionIsEmpty(Collection collection){
        if (null == collection || collection.isEmpty()){
            return true;
        }
        return false;
    }

    /**
      * @Description:判断集合是否非空
      * @author limingming
      */
    public static boolean CollectionIsNotEmpty(Collection collection){
        return !CollectionIsEmpty(collection);
    }

    /**
      * @Description:判断map是否为空
      * @author limingming
      */
    public static boolean MapIsEmpty(Map map){
        if (null == map || map.isEmpty()){
            return true;
        }
        return false;
    }

    /**
      * @Description:判断map是否非空
      * @author limingming
      */
    public static boolean MapIsNotEmpty(Map map){
        return !MapIsEmpty(map);
    }

    /**
      * @Description:判断对象是否为空,String、List、Map、JavaBean 等对象
      * @author limingming
     * @return 布尔值
     */
    public static boolean ObjectIsEmpty(Object o){
        if (o instanceof Collection){       //集合，如List
            return CollectionIsEmpty((Collection) o);
        }else if (o instanceof String){     //字符串
            return isEmpty(o.toString());
        }else if (o instanceof Map){    //map
            return MapIsEmpty((Map) o);
        }else {     //对象，javabean
            if (null == o){
                return true;
            }
            return false;
        }
    }

    /**
      * @Description:判断对象是否非空
      * @author limingming
      */
    public static boolean ObjectIsNotEmpty(Object o){
        return !ObjectIsEmpty(o);
    }

    /**
      * @Description:清除特殊字符,下划线也过滤掉了
      * @author limingming
      */
    public static String dropSpecialWords(String   str)   throws PatternSyntaxException {
        if(null == str) return "";
        // 清除掉所有特殊字符
        //[`~!@#$^&*()\"=|{}':;',\\[\\].<>/?~！%@#￥……&*（）——|{}《》【】‘；：”“'。，、？]
        String regEx="[`~!@#$%^&*()=|{}':;',\\[\\].<>/?~！@#￥%……&*（）——|{}【】‘；：”“’。，、？]";
        Pattern p   =   Pattern.compile(regEx);
        Matcher m   =   p.matcher(str);
        return   m.replaceAll("").trim();
    }

    /**
     * sha256加密
     *
     * @param value 要加密的值
     * @return sha256加密后的值
     */
    public static String sha256Hex(String value) {
        return DigestUtils.sha256Hex(value);
    }

    /**
     * String集合转String
     * @param stringList
     * @return
     */
    public static String listToString(List<String> stringList) {
        if (stringList == null) {
            return null;
        }
        StringBuilder result = new StringBuilder();
        for (String string : stringList) {
            if (null != result && result.length() > 0) {
                result.append(",");
            }
            result.append(string);
        }
        return result.toString();
    }

    /**
     * 获取cookie中携带的token
     * @param request
     * @param cookieName
     * @return
     */
    public static String getCookie(HttpServletRequest request, String cookieName) {
        Cookie[] cookies = request.getCookies();
        String token = "";
        if(null == cookies || cookies.length == 0 ){
            return token;
        }
        for (Cookie cookie : cookies) {
            if (cookieName.equals(cookie.getName())) {
                token = cookie.getValue();
            }
        }
        return token;
    }

}
