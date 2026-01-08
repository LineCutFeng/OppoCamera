package com.oplus.aiunit.vision;

import android.view.Choreographer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class jqh implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ kqh f6004a;

    public /* synthetic */ jqh(kqh kqh) {
        this.f6004a = kqh;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        kqh kqh = this.f6004a;
        Intrinsics.checkNotNullParameter(kqh, "this$0");
        kqh.f();
        kqh.a();
    }
}
