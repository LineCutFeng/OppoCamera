package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.video.VideoRendererEventListener;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class uhn implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f10817a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ uhn(VideoRendererEventListener.EventDispatcher eventDispatcher, String str, long j, long j2, boolean z) {
        this.f10817a = eventDispatcher;
        this.b = str;
        this.c = j;
        this.d = j2;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10817a.lambda$decoderInitialized$1(this.b, this.c, this.d, this.e);
    }
}
