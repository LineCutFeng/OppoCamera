package com.oplus.tbl.exoplayer2.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.baidu.platform.comapi.UIMsg;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.google.common.util.concurrent.MoreExecutors;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import com.oplus.aiunit.vision.v61;
import com.oplus.tbl.exoplayer2.Effect;
import com.oplus.tbl.exoplayer2.ExoPlaybackException;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.FormatHolder;
import com.oplus.tbl.exoplayer2.FrameTimeRecorder;
import com.oplus.tbl.exoplayer2.PlaybackException;
import com.oplus.tbl.exoplayer2.RendererCapabilities;
import com.oplus.tbl.exoplayer2.audio.DefaultAudioSink;
import com.oplus.tbl.exoplayer2.decoder.DecoderCounters;
import com.oplus.tbl.exoplayer2.decoder.DecoderInputBuffer;
import com.oplus.tbl.exoplayer2.decoder.DecoderReuseEvaluation;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecAdapter;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecInfo;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecSelector;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecUtil;
import com.oplus.tbl.exoplayer2.mediacodec.MediaFormatUtil;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.Clock;
import com.oplus.tbl.exoplayer2.util.MimeTypes;
import com.oplus.tbl.exoplayer2.util.Size;
import com.oplus.tbl.exoplayer2.util.TraceUtil;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tbl.exoplayer2.util.Util;
import com.oplus.tbl.exoplayer2.util.VideoSize;
import com.oplus.tbl.exoplayer2.video.CompositingVideoSinkProvider;
import com.oplus.tbl.exoplayer2.video.VideoFrameReleaseControl;
import com.oplus.tbl.exoplayer2.video.VideoRendererEventListener;
import com.oplus.tbl.exoplayer2.video.VideoSink;
import com.oplus.tblplayer.misc.IMediaFormat;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@UnstableApi
/* loaded from: classes5.dex */
public class MediaCodecVideoRenderer extends MediaCodecRenderer implements VideoFrameReleaseControl.FrameTimingEvaluator {
    private static final long BUFFER_NORMAL_RELEASE_DURATION_US = 10000;
    private static final int DEFAULT_HEIGHT = 0;
    private static final float DEFAULT_PIXEL_WIDTH_HEIGHT_RATIO = 1.0f;
    private static final int DEFAULT_UNAPPLIED_ROTATION_DEGREES = 0;
    private static final int DEFAULT_WIDTH = 0;
    private static final float INITIAL_FORMAT_MAX_INPUT_SIZE_SCALE_FACTOR = 1.5f;
    private static final String KEY_CROP_BOTTOM = "crop-bottom";
    private static final String KEY_CROP_LEFT = "crop-left";
    private static final String KEY_CROP_RIGHT = "crop-right";
    private static final String KEY_CROP_TOP = "crop-top";
    private static final int MAX_BUFFERS_NEED_TO_DROP = 3;
    private static final String MEDIA_CODEC_VIDEO_RENDERER = "MediaCodecVideoRenderer";
    private static final int[] STANDARD_LONG_EDGE_VIDEO_PX = {VideoUtils.VIDEO_RESOLUTION_1920, VibrateUtils.STRENGTH_MAX_GRANULAR, VideoUtils.VIDEO_RESOLUTION_1440, VideoUtils.VIDEO_RESOLUTION_1280, 960, 854, DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_HEIGHT, UIMsg.MsgDefine.MSG_NETWORK_CHANNEL, 480};
    private static final long TOLERANCE_OFFSET_US = 1000;
    private static final long TUNNELING_EOS_PRESENTATION_TIME_US = Long.MAX_VALUE;
    private static boolean deviceNeedsSetOutputSurfaceWorkaround;
    private static boolean evaluatedDeviceNeedsSetOutputSurfaceWorkaround;
    private String TAG;
    private final long allowedJoiningTimeMs;
    private int buffersInCodecCount;
    private boolean codecHandlesHdr10PlusOutOfBandMetadata;
    private CodecMaxValues codecMaxValues;
    private boolean codecNeedsSetOutputSurfaceWorkaround;
    private int consecutiveDroppedFrameCount;
    private final Context context;
    private int currentHeight;
    private float currentPixelWidthHeightRatio;
    private int currentUnappliedRotationDegrees;
    private int currentWidth;
    private final boolean deviceNeedsNoPostProcessWorkaround;
    private long droppedFrameAccumulationStartTimeMs;
    private int droppedFrames;
    @Nullable
    private Surface dummySurface;
    private AtomicBoolean dynamicWallpaperEnabled;
    private boolean enableVideoEffect;
    private final VideoRendererEventListener.EventDispatcher eventDispatcher;
    private long fastRendererTimeUs;
    @Nullable
    private VideoFrameMetadataListener frameMetadataListener;
    private VideoFrameReleaseOldHelper frameReleaseHelper;
    private boolean hasInitializedPlayback;
    private boolean haveReportedFirstFrameRenderedForCurrentSurface;
    private long initialPositionUs;
    private boolean isFormatExceededSpec;
    private long joiningDeadlineMs;
    private long lastBufferPresentationTimeUs;
    private long lastFrameReleaseTimeNs;
    private long lastRenderRealtimeUs;
    private long mExpectedPresentationTimeEndUs;
    private volatile boolean mHasEffects;
    private boolean mIsReachedEndPosition;
    private final int maxDroppedFramesToNotify;
    private boolean mayRenderFirstFrameAfterEnableIfNotStarted;
    private boolean needDropFrame;
    @Nullable
    private Size outputResolution;
    private boolean renderedFirstFrameAfterEnable;
    private boolean renderedFirstFrameAfterReset;
    private int reportedHeight;
    private float reportedPixelWidthHeightRatio;
    private int reportedUnappliedRotationDegrees;
    private int reportedWidth;
    private int scalingMode;
    private VideoStuckDetector stuckDetector;
    @Nullable
    private Surface surface;
    private long totalVideoFrameProcessingOffsetUs;
    private boolean tunneling;
    private int tunnelingAudioSessionId;
    @Nullable
    OnFrameRenderedListenerV23 tunnelingOnFrameRenderedListener;
    private int videoFrameProcessingOffsetCount;
    private VideoFrameReleaseControl videoFrameReleaseControl;
    private VideoFrameReleaseControl.FrameReleaseInfo videoFrameReleaseInfo;
    @Nullable
    private VideoSink videoSink;
    private VideoSinkProvider videoSinkProvider;

    /* loaded from: classes5.dex */
    public static final class CodecMaxValues {
        public final int height;
        public final int inputSize;
        public final int width;

        public CodecMaxValues(int i, int i2, int i3) {
            this.width = i;
            this.height = i2;
            this.inputSize = i3;
        }
    }

    @RequiresApi(23)
    /* loaded from: classes5.dex */
    public final class OnFrameRenderedListenerV23 implements MediaCodecAdapter.OnFrameRenderedListener, Handler.Callback {
        private static final int HANDLE_FRAME_RENDERED = 0;
        private final Handler handler;

        public OnFrameRenderedListenerV23(MediaCodecAdapter mediaCodecAdapter) {
            Handler createHandlerForCurrentLooper = Util.createHandlerForCurrentLooper(this);
            this.handler = createHandlerForCurrentLooper;
            mediaCodecAdapter.setOnFrameRenderedListener(this, createHandlerForCurrentLooper);
        }

        private void handleFrameRendered(long j) {
            MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
            if (this == mediaCodecVideoRenderer.tunnelingOnFrameRenderedListener && mediaCodecVideoRenderer.getCodec() != null) {
                if (j == Long.MAX_VALUE) {
                    MediaCodecVideoRenderer.this.onProcessedTunneledEndOfStream();
                    return;
                }
                try {
                    MediaCodecVideoRenderer.this.onProcessedTunneledBuffer(j);
                } catch (ExoPlaybackException e) {
                    MediaCodecVideoRenderer.this.setPendingPlaybackException(e);
                }
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            handleFrameRendered(Util.toLong(message.arg1, message.arg2));
            return true;
        }

        @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecAdapter.OnFrameRenderedListener
        public void onFrameRendered(MediaCodecAdapter mediaCodecAdapter, long j, long j2) {
            if (Util.SDK_INT < 30) {
                this.handler.sendMessageAtFrontOfQueue(Message.obtain(this.handler, 0, (int) (j >> 32), (int) j));
                return;
            }
            handleFrameRendered(j);
        }
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector) {
        this(context, mediaCodecSelector, 0);
    }

    private void clearRenderedFirstFrame() {
        MediaCodecAdapter codec;
        this.renderedFirstFrameAfterReset = false;
        if (Util.SDK_INT >= 23 && this.tunneling && (codec = getCodec()) != null) {
            this.tunnelingOnFrameRenderedListener = new OnFrameRenderedListenerV23(codec);
        }
    }

    private void clearReportedVideoSize() {
        this.reportedWidth = -1;
        this.reportedHeight = -1;
        this.reportedPixelWidthHeightRatio = -1.0f;
        this.reportedUnappliedRotationDegrees = -1;
    }

    @RequiresApi(21)
    private static void configureTunnelingV21(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger(IMediaFormat.KEY_AUDIO_SESSION_ID, i);
    }

