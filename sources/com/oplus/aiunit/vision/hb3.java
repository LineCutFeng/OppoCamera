package com.oplus.aiunit.vision;

import android.view.Choreographer;
import com.oplus.gallery.business.renderer.SfImageRenderer;
import kotlin.jvm.internal.Ref;

/* compiled from: ChoreographerExt.kt */
/* loaded from: classes9.dex */
public final class hb3 implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f4997a;
    public final /* synthetic */ fc5 b;
    public final /* synthetic */ Choreographer c;

    public hb3(Ref.IntRef intRef, SfImageRenderer.a aVar, Choreographer choreographer) {
        this.f4997a = intRef;
        this.b = aVar;
        this.c = choreographer;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Ref.IntRef intRef = this.f4997a;
        int i = intRef.element - 1;
        intRef.element = i;
        if (i <= 0) {
            this.b.a();
        } else {
            this.c.postFrameCallback(this);
        }
    }
}
