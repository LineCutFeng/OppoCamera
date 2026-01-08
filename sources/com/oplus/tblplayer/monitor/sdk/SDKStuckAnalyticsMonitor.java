package com.oplus.tblplayer.monitor.sdk;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import com.oplus.tbl.exoplayer2.BufferingStuckResult;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.SimpleExoPlayer;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import com.oplus.tbl.exoplayer2.source.MediaLoadData;
import com.oplus.tbl.exoplayer2.upstream.DataSource;
import com.oplus.tbl.exoplayer2.upstream.DataSpec;
import com.oplus.tbl.exoplayer2.util.Util;
import com.oplus.tbl.exoplayer2.video.VideoStuckResult;
import com.oplus.tblplayer.config.Globals;
import com.oplus.tblplayer.misc.MediaUrl;
import com.oplus.tblplayer.monitor.sdk.StuckReport;
import com.oplus.tblplayer.utils.LogUtil;

/* loaded from: classes10.dex */
public class SDKStuckAnalyticsMonitor extends ISDKAnalyticsMonitor {
    private static final String NO_VALUE_STRING = "NULL";
    private static final String TAG = "SDKStuckAnalyticsMonitor";
    private long alreadyPreCacheBytes;
    private StuckReport.Builder builder;
    private Context context;
    private boolean hasStuck;
    private MediaUrl mMediaUrl;
    private SimpleExoPlayer player;
    private long reBufferCount;
    private long reBufferTimeMs;
    private boolean reBuffering;
    private long reBufferingStartTimeMs;
    private SysPerformanceCollector sysPerformanceCollector;
    private long totalNetworkReadBytes;
    private boolean isStarted = false;
    private boolean hasRenderFirstFrame = false;
    private boolean lastPlayWhenReady = false;
    private SDKNetSpeed sdkNetSpeed = new SDKNetSpeed();

    public SDKStuckAnalyticsMonitor(@NonNull SimpleExoPlayer simpleExoPlayer, Context context) {
        this.sysPerformanceCollector = null;
        this.player = simpleExoPlayer;
        this.context = context;
        this.sysPerformanceCollector = new SysPerformanceCollector(context, new PlatformJNI().getSysHz());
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

    private int getWifiRssi() {
        WifiInfo connectionInfo;
        WifiManager wifiManager = (WifiManager) this.context.getSystemService("wifi");
        if (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) {
            return -200;
        }
        return connectionInfo.getRssi();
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
            this.reBufferCount++;
            this.reBufferTimeMs = (System.currentTimeMillis() - this.reBufferingStartTimeMs) + this.reBufferTimeMs;
        }
    }

    private void reset() {
        this.builder = null;
        this.isStarted = false;
        this.mMediaUrl = null;
        this.reBufferCount = 0;
        this.reBufferTimeMs = 0;
        this.reBuffering = false;
        this.totalNetworkReadBytes = 0;
        this.alreadyPreCacheBytes = 0;
        this.hasRenderFirstFrame = false;
        this.sdkNetSpeed.reset();
    }

    public synchronized StuckReport buildStuckReport() {
        String str;
        int i;
        if (isValidState() && this.hasStuck) {
            StuckReport.Builder builder = this.builder;
            MediaUrl mediaUrl = this.mMediaUrl;
            if (mediaUrl != null) {
                str = mediaUrl.toString();
            } else {
                str = NO_VALUE_STRING;
            }
            StuckReport.Builder mediaUrl2 = builder.setMediaUrl(str);
            MediaUrl mediaUrl3 = this.mMediaUrl;
            if (mediaUrl3 != null) {
                i = mediaUrl3.inferContentType();
            } else {
                i = 3;
            }
            mediaUrl2.setContentType(i).setMediaDuration(this.player.getDuration()).setLive(this.player.isCurrentWindowDynamic()).setAppCpuRatio(this.sysPerformanceCollector.getAppCpuUsage()).setTotalCpuRatio(this.sysPerformanceCollector.getCpuUsage()).setMemoryUsage((float) this.sysPerformanceCollector.getMemUsage());
            this.builder.setNetType(getNetworkType()).setSupportPreCache(Globals.isPreCacheEnable()).setMaxCacheFileSize(Globals.getMaxCacheFileSize()).setMaxCacheDirSize(Globals.getMaxCacheDirSize()).setAlreadyPreCachedBytes(this.alreadyPreCacheBytes).setTotalCachedBytes(CacheInfoGetter.getCachedBytes(this.mMediaUrl.getCustomCacheKey(), this.mMediaUrl.getUri())).setTotalBytesTransferred(this.totalNetworkReadBytes).setTotalBufferedDurationMs(this.player.getTotalBufferedDuration()).setReBufferCount(this.reBufferCount).setReBufferTimeMs(this.reBufferTimeMs);
            this.hasStuck = false;
            return this.builder.build();
        }
        LogUtil.d(TAG, "buildStuckReport isValidState false");
        return null;
    }

