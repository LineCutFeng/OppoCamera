package com.oplus.aiunit.vision;

import android.view.Choreographer;
import com.oplus.aiunit.vision.zm2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ym2 implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zm2.a f12608a;

    public /* synthetic */ ym2(zm2.a aVar) {
        this.f12608a = aVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        zm2.a aVar = this.f12608a;
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        aVar.d.invoke();
    }
}
