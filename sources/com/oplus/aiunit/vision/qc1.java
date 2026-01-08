package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.audio.AudioRendererEventListener;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class qc1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f8908a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ qc1(AudioRendererEventListener.EventDispatcher eventDispatcher, String str, long j, long j2) {
        this.f8908a = eventDispatcher;
        this.b = str;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8908a.lambda$decoderInitialized$1(this.b, this.c, this.d);
    }
}
