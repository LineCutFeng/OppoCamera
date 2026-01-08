package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.audio.AudioRendererEventListener;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class tc1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f10283a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ tc1(AudioRendererEventListener.EventDispatcher eventDispatcher, int i, long j, long j2) {
        this.f10283a = eventDispatcher;
        this.b = i;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10283a.lambda$underrun$4(this.b, this.c, this.d);
    }
}
