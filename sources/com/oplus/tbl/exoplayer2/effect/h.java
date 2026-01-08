package com.oplus.tbl.exoplayer2.effect;

import com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class h implements VideoFrameProcessingTaskExecutor.Task {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultVideoCompositor f16094a;

    public /* synthetic */ h(DefaultVideoCompositor defaultVideoCompositor) {
        this.f16094a = defaultVideoCompositor;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
    public final void run() {
        this.f16094a.maybeComposite();
    }
}
