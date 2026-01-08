package com.heytap.addon.eventhub.sdk.aidl.proton.deepsleep;

import com.heytap.addon.deepthinker.sdk.aidl.proton.deepsleep.DeepSleepCluster;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public class TotalPredictResult {
    private com.coloros.deepthinker.sdk.aidl.proton.deepsleep.TotalPredictResult totalPredictResultQ;
    private com.oplus.deepthinker.sdk.aidl.proton.deepsleep.TotalPredictResult totalPredictResultR;

    public TotalPredictResult(com.oplus.deepthinker.sdk.aidl.proton.deepsleep.TotalPredictResult totalPredictResult) {
        this.totalPredictResultR = totalPredictResult;
    }

    public DeepSleepCluster getSleepCluster() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return new DeepSleepCluster(this.totalPredictResultR.getSleepCluster());
        }
        return new DeepSleepCluster(this.totalPredictResultQ.getSleepCluster());
    }

    public DeepSleepCluster getWakeCluster() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return new DeepSleepCluster(this.totalPredictResultR.getWakeCluster());
        }
        return new DeepSleepCluster(this.totalPredictResultQ.getWakeCluster());
    }

    public TotalPredictResult(com.coloros.deepthinker.sdk.aidl.proton.deepsleep.TotalPredictResult totalPredictResult) {
        this.totalPredictResultQ = totalPredictResult;
    }
}
