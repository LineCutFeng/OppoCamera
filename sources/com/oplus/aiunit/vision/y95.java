package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.drm.DrmSessionEventListener;
import com.oplus.tbl.exoplayer2.effect.GlShaderProgram;
import com.oplus.tbl.exoplayer2.effect.SeparableConvolutionShaderProgram;
import com.oplus.tbl.exoplayer2.util.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class y95 implements Consumer, GlShaderProgram.ErrorListener {
    @Override // com.oplus.tbl.exoplayer2.util.Consumer
    public final void accept(Object obj) {
        ((DrmSessionEventListener.EventDispatcher) obj).drmSessionReleased();
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram.ErrorListener
    public final void onError(VideoFrameProcessingException videoFrameProcessingException) {
        SeparableConvolutionShaderProgram.lambda$new$0(videoFrameProcessingException);
    }
}
