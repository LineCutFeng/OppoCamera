package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.audio.AudioRendererEventListener;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class rc1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f9363a;
    public final /* synthetic */ long b;

    public /* synthetic */ rc1(AudioRendererEventListener.EventDispatcher eventDispatcher, long j) {
        this.f9363a = eventDispatcher;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9363a.lambda$positionAdvancing$3(this.b);
    }
}
