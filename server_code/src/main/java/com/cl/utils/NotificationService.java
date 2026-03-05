package com.cl.utils;

import com.cl.entity.JiuzhentongzhiEntity;
import com.cl.entity.TongzhisongjiluEntity;
import com.cl.entity.YishengyuyueEntity;
import com.cl.service.JiuzhentongzhiService;
import com.cl.service.TongzhisongjiluService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

@Component
public class NotificationService {

    @Autowired
    private JiuzhentongzhiService jiuzhentongzhiService;

    @Autowired
    private TongzhisongjiluService tongzhisongjiluService;

    public void createAndSendNotifications(YishengyuyueEntity yuyue) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
            String tongzhiNo = "TZ" + sdf.format(new Date()) + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            
            JiuzhentongzhiEntity tongzhi = new JiuzhentongzhiEntity();
            tongzhi.setTongzhibianhao(tongzhiNo);
            tongzhi.setYishengzhanghao(yuyue.getYishengzhanghao());
            tongzhi.setDianhua(yuyue.getDianhua());
            tongzhi.setJiuzhenshijian(yuyue.getYuyueshijian());
            tongzhi.setTongzhishijian(new Date());
            tongzhi.setZhanghao(yuyue.getZhanghao());
            tongzhi.setShouji(yuyue.getShouji());
            tongzhi.setTongzhibeizhu("预约成功提醒：您已预约了就诊时间为" + 
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(yuyue.getYuyueshijian()) + 
                "，请准时就诊！");
            tongzhi.setAddtime(new Date());
            
            jiuzhentongzhiService.insert(tongzhi);

            createSendRecord(tongzhi, yuyue, "预约成功提醒", "发送成功");

            createReminderNotifications(yuyue, "就诊前1天提醒", tongzhiNo + "-1");
            createReminderNotifications(yuyue, "就诊前2小时提醒", tongzhiNo + "-2");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void createReminderNotifications(YishengyuyueEntity yuyue, String remark, String tongzhiNo) {
        try {
            JiuzhentongzhiEntity tongzhi = new JiuzhentongzhiEntity();
            tongzhi.setTongzhibianhao(tongzhiNo);
            tongzhi.setYishengzhanghao(yuyue.getYishengzhanghao());
            tongzhi.setDianhua(yuyue.getDianhua());
            tongzhi.setJiuzhenshijian(yuyue.getYuyueshijian());
            tongzhi.setTongzhishijian(new Date());
            tongzhi.setZhanghao(yuyue.getZhanghao());
            tongzhi.setShouji(yuyue.getShouji());
            tongzhi.setTongzhibeizhu(remark + "：您预约的就诊时间为" + 
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(yuyue.getYuyueshijian()) + 
                "，请准时就诊！");
            tongzhi.setAddtime(new Date());
            
            jiuzhentongzhiService.insert(tongzhi);
            
            createSendRecord(tongzhi, yuyue, remark, "发送成功");
        } catch (Exception e) {
            e.printStackTrace();
            try {
                createSendRecord(tongzhi, yuyue, remark, "发送失败：" + e.getMessage());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    private void createSendRecord(JiuzhentongzhiEntity tongzhi, YishengyuyueEntity yuyue, String content, String status) {
        TongzhisongjiluEntity record = new TongzhisongjiluEntity();
        record.setTongzhibianhao(tongzhi.getTongzhibianhao());
        record.setZhanghao(yuyue.getZhanghao());
        record.setShouji(yuyue.getShouji());
        record.setYishengzhanghao(yuyue.getYishengzhanghao());
        record.setSongjizhuangtai(status);
        record.setChongshicishu(0);
        record.setSongjineirong(content);
        if ("发送成功".equals(status)) {
            record.setSongjishijian(new Date());
        } else {
            record.setCuowuxinxi(status);
        }
        record.setAddtime(new Date());
        tongzhisongjiluService.insert(record);
    }
}
