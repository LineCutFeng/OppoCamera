package com.atlas.statistic.policy;

import com.atlas.statistic.StatisticConfig;
import com.atlas.statistic.StatisticLog;
import com.atlas.statistic.bean.UploadCount;
import com.atlas.statistic.db.StatisticSQLiteDB;
import com.oplus.aiunit.vision.gq;

/* loaded from: classes.dex */
public class UploadPolicyByTimeSpan extends AbstractUpLoadPolicy {
    public UploadPolicyByTimeSpan(StatisticConfig statisticConfig) {
        super(statisticConfig);
    }

    @Override // com.atlas.statistic.policy.AbstractUpLoadPolicy
    public UploadCount getUploadCount(String str) {
        UploadCount uploadCount = new UploadCount(0, 0);
        long olderEventTime = StatisticSQLiteDB.getInstance(this.mStatisticConfig.getContext()).getOlderEventTime(str);
        long currentTimeMillis = System.currentTimeMillis() - olderEventTime;
        StringBuilder a2 = gq.a("addEvent----olderEventTime:", olderEventTime, "---timeSpan:");
        a2.append(currentTimeMillis);
        StatisticLog.Log(a2.toString());
        if (currentTimeMillis >= ((long) this.mStatisticConfig.getTimeSpan())) {
            int eventsSize = StatisticSQLiteDB.getInstance(this.mStatisticConfig.getContext()).getEventsSize(str);
            if (eventsSize >= 200) {
                clearAllEvents();
            }
            uploadCount.setUploadAmount(eventsSize);
            uploadCount.setUploadSize(this.mStatisticConfig.getUploadSize());
        }
        return uploadCount;
    }
}
