/** 
 * 项目:agriMach 
 * 文件名:Conf.java 
 * 包名:com.zenchn.common.util 
 * 时间:2017年6月12日下午6:15:31  
 * 
*/  
  
package com.utu.demo.util;

/**
 * @说明 :所有常量字符存放在此类中，请备注描述清楚常量的含义及使用场景
 * @类名:Const
 * @时间:2019年1月24日 下午3:15:31
 * @version 1.0  
 * @备注       
 */
public interface Const {

  /**
   * R返回结果数据是0：成功
   */
  int code = 0;

  /**
   * 一级权限标识
   */
  Integer top_auth_level = 1;

  /**
   * 超管角色标识
   */
  String admin_role_sign = "admin";

  /**
   * 北京市ID
   */
  Integer bj_city_id = 1;

  /**
   * 车辆类型标识
   */
  //专车
  String zc_flag = "jfsz";
  //小面包车
  String xmbc_flag = "xmbc";
  //中面包车
  String zmbc_flag = "zmbc";
  //小货车
  String xhc_flag = "xhc";
  //中货车
  String zhc_flag = "zhc";
  //大货车
  String dhc_flag = "dhc";
  //打面包车
  String dmbc_flag = "dmbc";
  //快车
  String kc_flag = "kc";
  //顺风车
  String sfc_flag = "sfc";
}
  