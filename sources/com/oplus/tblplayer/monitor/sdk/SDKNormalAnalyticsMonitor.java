package com.oplus.tblplayer.monitor.sdk;

import android.content.Context;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import com.oplus.tbl.exoplayer2.ExoPlaybackException;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.SimpleExoPlayer;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import com.oplus.tbl.exoplayer2.decoder.DecoderCounters;
import com.oplus.tbl.exoplayer2.source.MediaLoadData;
import com.oplus.tbl.exoplayer2.upstream.DataSource;
import com.oplus.tbl.exoplayer2.upstream.DataSpec;
import com.oplus.tbl.exoplayer2.util.Util;
import com.oplus.tblplayer.config.Globals;
import com.oplus.tblplayer.misc.MediaUrl;
import com.oplus.tblplayer.monitor.ErrorCodeProvider;
import com.oplus.tblplayer.monitor.sdk.NormalReport;
import com.oplus.tblplayer.utils.LogUtil;

/* loaded from: classes10.dex */
public class SDKNormalAnalyticsMonitor extends ISDKAnalyticsMonitor {
    private static final int NO_VALUE_INTEGER = 0;
    private static final long NO_VALUE_LONG = 0;
    private static final String NO_VALUE_STRING = "NULL";
    private static final String TAG = "SDKNormalAnalyticsMonitor";
    private long alreadyPreCacheBytes;
    private NormalReport.Builder builder;
    private Context context;
    private MediaUrl mMediaUrl;
    private SimpleExoPlayer player;
    private boolean reBuffering;
    private long reBufferingStartTimeMs;
    private long totalNetworkReadBytes;
    private boolean isStarted = false;
    private long startTimeMs = 0;
    private int errorCode = 0;
    private long loadTimeMs = 0;
    private long aliveDurationMs = 0;
    private long reBufferingCount = 0;
    private long reBufferingTimeMs = 0;
    private boolean hasRenderFirstFrame = false;
    private SDKNetSpeed sdkNetSpeed = new SDKNetSpeed();

    public SDKNormalAnalyticsMonitor(@NonNull SimpleExoPlayer simpleExoPlayer, Context context) {
        this.player = simpleExoPlayer;
        this.context = context;
    }

    private static float getFrameLossRate(DecoderCounters decoderCounters) {
        float f = 0.0f;
        if (decoderCounters != null) {
            try {
                decoderCounters.ensureUpdated();
                LogUtil.d(TAG, "VideoDecoderCounters: " + LogUtil.getDecoderCountersString(decoderCounters));
                long j = (long) decoderCounters.droppedBufferCount;
                long j2 = ((long) decoderCounters.renderedOutputBufferCount) + j;
                if (j2 > 0 && j > 0) {
                    f = (float) (j / j2);
                }
            } catch (Exception unused) {
            }
        }
        return ((float) Math.round(f * 1000.0f)) / 1000.0f;
    }

    private String getNetworkType() {
        int networkType = Util.getNetworkType(this.context);
        if (networkType == 1) {
            return "OFFLINE";
        }
        if (networkType == 2) {
            return EventRuleEntity.ACCEPT_NET_WIFI;
        }
        if (networkType == 3) {
            return "2G";
        }
        if (networkType == 4) {
            return "3G";
        }
        if (networkType != 5) {
            return "OTHER";
        }
        return EventRuleEntity.ACCEPT_NET_4G;
    }

    private NormalReport getReport() {
        String str;
        int i;
        NormalReport.Builder builder = this.builder;
        MediaUrl mediaUrl = this.mMediaUrl;
        if (mediaUrl != null) {
            str = mediaUrl.toString();
        } else {
            str = NO_VALUE_STRING;
        }
        NormalReport.Builder mediaDuration = builder.setMediaUrl(str).setMediaDuration(this.player.getDuration());
        MediaUrl mediaUrl2 = this.mMediaUrl;
        if (mediaUrl2 != null) {
            i = mediaUrl2.inferContentType();
        } else {
            i = 3;
        }
        mediaDuration.setContentType(i).setLive(this.player.isCurrentWindowDynamic());
        DecoderCounters videoDecoderCounters = this.player.getVideoDecoderCounters();
        this.aliveDurationMs = System.currentTimeMillis() - this.startTimeMs;
        this.builder.setErrorCode(this.errorCode).setAliveDurationMs(this.aliveDurationMs).setCurPositionMs(this.player.getContentPosition()).setReBufferingCount(this.reBufferingCount).setReBufferingTimeMs(this.reBufferingTimeMs).setVideoFLR(getFrameLossRate(videoDecoderCounters)).setDecoderMode(getDecoderType(this.player));
        this.builder.setNetType(getNetworkType()).setDownloadSpeed(this.sdkNetSpeed.getNetSpeed()).setSupportPreCache(Globals.isPreCacheEnable()).setMaxCacheFileSize(Globals.getMaxCacheFileSize()).setMaxCacheDirSize(Globals.getMaxCacheDirSize()).setAlreadyPreCachedBytes(this.alreadyPreCacheBytes).setTotalCachedBytes(CacheInfoGetter.getCachedBytes(this.mMediaUrl.getCustomCacheKey(), this.mMediaUrl.getUri())).setTotalBytesTransferred(this.totalNetworkReadBytes).setTotalBufferedDurationMs(this.player.getTotalBufferedDuration());
        return this.builder.build();
    }

