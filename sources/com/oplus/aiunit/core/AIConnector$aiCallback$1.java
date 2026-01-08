package com.oplus.aiunit.core;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.callback.AICallback;
import com.oplus.aiunit.core.data.AIConfig;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.xr4;
import java.util.concurrent.CountDownLatch;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIConnector.kt */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\"\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016J\"\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0003H\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\u0012"}, d2 = {"com/oplus/aiunit/core/AIConnector$aiCallback$1", "Lcom/oplus/aiunit/core/callback/AICallback;", "onAllDestroy", "", "detectName", "", "onAllFail", NotificationCompat.CATEGORY_ERROR, "", NotificationCompat.CATEGORY_MESSAGE, "onOneDestroy", "config", "Lcom/oplus/aiunit/core/data/AIConfig;", "onOneFail", "onServiceConnect", "onServiceConnectFailed", "onServiceDisconnect", "onStart", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIConnector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIConnector.kt\ncom/oplus/aiunit/core/AIConnector$aiCallback$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,350:1\n1855#2,2:351\n1855#2,2:353\n1855#2,2:355\n1855#2,2:357\n1855#2,2:359\n1855#2,2:361\n1855#2,2:363\n1855#2,2:365\n1855#2,2:367\n*S KotlinDebug\n*F\n+ 1 AIConnector.kt\ncom/oplus/aiunit/core/AIConnector$aiCallback$1\n*L\n67#1:351,2\n77#1:353,2\n88#1:355,2\n94#1:357,2\n100#1:359,2\n105#1:361,2\n111#1:363,2\n116#1:365,2\n122#1:367,2\n*E\n"})
/* loaded from: classes6.dex */
public final class AIConnector$aiCallback$1 implements AICallback {
    final /* synthetic */ AIConnector<I, O> this$0;

    public AIConnector$aiCallback$1(AIConnector<I, O> aIConnector) {
        this.this$0 = aIConnector;
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    public void onAllDestroy(String str) {
        Intrinsics.checkNotNullParameter(str, "detectName");
        String tag = this.this$0.getTAG();
        AILog.w(tag, "onAllDestroy: detectName = " + str);
        this.this$0.isStarted.set(false);
        for (AICallback aICallback : this.this$0.callbackList) {
            aICallback.onAllDestroy(str);
        }
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    public void onAllFail(String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(str, "detectName");
        String tag = this.this$0.getTAG();
        StringBuilder b = xr4.b("onAllFail: detectName = ", str, ", err = ", i, ", msg = ");
        b.append(str2);
        AILog.e(tag, b.toString());
        this.this$0.isStarted.set(false);
        for (AICallback aICallback : this.this$0.callbackList) {
            aICallback.onAllFail(str, i, str2);
        }
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    @Deprecated(message = "replace with onDestroy(detectName)")
    public void onDestroy() {
        AICallback.DefaultImpls.onDestroy(this);
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    @Deprecated(message = "replace with onFail(detectName, err, msg)")
    public void onFail(int i, String str) {
        AICallback.DefaultImpls.onFail(this, i, str);
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    public void onOneDestroy(AIConfig aIConfig) {
        Intrinsics.checkNotNullParameter(aIConfig, "config");
        String tag = this.this$0.getTAG();
        AILog.w(tag, "onOneDestroy: config = " + aIConfig);
        for (AICallback aICallback : this.this$0.callbackList) {
            aICallback.onOneDestroy(aIConfig);
        }
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    public void onOneFail(AIConfig aIConfig, int i, String str) {
        Intrinsics.checkNotNullParameter(aIConfig, "config");
        String tag = this.this$0.getTAG();
        AILog.e(tag, "onOneFail: config = " + aIConfig + ", err = " + i + ", msg = " + str);
        for (AICallback aICallback : this.this$0.callbackList) {
            aICallback.onOneFail(aIConfig, i, str);
        }
    }

    @Override // com.oplus.aiunit.core.callback.AICallback, com.oplus.aiunit.core.callback.ConnectionCallback
    public void onServiceConnect() {
        AILog.i(this.this$0.getTAG(), "onServiceConnect");
        this.this$0.isConnected.set(true);
        CountDownLatch countDownLatch = this.this$0.initLatch;
        AIConnector<I, O> aIConnector = this.this$0;
        synchronized (countDownLatch) {
            aIConnector.initLatch.countDown();
            Unit unit = Unit.INSTANCE;
        }
        for (AICallback aICallback : this.this$0.callbackList) {
            aICallback.onServiceConnect();
        }
    }

    @Override // com.oplus.aiunit.core.callback.AICallback, com.oplus.aiunit.core.callback.ConnectionCallback
    public void onServiceConnectFailed(int i) {
        String tag = this.this$0.getTAG();
        AILog.w(tag, "onServiceConnectFailed: " + i);
        this.this$0.isConnected.set(false);
        this.this$0.isStarted.set(false);
        CountDownLatch countDownLatch = this.this$0.initLatch;
        AIConnector<I, O> aIConnector = this.this$0;
        synchronized (countDownLatch) {
            aIConnector.initLatch.countDown();
            Unit unit = Unit.INSTANCE;
        }
        for (AICallback aICallback : this.this$0.callbackList) {
            aICallback.onServiceConnectFailed(i);
        }
    }

    @Override // com.oplus.aiunit.core.callback.ConnectionCallback
    public void onServiceDisconnect() {
        super.onServiceDisconnect();
        AILog.i(this.this$0.getTAG(), "onServiceDisconnect");
        this.this$0.isConnected.set(false);
        this.this$0.isStarted.set(false);
        CountDownLatch countDownLatch = this.this$0.initLatch;
        AIConnector<I, O> aIConnector = this.this$0;
        synchronized (countDownLatch) {
            aIConnector.initLatch.countDown();
            Unit unit = Unit.INSTANCE;
        }
        for (AICallback aICallback : this.this$0.callbackList) {
            aICallback.onServiceDisconnect();
        }
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    public void onStart() {
        AILog.d(this.this$0.getTAG(), "onStart");
        this.this$0.isStarted.set(true);
        for (AICallback aICallback : this.this$0.callbackList) {
            aICallback.onStart();
        }
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    public void onStart(AIConfig aIConfig) {
        Intrinsics.checkNotNullParameter(aIConfig, "config");
        String tag = this.this$0.getTAG();
        AILog.d(tag, "onStart: config = " + aIConfig);
        this.this$0.isStarted.set(true);
        for (AICallback aICallback : this.this$0.callbackList) {
            aICallback.onStart(aIConfig);
        }
    }
}