    private static boolean deviceNeedsNoPostProcessWorkaround() {
        return "NVIDIA".equals(Util.MANUFACTURER);
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:440:0x07d4, code lost:
        if (r0.equals("NX541J") == false) goto L_0x0080;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:461:0x082a, code lost:
        if (r0.equals("AFTN") == false) goto L_0x0822;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean evaluateDeviceNeedsSetOutputSurfaceWorkaround() {
        /*
        // Method dump skipped, instructions count: 3032
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbl.exoplayer2.video.MediaCodecVideoRenderer.evaluateDeviceNeedsSetOutputSurfaceWorkaround():boolean");
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    private static int getCodecMaxInputSize(MediaCodecInfo mediaCodecInfo, String str, int i, int i2) {
        char c;
        int i3;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        str.getClass();
        int i4 = 4;
        switch (str.hashCode()) {
            case -1664118616:
                if (str.equals("video/3gpp")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1662541442:
                if (str.equals("video/hevc")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1187890754:
                if (str.equals("video/mp4v-es")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1599127256:
                if (str.equals("video/x-vnd.on2.vp8")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 2:
            case 4:
                i3 = i * i2;
                i4 = 2;
                break;
            case 1:
            case 5:
                i3 = i * i2;
                break;
            case 3:
                String str2 = Util.MODEL;
                if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Util.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !mediaCodecInfo.secure)))) {
                    i3 = Util.ceilDivide(i2, 16) * Util.ceilDivide(i, 16) * 16 * 16;
                    i4 = 2;
                    break;
                } else {
                    return -1;
                }
                break;
            default:
                return -1;
        }
        return (i3 * 3) / (i4 * 2);
    }

    private static Point getCodecMaxSize(MediaCodecInfo mediaCodecInfo, Format format) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4 = format.height;
        int i5 = format.width;
        if (i4 > i5) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = i4;
        } else {
            i = i5;
        }
        if (z) {
            i4 = i5;
        }
        float f = ((float) i4) / ((float) i);
        int[] iArr = STANDARD_LONG_EDGE_VIDEO_PX;
        for (int i6 : iArr) {
            int i7 = (int) (((float) i6) * f);
            if (i6 <= i || i7 <= i4) {
                break;
            }
            if (Util.SDK_INT >= 21) {
                if (z) {
                    i3 = i7;
                } else {
                    i3 = i6;
                }
                if (!z) {
                    i6 = i7;
                }
                Point alignVideoSizeV21 = mediaCodecInfo.alignVideoSizeV21(i3, i6);
                if (mediaCodecInfo.isVideoSizeAndRateSupportedV21(alignVideoSizeV21.x, alignVideoSizeV21.y, (double) format.frameRate)) {
                    return alignVideoSizeV21;
                }
            } else {
                try {
                    int ceilDivide = Util.ceilDivide(i6, 16) * 16;
                    int ceilDivide2 = Util.ceilDivide(i7, 16) * 16;
                    if (ceilDivide * ceilDivide2 <= MediaCodecUtil.maxH264DecodableFrameSize()) {
                        if (z) {
                            i2 = ceilDivide2;
                        } else {
                            i2 = ceilDivide;
                        }
                        if (!z) {
                            ceilDivide = ceilDivide2;
                        }
                        return new Point(i2, ceilDivide);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    public static int getMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format) {
        if (format.maxInputSize == -1) {
            return getCodecMaxInputSize(mediaCodecInfo, format.sampleMimeType, format.width, format.height);
        }
        int size = format.initializationData.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += format.initializationData.get(i2).length;
        }
        return format.maxInputSize + i;
    }

    @Nullable
    private Surface getSurfaceForCodec(MediaCodecInfo mediaCodecInfo) {
        VideoSink videoSink = this.videoSink;
        if (videoSink != null) {
            return videoSink.getInputSurface();
        }
        Surface surface = this.surface;
        if (surface != null) {
            return surface;
        }
        if (shouldUseDetachedSurface(mediaCodecInfo)) {
            return null;
        }
        Assertions.checkState(shouldUseDummySurface(mediaCodecInfo));
        Surface surface2 = this.dummySurface;
        if (!(surface2 == null || ((DummySurface) surface2).secure == mediaCodecInfo.secure)) {
            releaseDummySurface();
        }
        if (this.dummySurface == null) {
            this.dummySurface = DummySurface.newInstanceV17(this.context, mediaCodecInfo.secure);
        }
        return this.dummySurface;
    }

    private boolean hasSurfaceForCodec(MediaCodecInfo mediaCodecInfo) {
        Surface surface = this.surface;
        if ((surface == null || !surface.isValid()) && !shouldUseDetachedSurface(mediaCodecInfo) && !shouldUseDummySurface(mediaCodecInfo)) {
            return false;
        }
        return true;
    }

    private static boolean isBufferLate(long j) {
        if (j < -30000) {
            return true;
        }
        return false;
    }

    private static boolean isBufferVeryLate(long j) {
        if (j < -500000) {
            return true;
        }
        return false;
    }

    private void maybeDetectStuckForStuckDetector() {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.detectStuck();
        }
    }

    private void maybeEnableStuckDetector(boolean z) {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.enable(z);
        }
    }

    private void maybeInitializeStuckDetector() {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.initialize(this.eventDispatcher);
        }
    }

    private void maybeNotifyDroppedFrames() {
        if (this.droppedFrames > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.eventDispatcher.droppedFrames(this.droppedFrames, elapsedRealtime - this.droppedFrameAccumulationStartTimeMs);
            this.droppedFrames = 0;
            this.droppedFrameAccumulationStartTimeMs = elapsedRealtime;
        }
    }

    private void maybeNotifyVideoFrameProcessingOffset() {
        int i = this.videoFrameProcessingOffsetCount;
        if (i != 0) {
            this.eventDispatcher.reportVideoFrameProcessingOffset(this.totalVideoFrameProcessingOffsetUs, i);
            this.totalVideoFrameProcessingOffsetUs = 0;
            this.videoFrameProcessingOffsetCount = 0;
        }
    }

    private void maybeNotifyVideoSizeChanged() {
        int i = this.currentWidth;
        if (i != -1 || this.currentHeight != -1) {
            if (this.reportedWidth != i || this.reportedHeight != this.currentHeight || this.reportedUnappliedRotationDegrees != this.currentUnappliedRotationDegrees || this.reportedPixelWidthHeightRatio != this.currentPixelWidthHeightRatio) {
                this.eventDispatcher.videoSizeChanged(i, this.currentHeight, this.currentUnappliedRotationDegrees, this.currentPixelWidthHeightRatio);
                this.reportedWidth = this.currentWidth;
                this.reportedHeight = this.currentHeight;
                this.reportedUnappliedRotationDegrees = this.currentUnappliedRotationDegrees;
                this.reportedPixelWidthHeightRatio = this.currentPixelWidthHeightRatio;
            }
        }
    }

    private void maybeOnDroppedOutputBufferForStuckDetector(int i, boolean z) {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.onDroppedOutputBuffer(i, z);
        }
    }

    private void maybeOnQueueInputBufferForStuckDetector() {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.onQueuedInputBuffer();
        }
    }

    private void maybeOnRenderedOutputBufferForStuckDetector(long j) {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.onRenderedOutputBuffer(j / 1000);
        }
    }

    private void maybeOnSetFrameRateForStuckDetector(float f) {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.onSetFrameRate(f);
        }
    }

    private void maybeOnSkippedOutputBufferForStuckDetector(int i, boolean z) {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.onSkippedOutputBuffer(i, z);
        }
    }

    private void maybeRenotifyRenderedFirstFrame() {
        Surface surface = this.surface;
        if (surface != null && this.haveReportedFirstFrameRenderedForCurrentSurface) {
            this.eventDispatcher.renderedFirstFrame(surface);
        }
    }

    private void maybeRenotifyVideoSizeChanged() {
        int i = this.reportedWidth;
        if (i != -1 || this.reportedHeight != -1) {
            this.eventDispatcher.videoSizeChanged(i, this.reportedHeight, this.reportedUnappliedRotationDegrees, this.reportedPixelWidthHeightRatio);
        }
    }

    private void maybeResetStuckDetector() {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.reset();
        }
    }

    private void maybeStartStuckDetector() {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.start();
        }
    }

    private void maybeStopStuckDetector() {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.stop();
        }
    }

    private void maybeUpdateOnFrameRenderedListener() {
        MediaCodecAdapter codec;
        if (Util.SDK_INT >= 23 && this.tunneling && (codec = getCodec()) != null) {
            this.tunnelingOnFrameRenderedListener = new OnFrameRenderedListenerV23(codec);
        }
    }

    private void maybeUpdateTimeForStuckDetector(long j) {
        VideoStuckDetector videoStuckDetector = this.stuckDetector;
        if (videoStuckDetector != null) {
            videoStuckDetector.updateTime(j / 1000);
        }
    }

    private void notifyFrameMetadataListener(long j, long j2, Format format) {
        VideoFrameMetadataListener videoFrameMetadataListener = this.frameMetadataListener;
        if (videoFrameMetadataListener != null) {
            videoFrameMetadataListener.onVideoFrameAboutToBeRendered(j, j2, format, getCodecOutputMediaFormat());
        }
    }

    private void notifyRenderedFirstFrame() {
        this.eventDispatcher.renderedFirstFrame(this.surface);
        this.haveReportedFirstFrameRenderedForCurrentSurface = true;
    }

    /* access modifiers changed from: private */
    public void onProcessedTunneledEndOfStream() {
        setPendingOutputEndOfStream();
    }

    private void releaseDummySurface() {
        Surface surface = this.dummySurface;
        if (surface != null) {
            surface.release();
            this.dummySurface = null;
        }
    }

    @RequiresApi(29)
    private static void setHdr10PlusInfoV29(MediaCodecAdapter mediaCodecAdapter, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray(IMediaFormat.KEY_HDR10_PLUS_INFO, bArr);
        mediaCodecAdapter.setParameters(bundle);
    }

    private void setOutputSurface(MediaCodecAdapter mediaCodecAdapter, @Nullable Surface surface) {
        int i = Util.SDK_INT;
        if (i >= 23 && surface != null) {
            setOutputSurfaceV23(mediaCodecAdapter, surface);
        } else if (i >= 35) {
            detachOutputSurfaceV35(mediaCodecAdapter);
        } else {
            throw new IllegalStateException();
        }
    }

    private void setSurface(Surface surface) {
        VideoSinkProvider videoSinkProvider;
        boolean z;
        VideoSinkProvider videoSinkProvider2;
        String str = this.TAG;
        Log.d(str, "setSurface is " + surface);
        if (this.surface != surface) {
            this.surface = surface;
            if (this.enableVideoEffect) {
                VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
                if (videoFrameReleaseControl != null) {
                    videoFrameReleaseControl.setOutputSurface(surface);
                }
            } else {
                VideoFrameReleaseOldHelper videoFrameReleaseOldHelper = this.frameReleaseHelper;
                if (videoFrameReleaseOldHelper != null) {
                    videoFrameReleaseOldHelper.onSurfaceChanged(surface);
                }
            }
            this.haveReportedFirstFrameRenderedForCurrentSurface = false;
            int state = getState();
            MediaCodecAdapter codec = getCodec();
            if (codec != null && (!(z = this.enableVideoEffect) || (z && (videoSinkProvider2 = this.videoSinkProvider) != null && !videoSinkProvider2.isInitialized()))) {
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) Assertions.checkNotNull(getCodecInfo());
                boolean hasSurfaceForCodec = hasSurfaceForCodec(mediaCodecInfo);
                if (Util.SDK_INT < 23 || !hasSurfaceForCodec || this.codecNeedsSetOutputSurfaceWorkaround) {
                    releaseCodec();
                    maybeInitCodecOrBypass();
                } else {
                    setOutputSurface(codec, getSurfaceForCodec(mediaCodecInfo));
                }
            }
            if (surface != null) {
                maybeRenotifyVideoSizeChanged();
                clearRenderedFirstFrame();
                if (state == 2) {
                    if (this.enableVideoEffect) {
                        VideoFrameReleaseControl videoFrameReleaseControl2 = this.videoFrameReleaseControl;
                        if (videoFrameReleaseControl2 != null) {
                            videoFrameReleaseControl2.join();
                        }
                    } else {
                        setJoiningDeadlineMs();
                    }
                }
            } else {
                clearReportedVideoSize();
                clearRenderedFirstFrame();
                if (this.enableVideoEffect && (videoSinkProvider = this.videoSinkProvider) != null && videoSinkProvider.isInitialized()) {
                    this.videoSinkProvider.clearOutputSurfaceInfo();
                }
            }
            if (this.enableVideoEffect) {
                maybeUpdateOnFrameRenderedListener();
            }
        } else if (surface != null) {
            maybeRenotifyVideoSizeChanged();
            maybeRenotifyRenderedFirstFrame();
        }
        if (surface != null) {
            setSurfaceViewDestroy(false);
        }
    }

    private void setVideoSinkProvider(VideoSinkProvider videoSinkProvider) {
        if (videoSinkProvider == null) {
            Log.d(this.TAG, "will create a new VideoSinkProvider.");
            this.videoSinkProvider = new CompositingVideoSinkProvider.Builder(this.context).build();
        } else {
            this.videoSinkProvider = videoSinkProvider;
        }
        if (this.videoSinkProvider.getVideoFrameReleaseControl() == null) {
            this.videoSinkProvider.setVideoFrameReleaseControl(new VideoFrameReleaseControl(this.context, this, this.allowedJoiningTimeMs));
            this.videoFrameReleaseControl = (VideoFrameReleaseControl) Assertions.checkStateNotNull(this.videoSinkProvider.getVideoFrameReleaseControl());
            this.videoFrameReleaseInfo = new VideoFrameReleaseControl.FrameReleaseInfo();
        }
    }

    private boolean shouldUseDummySurface(MediaCodecInfo mediaCodecInfo) {
        if (Util.SDK_INT < 23 || this.tunneling || codecNeedsSetOutputSurfaceWorkaround(mediaCodecInfo.name) || (mediaCodecInfo.secure && !DummySurface.isSecureSupported(this.context))) {
            return false;
        }
        return true;
    }

    private void updateRenderedBufferCounter(long j) {
        this.decoderCounters.renderedOutputBufferCount++;
        maybeOnRenderedOutputBufferForStuckDetector(j);
    }

    private void updateSkippedBufferCounters(int i, boolean z) {
        this.decoderCounters.skippedOutputBufferCount += i;
        maybeOnSkippedOutputBufferForStuckDetector(i, z);
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public DecoderReuseEvaluation canReuseCodec(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        int i;
        DecoderReuseEvaluation canReuseCodec = mediaCodecInfo.canReuseCodec(format, format2);
        int i2 = canReuseCodec.discardReasons;
        int i3 = format2.width;
        CodecMaxValues codecMaxValues = this.codecMaxValues;
        if (i3 > codecMaxValues.width || format2.height > codecMaxValues.height) {
            i2 |= 256;
        }
        if (getMaxInputSize(mediaCodecInfo, format2) > this.codecMaxValues.inputSize) {
            i2 |= 64;
        }
        String str = mediaCodecInfo.name;
        if (i2 != 0) {
            i = 0;
        } else {
            i = canReuseCodec.result;
        }
        return new DecoderReuseEvaluation(str, format, format2, i, i2);
    }

    public boolean codecNeedsForceRenderWorkaround() {
        return false;
    }

    public boolean codecNeedsSetOutputSurfaceWorkaround(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (MediaCodecVideoRenderer.class) {
            if (!evaluatedDeviceNeedsSetOutputSurfaceWorkaround) {
                deviceNeedsSetOutputSurfaceWorkaround = evaluateDeviceNeedsSetOutputSurfaceWorkaround();
                evaluatedDeviceNeedsSetOutputSurfaceWorkaround = true;
            }
        }
        return deviceNeedsSetOutputSurfaceWorkaround;
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public void configureCodec(MediaCodecInfo mediaCodecInfo, MediaCodecAdapter mediaCodecAdapter, Format format, @Nullable MediaCrypto mediaCrypto, float f) {
        int i;
        String str = mediaCodecInfo.codecMimeType;
        CodecMaxValues codecMaxValues = getCodecMaxValues(mediaCodecInfo, format, getStreamFormats());
        this.codecMaxValues = codecMaxValues;
        boolean z = this.deviceNeedsNoPostProcessWorkaround;
        int i2 = 0;
        if (this.tunneling) {
            i = this.tunnelingAudioSessionId;
        } else {
            i = 0;
        }
        MediaFormat mediaFormat = getMediaFormat(format, str, codecMaxValues, f, z, i);
        Surface surfaceForCodec = getSurfaceForCodec(mediaCodecInfo);
        if (this.surface == null && mediaCodecInfo.detachedSurfaceSupported && Util.SDK_INT >= 35) {
            i2 = 8;
        }
        mediaCodecAdapter.configure(mediaFormat, surfaceForCodec, mediaCrypto, i2);
        if (Util.SDK_INT >= 23 && this.tunneling) {
            this.tunnelingOnFrameRenderedListener = new OnFrameRenderedListenerV23(mediaCodecAdapter);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public MediaCodecDecoderException createDecoderException(Throwable th, @Nullable MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecVideoDecoderException(th, mediaCodecInfo, this.surface);
    }

    @RequiresApi(35)
    public void detachOutputSurfaceV35(MediaCodecAdapter mediaCodecAdapter) {
        mediaCodecAdapter.detachOutputSurface();
    }

    public void dropOutputBuffer(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        TraceUtil.beginSection("dropVideoBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i, false);
        TraceUtil.endSection();
        if (this.enableVideoEffect) {
            updateDroppedBufferCounters(0, 1);
        } else {
            updateDroppedBufferCounters(1, false);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public void enableMayRenderStartOfStream() {
        VideoFrameReleaseControl videoFrameReleaseControl;
        if (this.enableVideoEffect && (videoFrameReleaseControl = this.videoFrameReleaseControl) != null) {
            videoFrameReleaseControl.allowReleaseFirstFrameBeforeStarted();
        }
    }

    public CodecMaxValues getCodecMaxValues(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        boolean z;
        int codecMaxInputSize;
        int i = format.width;
        int i2 = format.height;
        int maxInputSize = getMaxInputSize(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            if (!(maxInputSize == -1 || (codecMaxInputSize = getCodecMaxInputSize(mediaCodecInfo, format.sampleMimeType, format.width, format.height)) == -1)) {
                maxInputSize = Math.min((int) (((float) maxInputSize) * 1.5f), codecMaxInputSize);
            }
            return new CodecMaxValues(i, i2, maxInputSize);
        }
        int length = formatArr.length;
        boolean z2 = false;
        for (int i3 = 0; i3 < length; i3++) {
            Format format2 = formatArr[i3];
            if (format.colorInfo != null && format2.colorInfo == null) {
                format2 = format2.buildUpon().setColorInfo(format.colorInfo).build();
            }
            if (mediaCodecInfo.canReuseCodec(format, format2).result != 0) {
                int i4 = format2.width;
                if (i4 == -1 || format2.height == -1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 |= z;
                i = Math.max(i, i4);
                i2 = Math.max(i2, format2.height);
                maxInputSize = Math.max(maxInputSize, getMaxInputSize(mediaCodecInfo, format2));
            }
        }
        if (z2) {
            Log.w(this.TAG, "Resolutions unknown. Codec max resolution: " + i + "x" + i2);
            Point codecMaxSize = getCodecMaxSize(mediaCodecInfo, format);
            if (codecMaxSize != null) {
                i = Math.max(i, codecMaxSize.x);
                i2 = Math.max(i2, codecMaxSize.y);
                maxInputSize = Math.max(maxInputSize, getCodecMaxInputSize(mediaCodecInfo, format.sampleMimeType, i, i2));
                Log.w(this.TAG, "Codec max resolution adjusted to: " + i + "x" + i2);
            }
        }
        return new CodecMaxValues(i, i2, maxInputSize);
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean getCodecNeedsEosPropagation() {
        if (!this.tunneling || Util.SDK_INT >= 23) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public float getCodecOperatingRateV23(float f, Format format, Format[] formatArr) {
        float f2 = -1.0f;
        for (Format format2 : formatArr) {
            float f3 = format2.frameRate;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f) {
            return -1.0f;
        }
        return f2 * f;
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public List<MediaCodecInfo> getDecoderInfos(MediaCodecSelector mediaCodecSelector, Format format, boolean z) {
        return getDecoderInfos(mediaCodecSelector, format, z, this.tunneling);
    }

    public DropFrameManager getDropFrameManager() {
        return null;
    }

    @Override // com.oplus.tbl.exoplayer2.BaseRenderer
    public long getLastPresentTimeUs() {
        return this.lastBufferPresentationTimeUs;
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(21)
    public MediaFormat getMediaFormat(Format format, String str, CodecMaxValues codecMaxValues, float f, boolean z, int i) {
        Pair<Integer, Integer> codecProfileAndLevel;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str);
        mediaFormat.setInteger("width", format.width);
        mediaFormat.setInteger("height", format.height);
        MediaFormatUtil.setCsdBuffers(mediaFormat, format.initializationData);
        MediaFormatUtil.maybeSetFloat(mediaFormat, IMediaFormat.KEY_FRAME_RATE, format.frameRate);
        MediaFormatUtil.maybeSetInteger(mediaFormat, IMediaFormat.KEY_ROTATION, format.rotationDegrees);
        MediaFormatUtil.maybeSetColorInfo(mediaFormat, format.colorInfo);
        if ("video/dolby-vision".equals(format.sampleMimeType) && (codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format)) != null) {
            MediaFormatUtil.maybeSetInteger(mediaFormat, IMediaFormat.KEY_PROFILE, ((Integer) codecProfileAndLevel.first).intValue());
        }
        mediaFormat.setInteger(IMediaFormat.KEY_MAX_WIDTH, codecMaxValues.width);
        mediaFormat.setInteger(IMediaFormat.KEY_MAX_HEIGHT, codecMaxValues.height);
        MediaFormatUtil.maybeSetInteger(mediaFormat, IMediaFormat.KEY_MAX_INPUT_SIZE, codecMaxValues.inputSize);
        if (Util.SDK_INT >= 23) {
            mediaFormat.setInteger(IMediaFormat.KEY_PRIORITY, 0);
            if (f != -1.0f) {
                mediaFormat.setFloat(IMediaFormat.KEY_OPERATING_RATE, f);
            }
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            configureTunnelingV21(mediaFormat, i);
        }
        return mediaFormat;
    }

    @Override // com.oplus.tbl.exoplayer2.Renderer, com.oplus.tbl.exoplayer2.RendererCapabilities
    public String getName() {
        return MEDIA_CODEC_VIDEO_RENDERER;
    }

    @Override // com.oplus.tbl.exoplayer2.BaseRenderer
    public boolean getRenderedFirstFrame() {
        return this.renderedFirstFrameAfterReset;
    }

    public Surface getSurface() {
        return this.surface;
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    @TargetApi(29)
    public void handleInputBufferSupplementalData(DecoderInputBuffer decoderInputBuffer) {
        if (this.codecHandlesHdr10PlusOutOfBandMetadata) {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(decoderInputBuffer.supplementalData);
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b != -75 || s != 60 || s2 != 1 || b2 != 4) {
                    return;
                }
                if (b3 == 0 || b3 == 1) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    setHdr10PlusInfoV29(getCodec(), bArr);
                }
            }
        }
    }

    @Override // com.oplus.tbl.exoplayer2.BaseRenderer, com.oplus.tbl.exoplayer2.PlayerMessage.Target
    public void handleMessage(int i, @Nullable Object obj) {
        VideoSinkProvider videoSinkProvider;
        VideoFrameReleaseControl videoFrameReleaseControl;
        Surface surface;
        if (i == 1) {
            setSurface((Surface) obj);
        } else if (i == 4) {
            this.scalingMode = ((Integer) Assertions.checkNotNull(obj)).intValue();
            MediaCodecAdapter codec = getCodec();
            if (codec != null) {
                codec.setVideoScalingMode(this.scalingMode);
            }
        } else if (i == 6) {
            VideoFrameMetadataListener videoFrameMetadataListener = (VideoFrameMetadataListener) obj;
            this.frameMetadataListener = videoFrameMetadataListener;
            if (this.enableVideoEffect && (videoSinkProvider = this.videoSinkProvider) != null) {
                videoSinkProvider.setVideoFrameMetadataListener(videoFrameMetadataListener);
            }
        } else if (i == 102) {
            int intValue = ((Integer) Assertions.checkNotNull(obj)).intValue();
            if (this.tunnelingAudioSessionId != intValue) {
                this.tunnelingAudioSessionId = intValue;
                if (this.tunneling) {
                    releaseCodec();
                }
            }
        } else if (i == 20000) {
            this.dynamicWallpaperEnabled.set(((Boolean) obj).booleanValue());
        } else if (i != 30000) {
            if (i == 11000) {
                maybeResetStuckDetector();
            } else if (i != 11001) {
                switch (i) {
                    case 12:
                        if (getDropFrameManager() != null) {
                            String str = this.TAG;
                            StringBuilder sb = new StringBuilder("MSG_SET_DROP_FRAME_POLICY:");
                            Integer num = (Integer) obj;
                            sb.append(num.intValue());
                            Log.d(str, sb.toString());
                            getDropFrameManager().initialize(num.intValue());
                            return;
                        }
                        return;
                    case 13:
                        if (this.enableVideoEffect) {
                            setVideoSinkProvider(this.videoSinkProvider);
                            setVideoEffects((List) Assertions.checkNotNull(obj));
                            Log.d(this.TAG, "VideoEffect has success setting.");
                            return;
                        }
                        return;
                    case 14:
                        if (this.enableVideoEffect && (videoFrameReleaseControl = this.videoFrameReleaseControl) != null) {
                            videoFrameReleaseControl.setChangeFrameRateStrategy(((Integer) Assertions.checkNotNull(obj)).intValue());
                            return;
                        }
                        return;
                    case 15:
                        if (this.enableVideoEffect) {
                            this.outputResolution = (Size) Assertions.checkNotNull(obj);
                            String str2 = this.TAG;
                            Log.d(str2, "VideoEffect MSG_SET_VIDEO_OUTPUT_RESOLUTION width " + this.outputResolution.getWidth() + " height " + this.outputResolution.getHeight());
                            VideoSinkProvider videoSinkProvider2 = this.videoSinkProvider;
                            if (videoSinkProvider2 != null && videoSinkProvider2.isInitialized() && ((Size) Assertions.checkNotNull(this.outputResolution)).getWidth() != 0 && ((Size) Assertions.checkNotNull(this.outputResolution)).getHeight() != 0 && (surface = this.surface) != null) {
                                this.videoSinkProvider.setOutputSurfaceInfo(surface, (Size) Assertions.checkNotNull(this.outputResolution));
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        super.handleMessage(i, obj);
                        return;
                }
            } else {
                maybeEnableStuckDetector(((Boolean) obj).booleanValue());
            }
        } else if (this.enableVideoEffect && this.videoSinkProvider != null) {
            Log.d(this.TAG, " VideoEffect MSG_SET_VIDEO_OUTPUT_COLOR_INFO ");
            this.videoSinkProvider.setOutputColorInfo(true, ((Integer) Assertions.checkNotNull(obj)).intValue());
        }
    }

    @Override // com.oplus.tbl.exoplayer2.BaseRenderer, com.oplus.tbl.exoplayer2.Renderer
    public boolean isAbnormalSurface() {
        Surface surface = this.surface;
        if (surface == null || surface == this.dummySurface) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean isBufferFull() {
        if (codecNeedsForceRenderWorkaround()) {
            if (this.buffersInCodecCount > 1) {
                return true;
            }
            return false;
        } else if (!this.dynamicWallpaperEnabled.get() || this.buffersInCodecCount < 3) {
            return false;
        } else {
            return true;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer, com.oplus.tbl.exoplayer2.Renderer
    public boolean isEnded() {
        VideoSink videoSink;
        if (!super.isEnded() || ((videoSink = this.videoSink) != null && !videoSink.isEnded())) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.tbl.exoplayer2.Renderer
    public boolean isReachEndPosition(long j) {
        return this.mIsReachedEndPosition;
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer, com.oplus.tbl.exoplayer2.Renderer
    public boolean isReady() {
        VideoSink videoSink;
        boolean z = false;
        if (this.enableVideoEffect) {
            if (super.isReady() && ((videoSink = this.videoSink) == null || videoSink.isReady())) {
                z = true;
            }
            if (!z || (this.surface == null && getCodec() != null && !this.tunneling)) {
                return this.videoFrameReleaseControl.isReady(z);
            }
            return true;
        } else if (super.isReady() && (this.renderedFirstFrameAfterReset || this.surface == null || getCodec() == null || this.tunneling)) {
            this.joiningDeadlineMs = -9223372036854775807L;
            return true;
        } else if (this.joiningDeadlineMs == -9223372036854775807L) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.joiningDeadlineMs) {
                return true;
            }
            this.joiningDeadlineMs = -9223372036854775807L;
            return false;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public void maybeDetectStuck() {
        maybeDetectStuckForStuckDetector();
    }

    public boolean maybeDropBuffersToKeyframe(long j, boolean z) {
        VideoSink videoSink;
        int skipSource = skipSource(j);
        if (skipSource == 0) {
            return false;
        }
        if (!this.enableVideoEffect) {
            this.decoderCounters.droppedToKeyframeCount++;
            int i = this.buffersInCodecCount + skipSource;
            if (z) {
                updateSkippedBufferCounters(i, true);
            } else {
                updateDroppedBufferCounters(i, true);
            }
        } else if (z) {
            DecoderCounters decoderCounters = this.decoderCounters;
            decoderCounters.skippedInputBufferCount += skipSource;
            decoderCounters.skippedOutputBufferCount += this.buffersInCodecCount;
        } else {
            this.decoderCounters.droppedToKeyframeCount++;
            updateDroppedBufferCounters(skipSource, this.buffersInCodecCount);
        }
        flushOrReinitializeCodec();
        if (this.enableVideoEffect && (videoSink = this.videoSink) != null) {
            videoSink.flush();
            Log.d(this.TAG, "VideoEffect VideoSink DropBuffersToKeyframe and flush");
        }
        return true;
    }

    public void maybeNotifyRenderedFirstFrame() {
        this.renderedFirstFrameAfterEnable = true;
        if (!this.renderedFirstFrameAfterReset) {
            this.renderedFirstFrameAfterReset = true;
            this.fastRendererTimeUs = -9223372036854775807L;
            this.eventDispatcher.renderedFirstFrame(this.surface);
            this.haveReportedFirstFrameRenderedForCurrentSurface = true;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public void maybeUpdateDetectorTime(long j) {
        maybeUpdateTimeForStuckDetector(j);
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public void onCodecInitialized(String str, long j, long j2) {
        this.eventDispatcher.decoderInitialized(str, j, j2, this.isFormatExceededSpec);
        this.codecNeedsSetOutputSurfaceWorkaround = codecNeedsSetOutputSurfaceWorkaround(str);
        this.codecHandlesHdr10PlusOutOfBandMetadata = ((MediaCodecInfo) Assertions.checkNotNull(getCodecInfo())).isHdr10PlusOutOfBandMetadataSupported();
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public void onCodecReleased(String str) {
        this.eventDispatcher.decoderReleased(str);
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer, com.oplus.tbl.exoplayer2.BaseRenderer
    public void onDisabled() {
        clearReportedVideoSize();
        clearRenderedFirstFrame();
        this.haveReportedFirstFrameRenderedForCurrentSurface = false;
        if (this.enableVideoEffect) {
            VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
            if (videoFrameReleaseControl != null) {
                videoFrameReleaseControl.onDisabled();
            }
        } else {
            VideoFrameReleaseOldHelper videoFrameReleaseOldHelper = this.frameReleaseHelper;
            if (videoFrameReleaseOldHelper != null) {
                videoFrameReleaseOldHelper.onDisabled();
            }
        }
        this.tunnelingOnFrameRenderedListener = null;
        try {
            super.onDisabled();
        } finally {
            this.eventDispatcher.disabled(this.decoderCounters);
            if (this.enableVideoEffect) {
                this.eventDispatcher.videoSizeChanged(0, 0, 0, 1.0f);
            }
        }
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer, com.oplus.tbl.exoplayer2.BaseRenderer
    public void onEnabled(boolean z, boolean z2) {
        boolean z3;
        super.onEnabled(z, z2);
        boolean z4 = getConfiguration().tunneling;
        if (!z4 || this.tunnelingAudioSessionId != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        Assertions.checkState(z3);
        if (this.tunneling != z4) {
            this.tunneling = z4;
            releaseCodec();
        }
        this.eventDispatcher.enabled(this.decoderCounters);
        if (this.enableVideoEffect) {
            VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
            if (videoFrameReleaseControl != null) {
                videoFrameReleaseControl.onEnabled(z2);
            }
        } else {
            VideoFrameReleaseOldHelper videoFrameReleaseOldHelper = this.frameReleaseHelper;
            if (videoFrameReleaseOldHelper != null) {
                videoFrameReleaseOldHelper.onEnabled();
            }
        }
        this.mayRenderFirstFrameAfterEnableIfNotStarted = z2;
        this.renderedFirstFrameAfterEnable = false;
    }

    @Override // com.oplus.tbl.exoplayer2.BaseRenderer
    public void onInit() {
        if (this.enableVideoEffect && this.videoSinkProvider != null && this.videoFrameReleaseControl != null) {
            super.onInit();
            Clock clock = getClock();
            this.videoFrameReleaseControl.setClock(clock);
            this.videoSinkProvider.setClock(clock);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    @Nullable
    public DecoderReuseEvaluation onInputFormatChanged(FormatHolder formatHolder) {
        DecoderReuseEvaluation onInputFormatChanged = super.onInputFormatChanged(formatHolder);
        this.eventDispatcher.inputFormatChanged(formatHolder.format, onInputFormatChanged);
        maybeOnSetFrameRateForStuckDetector(formatHolder.format.frameRate);
        return onInputFormatChanged;
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public void onOutputFormatChanged(Format format, @Nullable MediaFormat mediaFormat) {
        boolean z;
        int i;
        int i2;
        MediaCodecAdapter codec = getCodec();
        if (codec != null) {
            codec.setVideoScalingMode(this.scalingMode);
        }
        int i3 = format.displayWidth;
        int i4 = format.displayHeight;
        if (this.tunneling) {
            this.currentWidth = format.width;
            this.currentHeight = format.height;
        } else {
            Assertions.checkNotNull(mediaFormat);
            if (!mediaFormat.containsKey(KEY_CROP_RIGHT) || !mediaFormat.containsKey(KEY_CROP_LEFT) || !mediaFormat.containsKey(KEY_CROP_BOTTOM) || !mediaFormat.containsKey(KEY_CROP_TOP)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                i = (mediaFormat.getInteger(KEY_CROP_RIGHT) - mediaFormat.getInteger(KEY_CROP_LEFT)) + 1;
            } else {
                i = mediaFormat.getInteger("width");
            }
            this.currentWidth = i;
            if (z) {
                i2 = (mediaFormat.getInteger(KEY_CROP_BOTTOM) - mediaFormat.getInteger(KEY_CROP_TOP)) + 1;
            } else {
                i2 = mediaFormat.getInteger("height");
            }
            this.currentHeight = i2;
        }
        float f = format.pixelWidthHeightRatio;
        this.currentPixelWidthHeightRatio = f;
        if (Util.SDK_INT >= 21) {
            int i5 = format.rotationDegrees;
            if (i5 == 90 || i5 == 270) {
                int i6 = this.currentWidth;
                this.currentWidth = this.currentHeight;
                this.currentHeight = i6;
                this.currentPixelWidthHeightRatio = 1.0f / f;
                i4 = i3;
                i3 = i4;
            }
        } else {
            this.currentUnappliedRotationDegrees = format.rotationDegrees;
        }
        if (this.enableVideoEffect) {
            VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
            if (videoFrameReleaseControl != null) {
                videoFrameReleaseControl.setFrameRate(format.frameRate);
            }
            if (this.videoSink != null && mediaFormat != null) {
                onReadyToRegisterVideoSinkInputStream();
                ((VideoSink) Assertions.checkNotNull(this.videoSink)).registerInputStream(1, format.buildUpon().setWidth(this.currentWidth).setHeight(this.currentHeight).setDisplayWidth(i3).setDisplayHeight(i4).setRotationDegrees(this.currentUnappliedRotationDegrees).setPixelWidthHeightRatio(this.currentPixelWidthHeightRatio).build());
                Log.d(this.TAG, "VideoEffect FormatChanged:" + format);
                return;
            }
            return;
        }
        VideoFrameReleaseOldHelper videoFrameReleaseOldHelper = this.frameReleaseHelper;
        if (videoFrameReleaseOldHelper != null) {
            videoFrameReleaseOldHelper.onFormatChanged(format.frameRate);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer, com.oplus.tbl.exoplayer2.BaseRenderer
    public void onPositionReset(long j, boolean z) {
        if (this.enableVideoEffect) {
            VideoSink videoSink = this.videoSink;
            if (videoSink != null) {
                videoSink.flush();
            }
            super.onPositionReset(j, z);
            VideoSinkProvider videoSinkProvider = this.videoSinkProvider;
            if (videoSinkProvider != null && videoSinkProvider.isInitialized()) {
                this.videoSinkProvider.setStreamOffsetUs(getOutputStreamOffsetUs());
            }
            VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
            if (videoFrameReleaseControl != null) {
                videoFrameReleaseControl.reset();
                if (z) {
                    this.videoFrameReleaseControl.join();
                }
            }
            maybeUpdateOnFrameRenderedListener();
            clearRenderedFirstFrame();
            this.lastBufferPresentationTimeUs = -9223372036854775807L;
            this.initialPositionUs = -9223372036854775807L;
            this.fastRendererTimeUs = -9223372036854775807L;
            this.consecutiveDroppedFrameCount = 0;
            return;
        }
        super.onPositionReset(j, z);
        clearRenderedFirstFrame();
        VideoFrameReleaseOldHelper videoFrameReleaseOldHelper = this.frameReleaseHelper;
        if (videoFrameReleaseOldHelper != null) {
            videoFrameReleaseOldHelper.onPositionReset();
        }
        this.lastBufferPresentationTimeUs = -9223372036854775807L;
        this.initialPositionUs = -9223372036854775807L;
        this.fastRendererTimeUs = -9223372036854775807L;
        this.consecutiveDroppedFrameCount = 0;
        if (z) {
            setJoiningDeadlineMs();
        } else {
            this.joiningDeadlineMs = -9223372036854775807L;
        }
        maybeUpdateDetectorTime(j);
    }

    @Override // com.oplus.tbl.exoplayer2.BaseRenderer
    public void onPositionResetInGop(long j, boolean z) {
        if (this.lastBufferPresentationTimeUs >= j) {
            v61.c(gq.a("invalid positionUs:", j, ",lastBufferPresentationTimeUs:"), this.lastBufferPresentationTimeUs, this.TAG);
            return;
        }
        this.needDropFrame = true;
        clearRenderedFirstFrame();
        this.initialPositionUs = -9223372036854775807L;
        this.fastRendererTimeUs = -9223372036854775807L;
        maybeUpdateDetectorTime(j);
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    public void onProcessedOutputBuffer(long j) {
        super.onProcessedOutputBuffer(j);
        if (!this.tunneling) {
            this.buffersInCodecCount--;
            if (codecNeedsForceRenderWorkaround()) {
                FrameTimeRecorder.getInstance().recordQueuedCodecFrameTime(j, 2);
            }
        }
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public void onProcessedStreamChange() {
        VideoFrameReleaseControl videoFrameReleaseControl;
        super.onProcessedStreamChange();
        clearRenderedFirstFrame();
        if (this.enableVideoEffect && (videoFrameReleaseControl = this.videoFrameReleaseControl) != null) {
            videoFrameReleaseControl.onProcessedStreamChange();
            maybeUpdateOnFrameRenderedListener();
            VideoSinkProvider videoSinkProvider = this.videoSinkProvider;
            if (videoSinkProvider != null && videoSinkProvider.isInitialized()) {
                this.videoSinkProvider.setStreamOffsetUs(getOutputStreamOffsetUs());
            }
        }
    }

    public void onProcessedTunneledBuffer(long j) {
        updateOutputFormatForTime(j);
        maybeNotifyVideoSizeChanged();
        this.decoderCounters.renderedOutputBufferCount++;
        maybeNotifyRenderedFirstFrame();
        onProcessedOutputBuffer(j);
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    public void onQueueInputBuffer(DecoderInputBuffer decoderInputBuffer) {
        boolean z = this.tunneling;
        if (!z) {
            this.buffersInCodecCount++;
        }
        if (Util.SDK_INT < 23 && z) {
            onProcessedTunneledBuffer(decoderInputBuffer.timeUs);
        }
        if (codecNeedsForceRenderWorkaround()) {
            FrameTimeRecorder.getInstance().recordQueuedCodecFrameTime(decoderInputBuffer.timeUs, 1);
        }
        maybeOnQueueInputBufferForStuckDetector();
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    public void onReadyToInitializeCodec(Format format) {
        VideoSinkProvider videoSinkProvider;
        VideoSinkProvider videoSinkProvider2;
        Size size;
        if (this.enableVideoEffect) {
            if (this.mHasEffects && !this.hasInitializedPlayback && (videoSinkProvider2 = this.videoSinkProvider) != null && !videoSinkProvider2.isInitialized()) {
                try {
                    this.videoSinkProvider.initialize(format);
                    this.videoSinkProvider.setStreamOffsetUs(getOutputStreamOffsetUs());
                    VideoFrameMetadataListener videoFrameMetadataListener = this.frameMetadataListener;
                    if (videoFrameMetadataListener != null) {
                        this.videoSinkProvider.setVideoFrameMetadataListener(videoFrameMetadataListener);
                    }
                    Surface surface = this.surface;
                    if (!(surface == null || (size = this.outputResolution) == null)) {
                        this.videoSinkProvider.setOutputSurfaceInfo(surface, size);
                    }
                } catch (VideoSink.VideoSinkException e) {
                    throw createRendererException(e, format, 7000);
                }
            }
            if (this.videoSink == null && (videoSinkProvider = this.videoSinkProvider) != null && videoSinkProvider.isInitialized()) {
                VideoSink sink = this.videoSinkProvider.getSink();
                this.videoSink = sink;
                sink.setListener(new VideoSink.Listener() { // from class: com.oplus.tbl.exoplayer2.video.MediaCodecVideoRenderer.1
                    @Override // com.oplus.tbl.exoplayer2.video.VideoSink.Listener
                    public void onError(VideoSink videoSink, VideoSink.VideoSinkException videoSinkException) {
                        MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
                        mediaCodecVideoRenderer.setPendingPlaybackException(mediaCodecVideoRenderer.createRendererException(videoSinkException, videoSinkException.format, (int) PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED));
                    }

                    @Override // com.oplus.tbl.exoplayer2.video.VideoSink.Listener
                    public void onFirstFrameRendered(VideoSink videoSink) {
                        if (MediaCodecVideoRenderer.this.surface != null) {
                            MediaCodecVideoRenderer.this.maybeNotifyRenderedFirstFrame();
                        }
                        Log.d(MediaCodecVideoRenderer.this.TAG, "VideoEffect render first frame");
                    }

                    @Override // com.oplus.tbl.exoplayer2.video.VideoSink.Listener
                    public void onFrameDropped(VideoSink videoSink) {
                        if (MediaCodecVideoRenderer.this.surface != null) {
                            MediaCodecVideoRenderer.this.updateDroppedBufferCounters(0, 1);
                        }
                    }

                    @Override // com.oplus.tbl.exoplayer2.video.VideoSink.Listener
                    public void onVideoSizeChanged(VideoSink videoSink, VideoSize videoSize) {
                        String str = MediaCodecVideoRenderer.this.TAG;
                        StringBuilder sb = new StringBuilder("VideoEffect VideoSizeChanged width ");
                        sb.append(videoSize.width);
                        sb.append(" height ");
                        ci5.a(sb, videoSize.height, str);
                    }
                }, MoreExecutors.directExecutor());
            }
            this.hasInitializedPlayback = true;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.BaseRenderer
    public void onRelease() {
        super.onRelease();
        VideoSinkProvider videoSinkProvider = this.videoSinkProvider;
        if (videoSinkProvider != null) {
            videoSinkProvider.release();
        }
        if (this.mExpectedPresentationTimeEndUs != -9223372036854775807L) {
            this.mExpectedPresentationTimeEndUs = -9223372036854775807L;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer, com.oplus.tbl.exoplayer2.BaseRenderer
    public void onReset() {
        try {
            super.onReset();
            boolean z = this.enableVideoEffect;
            if (z) {
                this.hasInitializedPlayback = false;
                if (z) {
                    VideoSink videoSink = this.videoSink;
                    if (videoSink != null) {
                        videoSink.flush();
                    }
                    VideoSinkProvider videoSinkProvider = this.videoSinkProvider;
                    if (!(videoSinkProvider == null || this.videoFrameReleaseControl == null)) {
                        videoSinkProvider.release();
                        this.videoSinkProvider = null;
                        this.videoSink = null;
                        this.videoFrameReleaseControl.reset();
                        this.videoFrameReleaseControl = null;
                        this.videoFrameReleaseInfo = null;
                    }
                    maybeUpdateOnFrameRenderedListener();
                    clearRenderedFirstFrame();
                    this.lastBufferPresentationTimeUs = -9223372036854775807L;
                    this.initialPositionUs = -9223372036854775807L;
                    this.fastRendererTimeUs = -9223372036854775807L;
                    this.consecutiveDroppedFrameCount = 0;
                }
            }
            releaseDummySurface();
            if (this.mExpectedPresentationTimeEndUs != -9223372036854775807L) {
                this.mExpectedPresentationTimeEndUs = -9223372036854775807L;
            }
        } catch (Throwable th) {
            if (this.enableVideoEffect) {
                this.hasInitializedPlayback = false;
                if (this.enableVideoEffect) {
                    VideoSink videoSink2 = this.videoSink;
                    if (videoSink2 != null) {
                        videoSink2.flush();
                    }
                    VideoSinkProvider videoSinkProvider2 = this.videoSinkProvider;
                    if (!(videoSinkProvider2 == null || this.videoFrameReleaseControl == null)) {
                        videoSinkProvider2.release();
                        this.videoSinkProvider = null;
                        this.videoSink = null;
                        this.videoFrameReleaseControl.reset();
                        this.videoFrameReleaseControl = null;
                        this.videoFrameReleaseInfo = null;
                    }
                    maybeUpdateOnFrameRenderedListener();
                    clearRenderedFirstFrame();
                    this.lastBufferPresentationTimeUs = -9223372036854775807L;
                    this.initialPositionUs = -9223372036854775807L;
                    this.fastRendererTimeUs = -9223372036854775807L;
                    this.consecutiveDroppedFrameCount = 0;
                }
            }
            releaseDummySurface();
            if (this.mExpectedPresentationTimeEndUs != -9223372036854775807L) {
                this.mExpectedPresentationTimeEndUs = -9223372036854775807L;
            }
            throw th;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.BaseRenderer
    public void onSetFastRendererPosition(long j, boolean z) {
        v61.c(gq.a("onSetFastRendererPosition positionUs:", j, ", initialPositionUs:"), this.initialPositionUs, this.TAG);
        this.fastRendererTimeUs = j;
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer, com.oplus.tbl.exoplayer2.BaseRenderer
    public void onStarted() {
        super.onStarted();
        this.droppedFrames = 0;
        this.droppedFrameAccumulationStartTimeMs = SystemClock.elapsedRealtime();
        this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
        this.totalVideoFrameProcessingOffsetUs = 0;
        this.videoFrameProcessingOffsetCount = 0;
        if (this.enableVideoEffect) {
            VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
            if (videoFrameReleaseControl != null) {
                videoFrameReleaseControl.onStarted();
            }
        } else {
            VideoFrameReleaseOldHelper videoFrameReleaseOldHelper = this.frameReleaseHelper;
            if (videoFrameReleaseOldHelper != null) {
                videoFrameReleaseOldHelper.onStarted();
            }
        }
        maybeStartStuckDetector();
        this.mIsReachedEndPosition = false;
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer, com.oplus.tbl.exoplayer2.BaseRenderer
    public void onStopped() {
        maybeStopStuckDetector();
        this.joiningDeadlineMs = -9223372036854775807L;
        maybeNotifyDroppedFrames();
        maybeNotifyVideoFrameProcessingOffset();
        if (this.enableVideoEffect) {
            VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
            if (videoFrameReleaseControl != null) {
                videoFrameReleaseControl.onStopped();
            }
        } else {
            VideoFrameReleaseOldHelper videoFrameReleaseOldHelper = this.frameReleaseHelper;
            if (videoFrameReleaseOldHelper != null) {
                videoFrameReleaseOldHelper.onStopped();
            }
        }
        super.onStopped();
        this.mIsReachedEndPosition = false;
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean processOutputBuffer(long j, long j2, @Nullable MediaCodecAdapter mediaCodecAdapter, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format) {
        boolean z3;
        long j4 = j3;
        Assertions.checkNotNull(mediaCodecAdapter);
        if (this.initialPositionUs == -9223372036854775807L) {
            this.initialPositionUs = j;
        }
        if (j4 >= this.initialPositionUs) {
            this.needDropFrame = false;
        }
        if (j4 != this.lastBufferPresentationTimeUs) {
            if (this.enableVideoEffect) {
                VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
                if (videoFrameReleaseControl != null) {
                    videoFrameReleaseControl.onNextFrame(j4);
                }
            } else {
                VideoFrameReleaseOldHelper videoFrameReleaseOldHelper = this.frameReleaseHelper;
                if (videoFrameReleaseOldHelper != null) {
                    videoFrameReleaseOldHelper.onNextFrame(j4);
                }
            }
            this.lastBufferPresentationTimeUs = j4;
        }
        long outputStreamOffsetUs = getOutputStreamOffsetUs();
        long j5 = j4 - outputStreamOffsetUs;
        if ((z && !z2) || this.needDropFrame) {
            long j6 = this.fastRendererTimeUs;
            if (j6 == -9223372036854775807L || j6 > this.lastBufferPresentationTimeUs) {
                String str = this.TAG;
                StringBuilder sb = new StringBuilder("needDropFrame:");
                sb.append(this.needDropFrame);
                sb.append(", preTimeUs:");
                sb.append(j5);
                sb.append(",initTimeUs:");
                v61.c(sb, this.initialPositionUs, str);
                skipOutputBuffer(mediaCodecAdapter, i, j5);
                return true;
            }
        }
        if (getDropFrameManager() != null && getDropFrameManager().isAvailable()) {
            if (!getDropFrameManager().canRender(j4)) {
                String str2 = this.TAG;
                Log.d(str2, "can't render bufferPresentationTimeUs:" + j4);
                skipOutputBuffer(mediaCodecAdapter, i, j5);
                return true;
            }
            j4 = getDropFrameManager().adjustPresentTimeUs(j4);
            j5 = j4 - outputStreamOffsetUs;
        }
        double playbackSpeed = (double) getPlaybackSpeed();
        boolean z4 = getState() == 2;
        long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j7 = (long) (((double) (j4 - j)) / playbackSpeed);
        if (z4) {
            j7 -= elapsedRealtime - j2;
        }
        if (this.surface != null || ((z3 = this.enableVideoEffect) && (!z3 || this.videoSinkProvider.isInitialized()))) {
            VideoSink videoSink = this.videoSink;
            if (videoSink != null) {
                try {
                    videoSink.render(j, j2);
                    long registerInputFrame = this.videoSink.registerInputFrame(j5, z2);
                    if (registerInputFrame == -9223372036854775807L) {
                        return false;
                    }
                    renderOutputBuffer(mediaCodecAdapter, i, j5, registerInputFrame);
                    return true;
                } catch (VideoSink.VideoSinkException e) {
                    throw createRendererException(e, e.format, PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED);
                }
            } else {
                long j8 = elapsedRealtime - this.lastRenderRealtimeUs;
                if (this.joiningDeadlineMs == -9223372036854775807L && j >= outputStreamOffsetUs && ((this.renderedFirstFrameAfterEnable ? !this.renderedFirstFrameAfterReset : !(!z4 && !this.mayRenderFirstFrameAfterEnableIfNotStarted)) || (z4 && shouldForceRenderOutputBuffer(j7, j8)))) {
                    long nanoTime = System.nanoTime();
                    notifyFrameMetadataListener(j5, nanoTime, format);
                    if (Util.SDK_INT >= 21 && !codecNeedsForceRenderWorkaround()) {
                        renderOutputBufferV21(mediaCodecAdapter, i, j5, nanoTime);
                    } else if (codecNeedsForceRenderWorkaround()) {
                        int frameCountQueuedInCodec = FrameTimeRecorder.getInstance().getFrameCountQueuedInCodec() + FrameTimeRecorder.getInstance().getFrameCountBuffered();
                        if (frameCountQueuedInCodec >= 3 && j8 < 10000) {
                            String str3 = this.TAG;
                            Log.d(str3, "need to drop buffer " + j5 + " for total count " + frameCountQueuedInCodec);
                            dropOutputBuffer(mediaCodecAdapter, i, j5);
                            FrameTimeRecorder.getInstance().recordReleaseFrameTime(j5);
                            FrameTimeRecorder.getInstance().calculateFrameElapsedTime(j5);
                            updateVideoFrameProcessingOffsetCounters(j7);
                            return true;
                        } else if (j8 <= 10000) {
                            return false;
                        } else {
                            renderOutputBuffer(mediaCodecAdapter, i, j5);
                            FrameTimeRecorder.getInstance().recordReleaseFrameTime(j5);
                            FrameTimeRecorder.getInstance().calculateFrameElapsedTime(j5);
                        }
                    } else {
                        renderOutputBuffer(mediaCodecAdapter, i, j5);
                    }
                    String str4 = this.TAG;
                    Log.d(str4, "lastBufferPresentationTimeUs:" + this.lastBufferPresentationTimeUs + ",elapsedSinceLastRenderUs:" + j8);
                    updateVideoFrameProcessingOffsetCounters(j7);
                    return true;
                } else if (!z4 || j == this.initialPositionUs) {
                    return false;
                } else {
                    long nanoTime2 = System.nanoTime();
                    long j9 = (j7 * 1000) + nanoTime2;
                    VideoFrameReleaseOldHelper videoFrameReleaseOldHelper2 = this.frameReleaseHelper;
                    if (videoFrameReleaseOldHelper2 != null) {
                        j9 = videoFrameReleaseOldHelper2.adjustReleaseTime(j9);
                    }
                    long j10 = (j9 - nanoTime2) / 1000;
                    boolean z5 = this.joiningDeadlineMs != -9223372036854775807L;
                    if (shouldDropBuffersToKeyframe(j10, j2, z2) && maybeDropBuffersToKeyframe(j, z5)) {
                        return false;
                    }
                    if (shouldDropOutputBuffer(j10, j2, z2)) {
                        if (z5) {
                            skipOutputBuffer(mediaCodecAdapter, i, j5);
                        } else {
                            dropOutputBuffer(mediaCodecAdapter, i, j5);
                        }
                        updateVideoFrameProcessingOffsetCounters(j10);
                        return true;
                    } else if (Util.SDK_INT >= 21) {
                        if (j10 >= DefaultAudioSink.MIN_AUDIO_UNDERRUN_OFFSET_US) {
                            return false;
                        }
                        notifyFrameMetadataListener(j5, j9, format);
                        renderOutputBufferV21(mediaCodecAdapter, i, j5, j9);
                        updateVideoFrameProcessingOffsetCounters(j10);
                        return true;
                    } else if (j10 >= 30000) {
                        return false;
                    } else {
                        if (j10 > 11000) {
                            try {
                                Thread.sleep((j10 - 10000) / 1000);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                return false;
                            }
                        }
                        notifyFrameMetadataListener(j5, j9, format);
                        renderOutputBuffer(mediaCodecAdapter, i, j5);
                        updateVideoFrameProcessingOffsetCounters(j10);
                        return true;
                    }
                }
            }
        } else if (!isBufferLate(j7)) {
            return false;
        } else {
            skipOutputBuffer(mediaCodecAdapter, i, j5);
            updateVideoFrameProcessingOffsetCounters(j7);
            return true;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer, com.oplus.tbl.exoplayer2.Renderer
    @CallSuper
    public void render(long j, long j2) {
        super.render(j, j2);
        VideoSink videoSink = this.videoSink;
        if (videoSink != null) {
            try {
                videoSink.render(j, j2);
                VideoSinkProvider videoSinkProvider = this.videoSinkProvider;
                if (videoSinkProvider != null && videoSinkProvider.isReachedEndPosition()) {
                    this.mIsReachedEndPosition = true;
                }
            } catch (VideoSink.VideoSinkException e) {
                throw createRendererException(e, e.format, PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED);
            }
        }
    }

    public void renderOutputBuffer(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        if (!this.enableVideoEffect) {
            maybeNotifyVideoSizeChanged();
        }
        TraceUtil.beginSection("releaseOutputBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i, true);
        TraceUtil.endSection();
        this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
        if (getDropFrameManager() != null && getDropFrameManager().isAvailable()) {
            getDropFrameManager().doRender();
        }
        updateRenderedBufferCounter(j);
        this.consecutiveDroppedFrameCount = 0;
        if (this.enableVideoEffect) {
            maybeNotifyVideoSizeChanged();
            if (this.videoSink == null) {
                maybeNotifyRenderedFirstFrame();
                return;
            }
            return;
        }
        maybeNotifyRenderedFirstFrame();
    }

    @RequiresApi(21)
    public void renderOutputBufferV21(MediaCodecAdapter mediaCodecAdapter, int i, long j, long j2) {
        if (!this.enableVideoEffect) {
            maybeNotifyVideoSizeChanged();
        }
        TraceUtil.beginSection("releaseOutputBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i, j2);
        TraceUtil.endSection();
        this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
        if (getDropFrameManager() != null && getDropFrameManager().isAvailable()) {
            getDropFrameManager().doRender();
        }
        updateRenderedBufferCounter(j);
        this.consecutiveDroppedFrameCount = 0;
        if (this.enableVideoEffect) {
            maybeNotifyVideoSizeChanged();
            if (this.videoSink == null) {
                maybeNotifyRenderedFirstFrame();
            }
        } else {
            maybeNotifyRenderedFirstFrame();
        }
        long j3 = this.mExpectedPresentationTimeEndUs;
        if (j3 != -9223372036854775807L && j >= j3 - 1000 && !this.mIsReachedEndPosition) {
            if (!this.enableVideoEffect || this.videoSinkProvider.isReachedEndPosition()) {
                this.mIsReachedEndPosition = true;
                this.mExpectedPresentationTimeEndUs = -9223372036854775807L;
                String str = this.TAG;
                Log.d(str, " Render is reached " + j);
            }
        }
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public void renderToEndOfStream() {
        maybeNotifyRenderedFirstFrame();
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    public void resetCodecStateForFlush() {
        super.resetCodecStateForFlush();
        this.buffersInCodecCount = 0;
    }

    @Override // com.oplus.tbl.exoplayer2.Renderer
    public void setEndRendererPosition(long j) {
        VideoSinkProvider videoSinkProvider;
        String str = this.TAG;
        Log.d(str, "set end render position " + j);
        this.mExpectedPresentationTimeEndUs = j;
        if (this.enableVideoEffect && (videoSinkProvider = this.videoSinkProvider) != null) {
            videoSinkProvider.setExpectedEndPresentationTimeUs(j);
        }
    }

    public void setJoiningDeadlineMs() {
        long j;
        if (this.allowedJoiningTimeMs > 0) {
            j = SystemClock.elapsedRealtime() + this.allowedJoiningTimeMs;
        } else {
            j = -9223372036854775807L;
        }
        this.joiningDeadlineMs = j;
    }

    @RequiresApi(23)
    public void setOutputSurfaceV23(MediaCodecAdapter mediaCodecAdapter, Surface surface) {
        mediaCodecAdapter.setOutputSurface(surface);
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer, com.oplus.tbl.exoplayer2.Renderer
    public void setPlaybackSpeed(float f, float f2) {
        super.setPlaybackSpeed(f, f2);
        if (this.enableVideoEffect) {
            VideoFrameReleaseControl videoFrameReleaseControl = this.videoFrameReleaseControl;
            if (videoFrameReleaseControl != null) {
                videoFrameReleaseControl.setPlaybackSpeed(f);
            }
            VideoSink videoSink = this.videoSink;
            if (videoSink != null) {
                videoSink.setPlaybackSpeed(f);
                return;
            }
            return;
        }
        VideoFrameReleaseOldHelper videoFrameReleaseOldHelper = this.frameReleaseHelper;
        if (videoFrameReleaseOldHelper != null) {
            videoFrameReleaseOldHelper.onPlaybackSpeed(f);
        }
    }

    public void setVideoEffects(List<Effect> list) {
        VideoSinkProvider videoSinkProvider = this.videoSinkProvider;
        if (videoSinkProvider != null) {
            videoSinkProvider.setVideoEffects(list);
            this.mHasEffects = true;
        }
    }

    public boolean shouldDropBuffersToKeyframe(long j, long j2, boolean z) {
        if (!isBufferVeryLate(j) || z) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoFrameReleaseControl.FrameTimingEvaluator
    public boolean shouldDropFrame(long j, long j2, boolean z) {
        return shouldDropOutputBuffer(j, j2, z);
    }

    public boolean shouldDropOutputBuffer(long j, long j2, boolean z) {
        if (!isBufferLate(j) || z) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoFrameReleaseControl.FrameTimingEvaluator
    public boolean shouldForceReleaseFrame(long j, long j2) {
        return shouldForceRenderOutputBuffer(j, j2);
    }

    public boolean shouldForceRenderOutputBuffer(long j, long j2) {
        if (!isBufferLate(j) || j2 <= 100000) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoFrameReleaseControl.FrameTimingEvaluator
    public boolean shouldIgnoreFrame(long j, long j2, long j3, boolean z, boolean z2) {
        if (!shouldDropBuffersToKeyframe(j, j3, z) || !maybeDropBuffersToKeyframe(j2, z2)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean shouldInitCodec(MediaCodecInfo mediaCodecInfo) {
        return hasSurfaceForCodec(mediaCodecInfo);
    }

    public boolean shouldUseDetachedSurface(MediaCodecInfo mediaCodecInfo) {
        if (Util.SDK_INT < 35 || !mediaCodecInfo.detachedSurfaceSupported) {
            return false;
        }
        return true;
    }

    public void skipOutputBuffer(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        TraceUtil.beginSection("skipVideoBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i, false);
        TraceUtil.endSection();
        updateSkippedBufferCounters(1, false);
    }

    @Override // com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public int supportsFormat(MediaCodecSelector mediaCodecSelector, Format format) {
        boolean z;
        int i;
        int i2;
        String str = format.sampleMimeType;
        int i3 = 0;
        if (!MimeTypes.isVideo(str)) {
            return RendererCapabilities.create(0);
        }
        if (format.drmInitData != null) {
            z = true;
        } else {
            z = false;
        }
        List<MediaCodecInfo> decoderInfos = getDecoderInfos(mediaCodecSelector, format, z, false);
        if (z && decoderInfos.isEmpty()) {
            decoderInfos = getDecoderInfos(mediaCodecSelector, format, false, false);
        }
        if (decoderInfos.isEmpty()) {
            return RendererCapabilities.create(1);
        }
        if (!MediaCodecRenderer.supportsFormatDrm(format)) {
            return RendererCapabilities.create(2);
        }
        MediaCodecInfo mediaCodecInfo = decoderInfos.get(0);
        if ("video/av01".equals(str) && !mediaCodecInfo.name.startsWith("c2.qti.av1.decoder") && !mediaCodecInfo.name.startsWith("c2.mtk.av1.decoder")) {
            return RendererCapabilities.create(1);
        }
        boolean isFormatSupported = mediaCodecInfo.isFormatSupported(format);
        if (mediaCodecInfo.isSeamlessAdaptationSupported(format)) {
            i = 16;
        } else {
            i = 8;
        }
        if (isFormatSupported) {
            List<MediaCodecInfo> decoderInfos2 = getDecoderInfos(mediaCodecSelector, format, z, true);
            if (!decoderInfos2.isEmpty()) {
                MediaCodecInfo mediaCodecInfo2 = decoderInfos2.get(0);
                if (mediaCodecInfo2.isFormatSupported(format) && mediaCodecInfo2.isSeamlessAdaptationSupported(format)) {
                    i3 = 32;
                }
            }
        }
        if (isFormatSupported) {
            i2 = 4;
        } else {
            i2 = 3;
        }
        if (i2 == 3) {
            this.isFormatExceededSpec = true;
        }
        return RendererCapabilities.create(i2, i, i3);
    }

    public void updateDroppedBufferCounters(int i, boolean z) {
        DecoderCounters decoderCounters = this.decoderCounters;
        decoderCounters.droppedBufferCount += i;
        this.droppedFrames += i;
        int i2 = this.consecutiveDroppedFrameCount + i;
        this.consecutiveDroppedFrameCount = i2;
        decoderCounters.maxConsecutiveDroppedBufferCount = Math.max(i2, decoderCounters.maxConsecutiveDroppedBufferCount);
        int i3 = this.maxDroppedFramesToNotify;
        if (i3 > 0 && this.droppedFrames >= i3) {
            maybeNotifyDroppedFrames();
        }
        maybeOnDroppedOutputBufferForStuckDetector(i, z);
    }

    public void updateVideoFrameProcessingOffsetCounters(long j) {
        this.decoderCounters.addVideoFrameProcessingOffset(j);
        this.totalVideoFrameProcessingOffsetUs += j;
        this.videoFrameProcessingOffsetCount++;
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j) {
        this(context, mediaCodecSelector, j, null, null, -1);
    }

    private static List<MediaCodecInfo> getDecoderInfos(MediaCodecSelector mediaCodecSelector, Format format, boolean z, boolean z2) {
        Pair<Integer, Integer> codecProfileAndLevel;
        String str = format.sampleMimeType;
        if (str == null) {
            return Collections.emptyList();
        }
        List<MediaCodecInfo> decoderInfosSortedByFormatSupport = MediaCodecUtil.getDecoderInfosSortedByFormatSupport(mediaCodecSelector.getDecoderInfos(str, z, z2), format);
        if ("video/dolby-vision".equals(str) && (codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format)) != null) {
            int intValue = ((Integer) codecProfileAndLevel.first).intValue();
            if (intValue == 16 || intValue == 32 || intValue == 256) {
                decoderInfosSortedByFormatSupport.addAll(mediaCodecSelector.getDecoderInfos("video/hevc", z, z2));
            } else if (intValue == 512) {
                decoderInfosSortedByFormatSupport.addAll(mediaCodecSelector.getDecoderInfos("video/avc", z, z2));
            }
        }
        return Collections.unmodifiableList(decoderInfosSortedByFormatSupport);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i) {
        this(context, MediaCodecAdapter.Factory.DEFAULT, mediaCodecSelector, j, false, handler, videoRendererEventListener, i);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j, boolean z, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i) {
        this(context, MediaCodecAdapter.Factory.DEFAULT, mediaCodecSelector, j, z, handler, videoRendererEventListener, i);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j, boolean z, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i) {
        this(context, factory, mediaCodecSelector, j, z, handler, videoRendererEventListener, i, 30.0f, false);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j, boolean z, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i, float f, boolean z2) {
        this(context, factory, mediaCodecSelector, j, z, handler, videoRendererEventListener, i, f, z2, null);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j, boolean z, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i, float f, boolean z2, @Nullable VideoSinkProvider videoSinkProvider) {
        super(2, factory, mediaCodecSelector, z, f);
        this.TAG = "MediaCodecVideoRenderer_ins_" + Thread.currentThread().getId();
        this.frameReleaseHelper = null;
        this.videoSinkProvider = null;
        this.allowedJoiningTimeMs = j;
        this.maxDroppedFramesToNotify = i;
        Context applicationContext = context.getApplicationContext();
        this.context = applicationContext;
        this.eventDispatcher = new VideoRendererEventListener.EventDispatcher(handler, videoRendererEventListener);
        this.deviceNeedsNoPostProcessWorkaround = deviceNeedsNoPostProcessWorkaround();
        this.joiningDeadlineMs = -9223372036854775807L;
        this.currentWidth = -1;
        this.currentHeight = -1;
        this.currentPixelWidthHeightRatio = -1.0f;
        this.mIsReachedEndPosition = false;
        this.mExpectedPresentationTimeEndUs = -9223372036854775807L;
        this.scalingMode = 1;
        this.tunnelingAudioSessionId = 0;
        clearReportedVideoSize();
        this.needDropFrame = false;
        this.isFormatExceededSpec = false;
        this.fastRendererTimeUs = -9223372036854775807L;
        this.dynamicWallpaperEnabled = new AtomicBoolean(false);
        this.stuckDetector = new VideoStuckDetector(0);
        maybeInitializeStuckDetector();
        if (z2) {
            this.enableVideoEffect = z2;
            setVideoSinkProvider(videoSinkProvider);
            return;
        }
        this.frameReleaseHelper = new VideoFrameReleaseOldHelper(applicationContext);
    }

    public void updateDroppedBufferCounters(int i, int i2) {
        DecoderCounters decoderCounters = this.decoderCounters;
        decoderCounters.droppedInputBufferCount += i;
        int i3 = i + i2;
        decoderCounters.droppedBufferCount += i3;
        this.droppedFrames += i3;
        int i4 = this.consecutiveDroppedFrameCount + i3;
        this.consecutiveDroppedFrameCount = i4;
        decoderCounters.maxConsecutiveDroppedBufferCount = Math.max(i4, decoderCounters.maxConsecutiveDroppedBufferCount);
        int i5 = this.maxDroppedFramesToNotify;
        if (i5 > 0 && this.droppedFrames >= i5) {
            maybeNotifyDroppedFrames();
        }
    }

    private void renderOutputBuffer(MediaCodecAdapter mediaCodecAdapter, int i, long j, long j2) {
        if (Util.SDK_INT >= 21) {
            renderOutputBufferV21(mediaCodecAdapter, i, j, j2);
        } else {
            renderOutputBuffer(mediaCodecAdapter, i, j);
        }
    }

    public void onReadyToRegisterVideoSinkInputStream() {
    }
}
