package com.oplus.tbl.exoplayer2.effect;

import com.oplus.tbl.exoplayer2.effect.SingleInputVideoGraph;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class v0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleInputVideoGraph.AnonymousClass1 f16122a;
    public final /* synthetic */ long b;

    public /* synthetic */ v0(SingleInputVideoGraph.AnonymousClass1 r1, long j) {
        this.f16122a = r1;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16122a.lambda$onOutputFrameAvailableForRendering$1(this.b);
    }
}
