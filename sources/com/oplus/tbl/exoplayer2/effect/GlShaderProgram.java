package com.oplus.tbl.exoplayer2.effect;

import com.oplus.tbl.exoplayer2.GlObjectsProvider;
import com.oplus.tbl.exoplayer2.GlTextureInfo;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import java.util.concurrent.Executor;

@UnstableApi
/* loaded from: classes11.dex */
public interface GlShaderProgram {

    /* loaded from: classes11.dex */
    public interface ErrorListener {
        void onError(VideoFrameProcessingException videoFrameProcessingException);
    }

    void flush();

    void queueInputFrame(GlObjectsProvider glObjectsProvider, GlTextureInfo glTextureInfo, long j);

    void release();

    void releaseOutputFrame(GlTextureInfo glTextureInfo);

    void setErrorListener(Executor executor, ErrorListener errorListener);

    void setInputListener(InputListener inputListener);

    void setOutputListener(OutputListener outputListener);

    void signalEndOfCurrentInputStream();

    /* loaded from: classes11.dex */
    public interface InputListener {
        default void onFlush() {
        }

        default void onReadyToAcceptInputFrame() {
        }

        default void onInputFrameProcessed(GlTextureInfo glTextureInfo) {
        }
    }

    /* loaded from: classes11.dex */
    public interface OutputListener {
        default void onCurrentOutputStreamEnded() {
        }

        default void onOutputFrameAvailable(GlTextureInfo glTextureInfo, long j) {
        }
    }
}
