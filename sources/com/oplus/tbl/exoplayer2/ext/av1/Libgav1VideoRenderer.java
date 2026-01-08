package com.oplus.tbl.exoplayer2.ext.av1;

import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.RendererCapabilities;
import com.oplus.tbl.exoplayer2.decoder.DecoderReuseEvaluation;
import com.oplus.tbl.exoplayer2.drm.ExoMediaCrypto;
import com.oplus.tbl.exoplayer2.util.TraceUtil;
import com.oplus.tbl.exoplayer2.util.Util;
import com.oplus.tbl.exoplayer2.video.DecoderVideoRenderer;
import com.oplus.tbl.exoplayer2.video.VideoDecoderOutputBuffer;
import com.oplus.tbl.exoplayer2.video.VideoRendererEventListener;
import com.videoeditor.requestconverter.utils.VideoUtils;

/* loaded from: classes11.dex */
public class Libgav1VideoRenderer extends DecoderVideoRenderer {
    private static final int DEFAULT_INPUT_BUFFER_SIZE = ((Util.ceilDivide(720, 64) * Util.ceilDivide((int) VideoUtils.VIDEO_RESOLUTION_1280, 64)) * BmLocated.HALF_LEFT_BOTTOM) / 2;
    private static final int DEFAULT_NUM_OF_INPUT_BUFFERS = 4;
    private static final int DEFAULT_NUM_OF_OUTPUT_BUFFERS = 4;
    private static final String TAG = "Libgav1VideoRenderer";
    public static final int THREAD_COUNT_AUTODETECT = 0;
    @Nullable
    private Gav1Decoder decoder;
    private final int numInputBuffers;
    private final int numOutputBuffers;
    private final int threads;

    public Libgav1VideoRenderer(long j, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i) {
        this(j, handler, videoRendererEventListener, i, 0, 4, 4);
    }

    @Override // com.oplus.tbl.exoplayer2.video.DecoderVideoRenderer
    public DecoderReuseEvaluation canReuseDecoder(String str, Format format, Format format2) {
        return new DecoderReuseEvaluation(str, format, format2, 3, 0);
    }

    @Override // com.oplus.tbl.exoplayer2.Renderer, com.oplus.tbl.exoplayer2.RendererCapabilities
    public String getName() {
        return TAG;
    }

    @Override // com.oplus.tbl.exoplayer2.video.DecoderVideoRenderer
    public void renderOutputBufferToSurface(VideoDecoderOutputBuffer videoDecoderOutputBuffer, Surface surface) {
        Gav1Decoder gav1Decoder = this.decoder;
        if (gav1Decoder != null) {
            gav1Decoder.renderToSurface(videoDecoderOutputBuffer, surface);
            videoDecoderOutputBuffer.release();
            return;
        }
        throw new Gav1DecoderException("Failed to render output buffer to surface: decoder is not initialized.");
    }

    @Override // com.oplus.tbl.exoplayer2.video.DecoderVideoRenderer
    public void setDecoderOutputMode(int i) {
        Gav1Decoder gav1Decoder = this.decoder;
        if (gav1Decoder != null) {
            gav1Decoder.setOutputMode(i);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.RendererCapabilities
    public final int supportsFormat(Format format) {
        if (!"video/av01".equalsIgnoreCase(format.sampleMimeType) || !Gav1Library.isAvailable()) {
            return RendererCapabilities.create(0);
        }
        if (format.exoMediaCryptoType != null) {
            return RendererCapabilities.create(2);
        }
        return RendererCapabilities.create(4, 16, 0);
    }

    public Libgav1VideoRenderer(long j, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i, int i2, int i3, int i4) {
        super(j, handler, videoRendererEventListener, i);
        this.threads = i2;
        this.numInputBuffers = i3;
        this.numOutputBuffers = i4;
    }

    @Override // com.oplus.tbl.exoplayer2.video.DecoderVideoRenderer
    public Gav1Decoder createDecoder(Format format, @Nullable ExoMediaCrypto exoMediaCrypto) {
        TraceUtil.beginSection("createGav1Decoder");
        int i = format.maxInputSize;
        if (i == -1) {
            i = DEFAULT_INPUT_BUFFER_SIZE;
        }
        Gav1Decoder gav1Decoder = new Gav1Decoder(this.numInputBuffers, this.numOutputBuffers, i, this.threads);
        this.decoder = gav1Decoder;
        TraceUtil.endSection();
        return gav1Decoder;
    }
}
