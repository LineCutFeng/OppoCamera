package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.video.VideoRendererEventListener;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class shn implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f9933a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;

    public /* synthetic */ shn(int i, long j, VideoRendererEventListener.EventDispatcher eventDispatcher) {
        this.f9933a = eventDispatcher;
        this.b = j;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9933a.lambda$reportVideoFrameProcessingOffset$4(this.b, this.c);
    }
}
