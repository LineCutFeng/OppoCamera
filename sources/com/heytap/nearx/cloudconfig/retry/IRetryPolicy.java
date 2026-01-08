package com.heytap.nearx.cloudconfig.retry;

import android.content.Context;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: IRetryPolicy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH&J\b\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&¨\u0006\u0011"}, d2 = {"Lcom/heytap/nearx/cloudconfig/retry/IRetryPolicy;", "", "attach", "", "cloudConfigCtrl", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "context", "Landroid/content/Context;", "map", "", "", "getRetryTime", "", "onCheckUpdateFailed", TriggerEvent.NOTIFICATION_TAG, "onNetChanged", "onRetrySuccess", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public interface IRetryPolicy {
    void attach(CloudConfigCtrl cloudConfigCtrl, Context context, Map<String, String> map);

    long getRetryTime();

    void onCheckUpdateFailed(String str);

    void onNetChanged();

    void onRetrySuccess();
}
