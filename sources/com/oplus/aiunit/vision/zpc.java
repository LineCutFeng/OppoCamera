package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class zpc implements NvsStreamingContext.CompileCallback2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ aqc f13092a;

    public /* synthetic */ zpc(aqc aqc) {
        this.f13092a = aqc;
    }

    @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback2
    public final void onCompileCompleted(NvsTimeline nvsTimeline, boolean z) {
        y9a y9a;
        aqc aqc = this.f13092a;
        Intrinsics.checkNotNullParameter(aqc, "this$0");
        if (aqc.d == nvsTimeline && (y9a = aqc.g) != null) {
            y9a.onComplete();
        }
    }
}
