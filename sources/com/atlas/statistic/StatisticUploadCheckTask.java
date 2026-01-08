package com.atlas.statistic;

import android.os.Build;
import android.text.TextUtils;
import com.atlas.statistic.bean.EventCheckMessage;
import com.atlas.statistic.bean.StatisticsEventBean;
import com.atlas.statistic.bean.StatisticsUploadBean;
import com.atlas.statistic.bean.StatisticsUploadEntity;
import com.atlas.statistic.bean.UploadCount;
import com.atlas.statistic.bean.UploadMessage;
import com.atlas.statistic.db.StatisticSQLiteDB;
import com.atlas.statistic.policy.AbstractUpLoadPolicy;
import com.atlas.statistic.policy.UploadPolicyByNum;
import com.atlas.statistic.policy.UploadPolicyByRightNow;
import com.atlas.statistic.policy.UploadPolicyByTimeSpan;
import com.oplus.aiunit.vision.yxh;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes.dex */
public class StatisticUploadCheckTask implements Runnable {
    private ConcurrentLinkedQueue<EventCheckMessage> eventCheckQueue;
    private boolean isChecking = false;
    private StatisticConfig mStatisticConfig;
    private ConcurrentLinkedQueue<UploadMessage> uploadQueue;

    public StatisticUploadCheckTask(StatisticConfig statisticConfig, ConcurrentLinkedQueue<EventCheckMessage> concurrentLinkedQueue, ConcurrentLinkedQueue<UploadMessage> concurrentLinkedQueue2) {
        this.eventCheckQueue = concurrentLinkedQueue;
        this.mStatisticConfig = statisticConfig;
        this.uploadQueue = concurrentLinkedQueue2;
    }

    private void addUploadMsg(String str, UploadCount uploadCount) {
        int i;
        int uploadAmount = uploadCount.getUploadAmount();
        int uploadSize = uploadCount.getUploadSize();
        if (uploadAmount > 0 && uploadSize > 0) {
            StringBuilder a2 = yxh.a("发送上报信息：label:", str, "---amount:");
            a2.append(uploadCount.getUploadAmount());
            a2.append("---size:");
            a2.append(uploadCount.getUploadSize());
            StatisticLog.Log(a2.toString());
            while (uploadAmount > 0) {
                if (uploadAmount / uploadSize > 0) {
                    i = uploadSize;
                } else {
                    i = uploadAmount;
                }
                uploadAmount -= i;
                StatisticSQLiteDB instance = StatisticSQLiteDB.getInstance(this.mStatisticConfig.getContext());
                List<StatisticsEventBean> events = instance.getEvents(str, i + "");
                StatisticSQLiteDB.getInstance(this.mStatisticConfig.getContext()).clearEvents(str, events.size());
                this.eventCheckQueue.add(new EventCheckMessage(3, str, events));
            }
        } else if (uploadAmount > 0) {
            StatisticLog.Log("addEventCheckQueue 异常---uploadAmount：" + uploadAmount + "---uploadSize:" + uploadSize);
        }
    }

    private void disPatchMessage(EventCheckMessage eventCheckMessage) {
        ArrayList arrayList;
        if (eventCheckMessage != null) {
            int type = eventCheckMessage.getType();
            if (type != 2) {
                if (type != 3) {
                    if (type != 4) {
                        StatisticLog.Log("检查:" + eventCheckMessage.getType());
                    } else if (!this.isChecking) {
                        this.isChecking = true;
                        String label = eventCheckMessage.getLabel();
                        addUploadMsg(label, new UploadPolicyByRightNow(this.mStatisticConfig).getUploadCount(label));
                        this.isChecking = false;
                    } else {
                        StatisticLog.Log("正在检查");
                    }
                } else if ((eventCheckMessage.getInfo() instanceof List) && (arrayList = (ArrayList) eventCheckMessage.getInfo()) != null) {
                    StatisticLog.Log("上传队列添加：" + arrayList.size());
                    this.uploadQueue.add(new UploadMessage(arrayList.size(), this.mStatisticConfig.getUploadUrl(eventCheckMessage.getLabel()), getRequestBody(arrayList)));
                    this.eventCheckQueue.notifyAll();
                    synchronized (this.uploadQueue) {
                        this.uploadQueue.notifyAll();
                    }
                }
            } else if (!this.isChecking) {
                this.isChecking = true;
                String label2 = eventCheckMessage.getLabel();
                addUploadMsg(label2, getUploadPolicy().getUploadCount(label2));
                this.eventCheckQueue.notifyAll();
                this.isChecking = false;
            } else {
                StatisticLog.Log("正在检查，稍后再试");
            }
        }
    }

