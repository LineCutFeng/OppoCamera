package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.video.VideoRendererEventListener;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class vhn implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f11270a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ float e;

    public /* synthetic */ vhn(VideoRendererEventListener.EventDispatcher eventDispatcher, int i, int i2, int i3, float f) {
        this.f11270a = eventDispatcher;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11270a.lambda$videoSizeChanged$5(this.b, this.c, this.d, this.e);
    }
}
