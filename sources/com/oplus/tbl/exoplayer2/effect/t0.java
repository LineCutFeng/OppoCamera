package com.oplus.tbl.exoplayer2.effect;

import com.oplus.tbl.exoplayer2.effect.SingleInputVideoGraph;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class t0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleInputVideoGraph.AnonymousClass1 f16118a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ t0(SingleInputVideoGraph.AnonymousClass1 r1, int i, int i2) {
        this.f16118a = r1;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16118a.lambda$onOutputSizeChanged$0(this.b, this.c);
    }
}
