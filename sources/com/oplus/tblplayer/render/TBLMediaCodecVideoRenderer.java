package com.oplus.tblplayer.render;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import androidx.annotation.Nullable;
import com.oplus.tbl.exoplayer2.ColorInfo;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.RendererCapabilities;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecAdapter;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecInfo;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecSelector;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecUtil;
import com.oplus.tbl.exoplayer2.util.MimeTypes;
import com.oplus.tbl.exoplayer2.util.Util;
import com.oplus.tbl.exoplayer2.video.DropFrameManager;
import com.oplus.tbl.exoplayer2.video.MediaCodecVideoRenderer;
import com.oplus.tbl.exoplayer2.video.VideoDropFrameManager;
import com.oplus.tbl.exoplayer2.video.VideoRendererEventListener;
import com.oplus.tblplayer.Constants;
import com.oplus.tblplayer.misc.DeviceModelDetection;
import com.oplus.tblplayer.misc.IMediaFormat;
import com.oplus.tblplayer.utils.CommonUtil;
import com.oplus.tblplayer.utils.DetectCodecsCopyrightUtil;
import com.oplus.tblplayer.utils.FormatUtil;
import com.oplus.tblplayer.utils.LogUtil;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class TBLMediaCodecVideoRenderer extends MediaCodecVideoRenderer implements FallbackRenderer {
    private static final boolean DEBUG = false;
    private String TAG;
    private int codecVPPFilterMode;
    private boolean disableVideoCodecTonemapFilter;
    private boolean disableVideoCodecWCG;
    private DropFrameManager dropFrameManager;
    private final boolean enableCodecVPPFilter;
    private AtomicBoolean fallbackRenderer;
    private float mMaxFrameRate;
    private boolean needConfigureMaxOutputFrameRate;
    private boolean reconfigureFormat;
    private boolean streamingMode;
    private boolean videoCodecUxEnabled;

    /* loaded from: classes8.dex */
    public final class VideoOverSpecificationException extends MediaCodecUtil.DecoderQueryException {
        public VideoOverSpecificationException(Throwable th) {
            super(th);
        }
    }

    public TBLMediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector) {
        this(context, mediaCodecSelector, 0);
    }

    private void maybeConfigureMaxOutputFrameRate(MediaFormat mediaFormat) {
        if (CommonUtil.isQualcommHardware()) {
            if (getDropFrameManager() != null && getDropFrameManager().isAvailable()) {
                String str = this.TAG;
                LogUtil.d(str, "config output render frame rate " + this.mMaxFrameRate);
                mediaFormat.setFloat("vendor.qti-ext-dec-output-render-frame-rate.value", this.mMaxFrameRate);
            }
            if (this.needConfigureMaxOutputFrameRate) {
                LogUtil.d(this.TAG, "need config operating rate to increase frequency");
                this.mMaxFrameRate = 120.0f;
                mediaFormat.setInteger(IMediaFormat.KEY_PRIORITY, 1);
                mediaFormat.setFloat(IMediaFormat.KEY_OPERATING_RATE, this.mMaxFrameRate);
            }
        }
    }

    private void maybeConfigureMediaCodecForDolbyVision(Format format, MediaFormat mediaFormat) {
        String str = format.sampleMimeType;
        if (str != null && str.equals("video/dolby-vision")) {
            mediaFormat.setString("vendor.dolby.codec.transfer.value", "transfer.sdr.high.fidelity");
        }
    }

    private void maybeConfigureMediaCodecForStreaming(MediaFormat mediaFormat) {
        if (this.streamingMode && CommonUtil.isQualcommHardware()) {
            mediaFormat.setInteger("vendor.qti-ext-dec-low-latency.enable", 1);
            mediaFormat.setInteger("vendor.qti-ext-dec-picture-order.enable", 1);
        }
    }

    private void maybeConfigureMediaCodecForUIFirst(MediaFormat mediaFormat) {
        if (this.videoCodecUxEnabled) {
            mediaFormat.setInteger("ux-looper", 1);
            mediaFormat.setLong("calling-uid", (long) Process.myUid());
            LogUtil.w(this.TAG, "enable UI-FIRST function");
        }
    }

    private void maybeConfigureMediaCodecVPPFilter(MediaFormat mediaFormat) {
        if (this.enableCodecVPPFilter) {
            String str = this.TAG;
            LogUtil.d(str, "Configure MediaCodec VPP filter, current VPP filter mode is " + this.codecVPPFilterMode);
            mediaFormat.setInteger("vendor.oplus-vpp-filter-enable.value", 1);
            mediaFormat.setInteger("vendor.oplus-draw-curtain-disable.value", 1);
            if ((this.codecVPPFilterMode & 1) != 0) {
                mediaFormat.setInteger("vendor.oplus-sr-enable.value", 1);
            }
            if ((this.codecVPPFilterMode & 2) != 0) {
                mediaFormat.setInteger("vendor.oplus-osie-enable.value", 1);
            }
        }
    }

    private void maybeDisableVideoCodecWCG(MediaFormat mediaFormat) {
        if (this.disableVideoCodecWCG) {
            mediaFormat.setInteger(Constants.DISABLE_VIDEO_CODEC_WCG, 1);
        }
    }

    private void maybeDisabledTonemapFilter(MediaFormat mediaFormat) {
        if (Util.SDK_INT >= 35 && this.disableVideoCodecTonemapFilter) {
            mediaFormat.setInteger(Constants.DISABLE_VIDEO_CODEC_TONEMAP_FILTER, 1);
        }
    }

    private void maybeUpdateMediaCodecVPPFilterMode(int i) {
        int i2;
        if (this.enableCodecVPPFilter && this.codecVPPFilterMode != i) {
            LogUtil.d(this.TAG, "Update MediaCodec VPP filter mode, current VPP filter mode is " + this.codecVPPFilterMode + ", change to " + i);
            MediaCodecAdapter codec = getCodec();
            if (codec != null) {
                Bundle bundle = new Bundle();
                int i3 = 0;
                if ((i & 1) != 0) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                bundle.putInt("vendor.oplus-sr-enable.value", i2);
                if ((i & 2) != 0) {
                    i3 = 1;
                }
                bundle.putInt("vendor.oplus-osie-enable.value", i3);
                codec.setParameters(bundle);
            }
            this.codecVPPFilterMode = i;
        }
    }

    private Format maybeUseDefaultColorInfo(Format format) {
        String str;
        if (format.colorInfo != null || (str = format.sampleMimeType) == null || !str.contains("video/hevc")) {
            return format;
        }
        return format.buildUpon().setColorInfo(ColorInfo.SDR_BT709_LIMITED).build();
    }

    @Override // com.oplus.tbl.exoplayer2.video.MediaCodecVideoRenderer
    public boolean codecNeedsForceRenderWorkaround() {
        return this.streamingMode;
    }

    @Override // com.oplus.tbl.exoplayer2.video.MediaCodecVideoRenderer, com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public void configureCodec(MediaCodecInfo mediaCodecInfo, MediaCodecAdapter mediaCodecAdapter, Format format, @Nullable MediaCrypto mediaCrypto, float f) {
        float f2;
        Format format2;
        Format maybeRemoveFfmpegCodecParameters = FormatUtil.maybeRemoveFfmpegCodecParameters(format);
        if (this.reconfigureFormat) {
            LogUtil.w(this.TAG, "Format exceed the renderer's capabilities, will reconfigure.");
            format2 = maybeRemoveFfmpegCodecParameters.buildUpon().setFrameRate(-1.0f).build();
            f2 = -1.0f;
        } else {
            f2 = f;
            format2 = maybeRemoveFfmpegCodecParameters;
        }
        if (getDropFrameManager() != null) {
            LogUtil.d(this.TAG, "frameRate:" + format.frameRate);
            getDropFrameManager().setRealFps(format.frameRate);
        }
        if (DeviceModelDetection.deviceNeedsConfigureMaxOutputFrameRateWorkaround() && format.frameRate > 115.0f && Util.SDK_INT >= 33) {
            this.needConfigureMaxOutputFrameRate = true;
        }
        super.configureCodec(mediaCodecInfo, mediaCodecAdapter, format2, mediaCrypto, f2);
    }

    @Override // com.oplus.tbl.exoplayer2.video.MediaCodecVideoRenderer
    public DropFrameManager getDropFrameManager() {
        return this.dropFrameManager;
    }

    @Override // com.oplus.tbl.exoplayer2.video.MediaCodecVideoRenderer
    public MediaFormat getMediaFormat(Format format, String str, MediaCodecVideoRenderer.CodecMaxValues codecMaxValues, float f, boolean z, int i) {
        MediaFormat mediaFormat = super.getMediaFormat(maybeUseDefaultColorInfo(format), str, codecMaxValues, f, z, i);
        maybeConfigureMediaCodecForStreaming(mediaFormat);
        maybeConfigureMediaCodecForUIFirst(mediaFormat);
        maybeConfigureMediaCodecVPPFilter(mediaFormat);
        maybeConfigureMaxOutputFrameRate(mediaFormat);
        maybeDisableVideoCodecWCG(mediaFormat);
        maybeDisabledTonemapFilter(mediaFormat);
        return mediaFormat;
    }

    @Override // com.oplus.tbl.exoplayer2.video.MediaCodecVideoRenderer, com.oplus.tbl.exoplayer2.BaseRenderer, com.oplus.tbl.exoplayer2.PlayerMessage.Target
    public void handleMessage(int i, @Nullable Object obj) {
        String str = this.TAG;
        LogUtil.d(str, "handleMessage: " + i);
        if (i == 10002) {
            if (obj != null) {
                this.streamingMode = ((Boolean) obj).booleanValue();
                return;
            }
        } else if (i == 10003) {
            if (obj != null) {
                maybeUpdateMediaCodecVPPFilterMode(((Integer) obj).intValue());
                return;
            }
        } else if (i == 10007) {
            if (obj != null) {
                this.videoCodecUxEnabled = ((Boolean) obj).booleanValue();
                return;
            }
        } else if (i == 10008) {
            if (obj != null && ((String) obj).equals(Constants.DISABLE_VIDEO_CODEC_WCG)) {
                this.disableVideoCodecWCG = true;
                return;
            } else if (obj != null && ((String) obj).equals(Constants.DISABLE_VIDEO_CODEC_TONEMAP_FILTER)) {
                this.disableVideoCodecTonemapFilter = true;
                return;
            }
        }
        super.handleMessage(i, obj);
    }

    @Override // com.oplus.tblplayer.render.FallbackRenderer
    public boolean isFallback() {
        return this.fallbackRenderer.get();
    }

    @Override // com.oplus.tbl.exoplayer2.video.MediaCodecVideoRenderer, com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer, com.oplus.tbl.exoplayer2.Renderer
    public boolean isReady() {
        if (this.streamingMode || super.isReady()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.tblplayer.render.FallbackRenderer
    public void setFallbackRenderer(boolean z) {
        if (this.fallbackRenderer.get() != z) {
            this.fallbackRenderer.set(z);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.video.MediaCodecVideoRenderer
    public void setJoiningDeadlineMs() {
        if (!this.streamingMode) {
            super.setJoiningDeadlineMs();
        }
    }

    @Override // com.oplus.tbl.exoplayer2.video.MediaCodecVideoRenderer
    public boolean shouldForceRenderOutputBuffer(long j, long j2) {
        if (this.streamingMode || super.shouldForceRenderOutputBuffer(j, j2)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.tbl.exoplayer2.video.MediaCodecVideoRenderer, com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public int supportsFormat(MediaCodecSelector mediaCodecSelector, Format format) {
        String str = format.sampleMimeType;
        if (!MimeTypes.isVideo(str)) {
            return RendererCapabilities.create(0);
        }
        if (isFallback()) {
            return RendererCapabilities.create(0);
        }
        if (DetectCodecsCopyrightUtil.isUnsupportedVideoCopyrightCodec(str)) {
            String str2 = this.TAG;
            LogUtil.d(str2, "Video format has no copyright,mime type: " + str);
            return RendererCapabilities.create(5);
        }
        int supportsFormat = super.supportsFormat(mediaCodecSelector, format);
        String str3 = this.TAG;
        LogUtil.d(str3, "Video format support with mime type: " + str + ", support: " + supportsFormat);
        if (FormatUtil.isHDR(format.colorInfo) && DeviceModelDetection.deviceNeedsUnsupportedHDRWorkaround()) {
            String str4 = this.TAG;
            LogUtil.d(str4, "Video format with HDR info: " + format.colorInfo);
            throw new VideoOverSpecificationException(new Exception("Device not support HDR 10bit"));
        } else if (FormatUtil.isUnsupportedDolbyVisionProfile(format)) {
            throw new VideoOverSpecificationException(new Exception("Can not playback dolby-vision videos with profile 20"));
        } else if ("video/mp4v-es".equals(str) || FormatUtil.isSpecialVideoCodec(format)) {
            return RendererCapabilities.create(0);
        } else {
            if (FormatUtil.isFfmpegExtractor(format) && FormatUtil.isVideoPixelFormatHwNotSupported(format)) {
                return RendererCapabilities.create(0);
            }
            if ((supportsFormat & 3) != 3) {
                return supportsFormat;
            }
            LogUtil.w(this.TAG, "Format exceed the renderer's capabilities, need reconfigure.");
            this.reconfigureFormat = true;
            return (supportsFormat & 24) | (supportsFormat & 32) | 4;
        }
    }

    public TBLMediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j) {
        this(context, mediaCodecSelector, j, null, null, -1);
    }

    public TBLMediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i) {
        this(context, MediaCodecAdapter.Factory.DEFAULT, mediaCodecSelector, j, false, handler, videoRendererEventListener, i);
    }

    public TBLMediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j, boolean z, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i, boolean z2) {
        this(context, MediaCodecAdapter.Factory.DEFAULT, mediaCodecSelector, j, z, handler, videoRendererEventListener, i, z2, false);
    }

    public TBLMediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j, boolean z, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i, boolean z2, boolean z3) {
        this(context, MediaCodecAdapter.Factory.DEFAULT, mediaCodecSelector, j, z, handler, videoRendererEventListener, i, z2, z3);
    }

    public TBLMediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j, boolean z, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i) {
        this(context, factory, mediaCodecSelector, j, z, handler, videoRendererEventListener, i, false, false);
    }

    public TBLMediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j, boolean z, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i, boolean z2, boolean z3) {
        super(context, factory, mediaCodecSelector, j, z, handler, videoRendererEventListener, i, 30.0f, z3);
        this.TAG = "TBLMediaCodecVideoRenderer_ins_" + Thread.currentThread().getId();
        this.reconfigureFormat = false;
        this.needConfigureMaxOutputFrameRate = false;
        this.streamingMode = false;
        this.videoCodecUxEnabled = false;
        this.disableVideoCodecWCG = false;
        this.disableVideoCodecTonemapFilter = false;
        this.codecVPPFilterMode = 0;
        this.mMaxFrameRate = 60.0f;
        this.enableCodecVPPFilter = z2;
        this.fallbackRenderer = new AtomicBoolean(false);
        this.dropFrameManager = new VideoDropFrameManager();
    }

    private static void logDebug(String str) {
    }
}
