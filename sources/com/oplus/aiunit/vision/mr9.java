package com.oplus.aiunit.vision;

import android.view.Choreographer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class mr9 implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ or9 f7297a;

    public /* synthetic */ mr9(or9 or9) {
        this.f7297a = or9;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        or9 or9 = this.f7297a;
        Intrinsics.checkNotNullParameter(or9, "this$0");
        or9.A = false;
        if (or9.x || or9.E || or9.y) {
            or9.E = false;
            or9.U(or9, 1);
        }
        if (or9.x || or9.y) {
            or9.P();
        }
    }
}
