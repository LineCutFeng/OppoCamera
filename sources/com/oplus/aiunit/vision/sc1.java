package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.audio.AudioRendererEventListener;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class sc1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f9838a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ sc1(AudioRendererEventListener.EventDispatcher eventDispatcher, boolean z) {
        this.f9838a = eventDispatcher;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9838a.lambda$skipSilenceEnabledChanged$7(this.b);
    }
}
