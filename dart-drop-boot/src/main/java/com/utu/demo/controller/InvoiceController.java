package com.utu.demo.controller;

import com.utu.demo.domain.*;
import com.utu.demo.repository.AdministratorRepository;
import com.utu.demo.repository.OrderRepository;
import com.utu.demo.service.InvoiceService;
import com.utu.demo.service.OrderService;
import com.utu.demo.service.PushService;
import com.utu.demo.service.UserService;
import com.utu.demo.util.JsonResult;
import com.utu.demo.util.jpush.api.schedule.model.JpushClientUtil;
import org.apache.http.HttpRequest;
import org.apache.http.util.TextUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class InvoiceController {
    @Autowired
    private InvoiceService invoiceService;
    @Autowired
    private UserService userService;
    @Autowired
    private OrderService orderService;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private AdministratorRepository administratorRepository;
    @Autowired
    private PushService pushService;
    private final static Logger logger = LoggerFactory.getLogger(InvoiceController.class);

    @PostMapping("/invoice/saveInvoice")
    public JsonResult saveInvoice(@RequestBody Invoice invoice){
        if(TextUtils.isEmpty(invoice.getInvoiceTitle())||TextUtils.isEmpty(invoice.getInvoiceContent())||invoice.getInvoiceValue()==null||
                TextUtils.isEmpty(invoice.getEmail())){
            return JsonResult.fail("请完善发票信息");
        }
        User user=userService.findUserByUserId(invoice.getUserId());
        if(user==null){
            return JsonResult.fail("没有此用户");
        }
        Invoice newInvoice;
        try {

            for(String orderNo:invoice.getIdList()){

                Order order=orderService.findOrderByOrderNo(orderNo);
                if(order==null){
                    return JsonResult.result("查无此单");
                }
            }
            User tempUser=new User();
            tempUser.setUserId(invoice.getUserId());
            invoice.setUser(tempUser);
            invoice.setCreateDate(new Date());
            invoice.setInvoiceState(0);
            newInvoice=invoiceService.saveInvoice(invoice);

            for(String orderNo:invoice.getIdList()){
                Order order=orderService.findOrderByOrderNo(orderNo);
                Invoice tempInvoice=new Invoice();
                tempInvoice.setInvoiceId(newInvoice.getInvoiceId());
                order.setInvoice(tempInvoice);
                order.setIsBill(true);

                orderRepository.save(order);
            }


         }catch (Exception e){
            logger.error("填写发票信息异常"+e);
            return JsonResult.fail("系统繁忙，请稍后再试");
        }
        Map<String,Object> map=new HashMap<>();
        map.put("invoiceId",newInvoice.getInvoiceId());
        try{
            JpushClientUtil.sendToRegistrationId(user.getRegistrationId(), "开发票请求提交成功！", "通知", "通知", "1");
//            JpushClientUtil.sendToRegistrationId(user.getRegistrationId(), "", "镖滴速运", "开发票请求提交成功！", "1");
            Push push=new Push();
            push.setUserId(user.getUserId());
            push.setPushContent("开发票请求提交成功");
            push.setPushUserType(0);
            push.setPushType(0);
            push.setPushStatus(0);
            push.setCreateTime(new Date());
            pushService.save(push);
        }catch (Exception e){
            logger.error("推送异常"+e);
            return JsonResult.result("提交成功！",map);
        }
        return JsonResult.result("提交成功！",map);
    }

    /**
     * 获取用户发票
     * 参数是page  size
     */
    @RequestMapping("/invoice")
    public ModelAndView findAllDriver(@RequestParam(value = "pageNumber", required = false)String pageNumber, @RequestParam(value = "invoiceState", required = false) String invoiceState,
                                      String name,HttpRequest httpRequest){
        logger.info("name={}",name);
        Administrator administrator = administratorRepository.findByAdminName(name);
        Integer size=10;
        Integer pageNum;
        if(pageNumber==null){
            pageNum=0;

        }else{
            pageNum=Integer.parseInt(pageNumber);
        }
        ModelAndView modelAndView=new ModelAndView("invoice");
        modelAndView.addObject("adminInfo",administrator);
        Sort sort = new Sort(Sort.Direction.DESC,"createDate"); //创建时间降序排序
        Pageable pageable = PageRequest.of(pageNum,size,sort);
        Page<Invoice> invoices;

        try {
            if(invoiceState!=null){
                Integer pinvoiceState=Integer.parseInt(invoiceState);
                List<Invoice> allInvoice=invoiceService.findByInvoiceState(pinvoiceState);
                invoices=invoiceService.findAllByInvoiceState(pageable,pinvoiceState);
                modelAndView.addObject("invoices",invoices);
                modelAndView.addObject("invoiceState",invoiceState);
                int count=allInvoice.size()/10;
                if(allInvoice.size()%10>0){
                    count++;
                }
                modelAndView.addObject("count","共"+count+"页");
                //当前页
                modelAndView.addObject("page",pageable.getPageNumber()+1);
                List<Integer>pageNums=new ArrayList<>();
                for(int i=1;i<=count;i++){
                    pageNums.add(i);
                }
                modelAndView.addObject("pageNums",pageNums);
            }else{
                List<Invoice> invoiceList=invoiceService.findAll();
                invoices=invoiceService.findAll(pageable);
                modelAndView.addObject("invoices",invoices);
                int count=invoiceList.size()/10;
                if(invoiceList.size()%10>0){
                    count++;
                }
                modelAndView.addObject("count","共"+count+"页");
                //当前页
                modelAndView.addObject("page",pageable.getPageNumber()+1);
                List<Integer>pageNums=new ArrayList<>();
                for(int i=1;i<=count;i++){
                    pageNums.add(i);
                }
                modelAndView.addObject("pageNums",pageNums);
            }
        }catch (Exception e){
            logger.error("查询异常"+e);
            return modelAndView;
        }

        return modelAndView;
    }

    /**
     * 发票已完成
     */
    @RequestMapping("/invoice/updateInvoiceState")
    public JsonResult updateDriverState(Integer invoiceId,Integer invoiceState){
        Invoice invoice;
        Invoice newInvoice;
        try {
            if (invoiceState==1){
                List<Order> orders=orderRepository.findAllByInvoice_InvoiceId(invoiceId);
                for(Order order:orders){
                    order.setIsBill(true);
                    orderRepository.save(order);
                }
            }

            if (invoiceState==2){
                List<Order> orders=orderRepository.findAllByInvoice_InvoiceId(invoiceId);
                for(Order order:orders){
                    order.setIsBill(false);
                    orderRepository.save(order);
                }
            }
            invoice=invoiceService.findByInvoiceId(invoiceId);
            invoice.setInvoiceState(invoiceState);
            invoice.setLastDate(new Date());
            newInvoice=invoiceService.saveInvoice(invoice);
            try{
                if(invoiceState==1){
                    JpushClientUtil.sendToRegistrationId(invoice.getUser().getRegistrationId(), "开发票成功！", "通知", "通知", "1");
                    Push push=new Push();
                    push.setUserId(invoice.getUser().getUserId());
                    push.setPushContent("开发票成功!");
                    push.setCreateTime(new Date());
                    push.setPushUserType(0);
                    push.setPushType(0);
                    push.setPushStatus(0);
                    pushService.save(push);
                }else if(invoiceState==2){
                    JpushClientUtil.sendToRegistrationId(invoice.getUser().getRegistrationId(), "您的开发票请求被驳回！", "通知", "通知", "1");

                    Push push=new Push();
                    push.setUserId(invoice.getUser().getUserId());
                    push.setPushContent("您的开发票请求被驳回!");
                    push.setCreateTime(new Date());
                    push.setPushUserType(0);
                    push.setPushType(0);
                    push.setPushStatus(0);
                    pushService.save(push);
                }
            }catch (Exception e){
                logger.error("推送失败"+e);
            }
        }catch (Exception e){
            logger.error("修改发票状态异常"+e);
            return JsonResult.fail("系统繁忙，请稍后再试");
        }
        return  JsonResult.result(newInvoice);
    }


    /**
     * 根据id获取详情
     */
    @RequestMapping("/invoice/findInvoiceByInvoiceId")
    public Invoice findInvoiceByInvoiceId(Integer invoiceId){
        Invoice invoice;
        try {
            invoice=invoiceService.findByInvoiceId(invoiceId);
        }catch (Exception e){
            logger.error("获取发票详情失败"+e);
            return null;
        }
        return invoice;
    }

//    @RequestMapping("/invoice/selectOrderList")
//    public JsonResult selectOrderList(Integer userId,Integer pageNum,Integer size){
//        Byte orderStatus=1;
//        Page<Order> orderList=orderService.findOrderList(pageNum,size,userId,orderStatus);
//        List list=new ArrayList();
//        String month="";
//        String year="";
//        int count=0;
//        List newlist=new ArrayList();
//        for(Order order:orderList){
//            Map<String,Object>newMap=new HashMap<>();
//            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
//            Map<String,Object> map=new HashMap<>();
//            map.put("sendAddress",order.getSendAddress());
//            map.put("recipientAddress",order.getRecipientAddress());
//            map.put("orderMoney",order.getOrderMoney());
//            map.put("completeTime",order.getCompleteTime());
//            String orderYear=dateFormat.format(order.getCompleteTime()).substring(0,4);
//            String orderMonth=dateFormat.format(order.getCompleteTime()).substring(5,7);
//            if(newlist.size()==0){
//                list.add(map);
//                newMap.put("month",orderMonth);
//                newMap.put("orders",list);
//                newlist.add(newMap);
//                month=orderMonth;
//                year=orderYear;
//            }else{
//                if(year.equals(orderYear)&&month.equals(orderMonth)){
//                    list.add(map);
//                    month=orderMonth;
//                    year=orderYear;
//                }else{
//                    newMap.put("orders",list);
//                    newlist.add(newMap);
//                    list.clear();
//                    list.add(map);
//                    newMap.put("month",orderMonth);
//                    month=orderMonth;
//                    year=orderYear;
//                }
//            }
////            list.add(year);
////            list.add(month);
//        count++;
//        }
//        return JsonResult.result(newlist);
//    }

}
