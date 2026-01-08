package com.atlas.statistic.policy;

import com.atlas.statistic.StatisticConfig;
import com.atlas.statistic.bean.UploadCount;
import com.atlas.statistic.db.StatisticSQLiteDB;

/* loaded from: classes.dex */
public class UploadPolicyByRightNow extends AbstractUpLoadPolicy {
    public UploadPolicyByRightNow(StatisticConfig statisticConfig) {
        super(statisticConfig);
    }

    @Override // com.atlas.statistic.policy.AbstractUpLoadPolicy
    public UploadCount getUploadCount(String str) {
        UploadCount uploadCount = new UploadCount(0, 0);
        int eventsSize = StatisticSQLiteDB.getInstance(this.mStatisticConfig.getContext()).getEventsSize(str);
        if (eventsSize >= 200) {
            clearAllEvents();
        } else if (eventsSize >= 0) {
            uploadCount.setUploadAmount(eventsSize);
            uploadCount.setUploadSize(this.mStatisticConfig.getUploadSize());
        }
        return uploadCount;
    }
}
