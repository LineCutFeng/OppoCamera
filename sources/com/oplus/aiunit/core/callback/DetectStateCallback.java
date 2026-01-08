package com.oplus.aiunit.core.callback;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.data.AIConfig;
import kotlin.Deprecated;
import kotlin.Metadata;

/* compiled from: DetectStateCallback.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\"\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\n\u001a\u00020\u0003H\u0017J\u001a\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0017J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\"\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/core/callback/DetectStateCallback;", "", "onAllDestroy", "", "detectName", "", "onAllFail", NotificationCompat.CATEGORY_ERROR, "", NotificationCompat.CATEGORY_MESSAGE, "onDestroy", "onFail", "onOneDestroy", "config", "Lcom/oplus/aiunit/core/data/AIConfig;", "onOneFail", "onStart", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface DetectStateCallback {
    void onAllDestroy(String str);

    void onAllFail(String str, int i, String str2);

    @Deprecated(message = "replace with onDestroy(detectName)")
    void onDestroy();

    @Deprecated(message = "replace with onFail(detectName, err, msg)")
    void onFail(int i, String str);

    void onOneDestroy(AIConfig aIConfig);

    void onOneFail(AIConfig aIConfig, int i, String str);

    void onStart();

    void onStart(AIConfig aIConfig);

    /* compiled from: DetectStateCallback.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        @Deprecated(message = "replace with onDestroy(detectName)")
        public static void onDestroy(DetectStateCallback detectStateCallback) {
        }

        public static void onStart(DetectStateCallback detectStateCallback) {
        }

        @Deprecated(message = "replace with onFail(detectName, err, msg)")
        public static void onFail(DetectStateCallback detectStateCallback, int i, String str) {
        }
    }
}
