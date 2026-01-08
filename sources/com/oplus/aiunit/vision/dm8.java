package com.oplus.aiunit.vision;

import android.view.Choreographer;

/* compiled from: GalleryPickerSurfaceController.kt */
/* loaded from: classes9.dex */
public final class dm8 implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ em8 f3332a;

    public dm8(em8 em8) {
        this.f3332a = em8;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Choreographer choreographer;
        em8 em8 = this.f3332a;
        em8.e();
        if (em8.j && (choreographer = em8.i) != null) {
            choreographer.postFrameCallback(this);
        }
    }
}