    private boolean isValidState() {
        if (!this.isStarted || this.builder == null) {
            return false;
        }
        return true;
    }

    private void maybeAdvanceReBufferCount(boolean z) {
        if (z) {
            LogUtil.d(TAG, "maybeAdvanceReBufferCount");
            this.reBufferingCount++;
            this.reBufferingTimeMs = (System.currentTimeMillis() - this.reBufferingStartTimeMs) + this.reBufferingTimeMs;
        }
    }

    private void reset() {
        this.isStarted = false;
        this.errorCode = 0;
        this.mMediaUrl = null;
        this.hasRenderFirstFrame = false;
        this.startTimeMs = 0;
        this.loadTimeMs = 0;
        this.aliveDurationMs = 0;
        this.reBufferingCount = 0;
        this.reBufferingTimeMs = 0;
        this.reBuffering = false;
        this.reBufferingStartTimeMs = 0;
        this.totalNetworkReadBytes = 0;
        this.alreadyPreCacheBytes = 0;
    }

    public synchronized NormalReport endMonitor() {
        NormalReport normalReport;
        if (isValidState()) {
            normalReport = getReport();
            reset();
        } else {
            normalReport = null;
        }
        return normalReport;
    }

    @Override // com.oplus.tblplayer.monitor.sdk.ISDKAnalyticsMonitor, com.oplus.tbl.exoplayer2.upstream.TransferListener
    public void onBytesTransferred(DataSource dataSource, DataSpec dataSpec, boolean z, int i) {
        if (z) {
            this.totalNetworkReadBytes += (long) i;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
    public void onDownstreamFormatChanged(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        Format format;
        Format format2;
        if (!isValidState()) {
            LogUtil.d(TAG, "onDownstreamFormatChanged isValidState false");
            return;
        }
        int i = mediaLoadData.trackType;
        String str = NO_VALUE_STRING;
        if (i == 2 && (format2 = mediaLoadData.trackFormat) != null) {
            NormalReport.Builder videoBitrate = this.builder.setWidth(format2.width).setHeight(mediaLoadData.trackFormat.height).setFps(mediaLoadData.trackFormat.frameRate).setVideoBitrate(mediaLoadData.trackFormat.bitrate);
            String str2 = mediaLoadData.trackFormat.sampleMimeType;
            if (str2 == null) {
                str2 = str;
            }
            NormalReport.Builder videoMimeType = videoBitrate.setVideoMimeType(str2);
            String str3 = mediaLoadData.trackFormat.containerMimeType;
            if (str3 != null) {
                str = str3;
            }
            videoMimeType.setContainerMimeType(str);
        } else if (i == 1 && (format = mediaLoadData.trackFormat) != null) {
            NormalReport.Builder audioBitrate = this.builder.setSampleRate(format.sampleRate).setAudioBitrate(mediaLoadData.trackFormat.bitrate);
            String str4 = mediaLoadData.trackFormat.sampleMimeType;
            if (str4 != null) {
                str = str4;
            }
            audioBitrate.setAudioMimeType(str);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
    public void onPlayerError(AnalyticsListener.EventTime eventTime, ExoPlaybackException exoPlaybackException) {
        int i;
        int i2;
        SimpleExoPlayer simpleExoPlayer = this.player;
        if (simpleExoPlayer != null) {
            if (exoPlaybackException.type != 1 || (i2 = exoPlaybackException.rendererIndex) < 0 || i2 >= simpleExoPlayer.getRendererCount()) {
                i = -1;
            } else {
                i = this.player.getRendererType(exoPlaybackException.rendererIndex);
            }
            this.errorCode = ErrorCodeProvider.parseException(i, exoPlaybackException);
            return;
        }
        this.errorCode = 999999;
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
    public void onPlayerStateChanged(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        if (this.hasRenderFirstFrame) {
            if (z && i == 2 && !this.reBuffering) {
                this.reBuffering = true;
                this.reBufferingStartTimeMs = System.currentTimeMillis();
            } else if (i == 3 && this.reBuffering) {
                maybeAdvanceReBufferCount(true);
                this.reBuffering = false;
            }
        }
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
    public void onRenderedFirstFrame(AnalyticsListener.EventTime eventTime, @Nullable Surface surface) {
        LogUtil.d(TAG, "onRenderedFirstFrame: " + surface);
        if (isValidState() && !this.hasRenderFirstFrame) {
            long currentTimeMillis = System.currentTimeMillis() - this.startTimeMs;
            this.loadTimeMs = currentTimeMillis;
            this.builder.setLoadTimeMs(currentTimeMillis);
            this.hasRenderFirstFrame = true;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
    public void onVideoSizeChanged(AnalyticsListener.EventTime eventTime, int i, int i2, int i3, float f) {
        if (!isValidState()) {
            LogUtil.d(TAG, "onVideoSizeChanged isValidState false");
        } else {
            this.builder.setWidth(i).setHeight(i2);
        }
    }

    public synchronized void startMonitor(MediaUrl mediaUrl) {
        if (!isValidState() && mediaUrl != null) {
            reset();
            this.mMediaUrl = mediaUrl;
            this.builder = NormalReport.newBuilder();
            this.startTimeMs = System.currentTimeMillis();
            this.alreadyPreCacheBytes = CacheInfoGetter.getCachedBytes(this.mMediaUrl.getCustomCacheKey(), this.mMediaUrl.getUri());
            this.isStarted = true;
        }
    }
}
