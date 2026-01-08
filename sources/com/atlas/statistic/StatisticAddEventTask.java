package com.atlas.statistic;

import android.content.Context;
import com.atlas.statistic.bean.EventCheckMessage;
import com.atlas.statistic.bean.StatisticsEventBean;
import com.atlas.statistic.db.StatisticSQLiteDB;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes.dex */
public class StatisticAddEventTask implements Runnable {
    private ConcurrentLinkedQueue<EventCheckMessage> checkQueue;
    private Context mContext;
    private StatisticsEventBean mStatisticsEventBean;

    public StatisticAddEventTask(Context context, StatisticsEventBean statisticsEventBean, ConcurrentLinkedQueue<EventCheckMessage> concurrentLinkedQueue) {
        this.checkQueue = concurrentLinkedQueue;
        this.mContext = context;
        this.mStatisticsEventBean = statisticsEventBean;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.checkQueue) {
            try {
                StatisticSQLiteDB.getInstance(this.mContext).addEvent(this.mStatisticsEventBean);
                this.checkQueue.add(new EventCheckMessage(2, this.mStatisticsEventBean.getLabel()));
                this.checkQueue.notify();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
