package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: PlayImpl.kt */
/* loaded from: classes10.dex */
public final class ebh implements NvsStreamingContext.StreamingEngineCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ cbh f3622a;

    public ebh(cbh cbh) {
        this.f3622a = cbh;
    }

    @Override // com.meicam.sdk.NvsStreamingContext.StreamingEngineCallback
    public final void onFirstVideoFramePresented(NvsTimeline nvsTimeline) {
        kg8.b("PlayImpl", 3, "[onFirstVideoFramePresented]");
        cbh cbh = this.f3622a;
        Function0<Unit> function0 = cbh.e;
        if (function0 != null) {
            function0.invoke();
        }
        cbh.e = null;
    }

    @Override // com.meicam.sdk.NvsStreamingContext.StreamingEngineCallback
    public final void onStreamingEngineStateChanged(int i) {
        mq.b("[onStreamingEngineStateChanged] ", i, "PlayImpl", 3);
    }
}
