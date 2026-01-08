package com.oplus.tbl.exoplayer2.effect;

import com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class p0 implements VideoFrameProcessingTaskExecutor.Task {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GlShaderProgram f16111a;

    public /* synthetic */ p0(GlShaderProgram glShaderProgram) {
        this.f16111a = glShaderProgram;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.Task
    public final void run() {
        this.f16111a.signalEndOfCurrentInputStream();
    }
}
