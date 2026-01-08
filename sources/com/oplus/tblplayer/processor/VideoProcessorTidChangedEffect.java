package com.oplus.tblplayer.processor;

import android.content.Context;
import android.os.Process;
import com.oplus.tbl.exoplayer2.effect.GlEffect;
import com.oplus.tbl.exoplayer2.effect.GlShaderProgram;
import com.oplus.tbl.exoplayer2.effect.PassthroughShaderProgram;

/* loaded from: classes8.dex */
public final class VideoProcessorTidChangedEffect implements GlEffect {
    private VideoProcessorTidChangedListener mListener;

    /* loaded from: classes8.dex */
    public interface VideoProcessorTidChangedListener {
        void onVideoProcessorTidChanged(int i);
    }

    public VideoProcessorTidChangedEffect(VideoProcessorTidChangedListener videoProcessorTidChangedListener) {
        this.mListener = videoProcessorTidChangedListener;
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    public boolean isNoOp(int i, int i2) {
        return super.isNoOp(i, i2);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
    public GlShaderProgram toGlShaderProgram(Context context, boolean z) {
        this.mListener.onVideoProcessorTidChanged(Process.myTid());
        return new PassthroughShaderProgram();
    }
}
