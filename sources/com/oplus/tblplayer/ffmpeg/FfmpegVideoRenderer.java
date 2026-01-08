package com.oplus.tblplayer.ffmpeg;

import android.content.Context;
import android.os.Handler;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.vision.yxh;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.drm.DrmSessionManager;
import com.oplus.tbl.exoplayer2.drm.ExoMediaCrypto;
import com.oplus.tbl.exoplayer2.util.MimeTypes;
import com.oplus.tbl.exoplayer2.util.Util;
import com.oplus.tbl.exoplayer2.video.VideoRendererEventListener;
import com.oplus.tbl.exoplayer2.video.VideoStuckDetector;
import com.oplus.tblplayer.utils.DetectCodecsCopyrightUtil;
import com.videoeditor.requestconverter.utils.VideoUtils;

/* loaded from: classes10.dex */
public final class FfmpegVideoRenderer extends SimpleDecoderVideoRenderer {
    private static final int DEFAULT_INPUT_BUFFER_SIZE = ((Util.ceilDivide(720, 64) * Util.ceilDivide((int) VideoUtils.VIDEO_RESOLUTION_1280, 64)) * BmLocated.HALF_LEFT_BOTTOM) / 2;
    private static final int INITIAL_INPUT_BUFFER_SIZE = 786432;
    private static final int NUM_INPUT_BUFFERS = 4;
    private static final int NUM_OUTPUT_BUFFERS = 4;
    private static final String TAG = "FfmpegVideoRenderer";

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f16184a = 0;
    private Context mAppContext;
    private VideoStuckDetector stuckDetector;

    public FfmpegVideoRenderer() {
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public FfmpegVideoDecoder createDecoder(Format format, ExoMediaCrypto exoMediaCrypto) {
        FfmpegUtil.d(TAG, "createDecoder: SW video decoder.");
        if ("video/dolby-vision".equals(format.sampleMimeType)) {
            format = FfmpegUtil.convertDolbyVisionFormat(format);
        }
        return new FfmpegVideoDecoder(4, 4, DEFAULT_INPUT_BUFFER_SIZE, format, this.videoOutputMode, this.videoRenderMode);
    }

    @Override // com.oplus.tbl.exoplayer2.Renderer, com.oplus.tbl.exoplayer2.RendererCapabilities
    public String getName() {
        return TAG;
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public void maybeCreateStuckDetector() {
        if (this.stuckDetector == null) {
            this.stuckDetector = new VideoStuckDetector(1);
        }
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public void maybeDetectStuck() {
        maybeDetectStuckForStuckDetector();
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public void maybeDetectStuckForStuckDetector() {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.detectStuck();
        }
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public void maybeEnableStuckDetector(boolean z) {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.enable(z);
        }
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public void maybeInitializeStuckDetector(VideoRendererEventListener.EventDispatcher eventDispatcher) {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.initialize(eventDispatcher);
        }
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public void maybeOnDroppedOutputBufferForStuckDetector(int i, boolean z) {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.onDroppedOutputBuffer(i, z);
        }
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public void maybeOnQueueInputBufferForStuckDetector() {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.onQueuedInputBuffer();
        }
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public void maybeOnRenderedOutputBufferForStuckDetector(long j) {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.onRenderedOutputBuffer(j / 1000);
        }
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public void maybeOnSetFrameRateForStuckDetector(float f) {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.onSetFrameRate(f);
        }
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public void maybeOnSkippedOutputBufferForStuckDetector(int i, boolean z) {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.onSkippedOutputBuffer(i, z);
        }
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public void maybeResetStuckDetector() {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.reset();
        }
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public void maybeStartStuckDetector() {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.start();
        }
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public void maybeStopStuckDetector() {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.stop();
        }
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public void maybeUpdateDetectorTime(long j) {
        maybeUpdateTimeForStuckDetector(j);
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public void maybeUpdateTimeForStuckDetector(long j) {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.updateTime(j / 1000);
        }
    }

    @Override // com.oplus.tblplayer.ffmpeg.SimpleDecoderVideoRenderer
    public int supportsFormatInternal(DrmSessionManager drmSessionManager, Format format) {
        FfmpegUtil.d(TAG, "supportsFormatInternal: format is " + format.toString());
        if ("video/dolby-vision".equals(format.sampleMimeType)) {
            format = FfmpegUtil.convertDolbyVisionFormat(format);
        }
        String str = format.sampleMimeType;
        FfmpegUtil.d(TAG, "supportsFormatInternal: format is " + str);
        if (!FfmpegLibrary.isAvailable() || !MimeTypes.isVideo(str)) {
            FfmpegUtil.d(TAG, "supportsFormatInternal: libAvailable = " + FfmpegLibrary.isAvailable() + ", isVideo = " + MimeTypes.isVideo(str));
            return 0;
        } else if (DetectCodecsCopyrightUtil.isUnsupportedVideoCopyrightCodec(str)) {
            StringBuilder a2 = yxh.a("supportsFormatInternal: Format Not COPYRIGHT Support. MIME = ", str, ", Container = ");
            a2.append(format.containerMimeType);
            FfmpegUtil.e(TAG, a2.toString());
            return 5;
        } else if (!FfmpegLibrary.supportsFormat(format)) {
            FfmpegUtil.e(TAG, "supportsFormatInternal: Format Not Support. MIME = " + format.sampleMimeType + ", Container = " + format.containerMimeType);
            return 1;
        } else {
            FfmpegUtil.d(TAG, "supportsFormatInternal: FFmpeg support");
            return 4;
        }
    }

    public FfmpegVideoRenderer(long j) {
        super(j);
    }

    public FfmpegVideoRenderer(Context context, long j, Handler handler, VideoRendererEventListener videoRendererEventListener, int i, int i2) {
        super(context, j, handler, videoRendererEventListener, i, i2);
        this.mAppContext = context;
        FfmpegUtil.d(TAG, "SW video renderer init!");
    }
}
