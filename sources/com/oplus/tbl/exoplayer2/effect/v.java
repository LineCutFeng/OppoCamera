package com.oplus.tbl.exoplayer2.effect;

import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.VideoFrameProcessor;
import com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class v implements VideoFrameProcessingTaskExecutor.ErrorListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoFrameProcessor.Listener f16121a;

    public /* synthetic */ v(VideoFrameProcessor.Listener listener) {
        this.f16121a = listener;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.VideoFrameProcessingTaskExecutor.ErrorListener
    public final void onError(VideoFrameProcessingException videoFrameProcessingException) {
        this.f16121a.onError(videoFrameProcessingException);
    }
}