    private List<String> getRequestBody(List<StatisticsEventBean> list) {
        StatisticsUploadBean statisticUploadBean = getStatisticUploadBean();
        StatisticsUploadEntity statisticsUploadEntity = new StatisticsUploadEntity();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            StatisticsEventBean statisticsEventBean = list.get(i);
            statisticUploadBean.setEventBean(statisticsEventBean);
            statisticUploadBean.setRegion(statisticsEventBean.getRegion());
            statisticUploadBean.setSsid("");
            statisticsUploadEntity.setEvent(statisticsEventBean.getSysid());
            statisticUploadBean.setSysid(StatisticUploadManager.getInstance().getAppId());
            statisticsUploadEntity.setTags(statisticUploadBean.toMap());
            statisticsUploadEntity.setTimestamp(statisticsEventBean.getClttime());
            String json = statisticsUploadEntity.toJson();
            StatisticLog.Log("埋点事件---label:" + statisticsEventBean.getLabel() + "---eventId:" + json);
            arrayList.add(json);
        }
        return arrayList;
    }

    private StatisticsUploadBean getStatisticUploadBean() {
        StatisticsUploadBean statisticsUploadBean = new StatisticsUploadBean();
        String macAddress = StatisticUtils.getMacAddress(this.mStatisticConfig.getContext());
        if (!TextUtils.isEmpty(macAddress)) {
            macAddress = StatisticUtils.getSHA256Str(macAddress);
        }
        String networkOperatorName = StatisticUtils.getNetworkOperatorName(this.mStatisticConfig.getContext());
        statisticsUploadBean.setModel(Build.MODEL);
        statisticsUploadBean.setCarrier(networkOperatorName);
        statisticsUploadBean.setRomver(StatisticUtils.getRomVersionCode() + "");
        statisticsUploadBean.setOsver(StatisticUtils.getPhoneOs(this.mStatisticConfig.getContext()) + "");
        statisticsUploadBean.setAndroidver(StatisticUtils.getAndroidVersion());
        statisticsUploadBean.setIp("");
        statisticsUploadBean.setUuid("");
        statisticsUploadBean.setOaid(this.mStatisticConfig.getOaid());
        statisticsUploadBean.setVaid("");
        statisticsUploadBean.setAaid("");
        statisticsUploadBean.setApid("");
        statisticsUploadBean.setMac(macAddress);
        statisticsUploadBean.setSsid("");
        statisticsUploadBean.setNet(StatisticUtils.getApnType(this.mStatisticConfig.getContext()) + "");
        statisticsUploadBean.setPkg(this.mStatisticConfig.getContext().getPackageName());
        statisticsUploadBean.setImei(this.mStatisticConfig.getUploadImei());
        if (this.mStatisticConfig.getUploadImei() != null) {
            statisticsUploadBean.setImei(StatisticUtils.getSHA256Str(this.mStatisticConfig.getUploadImei()));
        }
        return statisticsUploadBean;
    }

    public AbstractUpLoadPolicy getUploadPolicy() {
        int updateType = this.mStatisticConfig.getUpdateType();
        if (updateType == 1) {
            return new UploadPolicyByRightNow(this.mStatisticConfig);
        }
        if (updateType == 2) {
            return new UploadPolicyByTimeSpan(this.mStatisticConfig);
        }
        if (updateType != 3) {
            return new UploadPolicyByNum(this.mStatisticConfig);
        }
        return new UploadPolicyByNum(this.mStatisticConfig);
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            synchronized (this.eventCheckQueue) {
                try {
                    if (this.eventCheckQueue.isEmpty()) {
                        this.eventCheckQueue.wait();
                    } else {
                        EventCheckMessage poll = this.eventCheckQueue.poll();
                        if (poll != null) {
                            disPatchMessage(poll);
                        }
                        this.eventCheckQueue.notify();
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
