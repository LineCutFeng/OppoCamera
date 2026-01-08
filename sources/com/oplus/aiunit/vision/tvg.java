package com.oplus.aiunit.vision;

import android.view.Choreographer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class tvg implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f10549a;

    public /* synthetic */ tvg(Runnable runnable) {
        this.f10549a = runnable;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Runnable runnable = this.f10549a;
        Intrinsics.checkNotNullParameter(runnable, "$runnable");
        runnable.run();
    }
}
