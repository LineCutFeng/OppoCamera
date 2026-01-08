package com.oplus.aiunit.ocr.client;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.ocr.client.monitor.MonitorResult;
import com.oplus.aiunit.ocr.client.monitor.NetMonitor;
import com.oplus.aiunit.ocr.client.monitor.NetMonitorCallback;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.EventListener;

/* compiled from: RequestLoggingEventListenerFactory.kt */
/* loaded from: classes7.dex */
public final class RequestLoggingEventListenerFactory implements EventListener.Factory {
    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        return new NetMonitor(new NetMonitorCallback() { // from class: com.oplus.aiunit.ocr.client.RequestLoggingEventListenerFactory$create$1
            @Override // com.oplus.aiunit.ocr.client.monitor.NetMonitorCallback
            public void onError(Call call2, MonitorResult monitorResult, Exception exc) {
                Intrinsics.checkNotNullParameter(call2, NotificationCompat.CATEGORY_CALL);
                Intrinsics.checkNotNullParameter(monitorResult, "monitorResult");
                Intrinsics.checkNotNullParameter(exc, "ioe");
            }

            @Override // com.oplus.aiunit.ocr.client.monitor.NetMonitorCallback
            public void onSuccess(Call call2, MonitorResult monitorResult) {
                Intrinsics.checkNotNullParameter(call2, NotificationCompat.CATEGORY_CALL);
                Intrinsics.checkNotNullParameter(monitorResult, "monitorResult");
            }
        }, true);
    }
}
