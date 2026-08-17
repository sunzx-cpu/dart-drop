//package com.utu.demo.util;
//
//import com.utu.demo.controller.ManageController;
//import com.utu.demo.domain.Driver;
//import com.utu.demo.domain.TempOrder;
//import com.utu.demo.repository.DriverRepository;
//import com.utu.demo.repository.OrderRepository;
//import com.utu.demo.repository.TempOrderRepository;
//import com.utu.demo.util.jpush.api.schedule.model.JpushClientUtil;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.scheduling.annotation.SchedulingConfigurer;
//import org.springframework.scheduling.config.ScheduledTaskRegistrar;
//import org.springframework.scheduling.support.CronTrigger;
//import org.springframework.stereotype.Service;
//
//import java.text.SimpleDateFormat;
//import java.util.Date;
//import java.util.List;
//import java.util.Random;
//
//@Service
//public class ScheduledForDynamicCron implements SchedulingConfigurer {
//    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
//
//    private static final String DEFAULT_CRON = "0 0 23 * * ?";
//    private String cron = DEFAULT_CRON;
//
//    @Override
//    public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
//        taskRegistrar.addTriggerTask(() -> {
//            // 定时任务的业务逻辑
//            System.out.println("动态修改定时任务cron参数，当前时间：" + dateFormat.format(new Date()));
//            // 定时任务的业务逻辑
////            Random random = new Random();
////            int r = random.nextInt(1000);
////            TempOrder tempOrder=tempOrderRepository.findOneByRandom(r,1);
////            List<Driver> driverList=driverRepository.findByDriverStateAndCity(1,"杭州市");
////            for(Driver driver:driverList){
////               JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), tempOrder.getSendAddress()+"-"+tempOrder.getRecipientAddress()+"  预约"+tempOrder.getDriverOrderMoney()+"元。快来抢单啦！", "通知", "通知", "2");
////            }
////            ManageController manageController=new ManageController();
////            manageController.updateDynamicScheduledTask();manageController
//
//        }, (triggerContext) -> {
//            // 定时任务触发，可修改定时任务的执行周期
//            CronTrigger trigger = new CronTrigger(cron);
//            Date nextExecDate = trigger.nextExecutionTime(triggerContext);
//            return nextExecDate;
//        });
//    }
//
////    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");
////
////    private static final String DEFAULT_CRON = "0 */5 * * * ?";
////    private String cron = DEFAULT_CRON;
////    @Autowired
////    TempOrderRepository tempOrderRepository;
////    @Autowired
////    DriverRepository driverRepository;
////    @Override
////    public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
////        taskRegistrar.addTriggerTask(() -> {
////            System.out.println("调用！！！！！！！！！！！！！！！！！！！！！！！！！！！！！！！！！！");
////            // 定时任务的业务逻辑
//////            Random random = new Random();
//////            int r = random.nextInt(1000);
//////            TempOrder tempOrder=tempOrderRepository.findOneByRandom(r,1);
//////            List<Driver> driverList=driverRepository.findByDriverStateAndCity(1,"杭州市");
//////            for(Driver driver:driverList){
//////               JpushClientUtil.sendToRegistrationId(driver.getUser().getRegistrationId(), tempOrder.getSendAddress()+"-"+tempOrder.getRecipientAddress()+"  预约"+tempOrder.getDriverOrderMoney()+"元。快来抢单啦！", "通知", "通知", "2");
//////            }
//////            ManageController manageController=new ManageController();
//////            manageController.updateDynamicScheduledTask();
////        }, (triggerContext) -> {
////            // 定时任务触发，可修改定时任务的执行周期
////            CronTrigger trigger = new CronTrigger(cron);
////            Date nextExecDate = trigger.nextExecutionTime(triggerContext);
////            return nextExecDate;
////        });
////
////    }
//    public void setCron(String cron) {
//        System.out.println("当前cron="+this.cron+"->将被改变为："+cron);
////        this.cron="0 */1 * * * ?";
////        System.out.println(this.cron);
//        this.cron = cron;
//    }
//}
