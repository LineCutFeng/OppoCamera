package com.oplus.tbl.exoplayer2.effect;

import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.effect.SingleInputVideoGraph;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class u0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SingleInputVideoGraph.AnonymousClass1 f16120a;
    public final /* synthetic */ VideoFrameProcessingException b;

    public /* synthetic */ u0(SingleInputVideoGraph.AnonymousClass1 r1, VideoFrameProcessingException videoFrameProcessingException) {
        this.f16120a = r1;
        this.b = videoFrameProcessingException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16120a.lambda$onError$2(this.b);
    }
}
