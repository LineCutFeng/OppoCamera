package com.oplus.aiunit.vision;

import android.view.Choreographer;

/* compiled from: Chronoscope.kt */
/* loaded from: classes8.dex */
public final class jb3 implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ lb3 f5820a;

    public jb3(lb3 lb3) {
        this.f5820a = lb3;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        lb3 lb3 = this.f5820a;
        if (!lb3.f6690a.invoke(Long.valueOf(j)).booleanValue()) {
            lb3.a();
        }
    }
}
