package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class q6e implements NvsStreamingContext.CompileCallback2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r6e f8830a;

    public /* synthetic */ q6e(r6e r6e) {
        this.f8830a = r6e;
    }

    @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback2
    public final void onCompileCompleted(NvsTimeline nvsTimeline, boolean z) {
        r6e r6e = this.f8830a;
        Intrinsics.checkNotNullParameter(r6e, "this$0");
        NvsTimeline nvsTimeline2 = r6e.b;
    }
}
