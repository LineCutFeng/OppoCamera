package com.oplus.tblplayer.render;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.RendererCapabilities;
import com.oplus.tbl.exoplayer2.audio.AudioCapabilities;
import com.oplus.tbl.exoplayer2.audio.AudioProcessor;
import com.oplus.tbl.exoplayer2.audio.AudioRendererEventListener;
import com.oplus.tbl.exoplayer2.audio.AudioSink;
import com.oplus.tbl.exoplayer2.audio.DefaultAudioSink;
import com.oplus.tbl.exoplayer2.audio.MediaCodecAudioRenderer;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecAdapter;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecInfo;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecSelector;
import com.oplus.tbl.exoplayer2.metadata.Metadata;
import com.oplus.tbl.exoplayer2.util.MediaClock;
import com.oplus.tbl.exoplayer2.util.MimeTypes;
import com.oplus.tblplayer.managers.BcapManager;
import com.oplus.tblplayer.utils.DetectCodecsCopyrightUtil;
import com.oplus.tblplayer.utils.FormatUtil;
import com.oplus.tblplayer.utils.LogUtil;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class TBLMediaCodecAudioRenderer extends MediaCodecAudioRenderer implements FallbackRenderer, RollupRenderer, IMetadataOutput {
    private String TAG;
    private AtomicBoolean fallbackRenderer;
    private Context mAppContext;
    private BcapManager mBcapManager;
    private volatile boolean mIsDisableMediaCodecAudioRendererClock;
    private AtomicBoolean rollupRenderer;
    private boolean streamingMode;

    public TBLMediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector) {
        this(context, mediaCodecSelector, null, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0055 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean codecNeedsUseFfmpegCodecWorkaround(com.oplus.tbl.exoplayer2.Format r5) {
        /*
            r4 = this;
            r4 = 0
            if (r5 == 0) goto L_0x005d
            java.lang.String r0 = r5.sampleMimeType
            if (r0 == 0) goto L_0x005d
            r0.getClass()
            int r1 = r0.hashCode()
            r2 = 1
            r3 = -1
            switch(r1) {
                case -1003765268: goto L_0x0040;
                case -53558318: goto L_0x0035;
                case 1504619009: goto L_0x002a;
                case 1504831518: goto L_0x001f;
                case 1504891608: goto L_0x0014;
                default: goto L_0x0013;
            }
        L_0x0013:
            goto L_0x004a
        L_0x0014:
            java.lang.String r1 = "audio/opus"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x001d
            goto L_0x004a
        L_0x001d:
            r3 = 4
            goto L_0x004a
        L_0x001f:
            java.lang.String r1 = "audio/mpeg"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0028
            goto L_0x004a
        L_0x0028:
            r3 = 3
            goto L_0x004a
        L_0x002a:
            java.lang.String r1 = "audio/flac"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0033
            goto L_0x004a
        L_0x0033:
            r3 = 2
            goto L_0x004a
        L_0x0035:
            java.lang.String r1 = "audio/mp4a-latm"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x003e
            goto L_0x004a
        L_0x003e:
            r3 = r2
            goto L_0x004a
        L_0x0040:
            java.lang.String r1 = "audio/vorbis"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r3 = r4
        L_0x004a:
            switch(r3) {
                case 0: goto L_0x0056;
                case 1: goto L_0x004e;
                case 2: goto L_0x0055;
                case 3: goto L_0x0055;
                case 4: goto L_0x0056;
                default: goto L_0x004d;
            }
        L_0x004d:
            goto L_0x005d
        L_0x004e:
            int r5 = com.oplus.tblplayer.utils.FormatUtil.getFormatTagForSpecialVideo(r5)
            if (r5 != r2) goto L_0x0055
            goto L_0x005d
        L_0x0055:
            return r2
        L_0x0056:
            boolean r5 = com.oplus.tblplayer.misc.DeviceModelDetection.deviceNeedsUseFfmpegAudioDecoderWorkaround()
            if (r5 == 0) goto L_0x005d
            return r2
        L_0x005d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tblplayer.render.TBLMediaCodecAudioRenderer.codecNeedsUseFfmpegCodecWorkaround(com.oplus.tbl.exoplayer2.Format):boolean");
    }

    private void maybeConfigureMaxOutputChannelCount(MediaFormat mediaFormat) {
        mediaFormat.setInteger("max-output-channel-count", 12);
    }

    @Override // com.oplus.tbl.exoplayer2.audio.MediaCodecAudioRenderer, com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public void configureCodec(MediaCodecInfo mediaCodecInfo, MediaCodecAdapter mediaCodecAdapter, Format format, @Nullable MediaCrypto mediaCrypto, float f) {
        Format maybeRemoveFfmpegCodecParameters = FormatUtil.maybeRemoveFfmpegCodecParameters(format);
        int formatTagForSpecialVideo = FormatUtil.getFormatTagForSpecialVideo(format);
        if (formatTagForSpecialVideo == 1 || formatTagForSpecialVideo == 2) {
            BcapManager bcapManager = new BcapManager(this.mAppContext, formatTagForSpecialVideo);
            this.mBcapManager = bcapManager;
            bcapManager.start();
        }
        super.configureCodec(mediaCodecInfo, mediaCodecAdapter, maybeRemoveFfmpegCodecParameters, mediaCrypto, f);
    }

    public void enablePostEnhanceAudio(boolean z) {
        BcapManager bcapManager = this.mBcapManager;
        if (bcapManager != null && bcapManager.getBcapType() == 2) {
            this.mBcapManager.enablePostEnhanceAudio(z);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.audio.MediaCodecAudioRenderer, com.oplus.tbl.exoplayer2.BaseRenderer, com.oplus.tbl.exoplayer2.Renderer
    @Nullable
    public MediaClock getMediaClock() {
        String str = this.TAG;
        LogUtil.i(str, "isDisableMediaCodecAudioRendererClock " + this.mIsDisableMediaCodecAudioRendererClock);
        if (this.mIsDisableMediaCodecAudioRendererClock) {
            return null;
        }
        return super.getMediaClock();
    }

    @Override // com.oplus.tbl.exoplayer2.audio.MediaCodecAudioRenderer
    public MediaFormat getMediaFormat(Format format, String str, int i, float f) {
        MediaFormat mediaFormat = super.getMediaFormat(format, str, i, f);
        maybeConfigureMaxOutputChannelCount(mediaFormat);
        return mediaFormat;
    }

    @Override // com.oplus.tbl.exoplayer2.audio.MediaCodecAudioRenderer, com.oplus.tbl.exoplayer2.BaseRenderer, com.oplus.tbl.exoplayer2.PlayerMessage.Target
    public void handleMessage(int i, @Nullable Object obj) {
        if (i == 10002) {
            if (obj != null) {
                boolean booleanValue = ((Boolean) obj).booleanValue();
                this.streamingMode = booleanValue;
                if (booleanValue) {
                    this.fallbackRenderer.set(true);
                    return;
                }
                return;
            }
        } else if (i == 10005) {
            if (obj != null) {
                enablePostEnhanceAudio(((Boolean) obj).booleanValue());
                return;
            }
        } else if (i == 10009 && obj != null) {
            this.mIsDisableMediaCodecAudioRendererClock = ((Boolean) obj).booleanValue();
            return;
        }
        super.handleMessage(i, obj);
    }

    @Override // com.oplus.tblplayer.render.FallbackRenderer
    public boolean isFallback() {
        return this.fallbackRenderer.get();
    }

    @Override // com.oplus.tblplayer.render.RollupRenderer
    public boolean isRollup() {
        return this.rollupRenderer.get();
    }

    @Override // com.oplus.tbl.exoplayer2.BaseRenderer
    public boolean isSourceReady() {
        if (this.streamingMode || super.isSourceReady()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.tbl.exoplayer2.audio.MediaCodecAudioRenderer, com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer, com.oplus.tbl.exoplayer2.BaseRenderer
    public void onDisabled() {
        if (this.mBcapManager != null) {
            this.mBcapManager = null;
        }
        super.onDisabled();
    }

    @Override // com.oplus.tblplayer.render.IMetadataOutput, com.oplus.tbl.exoplayer2.metadata.MetadataOutput
    public void onMetadata(@NonNull Metadata metadata) {
        BcapManager bcapManager = this.mBcapManager;
        if (bcapManager != null && bcapManager.getBcapType() == 2) {
            this.mBcapManager.OnMetadata(metadata);
        }
    }

    @Override // com.oplus.tblplayer.render.IMetadataOutput
    public final void onMetadataReset() {
        BcapManager bcapManager = this.mBcapManager;
        if (bcapManager != null && bcapManager.getBcapType() == 2) {
            this.mBcapManager.OnMetadataReset();
        }
    }

    @Override // com.oplus.tbl.exoplayer2.audio.MediaCodecAudioRenderer, com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public void onOutputFormatChanged(@NonNull Format format, @Nullable MediaFormat mediaFormat) {
        BcapManager bcapManager = this.mBcapManager;
        if (bcapManager == null || bcapManager.getBcapType() != 2) {
            super.onOutputFormatChanged(format, mediaFormat);
            String str = this.TAG;
            LogUtil.d(str, "onOutputFormatChanged: format = " + format);
            return;
        }
        Format copy = FormatUtil.copy(format, true);
        super.onOutputFormatChanged(copy, mediaFormat);
        String str2 = this.TAG;
        LogUtil.d(str2, "onOutputFormatChanged: with altered encode delay [" + format.encoderDelay + " -> " + copy.encoderDelay + "], format " + format + ", new " + copy);
        if (this.mBcapManager.getAudioFormat() != null && !this.mBcapManager.getAudioFormat().equals(copy)) {
            throw new IllegalStateException("Unsupported audio format change during playback.");
        } else if (this.mBcapManager.getAudioFormat() == null) {
            this.mBcapManager.initProcessorMethod();
            this.mBcapManager.setAudioFormat(copy);
            this.mBcapManager.initBcapProcessorIfNecessary();
        }
    }

    @Override // com.oplus.tbl.exoplayer2.audio.MediaCodecAudioRenderer
    public void onPositionDiscontinuity() {
        super.onPositionDiscontinuity();
        BcapManager bcapManager = this.mBcapManager;
        if (bcapManager != null && bcapManager.getBcapType() == 2) {
            this.mBcapManager.OnMetadataReset();
        }
    }

    @Override // com.oplus.tbl.exoplayer2.audio.MediaCodecAudioRenderer, com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer, com.oplus.tbl.exoplayer2.BaseRenderer
    public void onPositionReset(long j, boolean z) {
        super.onPositionReset(j, z);
        BcapManager bcapManager = this.mBcapManager;
        if (bcapManager != null && bcapManager.getBcapType() == 2) {
            this.mBcapManager.onPositionReset(j, z);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.audio.MediaCodecAudioRenderer, com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer, com.oplus.tbl.exoplayer2.BaseRenderer
    public void onStarted() {
        BcapManager bcapManager = this.mBcapManager;
        if (bcapManager != null) {
            bcapManager.start();
        }
        super.onStarted();
    }

    @Override // com.oplus.tbl.exoplayer2.audio.MediaCodecAudioRenderer, com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer, com.oplus.tbl.exoplayer2.BaseRenderer
    public void onStopped() {
        BcapManager bcapManager = this.mBcapManager;
        if (bcapManager != null) {
            bcapManager.stop();
        }
        super.onStopped();
    }

    @Override // com.oplus.tbl.exoplayer2.audio.MediaCodecAudioRenderer, com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean processOutputBuffer(long j, long j2, @Nullable MediaCodecAdapter mediaCodecAdapter, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, @NonNull Format format) {
        BcapManager bcapManager = this.mBcapManager;
        if (bcapManager == null || bcapManager.getBcapType() != 2 || this.mBcapManager.processOutputBcapBuffer(j3, byteBuffer, getOutputStreamOffsetUs())) {
            return super.processOutputBuffer(j, j2, mediaCodecAdapter, byteBuffer, i, i2, i3, j3, z, z2, format);
        }
        return false;
    }

    @Override // com.oplus.tblplayer.render.FallbackRenderer
    public void setFallbackRenderer(boolean z) {
        if (this.fallbackRenderer.get() != z) {
            this.fallbackRenderer.set(z);
        }
    }

    @Override // com.oplus.tblplayer.render.RollupRenderer
    public void setRollupRenderer(boolean z) {
        if (this.rollupRenderer.get() != z) {
            this.rollupRenderer.set(z);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.audio.MediaCodecAudioRenderer, com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer
    public int supportsFormat(MediaCodecSelector mediaCodecSelector, Format format) {
        String str = format.sampleMimeType;
        if (!MimeTypes.isAudio(str)) {
            return RendererCapabilities.create(0);
        }
        if (isFallback()) {
            return RendererCapabilities.create(0);
        }
        if (DetectCodecsCopyrightUtil.isUnsupportedAudioCopyrightCodec(str)) {
            String str2 = this.TAG;
            LogUtil.d(str2, "Audio format has no copyright,mime type: " + str);
            return RendererCapabilities.create(5);
        }
        int supportsFormat = super.supportsFormat(mediaCodecSelector, format);
        String str3 = this.TAG;
        LogUtil.d(str3, "Audio format support with mime type: " + str + ", support: " + supportsFormat);
        if (!FormatUtil.isFfmpegExtractor(format) || isRollup() || (!codecNeedsUseFfmpegCodecWorkaround(format) && !getMulitAudioTrackFlag())) {
            return supportsFormat;
        }
        return RendererCapabilities.create(0);
    }

    public TBLMediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, @Nullable Handler handler, @Nullable AudioRendererEventListener audioRendererEventListener) {
        this(context, mediaCodecSelector, handler, audioRendererEventListener, (AudioCapabilities) null, new AudioProcessor[0]);
    }

    public TBLMediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, @Nullable Handler handler, @Nullable AudioRendererEventListener audioRendererEventListener, @Nullable AudioCapabilities audioCapabilities, AudioProcessor... audioProcessorArr) {
        this(context, mediaCodecSelector, handler, audioRendererEventListener, new DefaultAudioSink(audioCapabilities, audioProcessorArr));
    }

    public TBLMediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, @Nullable Handler handler, @Nullable AudioRendererEventListener audioRendererEventListener, AudioSink audioSink) {
        this(context, MediaCodecAdapter.Factory.DEFAULT, mediaCodecSelector, false, handler, audioRendererEventListener, audioSink);
    }

    public TBLMediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, boolean z, @Nullable Handler handler, @Nullable AudioRendererEventListener audioRendererEventListener, AudioSink audioSink) {
        this(context, MediaCodecAdapter.Factory.DEFAULT, mediaCodecSelector, z, handler, audioRendererEventListener, audioSink);
    }

    public TBLMediaCodecAudioRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, boolean z, @Nullable Handler handler, @Nullable AudioRendererEventListener audioRendererEventListener, AudioSink audioSink) {
        super(context, factory, mediaCodecSelector, z, handler, audioRendererEventListener, audioSink);
        this.TAG = "TBLMediaCodecAudioRenderer_ins_" + Thread.currentThread().getId();
        this.streamingMode = false;
        this.mBcapManager = null;
        this.mIsDisableMediaCodecAudioRendererClock = false;
        this.mAppContext = context;
        this.fallbackRenderer = new AtomicBoolean(false);
        this.rollupRenderer = new AtomicBoolean(false);
    }
}