    public synchronized StuckReport endMonitor() {
        StuckReport stuckReport;
        if (isValidState()) {
            stuckReport = buildStuckReport();
            reset();
        } else {
            stuckReport = null;
        }
        return stuckReport;
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
    public void onBandwidthEstimate(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
        if (isValidState()) {
            this.builder.setDownloadSpeed(j2);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
    public void onBufferingStucked(AnalyticsListener.EventTime eventTime, BufferingStuckResult bufferingStuckResult) {
        LogUtil.d(TAG, "onBufferingStucked result" + bufferingStuckResult);
        if (!isValidState() || bufferingStuckResult == null) {
            LogUtil.d(TAG, "onBufferingStucked isValidState or result null");
            return;
        }
        this.builder.setStuckType(0).setStuckCode(bufferingStuckResult.stuckType).setDecoderMode(getDecoderType(this.player)).setStuckTimeMs(bufferingStuckResult.stuckTimeMs).setStuckDurationMs(bufferingStuckResult.stuckDurationMs).setVideoInputFps(0).setVideoOutputFps(0).setVideoRenderFps(0);
        this.builder.setDownloadSpeed(this.sdkNetSpeed.getNetSpeed());
        this.hasStuck = true;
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
            StuckReport.Builder videoBitrate = this.builder.setWidth(format2.width).setHeight(mediaLoadData.trackFormat.height).setFps(mediaLoadData.trackFormat.frameRate).setVideoBitrate(mediaLoadData.trackFormat.bitrate);
            String str2 = mediaLoadData.trackFormat.sampleMimeType;
            if (str2 == null) {
                str2 = str;
            }
            StuckReport.Builder videoMimeType = videoBitrate.setVideoMimeType(str2);
            String str3 = mediaLoadData.trackFormat.containerMimeType;
            if (str3 != null) {
                str = str3;
            }
            videoMimeType.setContainerMimeType(str);
        } else if (i == 1 && (format = mediaLoadData.trackFormat) != null) {
            StuckReport.Builder audioBitrate = this.builder.setSampleRate(format.sampleRate).setAudioBitrate(mediaLoadData.trackFormat.bitrate);
            String str4 = mediaLoadData.trackFormat.sampleMimeType;
            if (str4 != null) {
                str = str4;
            }
            audioBitrate.setAudioMimeType(str);
        }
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
            if (z != this.lastPlayWhenReady) {
                if (z) {
                    this.sdkNetSpeed.reset();
                }
                this.lastPlayWhenReady = z;
            }
        }
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
    public void onRenderedFirstFrame(AnalyticsListener.EventTime eventTime, @Nullable Surface surface) {
        LogUtil.d(TAG, "onRenderedFirstFrame: " + surface);
        if (isValidState() && !this.hasRenderFirstFrame) {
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

    @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
    public void onVideoStucked(AnalyticsListener.EventTime eventTime, VideoStuckResult videoStuckResult) {
        LogUtil.d(TAG, "onVideoStucked result" + videoStuckResult);
        if (!isValidState() || videoStuckResult == null) {
            LogUtil.d(TAG, "onVideoStucked isValidState or result null");
            return;
        }
        this.builder.setStuckType(1).setStuckCode(videoStuckResult.stuckType).setDecoderMode(videoStuckResult.decoderType).setStuckTimeMs(videoStuckResult.stuckTimeMs).setStuckDurationMs(videoStuckResult.stuckDurationMs).setVideoInputFps(videoStuckResult.inputFps).setVideoOutputFps(videoStuckResult.outputFps).setVideoRenderFps(videoStuckResult.renderFps);
        this.builder.setDownloadSpeed(this.sdkNetSpeed.getNetSpeed());
        this.hasStuck = true;
    }

    public synchronized void startMonitor(MediaUrl mediaUrl) {
        if (!isValidState() && mediaUrl != null) {
            reset();
            this.mMediaUrl = mediaUrl;
            this.builder = StuckReport.newBuilder();
            this.alreadyPreCacheBytes = CacheInfoGetter.getCachedBytes(this.mMediaUrl.getCustomCacheKey(), this.mMediaUrl.getUri());
            this.isStarted = true;
            this.sysPerformanceCollector.getAppCpuUsage();
        }
    }
}
