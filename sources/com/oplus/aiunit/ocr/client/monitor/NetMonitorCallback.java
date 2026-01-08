package com.oplus.aiunit.ocr.client.monitor;

import okhttp3.Call;

/* compiled from: NetMonitorCallback.kt */
/* loaded from: classes7.dex */
public interface NetMonitorCallback {
    void onError(Call call, MonitorResult monitorResult, Exception exc);

    void onSuccess(Call call, MonitorResult monitorResult);
}
