package com.oplus.aiunit.core.callback;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.callback.DetectStateCallback;
import kotlin.Deprecated;
import kotlin.Metadata;

/* compiled from: AICallback.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/core/callback/AICallback;", "Lcom/oplus/aiunit/core/callback/ConnectionCallback;", "Lcom/oplus/aiunit/core/callback/DetectStateCallback;", "onServiceConnect", "", "onServiceConnectFailed", NotificationCompat.CATEGORY_ERROR, "", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface AICallback extends ConnectionCallback, DetectStateCallback {
    @Override // com.oplus.aiunit.core.callback.ConnectionCallback
    void onServiceConnect();

    @Override // com.oplus.aiunit.core.callback.ConnectionCallback
    void onServiceConnectFailed(int i);

    /* compiled from: AICallback.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        @Deprecated(message = "replace with onDestroy(detectName)")
        public static void onDestroy(AICallback aICallback) {
            DetectStateCallback.DefaultImpls.onDestroy(aICallback);
        }

        @Deprecated(message = "replace with onFail(detectName, err, msg)")
        public static void onFail(AICallback aICallback, int i, String str) {
            DetectStateCallback.DefaultImpls.onFail(aICallback, i, str);
        }

        public static void onStart(AICallback aICallback) {
            DetectStateCallback.DefaultImpls.onStart(aICallback);
        }

        public static void onServiceConnect(AICallback aICallback) {
        }

        public static void onServiceConnectFailed(AICallback aICallback, int i) {
        }
    }
}
