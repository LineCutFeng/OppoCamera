package com.oplus.tbl.exoplayer2.effect;

import com.oplus.tbl.exoplayer2.effect.MultipleInputVideoGraph;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class r0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MultipleInputVideoGraph.AnonymousClass1 f16114a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ r0(MultipleInputVideoGraph.AnonymousClass1 r1, int i, int i2) {
        this.f16114a = r1;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16114a.lambda$onOutputSizeChanged$0(this.b, this.c);
    }
}
