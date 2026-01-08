package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.callback.AICallback;
import com.oplus.aiunit.core.data.AIConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class j2c implements AICallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ mgd f5724a;

    public j2c(mgd mgd) {
        this.f5724a = mgd;
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    public final void onAllDestroy(String str) {
        Intrinsics.checkNotNullParameter(str, "detectName");
        mzb.c("TextEmbeddingClientWrapper", "onAllDestroy:" + str);
        vvl vvl = this.f5724a.b;
        if (vvl != null) {
            vvl.onError(-1004, "onAllDestroy");
        }
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    public final void onAllFail(String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(str, "detectName");
        mzb.c("TextEmbeddingClientWrapper", "onAllFail:" + str + ", err:" + i + ", msg:" + str2);
        vvl vvl = this.f5724a.b;
        if (vvl != null) {
            StringBuilder b = xr4.b("AllFail:", str, ", err:", i, ", msg:");
            b.append(str2);
            vvl.onError(-1002, b.toString());
        }
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    public final void onDestroy() {
        AICallback.DefaultImpls.onDestroy(this);
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    public final void onFail(int i, String str) {
        AICallback.DefaultImpls.onFail(this, i, str);
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    public final void onOneDestroy(AIConfig aIConfig) {
        Intrinsics.checkNotNullParameter(aIConfig, "config");
        mzb.c("TextEmbeddingClientWrapper", "onOneDestroy: unitId->" + aIConfig.getUnitId());
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    public final void onOneFail(AIConfig aIConfig, int i, String str) {
        Intrinsics.checkNotNullParameter(aIConfig, "config");
        mzb.c("TextEmbeddingClientWrapper", "onOneFail:unitId:" + aIConfig.getUnitId() + ", err:" + i + ", msg:" + str);
        vvl vvl = this.f5724a.b;
        if (vvl != null) {
            vvl.onError(-1003, "unitId Fail:" + aIConfig.getUnitId() + ", err:" + i + ", msg:" + str);
        }
    }

    @Override // com.oplus.aiunit.core.callback.AICallback, com.oplus.aiunit.core.callback.ConnectionCallback
    public final void onServiceConnect() {
        mzb.b("TextEmbeddingClientWrapper", "aiunit connected");
    }

    @Override // com.oplus.aiunit.core.callback.AICallback, com.oplus.aiunit.core.callback.ConnectionCallback
    public final void onServiceConnectFailed(int i) {
        AICallback.DefaultImpls.onServiceConnectFailed(this, i);
    }

    @Override // com.oplus.aiunit.core.callback.ConnectionCallback
    public final void onServiceDisconnect() {
        mzb.c("TextEmbeddingClientWrapper", "aiunit disconnect");
        vvl vvl = this.f5724a.b;
        if (vvl != null) {
            vvl.onError(-1001, "aiunit disconnect");
        }
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    public final void onStart() {
        AICallback.DefaultImpls.onStart(this);
    }

    @Override // com.oplus.aiunit.core.callback.DetectStateCallback
    public final void onStart(AIConfig aIConfig) {
        Intrinsics.checkNotNullParameter(aIConfig, "config");
    }
}
