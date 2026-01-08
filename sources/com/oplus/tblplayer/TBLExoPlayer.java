package com.oplus.tblplayer;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.ObjectsCompat;
import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.ddo;
import com.oplus.channel.client.data.Action;
import com.oplus.tbl.exoplayer2.BufferingStuckResult;
import com.oplus.tbl.exoplayer2.C;
import com.oplus.tbl.exoplayer2.ColorInfo;
import com.oplus.tbl.exoplayer2.DefaultRenderersFactory;
import com.oplus.tbl.exoplayer2.DefaultStreamingSpeedControl;
import com.oplus.tbl.exoplayer2.Effect;
import com.oplus.tbl.exoplayer2.ExoPlaybackException;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.FrameTimeRecorder;
import com.oplus.tbl.exoplayer2.MediaItem;
import com.oplus.tbl.exoplayer2.PlaybackParameters;
import com.oplus.tbl.exoplayer2.Player;
import com.oplus.tbl.exoplayer2.Renderer;
import com.oplus.tbl.exoplayer2.SeekParameters;
import com.oplus.tbl.exoplayer2.SeekResult;
import com.oplus.tbl.exoplayer2.SimpleExoPlayer;
import com.oplus.tbl.exoplayer2.StreamingStuckResult;
import com.oplus.tbl.exoplayer2.Timeline;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import com.oplus.tbl.exoplayer2.audio.AudioAttributes;
import com.oplus.tbl.exoplayer2.decoder.DecoderCounters;
import com.oplus.tbl.exoplayer2.decoder.DecoderReuseEvaluation;
import com.oplus.tbl.exoplayer2.effect.GlEffect;
import com.oplus.tbl.exoplayer2.effect.GlShaderProgram;
import com.oplus.tbl.exoplayer2.effect.PassthroughShaderProgram;
import com.oplus.tbl.exoplayer2.ext.okhttp.OkHttpDataSourceFactory;
import com.oplus.tbl.exoplayer2.extractor.ExtractorsFactory;
import com.oplus.tbl.exoplayer2.metadata.Metadata;
import com.oplus.tbl.exoplayer2.source.BehindLiveWindowException;
import com.oplus.tbl.exoplayer2.source.ConcatenatingMediaSource;
import com.oplus.tbl.exoplayer2.source.LoadEventInfo;
import com.oplus.tbl.exoplayer2.source.MediaLoadData;
import com.oplus.tbl.exoplayer2.source.MediaSource;
import com.oplus.tbl.exoplayer2.source.ProgressiveMediaSource;
import com.oplus.tbl.exoplayer2.source.TrackGroupArray;
import com.oplus.tbl.exoplayer2.source.hls.HlsMediaSource;
import com.oplus.tbl.exoplayer2.text.TextOutput;
import com.oplus.tbl.exoplayer2.trackselection.DefaultTrackSelector;
import com.oplus.tbl.exoplayer2.trackselection.MappingTrackSelector;
import com.oplus.tbl.exoplayer2.trackselection.TrackSelectionArray;
import com.oplus.tbl.exoplayer2.upstream.DataSource;
import com.oplus.tbl.exoplayer2.upstream.DataSpec;
import com.oplus.tbl.exoplayer2.upstream.DefaultBandwidthMeter;
import com.oplus.tbl.exoplayer2.upstream.DefaultDataSourceFactory;
import com.oplus.tbl.exoplayer2.upstream.HttpDataSource;
import com.oplus.tbl.exoplayer2.upstream.cache.Cache;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSource;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.Size;
import com.oplus.tbl.exoplayer2.util.TraceUtil;
import com.oplus.tbl.exoplayer2.util.Util;
import com.oplus.tbl.exoplayer2.video.MediaCodecVideoRenderer;
import com.oplus.tbl.exoplayer2.video.VideoStuckResult;
import com.oplus.tblplayer.TBLExoPlayer;
import com.oplus.tblplayer.TBLLoadControl;
import com.oplus.tblplayer.config.Globals;
import com.oplus.tblplayer.config.PlayerConfiguration;
import com.oplus.tblplayer.configure.LoadConfig;
import com.oplus.tblplayer.managers.SlowMotionManager;
import com.oplus.tblplayer.managers.TBLSourceManager;
import com.oplus.tblplayer.misc.DeviceModelDetection;
import com.oplus.tblplayer.misc.ITrackInfo;
import com.oplus.tblplayer.misc.MediaInfo;
import com.oplus.tblplayer.misc.MediaUrl;
import com.oplus.tblplayer.misc.TBLTrackInfo;
import com.oplus.tblplayer.misc.TrackInfoProvider;
import com.oplus.tblplayer.monitor.AnalyticsMonitor;
import com.oplus.tblplayer.monitor.ErrorCode;
import com.oplus.tblplayer.monitor.ErrorCodeProvider;
import com.oplus.tblplayer.monitor.Report;
import com.oplus.tblplayer.monitor.sdk.NormalReport;
import com.oplus.tblplayer.monitor.sdk.SDKAnalyticsMonitorManager;
import com.oplus.tblplayer.monitor.sdk.StuckReport;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.oplus.tblplayer.processor.FrameInterpolationEffect;
import com.oplus.tblplayer.render.FallbackRenderer;
import com.oplus.tblplayer.render.RollupRenderer;
import com.oplus.tblplayer.render.TBLMediaCodecVideoRenderer;
import com.oplus.tblplayer.render.TBLRenderersFactory;
import com.oplus.tblplayer.uploader.DcsUploader;
import com.oplus.tblplayer.upstream.FileDescriptorDataSource;
import com.oplus.tblplayer.upstream.IDataChannel;
import com.oplus.tblplayer.upstream.RedirectTransferListener;
import com.oplus.tblplayer.upstream.TBLAes128DataSource;
import com.oplus.tblplayer.upstream.TBLAesCipherDataSourceFactory;
import com.oplus.tblplayer.upstream.TBLBandwidthMeter;
import com.oplus.tblplayer.upstream.TBLEncryptDataSourceFactory;
import com.oplus.tblplayer.utils.AssertUtil;
import com.oplus.tblplayer.utils.CommonUtil;
import com.oplus.tblplayer.utils.FormatUtil;
import com.oplus.tblplayer.utils.LogUtil;
import com.oplus.tblplayer.utils.ReflectUtil;
import com.oplus.tblplayer.widget.IVideoProcessingView;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.OkHttpClient;

/* loaded from: classes9.dex */
public class TBLExoPlayer extends AbstractMediaPlayer implements Constants {
    private static final String AES_CIPHER_DATA_SOURCE = "AesCipherDataSource";
    private static final String CLEAR_VIDEO_OVER_SPEC_FLAG = "clear_video_over_spec_flag";
    private static final String SET_VIDEO_OVER_SPEC_FLAG = "set_video_over_spec_flag";
    private static final String WRONG_THREAD_ERROR_MESSAGE = "Player is accessed on the wrong thread. See Exoplayer's introduction to threads in Developers";
    private String TAG;
    private int dropFramePolicy;
    private final List<MediaItem> exoPlayerPlaylist;
    private final List<FallbackRenderer> fallbackRenderers;
    private boolean hasNotifyPlaybackResult;
    private boolean hasRetryPlayback;
    private boolean isBuffering;
    private boolean isGetReportAtActiveMode;
    private boolean isMiniViewEnabled;
    private boolean isRetryPlayback;
    private boolean isSoftwareDecoder;
    private boolean isVideoFormatExceededSpec;
    private int lastBufferedPercent;
    private int loopingTransition;
    protected Context mAppContext;
    protected TBLBandwidthMeter mBandwidthMeter;
    protected int mCurrentState;
    protected Handler mEventHandler;
    protected InnerAnalyticsListener mInnerListener;
    protected SimpleExoPlayer mInternalPlayer;
    private boolean mIsStreamingMode;
    protected TBLLoadControl mLoadControl;
    private volatile int mLoadingState;
    protected AnalyticsMonitor mMonitor;
    private volatile boolean mNeedFfmpegVideoDecoderWorkaround;
    protected DefaultRenderersFactory mRenderersFactory;
    protected SDKAnalyticsMonitorManager mSDKAnalyticsMonitorManager;
    protected SlowMotionManager mSlowMotion;
    protected DefaultTrackSelector mTrackSelector;
    protected MediaSource mediaSource;
    protected MediaUrl mediaUrl;
    private final List<MediaUrl> mediaUrlList;
    private boolean pendingSeek;
    private boolean pendingStart;
    @NonNull
    protected PlayerConfiguration playerConfiguration;
    private boolean renderedFirstFrame;
    private final List<RollupRenderer> rollupRenderers;
    protected TrafficStatisticMonitor trafficMonitor;
    private int videoBitrate;
    private float videoFramerate;
    private int videoHeight;
    private int videoWidth;

    /* loaded from: classes9.dex */
    public class TrafficStatisticMonitor implements RedirectTransferListener {
        private Report report;
        private AtomicBoolean transferEnded = new AtomicBoolean(true);
        private AtomicLong totalBytesTransferred = new AtomicLong(0);
        private Map<String, List<String>> responseHeaders = Collections.emptyMap();
        private AtomicInteger responseCode = new AtomicInteger(-1);

        public TrafficStatisticMonitor() {
        }

        private boolean isMaybePostReportPlayerState(int i) {
            if ((i & 449) != 0) {
                return true;
            }
            return false;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$maybePostReport$3() {
            TBLExoPlayer.this.notifyOnPlaybackResult(((Report) AssertUtil.checkNotNull(getReport())).copyWithBytesTransferred(getBytesTransferred()));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$maybePostReport$4() {
            TBLExoPlayer.this.notifyOnPlaybackResult(((Report) AssertUtil.checkNotNull(getReport())).copyWithBytesTransferred(getBytesTransferred()));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onOriginalTransferred$1(String[] strArr) {
            TBLExoPlayer.this.notifyOnInfo(IMediaPlayer.MEDIA_INFO_HTTP_ORIGINAL_TRANSFERRED, strArr);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onRedirectTransferred$0(List list) {
            TBLExoPlayer.this.notifyOnInfo(IMediaPlayer.MEDIA_INFO_HTTP_REDIRECT_TRANSFERRED, list.toArray());
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onRedirecting$2(String[] strArr) {
            TBLExoPlayer.this.notifyOnInfo(IMediaPlayer.MEDIA_INFO_HTTP_REDIRECTING, strArr);
        }

        private void maybePostReport() {
            if (TBLExoPlayer.this.playerConfiguration.activeReportModeEnabled) {
                if (getReport() != null && isTransferEnded() && !TBLExoPlayer.this.hasNotifyPlaybackResult && isMaybePostReportPlayerState(TBLExoPlayer.this.mCurrentState)) {
                    TBLExoPlayer.this.hasNotifyPlaybackResult = true;
                    TBLExoPlayer.this.mEventHandler.post(new b(this));
                }
            } else if (getReport() != null && isTransferEnded()) {
                TBLExoPlayer.this.mEventHandler.post(new c(this));
            }
        }

        public long getBytesTransferred() {
            return this.totalBytesTransferred.get();
        }

        public synchronized Report getReport() {
            return this.report;
        }

        public int getResponseCode() {
            return this.responseCode.get();
        }

        public Map<String, List<String>> getResponseHeaders() {
            return this.responseHeaders;
        }

        public boolean isTransferEnded() {
            return this.transferEnded.get();
        }

        @Override // com.oplus.tblplayer.upstream.RedirectTransferListener
        public void onBytesDiscarded(DataSource dataSource, long j, boolean z) {
            String str = TBLExoPlayer.this.TAG;
            LogUtil.d(str, "onBytesDiscarded: " + j);
            if (z) {
                this.totalBytesTransferred.getAndAdd(j);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.upstream.TransferListener
        public void onBytesTransferred(@NonNull DataSource dataSource, @NonNull DataSpec dataSpec, boolean z, int i) {
            if (TBLExoPlayer.this.isPlayable() && z) {
                this.totalBytesTransferred.getAndAdd((long) i);
            }
        }

        @Override // com.oplus.tblplayer.upstream.RedirectTransferListener
        public void onOriginalTransferred(DataSource dataSource, int i, String... strArr) {
            String str = TBLExoPlayer.this.TAG;
            LogUtil.d(str, "onOriginalTransferred: " + i);
            TBLExoPlayer.this.mEventHandler.post(new e(this, strArr));
        }

        @Override // com.oplus.tblplayer.upstream.RedirectTransferListener
        public void onRedirectTransferred(DataSource dataSource, int i, String... strArr) {
            String str = TBLExoPlayer.this.TAG;
            LogUtil.d(str, "onRedirectTransferred: " + i);
            ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            arrayList.add(Boolean.valueOf(z));
            TBLExoPlayer.this.mEventHandler.post(new d(this, arrayList));
        }

        @Override // com.oplus.tblplayer.upstream.RedirectTransferListener
        public void onRedirecting(DataSource dataSource, int i, String... strArr) {
            String str = TBLExoPlayer.this.TAG;
            LogUtil.d(str, "onRedirecting: " + i);
            TBLExoPlayer.this.mEventHandler.post(new a(this, strArr));
        }

        @Override // com.oplus.tbl.exoplayer2.upstream.TransferListener
        public void onTransferEnd(@NonNull DataSource dataSource, @NonNull DataSpec dataSpec, boolean z) {
            LogUtil.d(TBLExoPlayer.this.TAG, "onTransferEnd: ");
            this.responseHeaders = dataSource.getResponseHeaders();
            if (dataSource instanceof HttpDataSource) {
                this.responseCode.set(((HttpDataSource) dataSource).getResponseCode());
            }
        }

        @Override // com.oplus.tbl.exoplayer2.upstream.TransferListener
        public void onTransferInitializing(@NonNull DataSource dataSource, @NonNull DataSpec dataSpec, boolean z) {
            LogUtil.d(TBLExoPlayer.this.TAG, "onTransferInitializing: ");
            this.responseHeaders = dataSource.getResponseHeaders();
            if (dataSource instanceof HttpDataSource) {
                this.responseCode.set(((HttpDataSource) dataSource).getResponseCode());
            }
        }

        @Override // com.oplus.tbl.exoplayer2.upstream.TransferListener
        public void onTransferStart(@NonNull DataSource dataSource, @NonNull DataSpec dataSpec, boolean z) {
            LogUtil.d(TBLExoPlayer.this.TAG, "onTransferStart: ");
            this.responseHeaders = dataSource.getResponseHeaders();
            if (dataSource instanceof HttpDataSource) {
                this.responseCode.set(((HttpDataSource) dataSource).getResponseCode());
            }
        }

        @Override // com.oplus.tblplayer.upstream.RedirectTransferListener
        public void onTransferState(DataSource dataSource, boolean z) {
            this.transferEnded.set(z);
            if (dataSource != null) {
                this.responseHeaders = dataSource.getResponseHeaders();
                if (dataSource instanceof HttpDataSource) {
                    this.responseCode.set(((HttpDataSource) dataSource).getResponseCode());
                }
            }
            maybePostReport();
        }

        public synchronized void setReport(Report report) {
            this.report = report;
        }
    }

    public TBLExoPlayer(Context context) {
        this(context, PlayerConfiguration.DEFAULT);
    }

    public static /* synthetic */ int access$2804(TBLExoPlayer tBLExoPlayer) {
        int i = tBLExoPlayer.loopingTransition + 1;
        tBLExoPlayer.loopingTransition = i;
        return i;
    }

    private void configPlayerWithStreamingMode() {
        verifyApplicationThread("configPlayerWithStreamingMode");
        if (this.mInternalPlayer != null) {
            if (this.mLoadControl != null) {
                this.mLoadControl.setLoadConfig(new LoadConfig.Builder().setBufferDurationsMs(50000, 50000, 0, 0).build());
                this.mInternalPlayer.createMessage(this.mLoadControl).setType(10002).setPayload(Boolean.TRUE).send();
            }
            Renderer[] rendererArr = (Renderer[]) ReflectUtil.getField(this.mInternalPlayer, Renderer[].class, "renderers");
            if (rendererArr != null) {
                for (Renderer renderer : rendererArr) {
                    this.mInternalPlayer.createMessage(renderer).setType(10002).setPayload(Boolean.TRUE).send();
                }
            }
        }
    }

    @Nullable
    private Renderer getRendererByIndex(int i) {
        Renderer[] rendererArr;
        if (!isPlayable()) {
            return null;
        }
        String str = this.TAG;
        StringBuilder a2 = be8.a("get renderer by index ", i, " renderer count ");
        a2.append(this.mInternalPlayer.getRendererCount());
        LogUtil.d(str, a2.toString());
        if (i < 0 || i >= this.mInternalPlayer.getRendererCount() || (rendererArr = (Renderer[]) ReflectUtil.getField(this.mInternalPlayer, Renderer[].class, "renderers")) == null) {
            return null;
        }
        String str2 = this.TAG;
        LogUtil.d(str2, "will return renderer for index " + i);
        return rendererArr[i];
    }

    /* access modifiers changed from: private */
    public void handleInternalPlayerStateChanged(boolean z, int i) {
        int i2;
        String str = this.TAG;
        StringBuilder a2 = ddo.a("handleInternalPlayerStateChanged: ExoPlayer playWhenReady = ", z, ", playbackState = ");
        a2.append(LogUtil.getExoPlayerStateString(i));
        LogUtil.d(str, a2.toString());
        if (!isPlayable()) {
            return;
        }
        if (i != 1) {
            if (i == 2 || i == 3) {
                this.hasRetryPlayback = false;
                int i3 = this.mCurrentState;
                if ((i3 & 184) == 0) {
                    return;
                }
                if (z) {
                    maybeUpdatePlaybackState(16);
                } else if ((i3 & 16) != 0) {
                    maybeUpdatePlaybackState(32);
                }
            } else if (i == 4 && (i2 = this.mCurrentState) != 0 && (i2 & 128) == 0) {
                if (z) {
                    this.mInternalPlayer.setPlayWhenReady(false);
                }
                maybeUpdatePlaybackState(128);
                this.isGetReportAtActiveMode = false;
                maybeAnalyticsMonitorReport();
                notifyOnCompletion();
            }
        } else if (this.hasRetryPlayback) {
            LogUtil.w(this.TAG, "Retrying playback with ignore idle state for error.");
        } else {
            if (z) {
                this.mInternalPlayer.setPlayWhenReady(false);
            }
            int i4 = this.mCurrentState;
            if (i4 != 0 && (i4 & Constant.CODE_EXECUTE_TIMEOUT) == 0) {
                maybeUpdatePlaybackState(64);
            }
        }
    }

    /* access modifiers changed from: private */
    public boolean isExoPlayerMediaItemsChanged(Timeline timeline) {
        if (timeline == null) {
            return false;
        }
        if (this.exoPlayerPlaylist.size() != timeline.getWindowCount()) {
            return true;
        }
        Timeline.Window window = new Timeline.Window();
        int windowCount = timeline.getWindowCount();
        for (int i = 0; i < windowCount; i++) {
            timeline.getWindow(i, window);
            if (!ObjectsCompat.equals(this.exoPlayerPlaylist.get(i), window.mediaItem)) {
                return true;
            }
        }
        return false;
    }

    private boolean isNeedNotifyPlaybackResult() {
        if (this.isGetReportAtActiveMode || this.hasNotifyPlaybackResult) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public synchronized void maybeAnalyticsMonitorReport() {
        AnalyticsMonitor analyticsMonitor;
        TrafficStatisticMonitor trafficStatisticMonitor;
        if (!(this.mInternalPlayer == null || (analyticsMonitor = this.mMonitor) == null || !analyticsMonitor.checkSessionStateValid())) {
            this.mMonitor.updateCurrentEventInfo(this.mCurrentState, this.mInternalPlayer.getCurrentPosition(), this.mInternalPlayer.getTotalBufferedDuration());
            Report endSession = this.mMonitor.endSession(this.playerConfiguration.activeReportModeEnabled, this.isGetReportAtActiveMode, this.trafficMonitor.getResponseHeaders(), this.trafficMonitor.getResponseCode());
            if (!(endSession == null || (trafficStatisticMonitor = this.trafficMonitor) == null)) {
                if (this.playerConfiguration.activeReportModeEnabled) {
                    trafficStatisticMonitor.setReport((Report) AssertUtil.checkNotNull(endSession.copyWithBytesTransferred(trafficStatisticMonitor.getBytesTransferred())));
                    if (this.trafficMonitor.isTransferEnded() && isNeedNotifyPlaybackResult()) {
                        this.hasNotifyPlaybackResult = true;
                        notifyOnPlaybackResult(endSession.copyWithBytesTransferred(this.trafficMonitor.getBytesTransferred()));
                    }
                } else if (!trafficStatisticMonitor.isTransferEnded()) {
                    this.trafficMonitor.setReport((Report) AssertUtil.checkNotNull(endSession));
                } else {
                    notifyOnPlaybackResult(endSession.copyWithBytesTransferred(this.trafficMonitor.getBytesTransferred()));
                }
            }
        }
        maybeAnalyticsSDKMonitor();
    }

    private synchronized void maybeAnalyticsSDKMonitor() {
        SDKAnalyticsMonitorManager sDKAnalyticsMonitorManager;
        NormalReport endMonitor;
        if (!(this.mInternalPlayer == null || (sDKAnalyticsMonitorManager = this.mSDKAnalyticsMonitorManager) == null || !sDKAnalyticsMonitorManager.isValidState() || (endMonitor = this.mSDKAnalyticsMonitorManager.endMonitor()) == null)) {
            DcsUploader.report(this.mAppContext, endMonitor);
        }
    }

    private synchronized void maybeCloseFileDescriptor() {
        MediaUrl.FileDescriptorProperties fileDescriptorProperties;
        MediaUrl mediaUrl = this.mediaUrl;
        if (!(mediaUrl == null || !mediaUrl.isFileDescriptor() || (fileDescriptorProperties = this.mediaUrl.playbackProperties.fdProperties) == null)) {
            try {
                fileDescriptorProperties.pfd.close();
            } catch (IOException e) {
                String str = this.TAG;
                LogUtil.e(str, "Close copied file descriptor failed: " + e.getMessage());
            }
        }
    }

    /* access modifiers changed from: private */
    public void maybeEnableSlowMotion(boolean z) {
        if (z && isPlayable()) {
            MediaUrl mediaUrl = this.mediaUrl;
            if (mediaUrl != null && CommonUtil.isSlowMotionHsr(mediaUrl.getOverrideExtension())) {
                if (this.mInternalPlayer.getVideoFormat() != null) {
                    this.mSlowMotion = SlowMotionManager.create(this.mAppContext, this, this.mediaUrl.getOverrideExtension(), (float) SlowMotionManager.INVALID_FPS, 30, this.mInternalPlayer.getDuration());
                }
                if (this.mSlowMotion != null) {
                    setTrackRendererDisable(1, true);
                    LogUtil.d(this.TAG, "SlowMotion start.");
                    this.mSlowMotion.start();
                }
            }
        } else if (this.mSlowMotion != null) {
            LogUtil.d(this.TAG, "SlowMotion stop.");
            this.mSlowMotion.stop();
            this.mSlowMotion = null;
        }
    }

    /* access modifiers changed from: private */
    public synchronized void maybeNotifyBufferedUpdate(int i) {
        int i2;
        if (isPlayable()) {
            if (this.mLoadingState != i) {
                this.mLoadingState = i;
            }
            Timeline currentTimeline = this.mInternalPlayer.getCurrentTimeline();
            if (currentTimeline != null && !currentTimeline.isEmpty()) {
                if (this.mLoadingState == 2) {
                    i2 = 100;
                } else {
                    i2 = this.mInternalPlayer.getBufferedPercentage();
                }
                if (this.mediaSource instanceof HlsMediaSource) {
                    i2 = this.mInternalPlayer.getBufferedPercentage();
                }
                if (this.mInternalPlayer.getDuration() == -9223372036854775807L) {
                    String str = this.TAG;
                    LogUtil.d(str, "notifyOnBufferedUpdate: duration unset, buffered position is " + this.mInternalPlayer.getBufferedPosition());
                    notifyOnBufferedUpdate(i2);
                } else if (this.lastBufferedPercent != i2) {
                    String str2 = this.TAG;
                    LogUtil.d(str2, "notifyOnBufferedUpdate: percent = " + i2);
                    this.lastBufferedPercent = i2;
                    notifyOnBufferedUpdate(i2);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void maybeNotifyBuffingInfo(boolean z, int i) {
        String str = this.TAG;
        StringBuilder a2 = ddo.a("maybeNotifyBuffingInfo: playWhenReady is ", z, ",playbackState ");
        a2.append(LogUtil.getExoPlayerStateString(i));
        LogUtil.d(str, a2.toString());
        if (!isPlayable()) {
            return;
        }
        if (this.isBuffering) {
            if (i == 3 || i == 4) {
                this.isBuffering = false;
                notifyOnInfo(702, Integer.valueOf(this.mInternalPlayer.getBufferedPercentage()));
            }
        } else if (i == 2) {
            this.isBuffering = true;
            notifyOnInfo(701, Integer.valueOf(this.mInternalPlayer.getBufferedPercentage()));
        }
    }

    /* access modifiers changed from: private */
    public void maybeNotifyHdrInfo(Format format) {
        boolean z;
        ColorInfo colorInfo;
        if ((this.mCurrentState & 28) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && format != null && (colorInfo = format.colorInfo) != null) {
            int i = colorInfo.colorTransfer;
            if (i == 6 || i == 7) {
                String str = this.TAG;
                LogUtil.d(str, "maybeNotifyHdrInfo: " + format.colorInfo);
                notifyOnInfo(IMediaPlayer.MEDIA_INFO_VIDEO_HDR_INFO, Integer.valueOf(format.colorInfo.colorTransfer));
            }
        }
    }

    /* access modifiers changed from: private */
    public void maybeNotifyStreamingNormalReport(StreamingStuckResult streamingStuckResult) {
        notifyOnInfo(IMediaPlayer.MEDIA_INFO_STREAMING_NORMAL_REPORT, streamingStuckResult);
    }

    /* access modifiers changed from: private */
    public void maybeNotifyStreamingStuck(StreamingStuckResult streamingStuckResult) {
        notifyOnInfo(IMediaPlayer.MEDIA_INFO_DETECTED_STREAMING_STUCK, streamingStuckResult);
    }

    /* access modifiers changed from: private */
    public void maybeNotifyVideoHighSpecInfo() {
        boolean z;
        boolean z2;
        int i;
        LogUtil.d(this.TAG, "Notify videoWidth: " + this.videoWidth + ", videoHeight: " + this.videoHeight + ", framerate: " + this.videoFramerate + ", bitrate: " + this.videoBitrate);
        int i2 = this.videoHeight;
        boolean z3 = true;
        if (i2 <= 0 || (i = this.videoWidth) <= 0 || i2 * i <= 2088960) {
            z = false;
        } else {
            z = true;
        }
        float f = this.videoFramerate;
        if (f <= 59.0f || f >= 481.0f) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.videoBitrate <= 24000000) {
            z3 = false;
        }
        if (z || z2 || z3) {
            notifyOnInfo(IMediaPlayer.MEDIA_INFO_HIGH_VIDEO_SPEC, Integer.valueOf(this.videoWidth), Integer.valueOf(this.videoHeight), Float.valueOf(this.videoFramerate), Integer.valueOf(this.videoBitrate));
        }
    }

    private synchronized void maybeResetErrorRenderers() {
        List<FallbackRenderer> list = this.fallbackRenderers;
        if (list != null && !list.isEmpty()) {
            for (FallbackRenderer fallbackRenderer : this.fallbackRenderers) {
                fallbackRenderer.setFallbackRenderer(false);
            }
            LogUtil.d(this.TAG, "Reset all fallback renderer");
            this.fallbackRenderers.clear();
        }
        List<RollupRenderer> list2 = this.rollupRenderers;
        if (list2 != null && !list2.isEmpty()) {
            for (RollupRenderer rollupRenderer : this.rollupRenderers) {
                rollupRenderer.setRollupRenderer(false);
            }
            LogUtil.d(this.TAG, "Reset all rollup renderer");
            this.rollupRenderers.clear();
        }
    }

    private synchronized void maybeResetMediaInfo(boolean z) {
        if (this.mediaUrl != null) {
            this.isBuffering = false;
            this.hasRetryPlayback = false;
            this.pendingStart = false;
            this.pendingSeek = false;
            this.mLoadingState = 0;
            this.lastBufferedPercent = 0;
            this.loopingTransition = 0;
            this.renderedFirstFrame = false;
            this.isSoftwareDecoder = false;
            this.isVideoFormatExceededSpec = false;
        }
        if (z) {
            maybeCloseFileDescriptor();
            this.mediaUrl = null;
            this.videoWidth = -1;
            this.videoHeight = -1;
            this.videoFramerate = -1.0f;
            this.videoBitrate = -1;
            maybeResetErrorRenderers();
            this.exoPlayerPlaylist.clear();
            this.mediaUrlList.clear();
        }
    }

    /* access modifiers changed from: private */
    public synchronized void maybeResumeForLiveWindow(boolean z) {
        if (!z) {
            if (isPlayable() && this.mInternalPlayer.isCurrentWindowLive()) {
                this.mInternalPlayer.seekToDefaultPosition();
            }
        }
    }

    private boolean maybeRetryForBehindLiveWindow(@NonNull ExoPlaybackException exoPlaybackException) {
        if (!isPlayable() || exoPlaybackException.type != 0) {
            return false;
        }
        for (Throwable sourceException = exoPlaybackException.getSourceException(); sourceException != null; sourceException = sourceException.getCause()) {
            if (sourceException instanceof BehindLiveWindowException) {
                this.mInternalPlayer.seekToDefaultPosition();
                this.mInternalPlayer.prepare();
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public boolean maybeRetryForPlaybackError(@NonNull ExoPlaybackException exoPlaybackException) {
        this.isRetryPlayback = true;
        LogUtil.d(this.TAG, "onPlayerError: error type is " + LogUtil.getErrorTypeString(exoPlaybackException) + ", isRetryPlayback " + this.isRetryPlayback + ", error renderer index is " + exoPlaybackException.rendererIndex + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + exoPlaybackException.getMessage());
        if (maybeRetryWithBackupSource(exoPlaybackException)) {
            LogUtil.w(this.TAG, "onPlayerError: will retry player with backup source.");
            return true;
        } else if (maybeRetryForBehindLiveWindow(exoPlaybackException)) {
            LogUtil.w(this.TAG, "onPlayerError: will retry player for BehindLiveWindow exception.");
            return true;
        } else {
            if (!maybeRetryWithoutErrorRenderer(exoPlaybackException)) {
                return false;
            }
            LogUtil.w(this.TAG, "onPlayerError: will retry player with disable error renderer.");
            Renderer[] rendererArr = (Renderer[]) ReflectUtil.getField(this.mInternalPlayer, Renderer[].class, "renderers");
            if (rendererArr != null) {
                for (Renderer renderer : rendererArr) {
                    this.mInternalPlayer.createMessage(renderer).setType(10006).setPayload(Boolean.FALSE).send();
                }
            }
            return true;
        }
    }

    private boolean maybeRetryWithBackupSource(@NonNull ExoPlaybackException exoPlaybackException) {
        String str;
        String str2;
        String str3;
        MediaUrl mediaUrl;
        String str4 = this.TAG;
        StringBuilder sb = new StringBuilder();
        String str5 = "";
        if (isPlayable()) {
            str = " is playable now ";
        } else {
            str = str5;
        }
        sb.append(str);
        if (exoPlaybackException.type == 0) {
            str2 = " error type is source";
        } else {
            str2 = str5;
        }
        sb.append(str2);
        if (this.mediaUrl != null) {
            str3 = " media url is not null ";
        } else {
            str3 = str5;
        }
        sb.append(str3);
        MediaUrl mediaUrl2 = this.mediaUrl;
        if (mediaUrl2 != null && mediaUrl2.hasNextBackupSource()) {
            str5 = " has next backup source ";
        }
        sb.append(str5);
        LogUtil.d(str4, sb.toString());
        if (!isPlayable() || exoPlaybackException.type != 0 || (mediaUrl = this.mediaUrl) == null || !mediaUrl.hasNextBackupSource()) {
            return false;
        }
        MediaUrl.PlaybackProperties nextBackupSource = this.mediaUrl.nextBackupSource();
        MediaUrl build = new MediaUrl.Builder(nextBackupSource.uri, nextBackupSource.headers).build();
        String str6 = this.TAG;
        LogUtil.d(str6, "Maybe retry backup source with : " + nextBackupSource);
        DataSource.Factory buildDataSourceFactory = buildDataSourceFactory(build);
        PlayerConfiguration playerConfiguration = this.playerConfiguration;
        this.mInternalPlayer.prepare(TBLSourceManager.buildMediaSource(buildDataSourceFactory, build, playerConfiguration.mExtractorMode, playerConfiguration.exoTsExtractorTimestampSearchBytes, playerConfiguration.mSubtitleEnabled), false, true);
        this.mInternalPlayer.enableStuckDetector(Globals.isSdkStuckEnabled());
        return true;
    }

    private boolean maybeRetryWithoutErrorRenderer(@NonNull ExoPlaybackException exoPlaybackException) {
        String str;
        Renderer[] rendererArr;
        Object obj;
        String str2;
        LogUtil.d(this.TAG, "isPlayable " + isPlayable());
        if (isPlayable()) {
            List<FallbackRenderer> list = this.fallbackRenderers;
            if (list == null || this.rollupRenderers == null) {
                String str3 = this.TAG;
                String str4 = "";
                if (list == null) {
                    str = " fall back renderer is null ";
                } else {
                    str = str4;
                }
                if (this.rollupRenderers == null) {
                    str4 = "rollup renderer is null ";
                }
                LogUtil.d(str3, str.concat(str4));
            } else if (this.playerConfiguration.mRendererMode != 0) {
                LogUtil.d(this.TAG, "rendererMode is not auto");
                return false;
            } else if (exoPlaybackException.getCause() instanceof TBLMediaCodecVideoRenderer.VideoOverSpecificationException) {
                LogUtil.d(this.TAG, "video playback exceeds the specification");
                return false;
            } else {
                int i = exoPlaybackException.rendererIndex;
                if (i >= 0 || i < this.mInternalPlayer.getRendererCount()) {
                    if (exoPlaybackException.type == 1) {
                        Renderer rendererByIndex = getRendererByIndex(exoPlaybackException.rendererIndex);
                        String str5 = this.TAG;
                        StringBuilder sb = new StringBuilder("renderer is ");
                        if (rendererByIndex == null) {
                            obj = "null";
                        } else {
                            obj = rendererByIndex;
                        }
                        sb.append(obj);
                        sb.append(", error.rendererIndex ");
                        sb.append(exoPlaybackException.rendererIndex);
                        sb.append(", needFfmpegVideoDecoderWorkaround ");
                        sb.append(this.mNeedFfmpegVideoDecoderWorkaround);
                        LogUtil.d(str5, sb.toString());
                        boolean z = rendererByIndex instanceof FallbackRenderer;
                        if (z || ((rendererByIndex instanceof MediaCodecVideoRenderer) && this.mNeedFfmpegVideoDecoderWorkaround)) {
                            String str6 = this.TAG;
                            if (z) {
                                str2 = "FallbackRenderer";
                            } else {
                                str2 = "MediaCodecVideoRenderer";
                            }
                            LogUtil.d(str6, " renderer instanceof ".concat(str2));
                            if (!(rendererByIndex instanceof RollupRenderer) || !((RollupRenderer) rendererByIndex).isRollup()) {
                                LogUtil.d(this.TAG, "Maybe retry soft renderer, unless is dolby video and need notify error.");
                                if (FormatUtil.isNeedNotifyErrorWithDolbyVideos(exoPlaybackException.rendererFormat)) {
                                    LogUtil.w(this.TAG, "Playback dolby videos error with mediacodec,do not retry ffmpeg decoder");
                                    return false;
                                }
                                LogUtil.w(this.TAG, "maybeRetryRenderer: will fallback renderer: ".concat(rendererByIndex.getClass().getSimpleName()), exoPlaybackException.getCause());
                                FallbackRenderer fallbackRenderer = (FallbackRenderer) rendererByIndex;
                                fallbackRenderer.setFallbackRenderer(true);
                                this.fallbackRenderers.add(fallbackRenderer);
                                this.mInternalPlayer.retry();
                                return true;
                            }
                            LogUtil.w(this.TAG, "maybeRetryRenderer: already tried ffmpeg audio decoder, exit");
                            return false;
                        }
                    }
                    if (exoPlaybackException.type == 1 && exoPlaybackException.toString().contains("FfmpegAudioDecoderException") && (rendererArr = (Renderer[]) ReflectUtil.getField(this.mInternalPlayer, Renderer[].class, "renderers")) != null) {
                        for (Renderer renderer : rendererArr) {
                            if (renderer instanceof RollupRenderer) {
                                LogUtil.w(this.TAG, "maybeRetryRenderer: will rollup renderer: ".concat(renderer.getClass().getSimpleName()));
                                RollupRenderer rollupRenderer = (RollupRenderer) renderer;
                                rollupRenderer.setRollupRenderer(true);
                                this.rollupRenderers.add(rollupRenderer);
                                this.mInternalPlayer.retry();
                                return true;
                            }
                        }
                    }
                } else {
                    LogUtil.d(this.TAG, " renderer index is error");
                    return false;
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public int maybeUpdatePlaybackErrorInfo(@NonNull ExoPlaybackException exoPlaybackException) {
        boolean z;
        int i;
        int i2;
        if (this.mInternalPlayer == null || this.mMonitor == null) {
            z = false;
        } else {
            z = true;
        }
        if (!AssertUtil.checkState(z)) {
            return 999999;
        }
        Renderer[] rendererArr = (Renderer[]) ReflectUtil.getField(this.mInternalPlayer, Renderer[].class, "renderers");
        if (exoPlaybackException.type != 1 || (i2 = exoPlaybackException.rendererIndex) < 0 || i2 >= this.mInternalPlayer.getRendererCount()) {
            i = -1;
        } else {
            i = this.mInternalPlayer.getRendererType(exoPlaybackException.rendererIndex);
        }
        int parseException = ErrorCodeProvider.parseException(i, exoPlaybackException);
        this.mMonitor.updatePlaybackErrorInfo(parseException, rendererArr, exoPlaybackException);
        return parseException;
    }

    /* access modifiers changed from: private */
    public synchronized void maybeUpdatePlaybackState(int i) {
        if (this.mCurrentState != i) {
            String str = this.TAG;
            LogUtil.i(str, "maybeUpdatePlaybackState: current state : " + LogUtil.getPlayerStateString(this.mCurrentState) + ", target state : " + LogUtil.getPlayerStateString(i));
            this.mCurrentState = i;
            if ((i & Constant.CODE_EXECUTE_CANCELED) != 0) {
                boolean z = false;
                maybeEnableSlowMotion(false);
                if ((i & 64) == 0) {
                    z = true;
                }
                maybeResetMediaInfo(z);
            }
            notifyOnPlayerStateChanged(this.mCurrentState);
        }
    }

    private void sendRendererMessage(int i, int i2, @Nullable Object obj) {
        boolean z;
        Renderer[] rendererArr;
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z) && (rendererArr = (Renderer[]) ReflectUtil.getField(this.mInternalPlayer, Renderer[].class, "renderers")) != null) {
            for (Renderer renderer : rendererArr) {
                if (renderer.getTrackType() == i) {
                    this.mInternalPlayer.createMessage(renderer).setType(i2).setPayload(obj).send();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void setTrackRendererDisable(int i, boolean z) {
        if (isPlayable()) {
            String str = this.TAG;
            LogUtil.d(str, "setTrackRendererDisable: trackType " + LogUtil.getTrackTypeString(i) + ", disable " + z);
            for (int i2 = 0; i2 < this.mInternalPlayer.getRendererCount(); i2++) {
                if (this.mInternalPlayer.getRendererType(i2) == i) {
                    DefaultTrackSelector defaultTrackSelector = this.mTrackSelector;
                    defaultTrackSelector.setParameters(defaultTrackSelector.buildUponParameters().setRendererDisabled(i2, z).build());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void updatePlaylist(Timeline timeline) {
        if (timeline != null) {
            this.mediaUrlList.clear();
            this.exoPlayerPlaylist.clear();
            Timeline.Window window = new Timeline.Window();
            int windowCount = timeline.getWindowCount();
            for (int i = 0; i < windowCount; i++) {
                timeline.getWindow(i, window);
                MediaItem mediaItem = window.mediaItem;
                if (mediaItem.playbackProperties != null) {
                    this.exoPlayerPlaylist.add(mediaItem);
                    this.mediaUrlList.add(MediaUrl.fromUri((Uri) Util.castNonNull(mediaItem.playbackProperties.uri)));
                }
            }
            notifyOnInfo(IMediaPlayer.MEDIA_INFO_PLAYLIST_UPDATE, null);
        }
    }

    private void verifyApplicationThread(String str) {
        if (Globals.isEnableVerifyThread() && !Globals.shouldIgnoreVerifyThread(str) && this.mInternalPlayer != null && Looper.myLooper() != this.mInternalPlayer.getApplicationLooper()) {
            throw new IllegalStateException(WRONG_THREAD_ERROR_MESSAGE);
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public boolean addPlaylistItem(@NonNull MediaUrl mediaUrl) {
        return addPlaylistItem(Integer.MAX_VALUE, mediaUrl);
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public boolean addPlaylistItems(@NonNull List<MediaUrl> list) {
        return addPlaylistItems(Integer.MAX_VALUE, list);
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void addTextOutput(TextOutput textOutput) {
        boolean z;
        verifyApplicationThread("addTextOutput");
        LogUtil.d(this.TAG, "addTextOutput");
        int i = this.mCurrentState;
        boolean z2 = false;
        if ((i & 78) != 0 || i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.mInternalPlayer != null && z) {
            z2 = true;
        }
        if (AssertUtil.checkState(z2, "add subtitle %s", LogUtil.getPlayerStateString(i))) {
            this.mInternalPlayer.addTextOutput(textOutput);
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public boolean applyTrackSelection(int i, boolean z, ITrackInfo.SelectionOverride selectionOverride) {
        return applyTrackSelection(i, -1, z, selectionOverride);
    }

    public void attachAnalyticsListener() {
        InnerAnalyticsListener innerAnalyticsListener = new InnerAnalyticsListener();
        this.mInnerListener = innerAnalyticsListener;
        this.mInternalPlayer.addAnalyticsListener(innerAnalyticsListener);
        this.mLoadControl.addEventListener(this.mEventHandler, this.mInnerListener);
    }

    public void attachAnalyticsMonitor() {
        AnalyticsMonitor analyticsMonitor = new AnalyticsMonitor(this.mInternalPlayer, this.mTrackSelector);
        this.mMonitor = analyticsMonitor;
        InnerAnalyticsListener innerAnalyticsListener = this.mInnerListener;
        if (innerAnalyticsListener != null) {
            innerAnalyticsListener.addListener(analyticsMonitor);
        } else {
            this.mInternalPlayer.addAnalyticsListener(analyticsMonitor);
        }
    }

    public void attachSDKMonitor() {
        SDKAnalyticsMonitorManager sDKAnalyticsMonitorManager = new SDKAnalyticsMonitorManager(this.mInternalPlayer, this.mAppContext);
        this.mSDKAnalyticsMonitorManager = sDKAnalyticsMonitorManager;
        if (sDKAnalyticsMonitorManager.getSDKStuckAnalyticsMonitor() != null) {
            InnerAnalyticsListener innerAnalyticsListener = this.mInnerListener;
            if (innerAnalyticsListener != null) {
                innerAnalyticsListener.addListener(this.mSDKAnalyticsMonitorManager.getSDKStuckAnalyticsMonitor());
            } else {
                this.mInternalPlayer.addAnalyticsListener(this.mSDKAnalyticsMonitorManager.getSDKStuckAnalyticsMonitor());
            }
            TBLBandwidthMeter tBLBandwidthMeter = this.mBandwidthMeter;
            if (tBLBandwidthMeter != null) {
                tBLBandwidthMeter.addChildTransferListener(this.mSDKAnalyticsMonitorManager.getSDKStuckAnalyticsMonitor());
            }
        }
        if (this.mSDKAnalyticsMonitorManager.getSDKNormalAnalyticsMonitor() != null) {
            InnerAnalyticsListener innerAnalyticsListener2 = this.mInnerListener;
            if (innerAnalyticsListener2 != null) {
                innerAnalyticsListener2.addListener(this.mSDKAnalyticsMonitorManager.getSDKNormalAnalyticsMonitor());
            } else {
                this.mInternalPlayer.addAnalyticsListener(this.mSDKAnalyticsMonitorManager.getSDKNormalAnalyticsMonitor());
            }
            TBLBandwidthMeter tBLBandwidthMeter2 = this.mBandwidthMeter;
            if (tBLBandwidthMeter2 != null) {
                tBLBandwidthMeter2.addChildTransferListener(this.mSDKAnalyticsMonitorManager.getSDKNormalAnalyticsMonitor());
            }
        }
    }

    public DataSource.Factory buildDataSourceFactory(@NonNull MediaUrl mediaUrl) {
        String str;
        HttpDataSource.Factory factory;
        Cache cache;
        MediaUrl.FileDescriptorProperties fileDescriptorProperties;
        if (!mediaUrl.isFileDescriptor() || (fileDescriptorProperties = mediaUrl.playbackProperties.fdProperties) == null) {
            if (((MediaUrl) AssertUtil.checkNotNull(mediaUrl)).getUserAgent() != null) {
                str = mediaUrl.getUserAgent();
            } else {
                str = Globals.getUserAgent();
            }
            if (Globals.isOkhttpEnable()) {
                LogUtil.d(this.TAG, "Build DataSourceFactory for Okhttp.");
                if (!Globals.isPreferRedirectAddress() || mediaUrl.inferContentType() != 3) {
                    factory = TBLSourceManager.buildOkHttpDataSourceFactory(str, Globals.getOkhttpCallFactory(), Globals.getOkhttpCacheControl(), this.trafficMonitor);
                } else {
                    Call.Factory okhttpCallFactory = Globals.getOkhttpCallFactory();
                    CacheControl okhttpCacheControl = Globals.getOkhttpCacheControl();
                    TrafficStatisticMonitor trafficStatisticMonitor = this.trafficMonitor;
                    boolean isPreferSubrangeRequest = Globals.isPreferSubrangeRequest();
                    if (!TBLSourceManager.shouldRequirePreCache(mediaUrl) || !Globals.isPreCacheEnable()) {
                        cache = null;
                    } else {
                        cache = Globals.getGlobalPreCache();
                    }
                    factory = TBLSourceManager.buildTBLOkHttpDataSourceFactory(str, okhttpCallFactory, okhttpCacheControl, trafficStatisticMonitor, true, isPreferSubrangeRequest, cache);
                }
            } else {
                LogUtil.d(this.TAG, "Build DataSourceFactory for Http.");
                factory = TBLSourceManager.buildHttpDataSourceFactory(str, this.trafficMonitor);
            }
            if (!mediaUrl.isHttpRequestHeadersEmpty()) {
                factory.setDefaultRequestProperties((Map) Util.castNonNull(mediaUrl.getHeaders()));
            }
            DefaultDataSourceFactory defaultDataSourceFactory = new DefaultDataSourceFactory(this.mAppContext, factory);
            MediaUrl.CipherConfiguration cipherConfiguration = mediaUrl.cipherConfiguration;
            if (cipherConfiguration != null) {
                LogUtil.d(this.TAG, "Build DataSourceFactory for AesCipher");
                if (cipherConfiguration.transformation.equals(AES_CIPHER_DATA_SOURCE)) {
                    return new TBLAesCipherDataSourceFactory(new String(cipherConfiguration.encryptionKey), this.mAppContext, new DefaultBandwidthMeter(), new OkHttpDataSourceFactory(new OkHttpClient(), Util.getUserAgent(this.mAppContext, "aes cipher")));
                }
                if (this.playerConfiguration.encryptDataSourceEnabled) {
                    return new TBLEncryptDataSourceFactory(mediaUrl.getUri(), cipherConfiguration.transformation, cipherConfiguration.encryptionKey, cipherConfiguration.encryptionIv);
                }
                return new TBLAes128DataSource.Factory(defaultDataSourceFactory, cipherConfiguration.encryptionKey, cipherConfiguration.encryptionIv);
            } else if (!TBLSourceManager.shouldRequirePreCache(mediaUrl) || !Globals.isPreCacheEnable() || this.isRetryPlayback) {
                LogUtil.d(this.TAG, "Playback do not require pre-cache.");
                return defaultDataSourceFactory;
            } else {
                LogUtil.d(this.TAG, "Playback maybe require pre-cache.");
                return TBLSourceManager.buildCacheDataSourceFactory(defaultDataSourceFactory, Globals.getGlobalPreCache(), this.mInnerListener);
            }
        } else {
            LogUtil.d(this.TAG, "build DataSourceFactory for file descriptor.");
            return FileDescriptorDataSource.getFactory(fileDescriptorProperties.pfd.getFileDescriptor(), fileDescriptorProperties.offset, fileDescriptorProperties.length);
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public boolean clearPlaylist() {
        boolean z;
        MediaSource mediaSource;
        LogUtil.d(this.TAG, "clearPlaylist");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (!AssertUtil.checkState(z) || (mediaSource = this.mediaSource) == null || !(mediaSource instanceof ConcatenatingMediaSource)) {
            return false;
        }
        ((ConcatenatingMediaSource) mediaSource).clear();
        return true;
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void clearVideoProcessingView(IVideoProcessingView iVideoProcessingView) {
        boolean z;
        String str = this.TAG;
        LogUtil.d(str, "clearVideoProcessingView: " + iVideoProcessingView);
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer == null || simpleExoPlayer.getVideoComponent() == null) {
            z = false;
        } else {
            z = true;
        }
        if (AssertUtil.checkState(z) && iVideoProcessingView != null) {
            iVideoProcessingView.setVideoComponent(null);
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void clearVideoSurface() {
        boolean z;
        verifyApplicationThread("clearVideoSurface");
        LogUtil.d(this.TAG, "clearVideoSurface");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            this.mInternalPlayer.clearVideoSurface();
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void clearVideoSurfaceView(SurfaceView surfaceView) {
        boolean z;
        verifyApplicationThread("clearVideoSurfaceView");
        LogUtil.d(this.TAG, "clearVideoSurfaceView");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            this.mInternalPlayer.clearVideoSurfaceView(surfaceView);
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void clearVideoTextureView(TextureView textureView) {
        boolean z;
        verifyApplicationThread("clearVideoTextureView");
        LogUtil.d(this.TAG, "clearVideoTextureView");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            this.mInternalPlayer.clearVideoTextureView(textureView);
        }
    }

    public SimpleExoPlayer createInternalPlayer() {
        int i;
        int i2;
        boolean z;
        this.mTrackSelector = new DefaultTrackSelector(this.mAppContext);
        Context context = this.mAppContext;
        PlayerConfiguration playerConfiguration = this.playerConfiguration;
        TBLRenderersFactory tBLRenderersFactory = new TBLRenderersFactory(context, playerConfiguration.mRendererMode, playerConfiguration.oplusVPPFilterEnabled, playerConfiguration.videoEffectModeEnabled, playerConfiguration.mVideoSoftRenderMode);
        this.mRenderersFactory = tBLRenderersFactory;
        tBLRenderersFactory.setAllowedVideoJoiningTimeMs(this.playerConfiguration.allowedVideoJoiningTimeMs);
        int i3 = 50000;
        if (this.playerConfiguration.lowMemoryModeEnabled) {
            i = 15000;
        } else {
            i = 50000;
        }
        if (Globals.isCustomLoadControlConfigEnable()) {
            i3 = Globals.getMaxBufferMs();
            i = Globals.getMinBufferMs();
            if (i3 < i) {
                i = i3;
            }
            LogUtil.d(this.TAG, "Customized maxBufferMs " + i3 + ", minBufferMs " + i);
        }
        PlayerConfiguration playerConfiguration2 = this.playerConfiguration;
        boolean z2 = false;
        int i4 = 500;
        int i5 = 5000;
        if (playerConfiguration2.loadBufferConfigEnable) {
            int i6 = playerConfiguration2.maxBufferMs;
            int i7 = playerConfiguration2.minBufferMs;
            if (i6 < i7 || i7 < playerConfiguration2.bufferForPlaybackMs || i7 < playerConfiguration2.bufferForPlaybackAfterRebufferMs) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                LogUtil.e(this.TAG, "Unsupported Customized load config in playerConfiguration,use default");
            } else {
                i4 = playerConfiguration2.bufferForPlaybackMs;
                i5 = playerConfiguration2.bufferForPlaybackAfterRebufferMs;
                i3 = i6;
                i = i7;
                z2 = true;
            }
            String str = this.TAG;
            StringBuilder a2 = bl2.a("Customized: maxBufferMs ", i3, ",minBufferMs ", i, ",reBufferMs ");
            a2.append(i5);
            a2.append(",startBufferMs ");
            a2.append(i4);
            LogUtil.d(str, a2.toString());
        }
        LoadConfig.Builder prioritizeTimeOverSizeThresholds = new LoadConfig.Builder().setBufferDurationsMs(i, i3, i4, i5).setPrioritizeTimeOverSizeThresholds(z2);
        if (this.playerConfiguration.lowMemoryModeEnabled) {
            i2 = LoadConfig.DEFAULT_LOW_MEMORY_TARGET_BUFFER_SIZE;
        } else {
            i2 = -1;
        }
        this.mLoadControl = new TBLLoadControl(prioritizeTimeOverSizeThresholds.setTargetBufferBytes(i2).build());
        this.mBandwidthMeter = TBLBandwidthMeter.getSingletonInstance(this.mAppContext);
        return new SimpleExoPlayer.Builder(this.mAppContext, this.mRenderersFactory).setTrackSelector(this.mTrackSelector).setPriorityTaskManager(Globals.getPriorityTaskManager()).setLoadControl(this.mLoadControl).setBandwidthMeter(this.mBandwidthMeter).setHighPerformanceEnabled(this.playerConfiguration.highPerformanceEnabled).setDeviceVolumeControlEnabled(this.playerConfiguration.deviceVolumeControlEnabled).setDetachSurfaceTimeoutMs(this.playerConfiguration.detachSurfaceTimeOutMs).build();
    }

    public void detachAnalyticsMonitor() {
        AnalyticsMonitor analyticsMonitor = this.mMonitor;
        if (analyticsMonitor != null) {
            InnerAnalyticsListener innerAnalyticsListener = this.mInnerListener;
            if (innerAnalyticsListener != null) {
                innerAnalyticsListener.removeListener(analyticsMonitor);
            } else {
                this.mInternalPlayer.removeAnalyticsListener(analyticsMonitor);
            }
        }
    }

    public void detachSDKMonitor() {
        SDKAnalyticsMonitorManager sDKAnalyticsMonitorManager = this.mSDKAnalyticsMonitorManager;
        if (sDKAnalyticsMonitorManager != null) {
            if (sDKAnalyticsMonitorManager.getSDKStuckAnalyticsMonitor() != null) {
                InnerAnalyticsListener innerAnalyticsListener = this.mInnerListener;
                if (innerAnalyticsListener != null) {
                    innerAnalyticsListener.removeListener(this.mSDKAnalyticsMonitorManager.getSDKStuckAnalyticsMonitor());
                } else {
                    this.mInternalPlayer.removeAnalyticsListener(this.mSDKAnalyticsMonitorManager.getSDKStuckAnalyticsMonitor());
                }
                TBLBandwidthMeter tBLBandwidthMeter = this.mBandwidthMeter;
                if (tBLBandwidthMeter != null) {
                    tBLBandwidthMeter.removeChildTransferListener(this.mSDKAnalyticsMonitorManager.getSDKStuckAnalyticsMonitor());
                }
            }
            if (this.mSDKAnalyticsMonitorManager.getSDKNormalAnalyticsMonitor() != null) {
                InnerAnalyticsListener innerAnalyticsListener2 = this.mInnerListener;
                if (innerAnalyticsListener2 != null) {
                    innerAnalyticsListener2.removeListener(this.mSDKAnalyticsMonitorManager.getSDKNormalAnalyticsMonitor());
                } else {
                    this.mInternalPlayer.removeAnalyticsListener(this.mSDKAnalyticsMonitorManager.getSDKNormalAnalyticsMonitor());
                }
                TBLBandwidthMeter tBLBandwidthMeter2 = this.mBandwidthMeter;
                if (tBLBandwidthMeter2 != null) {
                    tBLBandwidthMeter2.removeChildTransferListener(this.mSDKAnalyticsMonitorManager.getSDKNormalAnalyticsMonitor());
                }
            }
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void disableRendererClock(boolean z) {
        boolean z2;
        verifyApplicationThread("disableRendererClock");
        LogUtil.d(this.TAG, "disableRendererClock " + z);
        if (this.mInternalPlayer != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (AssertUtil.checkState(z2)) {
            sendRendererMessage(1, 10009, Boolean.valueOf(z));
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void disableVideoCodecTonemapFilter() {
        boolean z;
        verifyApplicationThread("disableVideoCodecTonemapFilter");
        LogUtil.d(this.TAG, "disableVideoCodecTonemapFilter");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            sendRendererMessage(2, 10008, Constants.DISABLE_VIDEO_CODEC_TONEMAP_FILTER);
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void disableVideoCodecWCG() {
        boolean z;
        verifyApplicationThread("disableVideoCodecWCG");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            sendRendererMessage(2, 10008, Constants.DISABLE_VIDEO_CODEC_WCG);
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void enableDropFramePolicy(boolean z) {
        if (z) {
            enableDropFramePolicy(true, 4);
        } else {
            enableDropFramePolicy(true, 0);
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void enableDynamicWallpaper(boolean z) {
        boolean z2;
        int i;
        verifyApplicationThread("enableDynamicWallpaper");
        LogUtil.d(this.TAG, "enableDynamicWallpaper enable :" + z);
        if (this.mInternalPlayer != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (AssertUtil.checkState(z2)) {
            if (this.mLoadControl != null) {
                LoadConfig.Builder bufferDurationsMs = new LoadConfig.Builder().setBufferDurationsMs(50000, 50000, 500, 5000);
                if (z) {
                    i = 10000;
                } else {
                    i = 0;
                }
                this.mInternalPlayer.createMessage(this.mLoadControl).setType(10001).setPayload(bufferDurationsMs.setBackBuffer(i, false).build()).send();
            }
            this.mInternalPlayer.enableDynamicWallpaper(z);
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void enableMiniView(boolean z) {
        enableMiniView(z, 4);
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void enableVideoCodecUIFirst(boolean z) {
        Renderer[] rendererArr;
        verifyApplicationThread("enableVideoCodecUIFirst");
        LogUtil.d(this.TAG, "enableVideoCodecUIFirst: enable " + z);
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (!(simpleExoPlayer == null || (rendererArr = (Renderer[]) ReflectUtil.getField(simpleExoPlayer, Renderer[].class, "renderers")) == null)) {
            for (Renderer renderer : rendererArr) {
                this.mInternalPlayer.createMessage(renderer).setType(10007).setPayload(Boolean.TRUE).send();
            }
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void fastSeekTo(long j, boolean z) {
        boolean z2;
        verifyApplicationThread("fastSeekTo");
        LogUtil.d(this.TAG, "fastSeekTo: positionMs is " + j);
        boolean z3 = false;
        if (this.mInternalPlayer != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (AssertUtil.checkState(z2)) {
            SlowMotionManager slowMotionManager = this.mSlowMotion;
            if (slowMotionManager != null) {
                j = slowMotionManager.adaptPosition(j, true);
            }
            if ((this.mCurrentState & AIProtocol.PROTOCOL_VERSION_AIGC_LOCAL) != 0) {
                z3 = true;
            }
            this.pendingSeek = z3;
            this.mInternalPlayer.fastSeekTo(j, z);
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public int getAudioSessionId() {
        boolean z;
        verifyApplicationThread("getAudioSessionId");
        LogUtil.d(this.TAG, "getAudioSessionId ");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            return this.mInternalPlayer.getAudioSessionId();
        }
        return -1;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public long getBufferForPlaybackMs() {
        boolean z;
        LogUtil.d(this.TAG, "getBufferForPlaybackMs");
        if (this.mLoadControl != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            return C.usToMs(this.mLoadControl.getBufferForPlaybackUs());
        }
        return -1;
    }

    public int getBufferedPercentage() {
        boolean z;
        verifyApplicationThread("getBufferedPercentage");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (!AssertUtil.checkState(z)) {
            return -1;
        }
        if (this.mSlowMotion == null) {
            return this.mInternalPlayer.getBufferedPercentage();
        }
        long contentBufferedPosition = getContentBufferedPosition();
        long duration = getDuration();
        if (contentBufferedPosition == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return Util.constrainValue((int) ((contentBufferedPosition * 100) / duration), 0, 100);
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public long getContentBufferedPosition() {
        boolean z;
        verifyApplicationThread("getContentBufferedPosition");
        LogUtil.d(this.TAG, "getContentBufferedPosition ");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (!AssertUtil.checkState(z)) {
            return -1;
        }
        long contentBufferedPosition = this.mInternalPlayer.getContentBufferedPosition();
        SlowMotionManager slowMotionManager = this.mSlowMotion;
        if (slowMotionManager != null) {
            return slowMotionManager.adaptPosition(contentBufferedPosition, false);
        }
        return contentBufferedPosition;
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public int getCurrentMediaItemIndex() {
        boolean z;
        verifyApplicationThread("getCurrentMediaItemIndex");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            return this.mInternalPlayer.getCurrentWindowIndex();
        }
        return -1;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public long getCurrentPosition() {
        boolean z;
        verifyApplicationThread("getCurrentPosition");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (!AssertUtil.checkState(z)) {
            return -1;
        }
        long currentPosition = this.mInternalPlayer.getCurrentPosition();
        SlowMotionManager slowMotionManager = this.mSlowMotion;
        if (slowMotionManager != null) {
            return slowMotionManager.adaptPosition(currentPosition, false);
        }
        return currentPosition;
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public Report getCurrentReport() {
        boolean z;
        verifyApplicationThread("getCurrentReport");
        LogUtil.d(this.TAG, "getCurrentReport ");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (!AssertUtil.checkState(z) || !this.playerConfiguration.activeReportModeEnabled || !((AnalyticsMonitor) AssertUtil.checkNotNull(this.mMonitor)).checkSessionStateValid()) {
            return null;
        }
        this.isGetReportAtActiveMode = true;
        maybeAnalyticsMonitorReport();
        return this.trafficMonitor.report;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public String getDataSource() {
        boolean z;
        MediaUrl mediaUrl;
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (!AssertUtil.checkState(z) || (mediaUrl = this.mediaUrl) == null) {
            return null;
        }
        return mediaUrl.getUri().toString();
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public long getDuration() {
        boolean z;
        verifyApplicationThread("getDuration");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (!AssertUtil.checkState(z)) {
            return -1;
        }
        long duration = this.mInternalPlayer.getDuration();
        SlowMotionManager slowMotionManager = this.mSlowMotion;
        if (slowMotionManager != null) {
            return slowMotionManager.adaptPosition(duration, false);
        }
        return duration;
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public long getInternalPlaybackThreadId() {
        boolean z;
        Object field;
        HandlerThread handlerThread;
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            try {
                Object field2 = ReflectUtil.getField(this.mInternalPlayer, Class.forName("com.oplus.tbl.exoplayer2.ExoPlayerImpl"), "player");
                if (!(field2 == null || (field = ReflectUtil.getField(field2, Class.forName("com.oplus.tbl.exoplayer2.ExoPlayerImplInternal"), "internalPlayer")) == null || (handlerThread = (HandlerThread) ReflectUtil.getField(field, HandlerThread.class, "internalPlaybackThread")) == null)) {
                    int threadId = handlerThread.getThreadId();
                    String str = this.TAG;
                    LogUtil.d(str, "getInternalPlaybackThreadId: " + threadId);
                    return (long) threadId;
                }
            } catch (ClassNotFoundException e) {
                String str2 = this.TAG;
                LogUtil.e(str2, "Get internal playback thread failed. " + e.getMessage());
            }
        }
        return -1;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public MediaInfo getMediaInfo() {
        boolean z;
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (!AssertUtil.checkState(z) || !((AnalyticsMonitor) AssertUtil.checkNotNull(this.mMonitor)).checkSessionStateValid()) {
            return null;
        }
        return this.mMonitor.getMediaInfo();
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public long getNetSpeed() {
        boolean z;
        verifyApplicationThread("getNetSpeed");
        LogUtil.d(this.TAG, "getNetSpeed ");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            return ((AnalyticsMonitor) AssertUtil.checkNotNull(this.mMonitor)).getNetSpeed(this.mAppContext.getApplicationInfo().uid);
        }
        return -1;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public int getPlaybackState() {
        String str = this.TAG;
        LogUtil.d(str, " getPlaybackState " + this.mCurrentState);
        return this.mCurrentState;
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    @Nullable
    public List<MediaUrl> getPlaylist() {
        boolean z;
        MediaSource mediaSource;
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (!AssertUtil.checkState(z) || (mediaSource = this.mediaSource) == null || !(mediaSource instanceof ConcatenatingMediaSource) || this.mediaUrlList.isEmpty()) {
            return null;
        }
        return new ArrayList(this.mediaUrlList);
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public int getPlaylistSize() {
        boolean z;
        verifyApplicationThread("getPlaylistSize");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            return this.mInternalPlayer.getMediaItemCount();
        }
        return -1;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public float getSpeed() {
        boolean z;
        verifyApplicationThread("getSpeed");
        LogUtil.d(this.TAG, "getSpeed ");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            return this.mInternalPlayer.getPlaybackParameters().speed;
        }
        return -1.0f;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public ITrackInfo[] getTrackInfo() {
        if (!AssertUtil.checkState(isPlayable())) {
            return null;
        }
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = this.mTrackSelector.getCurrentMappedTrackInfo();
        if (currentMappedTrackInfo == null) {
            LogUtil.w(this.TAG, "Mapped track info is null, do nothing.");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int rendererCount = currentMappedTrackInfo.getRendererCount();
        for (int i = 0; i < rendererCount; i++) {
            TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(i);
            DefaultTrackSelector.Parameters parameters = this.mTrackSelector.getParameters();
            TBLTrackInfo createTrackInfo = TrackInfoProvider.createTrackInfo(i, parameters.getRendererDisabled(i), currentMappedTrackInfo, parameters.getSelectionOverride(i, trackGroups), this.mInternalPlayer.getDefaultTrackIndex(currentMappedTrackInfo.getRendererName(i)));
            if (createTrackInfo != null) {
                arrayList.add(createTrackInfo);
            }
        }
        if (!arrayList.isEmpty()) {
            return (ITrackInfo[]) arrayList.toArray(new ITrackInfo[0]);
        }
        return null;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public int getVideoHeight() {
        boolean z;
        int i = this.mCurrentState;
        boolean z2 = true;
        if (i == 0 || (i & Constant.CODE_PROCESS_ERROR) != 0) {
            z = false;
        } else {
            z = true;
        }
        if (this.mInternalPlayer == null || !z) {
            z2 = false;
        }
        if (AssertUtil.checkState(z2)) {
            return this.videoHeight;
        }
        return -1;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public int getVideoSarDen() {
        return 1;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public int getVideoSarNum() {
        return 1;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public int getVideoWidth() {
        boolean z;
        int i = this.mCurrentState;
        boolean z2 = true;
        if (i == 0 || (i & Constant.CODE_PROCESS_ERROR) != 0) {
            z = false;
        } else {
            z = true;
        }
        if (this.mInternalPlayer == null || !z) {
            z2 = false;
        }
        if (AssertUtil.checkState(z2)) {
            return this.videoWidth;
        }
        return -1;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public float getVolume() {
        boolean z;
        verifyApplicationThread("getVolume");
        LogUtil.d(this.TAG, "getVolume ");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            return this.mInternalPlayer.getVolume();
        }
        return -1.0f;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public boolean isLooping() {
        boolean z;
        verifyApplicationThread("isLooping");
        LogUtil.d(this.TAG, "isLooping ");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (!AssertUtil.checkState(z) || this.mInternalPlayer.getRepeatMode() == 0) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public boolean isPause() {
        boolean z;
        verifyApplicationThread("isPause");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (!AssertUtil.checkState(z)) {
            return false;
        }
        int playbackState = this.mInternalPlayer.getPlaybackState();
        if (this.mInternalPlayer.getPlayWhenReady() || (playbackState != 3 && playbackState != 2)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public boolean isPlayable() {
        int i;
        if (this.mInternalPlayer == null || (i = this.mCurrentState) == 0 || (i & 257) != 0) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public boolean isPlaying() {
        boolean z;
        verifyApplicationThread("isPlaying");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            return this.mInternalPlayer.isPlaying();
        }
        return false;
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public boolean isSoftwareDecoder() {
        boolean z;
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            return this.isSoftwareDecoder;
        }
        return false;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public boolean isStop() {
        boolean z;
        verifyApplicationThread("isStop");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (!AssertUtil.checkState(z) || this.mInternalPlayer.getPlaybackState() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public boolean movePlaylistItem(int i, int i2) {
        boolean z;
        MediaSource mediaSource;
        ConcatenatingMediaSource concatenatingMediaSource;
        int size;
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (!AssertUtil.checkState(z) || (mediaSource = this.mediaSource) == null || !(mediaSource instanceof ConcatenatingMediaSource) || i >= (size = (concatenatingMediaSource = (ConcatenatingMediaSource) mediaSource).getSize()) || i2 >= size) {
            return false;
        }
        if (i == i2) {
            return true;
        }
        LogUtil.d(this.TAG, "move play list item from index" + i + "to index" + i2);
        concatenatingMediaSource.moveMediaSource(i, i2);
        return true;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void pause() {
        boolean z;
        verifyApplicationThread(Action.LIFE_CIRCLE_VALUE_PAUSE);
        LogUtil.d(this.TAG, Action.LIFE_CIRCLE_VALUE_PAUSE);
        int i = this.mCurrentState;
        if ((i & 160) == 0) {
            boolean z2 = true;
            if ((i & 16) != 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.mInternalPlayer == null || !z) {
                z2 = false;
            }
            if (AssertUtil.checkState(z2, "pause called in state %s", LogUtil.getPlayerStateString(i))) {
                this.mInternalPlayer.setPlayWhenReady(false);
            }
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void prepareAsync() {
        boolean z;
        boolean z2;
        verifyApplicationThread("prepareAsync");
        int i = this.mCurrentState;
        if ((i & 66) != 0 || i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.mInternalPlayer == null || !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (AssertUtil.checkState(z2, "prepareAsync called in state %s", LogUtil.getPlayerStateString(i))) {
            LogUtil.d(this.TAG, "prepareAsync: do prepare");
            boolean z3 = this.pendingSeek;
            maybeResetMediaInfo(false);
            maybeResetErrorRenderers();
            ((AnalyticsMonitor) AssertUtil.checkNotNull(this.mMonitor)).startSession(this.mediaUrl);
            ((SDKAnalyticsMonitorManager) AssertUtil.checkNotNull(this.mSDKAnalyticsMonitorManager)).startMonitor(this.mediaUrl);
            this.hasNotifyPlaybackResult = false;
            this.mInternalPlayer.setPlayWhenReady(false);
            TraceUtil.beginSection("TBLExoPlayer.prepareAsync");
            this.mInternalPlayer.prepare(this.mediaSource, !z3, true);
            this.mInternalPlayer.enableStuckDetector(Globals.isSdkStuckEnabled());
            TraceUtil.endSection();
            maybeUpdatePlaybackState(4);
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void release() {
        verifyApplicationThread("release");
        LogUtil.d(this.TAG, "release");
        if (this.mInternalPlayer != null) {
            this.isGetReportAtActiveMode = false;
            maybeAnalyticsMonitorReport();
            this.mInternalPlayer.removeAnalyticsListener(this.mInnerListener);
            detachSDKMonitor();
            detachAnalyticsMonitor();
            maybeUpdatePlaybackState(256);
            this.mEventHandler.removeCallbacksAndMessages(null);
            this.mInternalPlayer.release();
            this.mInternalPlayer = null;
        }
        SlowMotionManager slowMotionManager = this.mSlowMotion;
        if (slowMotionManager != null) {
            slowMotionManager.stop();
            this.mSlowMotion = null;
        }
        if (this.mIsStreamingMode) {
            FrameTimeRecorder.getInstance().shutdown();
        }
        this.mNeedFfmpegVideoDecoderWorkaround = false;
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public boolean removePlaylistItem(@IntRange(from = 0) int i) {
        MediaSource mediaSource;
        if (!AssertUtil.checkState(this.mInternalPlayer != null) || (mediaSource = this.mediaSource) == null || !(mediaSource instanceof ConcatenatingMediaSource)) {
            return false;
        }
        ConcatenatingMediaSource concatenatingMediaSource = (ConcatenatingMediaSource) mediaSource;
        if (concatenatingMediaSource.getSize() <= i) {
            return false;
        }
        String str = this.TAG;
        LogUtil.d(str, "removePlaylistItem: index is " + i);
        concatenatingMediaSource.removeMediaSource(i);
        return true;
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void removeTextOutput(TextOutput textOutput) {
        boolean z;
        verifyApplicationThread("removeTextOutput");
        LogUtil.d(this.TAG, "removeTextOutput");
        int i = this.mCurrentState;
        boolean z2 = false;
        if ((i & 78) != 0 || i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.mInternalPlayer != null && z) {
            z2 = true;
        }
        if (AssertUtil.checkState(z2, "remove subtitle %s", LogUtil.getPlayerStateString(i))) {
            this.mInternalPlayer.removeTextOutput(textOutput);
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void reset() {
        boolean z;
        verifyApplicationThread("reset");
        LogUtil.d(this.TAG, "reset");
        int i = this.mCurrentState;
        if ((i & 1) == 0) {
            if (this.mInternalPlayer != null) {
                z = true;
            } else {
                z = false;
            }
            if (AssertUtil.checkState(z, "reset called in state %s", LogUtil.getPlayerStateString(i))) {
                this.isGetReportAtActiveMode = false;
                maybeAnalyticsMonitorReport();
                maybeUpdatePlaybackState(1);
                if (this.mInternalPlayer.getPlaybackState() != 1) {
                    this.mInternalPlayer.stop(true);
                }
            }
            SlowMotionManager slowMotionManager = this.mSlowMotion;
            if (slowMotionManager != null) {
                slowMotionManager.stop();
                this.mSlowMotion = null;
            }
            this.mNeedFfmpegVideoDecoderWorkaround = false;
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void seekTo(long j) {
        boolean z;
        verifyApplicationThread("seekTo");
        LogUtil.d(this.TAG, "seekTo: positionMs is " + j);
        boolean z2 = false;
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            SlowMotionManager slowMotionManager = this.mSlowMotion;
            if (slowMotionManager != null) {
                j = slowMotionManager.adaptPosition(j, true);
            }
            if ((this.mCurrentState & AIProtocol.PROTOCOL_VERSION_AIGC_LOCAL) != 0) {
                z2 = true;
            }
            this.pendingSeek = z2;
            this.mInternalPlayer.seekTo(j);
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setAudioStreamType(int i) {
        boolean z;
        verifyApplicationThread("setAudioStreamType");
        LogUtil.d(this.TAG, "setAudioStreamType: streamType " + LogUtil.getStreamTypeString(i));
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            this.mInternalPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(Util.getAudioUsageForStreamType(i)).setContentType(Util.getAudioContentTypeForStreamType(i)).build(), false);
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setBcapPostEnhance(boolean z) {
        boolean z2;
        verifyApplicationThread("setBcapPostEnhance");
        LogUtil.d(this.TAG, "setBcapPostEnhance: enable " + z);
        if (this.mInternalPlayer != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (AssertUtil.checkState(z2)) {
            sendRendererMessage(1, 10005, Boolean.valueOf(z));
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setDataSource(MediaUrl mediaUrl) {
        setMediaUrlInternal((MediaUrl) Assertions.checkNotNull(mediaUrl));
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setDisplay(SurfaceHolder surfaceHolder) {
        boolean z;
        verifyApplicationThread("setDisplay");
        String str = this.TAG;
        LogUtil.d(str, "setDisplay: " + surfaceHolder);
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            this.mInternalPlayer.setVideoSurfaceHolder(surfaceHolder);
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setEndPosition(long j) {
        boolean z;
        String str = this.TAG;
        LogUtil.d(str, "setEndPosition " + j);
        verifyApplicationThread("setEndPosition");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            this.mInternalPlayer.setEndPositionUs(C.msToUs(j));
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setEndPositionUs(long j) {
        boolean z;
        String str = this.TAG;
        LogUtil.d(str, "setEndPositionUs " + j);
        verifyApplicationThread("setEndPositionUs");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            this.mInternalPlayer.setEndPositionUs(j);
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setFfmpegVideoDecoder(boolean z) {
        verifyApplicationThread("setFfmpegVideoDecoder");
        String str = this.TAG;
        LogUtil.d(str, "setFfmpegVideoDecoder " + z);
        this.mNeedFfmpegVideoDecoderWorkaround = z;
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setForegroundMode(boolean z) {
        boolean z2;
        verifyApplicationThread("setForegroundMode");
        String str = this.TAG;
        LogUtil.d(str, "setForegroundMode: " + z);
        if (this.mInternalPlayer != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (AssertUtil.checkState(z2)) {
            this.mInternalPlayer.setForegroundMode(z);
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setLooping(boolean z) {
        boolean z2;
        verifyApplicationThread("setLooping");
        LogUtil.d(this.TAG, "setLooping: looping is " + z);
        if (this.mInternalPlayer != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!AssertUtil.checkState(z2)) {
            return;
        }
        if (z) {
            this.mInternalPlayer.setRepeatMode(1);
        } else {
            this.mInternalPlayer.setRepeatMode(0);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0023 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0004, B:10:0x0012, B:12:0x0023), top: B:17:0x0004 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setMediaUrlInternal(@androidx.annotation.NonNull com.oplus.tblplayer.misc.MediaUrl r7) {
        /*
            r6 = this;
            java.lang.String r0 = "setDataSource: uri is "
            monitor-enter(r6)
            int r1 = r6.mCurrentState     // Catch: all -> 0x005f
            r2 = r1 & 1
            r3 = 0
            r4 = 1
            if (r2 != 0) goto L_0x0011
            if (r1 != 0) goto L_0x000f
            goto L_0x0011
        L_0x000f:
            r2 = r3
            goto L_0x0012
        L_0x0011:
            r2 = r4
        L_0x0012:
            java.lang.String r5 = "setDataSource called in state %s"
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: all -> 0x005f
            java.lang.String r1 = com.oplus.tblplayer.utils.LogUtil.getPlayerStateString(r1)     // Catch: all -> 0x005f
            r4[r3] = r1     // Catch: all -> 0x005f
            boolean r1 = com.oplus.tblplayer.utils.AssertUtil.checkState(r2, r5, r4)     // Catch: all -> 0x005f
            if (r1 == 0) goto L_0x005d
            java.lang.String r1 = r6.TAG     // Catch: all -> 0x005f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x005f
            r2.<init>(r0)     // Catch: all -> 0x005f
            android.net.Uri r0 = r7.getUri()     // Catch: all -> 0x005f
            r2.append(r0)     // Catch: all -> 0x005f
            java.lang.String r0 = r2.toString()     // Catch: all -> 0x005f
            com.oplus.tblplayer.utils.LogUtil.d(r1, r0)     // Catch: all -> 0x005f
            java.lang.Object r0 = com.oplus.tbl.exoplayer2.util.Assertions.checkNotNull(r7)     // Catch: all -> 0x005f
            com.oplus.tblplayer.misc.MediaUrl r0 = (com.oplus.tblplayer.misc.MediaUrl) r0     // Catch: all -> 0x005f
            r6.mediaUrl = r0     // Catch: all -> 0x005f
            com.oplus.tblplayer.TBLExoPlayer$TrafficStatisticMonitor r0 = new com.oplus.tblplayer.TBLExoPlayer$TrafficStatisticMonitor     // Catch: all -> 0x005f
            r0.<init>()     // Catch: all -> 0x005f
            r6.trafficMonitor = r0     // Catch: all -> 0x005f
            com.oplus.tbl.exoplayer2.upstream.DataSource$Factory r0 = r6.buildDataSourceFactory(r7)     // Catch: all -> 0x005f
            com.oplus.tblplayer.config.PlayerConfiguration r1 = r6.playerConfiguration     // Catch: all -> 0x005f
            int r2 = r1.mExtractorMode     // Catch: all -> 0x005f
            int r3 = r1.exoTsExtractorTimestampSearchBytes     // Catch: all -> 0x005f
            boolean r1 = r1.mSubtitleEnabled     // Catch: all -> 0x005f
            com.oplus.tbl.exoplayer2.source.MediaSource r7 = com.oplus.tblplayer.managers.TBLSourceManager.buildMediaSource(r0, r7, r2, r3, r1)     // Catch: all -> 0x005f
            r6.mediaSource = r7     // Catch: all -> 0x005f
            r7 = 2
            r6.maybeUpdatePlaybackState(r7)     // Catch: all -> 0x005f
        L_0x005d:
            monitor-exit(r6)
            return
        L_0x005f:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tblplayer.TBLExoPlayer.setMediaUrlInternal(com.oplus.tblplayer.misc.MediaUrl):void");
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setOplusVPPFilterMode(int i) {
        boolean z;
        verifyApplicationThread("setOplusVPPFilterMode");
        String str = this.TAG;
        LogUtil.d(str, "setOplusVPPFilterMode: " + LogUtil.getVPPFilterFlags(i));
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z) && this.playerConfiguration.oplusVPPFilterEnabled) {
            sendRendererMessage(2, 10003, Integer.valueOf(i));
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setPlaybackRate(float f) {
        boolean z;
        verifyApplicationThread("setPlaybackRate");
        String str = this.TAG;
        LogUtil.d(str, "setPlaybackRate: speed " + f);
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            this.mInternalPlayer.setPlaybackParameters(new PlaybackParameters(f));
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public boolean setPlaylist(@NonNull List<MediaUrl> list) {
        boolean z;
        int i = this.mCurrentState;
        if ((i & 1) != 0 || i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!AssertUtil.checkState(z, "setPlaylist called in state %s", LogUtil.getPlayerStateString(i)) || list.isEmpty()) {
            return false;
        }
        LogUtil.d(this.TAG, "setPlaylist: playlist is " + list);
        this.trafficMonitor = new TrafficStatisticMonitor();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            MediaUrl mediaUrl = (MediaUrl) Util.castNonNull(list.get(i2));
            DataSource.Factory buildDataSourceFactory = buildDataSourceFactory(mediaUrl);
            PlayerConfiguration playerConfiguration = this.playerConfiguration;
            arrayList.add(TBLSourceManager.buildMediaSource(buildDataSourceFactory, mediaUrl, playerConfiguration.mExtractorMode, playerConfiguration.exoTsExtractorTimestampSearchBytes, playerConfiguration.mSubtitleEnabled));
        }
        this.mediaUrl = (MediaUrl) Util.castNonNull(list.get(0));
        this.mediaSource = new ConcatenatingMediaSource((MediaSource[]) arrayList.toArray(new MediaSource[0]));
        maybeUpdatePlaybackState(2);
        return true;
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setSeekMode(int i) {
        boolean z;
        SeekParameters seekParameters;
        verifyApplicationThread("setSeekMode");
        LogUtil.d(this.TAG, "setSeekMode: " + LogUtil.getSeekModeString(i));
        boolean z2 = false;
        if (i < 0 || i > 3) {
            z = false;
        } else {
            z = true;
        }
        AssertUtil.checkArgument(z, "Illegal seek mode: " + i);
        if (this.mInternalPlayer != null) {
            z2 = true;
        }
        if (AssertUtil.checkState(z2)) {
            if (i == 0) {
                seekParameters = SeekParameters.PREVIOUS_SYNC;
            } else if (i == 1) {
                seekParameters = SeekParameters.NEXT_SYNC;
            } else if (i != 2) {
                seekParameters = SeekParameters.DEFAULT;
            } else {
                seekParameters = SeekParameters.CLOSEST_SYNC;
            }
            this.mInternalPlayer.setSeekParameters(seekParameters);
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setSurface(Surface surface) {
        boolean z;
        verifyApplicationThread("setSurface");
        String str = this.TAG;
        LogUtil.d(str, "setSurface: surface is " + surface);
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            this.mInternalPlayer.setVideoSurface(surface);
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setSurfaceViewDestroy(boolean z) {
        boolean z2;
        verifyApplicationThread("setSurfaceViewDestroy");
        if (this.mInternalPlayer != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (AssertUtil.checkState(z2)) {
            this.mInternalPlayer.setSurfaceViewDestroy(z);
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setVideoEffects(int i) {
        verifyApplicationThread("setVideoEffects");
        int i2 = this.mCurrentState;
        if (AssertUtil.checkState((i2 & 66) != 0 || i2 == 0, "setVideoEffects called in state %s", LogUtil.getPlayerStateString(i2)) && this.mInternalPlayer != null && this.playerConfiguration.videoEffectModeEnabled) {
            String str = this.TAG;
            LogUtil.d(str, "setVideoEffects: do setVideoEffects mode " + i);
            if (i == 0) {
                this.mInternalPlayer.setVideoEffects(ImmutableList.of(FrameInterpolationEffect.createBlendFrameInterpolationEffect(1, 60.0f)));
                LogUtil.d(this.TAG, "VIDEO_EFFECTS_DEFAULT_FRAMEINTERPOLATION ");
            } else if (i == 1) {
                this.mInternalPlayer.setVideoEffects(ImmutableList.of(FrameInterpolationEffect.createBlendFrameInterpolationEffect(2, 60.0f)));
                LogUtil.d(this.TAG, "VIDEO_EFFECTS_OVERLAY_FRAMEINTERPOLATION ");
            } else if (i == 2) {
                this.mInternalPlayer.setVideoEffects(ImmutableList.of(FrameInterpolationEffect.createBlendFrameInterpolationEffect(3, 60.0f)));
                LogUtil.d(this.TAG, "VIDEO_EFFECTS_COMPOSITE_FRAMEINTERPOLATION ");
            } else if (i == 3) {
                this.mInternalPlayer.setVideoEffects(ImmutableList.of(new GlEffect() { // from class: com.oplus.tblplayer.TBLExoPlayer.2
                    @Override // com.oplus.tbl.exoplayer2.effect.GlEffect
                    public GlShaderProgram toGlShaderProgram(Context context, boolean z) {
                        return new PassthroughShaderProgram();
                    }
                }));
                LogUtil.d(this.TAG, "VIDEO_EFFECTS_PASSTHROUGH ");
            }
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setVideoOutputColorInfo(boolean z) {
        boolean z2;
        verifyApplicationThread("setVideoOutputColorInfo");
        if (this.mInternalPlayer != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (AssertUtil.checkState(z2) && this.playerConfiguration.videoEffectModeEnabled && z) {
            LogUtil.d(this.TAG, "setVideoOutputColorInfo,new output ColorInfoMode");
            Renderer[] rendererArr = (Renderer[]) ReflectUtil.getField(Assertions.checkNotNull(this.mInternalPlayer), Renderer[].class, "renderers");
            if (rendererArr != null) {
                for (Renderer renderer : rendererArr) {
                    if (renderer instanceof MediaCodecVideoRenderer) {
                        this.mInternalPlayer.createMessage(renderer).setType(30000).setPayload(0).send();
                    }
                }
            }
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setVideoOutputResolution(int i, int i2) {
        boolean z;
        verifyApplicationThread("setVideoOutputResolution ");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            LogUtil.d(this.TAG, "setVideoOutputResolution: " + i + " * " + i2);
            if (i > 0 && i2 > 0) {
                Size size = new Size(i, i2);
                Renderer[] rendererArr = (Renderer[]) ReflectUtil.getField(Assertions.checkNotNull(this.mInternalPlayer), Renderer[].class, "renderers");
                if (rendererArr != null) {
                    for (Renderer renderer : rendererArr) {
                        if (renderer instanceof MediaCodecVideoRenderer) {
                            this.mInternalPlayer.createMessage(renderer).setType(15).setPayload(size).send();
                        }
                    }
                }
            }
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setVideoProcessingView(IVideoProcessingView iVideoProcessingView) {
        boolean z;
        String str = this.TAG;
        LogUtil.d(str, "setVideoProcessingView: " + iVideoProcessingView);
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer == null || simpleExoPlayer.getVideoComponent() == null) {
            z = false;
        } else {
            z = true;
        }
        if (AssertUtil.checkState(z) && iVideoProcessingView != null) {
            iVideoProcessingView.setVideoComponent(this.mInternalPlayer.getVideoComponent());
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setVideoScalingMode(int i) {
        boolean z;
        verifyApplicationThread("setVideoScalingMode");
        LogUtil.d(this.TAG, "setVideoScalingMode: mode is " + LogUtil.getVideoScalingModeString(i));
        boolean z2 = false;
        if (i == 1 || i == 2) {
            z = true;
        } else {
            z = false;
        }
        AssertUtil.checkArgument(z, "Scaling mode " + i + " is not supported");
        if (this.mInternalPlayer != null) {
            z2 = true;
        }
        if (AssertUtil.checkState(z2)) {
            this.mInternalPlayer.setVideoScalingMode(i);
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setVideoSurfaceView(SurfaceView surfaceView) {
        boolean z;
        verifyApplicationThread("setVideoSurfaceView");
        LogUtil.d(this.TAG, "setVideoSurfaceView");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            this.mInternalPlayer.setVideoSurfaceView(surfaceView);
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setVideoTextureView(TextureView textureView) {
        boolean z;
        verifyApplicationThread("setVideoTextureView");
        LogUtil.d(this.TAG, "setVideoTextureView");
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            this.mInternalPlayer.setVideoTextureView(textureView);
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setVolume(float f) {
        boolean z;
        verifyApplicationThread("setVolume");
        String str = this.TAG;
        LogUtil.d(str, "setVolume: " + f);
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            this.mInternalPlayer.setVolume(f);
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void skipToPlaylistItem(int i) {
        boolean z;
        verifyApplicationThread("skipToPlaylistItem");
        boolean z2 = true;
        if (this.mInternalPlayer != null) {
            z = true;
        } else {
            z = false;
        }
        if (AssertUtil.checkState(z)) {
            String str = this.TAG;
            StringBuilder a2 = be8.a("skipToPlaylistItem: index is ", i, ", count is ");
            a2.append(this.mInternalPlayer.getMediaItemCount());
            LogUtil.d(str, a2.toString());
            if (i >= 0 && i < this.mInternalPlayer.getMediaItemCount() && i != this.mInternalPlayer.getCurrentWindowIndex()) {
                if ((this.mCurrentState & AIProtocol.PROTOCOL_VERSION_AIGC_LOCAL) == 0) {
                    z2 = false;
                }
                this.pendingSeek = z2;
                this.mInternalPlayer.seekTo(i, 0);
            }
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void start() {
        boolean z;
        boolean z2;
        verifyApplicationThread("start");
        LogUtil.d(this.TAG, "start");
        int i = this.mCurrentState;
        if ((i & 16) == 0) {
            if ((i & 4) != 0) {
                this.pendingStart = true;
                return;
            }
            if ((i & 168) != 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.mInternalPlayer == null || !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (AssertUtil.checkState(z2, "start called in state %s", LogUtil.getPlayerStateString(i))) {
                if ((this.mCurrentState & 128) != 0) {
                    if (!this.pendingSeek) {
                        LogUtil.d(this.TAG, "start called in completed state, will seek to 0.");
                        maybeResetMediaInfo(false);
                        this.mInternalPlayer.seekTo(0);
                    } else {
                        this.pendingSeek = false;
                    }
                }
                ((AnalyticsMonitor) AssertUtil.checkNotNull(this.mMonitor)).startSession(this.mediaUrl);
                ((SDKAnalyticsMonitorManager) AssertUtil.checkNotNull(this.mSDKAnalyticsMonitorManager)).startMonitor(this.mediaUrl);
                this.hasNotifyPlaybackResult = false;
                TraceUtil.beginSection("TBLExoPlayer.start");
                this.mInternalPlayer.setPlayWhenReady(true);
                TraceUtil.endSection();
            }
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void stop() {
        boolean z;
        verifyApplicationThread(Action.LIFE_CIRCLE_VALUE_STOP);
        LogUtil.d(this.TAG, Action.LIFE_CIRCLE_VALUE_STOP);
        int i = this.mCurrentState;
        if ((i & 65) == 0) {
            boolean z2 = true;
            if ((i & 188) != 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.mInternalPlayer == null || !z) {
                z2 = false;
            }
            if (AssertUtil.checkState(z2, "stop called in state %s", LogUtil.getPlayerStateString(i))) {
                this.isGetReportAtActiveMode = false;
                maybeAnalyticsMonitorReport();
                this.hasRetryPlayback = false;
                this.mInternalPlayer.stop();
            }
            SlowMotionManager slowMotionManager = this.mSlowMotion;
            if (slowMotionManager != null) {
                slowMotionManager.stop();
                this.mSlowMotion = null;
            }
        }
    }

    /* loaded from: classes9.dex */
    public class InnerAnalyticsListener implements AnalyticsListener, TBLLoadControl.EventListener, CacheDataSource.EventListener {
        private final CopyOnWriteArraySet<AnalyticsListener> listeners = new CopyOnWriteArraySet<>();

        public InnerAnalyticsListener() {
        }

        public void addListener(AnalyticsListener analyticsListener) {
            this.listeners.add(analyticsListener);
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onAudioAttributesChanged(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onAudioAttributesChanged(eventTime, audioAttributes);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onAudioDecoderInitialized(AnalyticsListener.EventTime eventTime, String str, long j) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onAudioDecoderInitialized(eventTime, str, j);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onAudioDecoderReleased(AnalyticsListener.EventTime eventTime, String str) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onAudioDecoderReleased(eventTime, str);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onAudioDisabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onAudioDisabled(eventTime, decoderCounters);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onAudioEnabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onAudioEnabled(eventTime, decoderCounters);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onAudioInputFormatChanged(AnalyticsListener.EventTime eventTime, Format format) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onAudioInputFormatChanged(eventTime, format);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onAudioPositionAdvancing(AnalyticsListener.EventTime eventTime, long j) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onAudioPositionAdvancing(eventTime, j);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onAudioSessionIdChanged(AnalyticsListener.EventTime eventTime, int i) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onAudioSessionIdChanged(eventTime, i);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onAudioSinkError(AnalyticsListener.EventTime eventTime, Exception exc) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onAudioSinkError(eventTime, exc);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onAudioUnderrun(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onAudioUnderrun(eventTime, i, j, j2);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onBandwidthEstimate(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onBandwidthEstimate(eventTime, i, j, j2);
            }
        }

        @Override // com.oplus.tblplayer.TBLLoadControl.EventListener
        public void onBufferedPercentChanged(int i) {
            if (TBLExoPlayer.this.mLoadingState == 1) {
                TBLExoPlayer.this.maybeNotifyBufferedUpdate(1);
            }
        }

        @Override // com.oplus.tblplayer.TBLLoadControl.EventListener
        public void onBufferingPercentChanged(int i) {
            String str = TBLExoPlayer.this.TAG;
            LogUtil.d(str, "onBufferingPercentChanged: percent is " + i);
            if (TBLExoPlayer.this.isBuffering) {
                TBLExoPlayer.this.notifyOnBufferingUpdate(i);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onBufferingStucked(AnalyticsListener.EventTime eventTime, BufferingStuckResult bufferingStuckResult) {
            StuckReport stuckReport;
            String str = TBLExoPlayer.this.TAG;
            LogUtil.d(str, "onBufferingStucked: " + bufferingStuckResult);
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onBufferingStucked(eventTime, bufferingStuckResult);
            }
            SDKAnalyticsMonitorManager sDKAnalyticsMonitorManager = TBLExoPlayer.this.mSDKAnalyticsMonitorManager;
            if (sDKAnalyticsMonitorManager != null && (stuckReport = sDKAnalyticsMonitorManager.getStuckReport()) != null) {
                DcsUploader.report(TBLExoPlayer.this.mAppContext, stuckReport);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSource.EventListener
        public void onCacheIgnored(int i) {
            String str = TBLExoPlayer.this.TAG;
            LogUtil.d(str, "onCacheIgnored: CacheIgnoredReason is " + i);
        }

        @Override // com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSource.EventListener
        public void onCachedBytesRead(long j, long j2) {
            String str = TBLExoPlayer.this.TAG;
            LogUtil.d(str, "onCachedBytesRead: " + j2);
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onDecoderDisabled(AnalyticsListener.EventTime eventTime, int i, DecoderCounters decoderCounters) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onDecoderDisabled(eventTime, i, decoderCounters);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onDecoderEnabled(AnalyticsListener.EventTime eventTime, int i, DecoderCounters decoderCounters) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onDecoderEnabled(eventTime, i, decoderCounters);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onDecoderInitialized(AnalyticsListener.EventTime eventTime, int i, String str, long j) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onDecoderInitialized(eventTime, i, str, j);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onDecoderInputFormatChanged(AnalyticsListener.EventTime eventTime, int i, Format format) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onDecoderInputFormatChanged(eventTime, i, format);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onDownstreamFormatChanged(@NonNull AnalyticsListener.EventTime eventTime, @NonNull MediaLoadData mediaLoadData) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onDownstreamFormatChanged(eventTime, mediaLoadData);
            }
            if (TBLExoPlayer.this.isPlayable()) {
                TBLExoPlayer tBLExoPlayer = TBLExoPlayer.this;
                if ((tBLExoPlayer.mCurrentState & 4) != 0) {
                    tBLExoPlayer.maybeUpdatePlaybackState(8);
                    TBLExoPlayer.this.notifyOnPrepared();
                    if (TBLExoPlayer.this.pendingStart && !TBLExoPlayer.this.mInternalPlayer.getPlayWhenReady()) {
                        TBLExoPlayer.this.mInternalPlayer.setPlayWhenReady(true);
                        TBLExoPlayer.this.pendingStart = false;
                    }
                }
            }
            Format format = mediaLoadData.trackFormat;
            if (format != null) {
                int i = mediaLoadData.trackType;
                if (i == 2) {
                    TBLExoPlayer.this.videoHeight = format.height;
                    TBLExoPlayer.this.videoWidth = mediaLoadData.trackFormat.width;
                    TBLExoPlayer.this.videoFramerate = mediaLoadData.trackFormat.frameRate;
                    TBLExoPlayer.this.videoBitrate = mediaLoadData.trackFormat.averageBitrate;
                    Format format2 = mediaLoadData.trackFormat;
                    int i2 = format2.rotationDegrees;
                    float f = format2.pixelWidthHeightRatio;
                    LogUtil.dfmt(TBLExoPlayer.this.TAG, "notifyOnDownstreamSizeChanged: [%d, %d, %d, %f]", Integer.valueOf(TBLExoPlayer.this.videoWidth), Integer.valueOf(TBLExoPlayer.this.videoHeight), Integer.valueOf(i2), Float.valueOf(f));
                    TBLExoPlayer tBLExoPlayer2 = TBLExoPlayer.this;
                    tBLExoPlayer2.notifyOnDownstreamSizeChanged(tBLExoPlayer2.videoWidth, TBLExoPlayer.this.videoHeight, i2, f);
                    if (TBLExoPlayer.this.isSoftwareDecoder || TBLExoPlayer.this.isVideoFormatExceededSpec) {
                        TBLExoPlayer.this.maybeNotifyVideoHighSpecInfo();
                    }
                } else if (i == 1) {
                    int formatTagForSpecialVideo = FormatUtil.getFormatTagForSpecialVideo(format);
                    if (formatTagForSpecialVideo == 1 || formatTagForSpecialVideo == 2) {
                        String str = TBLExoPlayer.this.TAG;
                        LogUtil.i(str, "Notify binaural capture " + formatTagForSpecialVideo + "-pass video info.");
                        TBLExoPlayer.this.notifyOnInfo(IMediaPlayer.MEDIA_INFO_BINAURAL_CAPTURE_VIDEO, Integer.valueOf(formatTagForSpecialVideo));
                    }
                }
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onDrmKeysLoaded(AnalyticsListener.EventTime eventTime) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onDrmKeysLoaded(eventTime);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onDrmKeysRemoved(AnalyticsListener.EventTime eventTime) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onDrmKeysRemoved(eventTime);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onDrmKeysRestored(AnalyticsListener.EventTime eventTime) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onDrmKeysRestored(eventTime);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onDrmSessionAcquired(AnalyticsListener.EventTime eventTime) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onDrmSessionAcquired(eventTime);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onDrmSessionManagerError(AnalyticsListener.EventTime eventTime, Exception exc) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onDrmSessionManagerError(eventTime, exc);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onDrmSessionReleased(AnalyticsListener.EventTime eventTime) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onDrmSessionReleased(eventTime);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onDroppedVideoFrames(AnalyticsListener.EventTime eventTime, int i, long j) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onDroppedVideoFrames(eventTime, i, j);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onEvents(Player player, AnalyticsListener.Events events) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onEvents(player, events);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSource.EventListener
        public void onFirstReadingFromCache(long j) {
            String str = TBLExoPlayer.this.TAG;
            LogUtil.d(str, "onFirstReadingFromCache: " + j);
            ((AnalyticsMonitor) AssertUtil.checkNotNull(TBLExoPlayer.this.mMonitor)).updateFirstReadingFromCache(true);
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onIsLoadingChanged(@NonNull AnalyticsListener.EventTime eventTime, boolean z) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onIsLoadingChanged(eventTime, z);
            }
            if (z) {
                TBLExoPlayer.this.maybeNotifyBufferedUpdate(1);
            } else if (TBLExoPlayer.this.mLoadingState != 2) {
                TBLExoPlayer.this.maybeNotifyBufferedUpdate(0);
            }
            TBLExoPlayer.this.maybeResumeForLiveWindow(z);
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onIsPlayingChanged(@NonNull AnalyticsListener.EventTime eventTime, boolean z) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onIsPlayingChanged(eventTime, z);
            }
            TBLExoPlayer.this.notifyOnIsPlayingChanged(z);
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onLoadCanceled(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onLoadCanceled(eventTime, loadEventInfo, mediaLoadData);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onLoadCompleted(@NonNull AnalyticsListener.EventTime eventTime, @NonNull LoadEventInfo loadEventInfo, @NonNull MediaLoadData mediaLoadData) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onLoadCompleted(eventTime, loadEventInfo, mediaLoadData);
            }
            TBLExoPlayer.this.maybeNotifyBufferedUpdate(2);
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onLoadError(@NonNull AnalyticsListener.EventTime eventTime, @NonNull LoadEventInfo loadEventInfo, @NonNull MediaLoadData mediaLoadData, @NonNull IOException iOException, boolean z) {
            String str = TBLExoPlayer.this.TAG;
            StringBuilder a2 = ddo.a("onLoadError: wasCanceled is ", z, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            a2.append(iOException.getMessage());
            LogUtil.d(str, a2.toString());
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onLoadError(eventTime, loadEventInfo, mediaLoadData, iOException, z);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onLoadStarted(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onLoadStarted(eventTime, loadEventInfo, mediaLoadData);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onLoadingChanged(AnalyticsListener.EventTime eventTime, boolean z) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onLoadingChanged(eventTime, z);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onMediaItemTransition(AnalyticsListener.EventTime eventTime, @Nullable MediaItem mediaItem, int i) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onMediaItemTransition(eventTime, mediaItem, i);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onMetadata(AnalyticsListener.EventTime eventTime, Metadata metadata) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onMetadata(eventTime, metadata);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onPlayWhenReadyChanged(AnalyticsListener.EventTime eventTime, boolean z, int i) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onPlayWhenReadyChanged(eventTime, z, i);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onPlaybackParametersChanged(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onPlaybackParametersChanged(eventTime, playbackParameters);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onPlaybackStateChanged(AnalyticsListener.EventTime eventTime, int i) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onPlaybackStateChanged(eventTime, i);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onPlaybackSuppressionReasonChanged(AnalyticsListener.EventTime eventTime, int i) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onPlaybackSuppressionReasonChanged(eventTime, i);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onPlayerError(@NonNull AnalyticsListener.EventTime eventTime, @NonNull ExoPlaybackException exoPlaybackException) {
            int i;
            String str = TBLExoPlayer.this.TAG;
            LogUtil.e(str, "Playback error. Is playable " + TBLExoPlayer.this.isPlayable(), exoPlaybackException);
            if (TBLExoPlayer.this.isPlayable()) {
                TBLExoPlayer tBLExoPlayer = TBLExoPlayer.this;
                tBLExoPlayer.hasRetryPlayback = tBLExoPlayer.maybeRetryForPlaybackError(exoPlaybackException);
                String str2 = TBLExoPlayer.this.TAG;
                LogUtil.d(str2, "hasRetryPlayback " + TBLExoPlayer.this.hasRetryPlayback);
                if (!TBLExoPlayer.this.hasRetryPlayback) {
                    Iterator<AnalyticsListener> it = this.listeners.iterator();
                    while (it.hasNext()) {
                        it.next().onPlayerError(eventTime, exoPlaybackException);
                    }
                    TBLExoPlayer tBLExoPlayer2 = TBLExoPlayer.this;
                    if (tBLExoPlayer2.playerConfiguration.activeReportModeEnabled) {
                        i = tBLExoPlayer2.maybeUpdatePlaybackErrorInfo(exoPlaybackException);
                        TBLExoPlayer.this.maybeUpdatePlaybackState(0);
                    } else {
                        tBLExoPlayer2.maybeUpdatePlaybackState(0);
                        i = TBLExoPlayer.this.maybeUpdatePlaybackErrorInfo(exoPlaybackException);
                    }
                    String str3 = TBLExoPlayer.this.TAG;
                    LogUtil.d(str3, "Unable to retry or retry also failed and error code is " + i);
                    TBLExoPlayer.this.notifyOnError(exoPlaybackException.type, i, exoPlaybackException.getMessage());
                    TBLExoPlayer.this.isGetReportAtActiveMode = false;
                    TBLExoPlayer.this.maybeAnalyticsMonitorReport();
                }
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onPlayerReleased(AnalyticsListener.EventTime eventTime) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onPlayerReleased(eventTime);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onPlayerStateChanged(@NonNull AnalyticsListener.EventTime eventTime, boolean z, int i) {
            String str = TBLExoPlayer.this.TAG;
            StringBuilder a2 = ddo.a("onPlayerStateChanged: playWhenReady = ", z, ", state = ");
            a2.append(LogUtil.getExoPlayerStateString(i));
            LogUtil.d(str, a2.toString());
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onPlayerStateChanged(eventTime, z, i);
            }
            TBLExoPlayer.this.maybeNotifyBuffingInfo(z, i);
            TBLExoPlayer.this.handleInternalPlayerStateChanged(z, i);
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onPositionDiscontinuity(@NonNull AnalyticsListener.EventTime eventTime, int i) {
            String str = TBLExoPlayer.this.TAG;
            LogUtil.d(str, "onPositionDiscontinuity: " + LogUtil.getDiscontinuityReasonString(i));
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onPositionDiscontinuity(eventTime, i);
            }
            if (!TBLExoPlayer.this.isPlayable()) {
                return;
            }
            if (i == 0) {
                TBLExoPlayer tBLExoPlayer = TBLExoPlayer.this;
                tBLExoPlayer.notifyOnInfo(IMediaPlayer.MEDIA_INFO_PERIOD_TRANSITION, Integer.valueOf(TBLExoPlayer.access$2804(tBLExoPlayer)));
            } else if ((i == 1 || i == 2) && TBLExoPlayer.this.mInternalPlayer.getPlaybackState() == 4) {
                TBLExoPlayer.this.renderedFirstFrame = false;
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onRenderedFirstFrame(@NonNull AnalyticsListener.EventTime eventTime, @Nullable Surface surface) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onRenderedFirstFrame(eventTime, surface);
            }
            if (!TBLExoPlayer.this.renderedFirstFrame) {
                LogUtil.d(TBLExoPlayer.this.TAG, "onRenderedFirstFrame: will notify has rendered first frame.");
                TBLExoPlayer.this.maybeEnableSlowMotion(true);
                TBLExoPlayer.this.notifyOnInfo(IMediaPlayer.MEDIA_INFO_RENDERED_FIRST_FRAME, Long.valueOf(eventTime.realtimeMs));
                TBLExoPlayer.this.renderedFirstFrame = true;
                if (TBLExoPlayer.this.isMiniViewEnabled) {
                    LogUtil.d(TBLExoPlayer.this.TAG, "disable audio render");
                    TBLExoPlayer.this.setTrackRendererDisable(1, true);
                }
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onRepeatModeChanged(AnalyticsListener.EventTime eventTime, int i) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onRepeatModeChanged(eventTime, i);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onSeekCompleted(@NonNull AnalyticsListener.EventTime eventTime, @NonNull SeekResult seekResult) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onSeekCompleted(eventTime, seekResult);
            }
            TBLExoPlayer.this.notifyOnSeekComplete();
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onSeekProcessed(AnalyticsListener.EventTime eventTime) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onSeekProcessed(eventTime);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onSeekStarted(AnalyticsListener.EventTime eventTime) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onSeekStarted(eventTime);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onShuffleModeChanged(AnalyticsListener.EventTime eventTime, boolean z) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onShuffleModeChanged(eventTime, z);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onSkipSilenceEnabledChanged(AnalyticsListener.EventTime eventTime, boolean z) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onSkipSilenceEnabledChanged(eventTime, z);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onStaticMetadataChanged(AnalyticsListener.EventTime eventTime, List<Metadata> list) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onStaticMetadataChanged(eventTime, list);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onSurfaceSizeChanged(@NonNull AnalyticsListener.EventTime eventTime, int i, int i2) {
            LogUtil.dfmt(TBLExoPlayer.this.TAG, "onSurfaceSizeChanged: [%d, %d]", Integer.valueOf(i), Integer.valueOf(i2));
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onSurfaceSizeChanged(eventTime, i, i2);
            }
            TBLExoPlayer.this.renderedFirstFrame = false;
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onTimelineChanged(@NonNull AnalyticsListener.EventTime eventTime, int i) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onTimelineChanged(eventTime, i);
            }
            if (TBLExoPlayer.this.isPlayable()) {
                TBLExoPlayer tBLExoPlayer = TBLExoPlayer.this;
                if (tBLExoPlayer.mediaSource instanceof ConcatenatingMediaSource) {
                    String str = tBLExoPlayer.TAG;
                    LogUtil.d(str, "onTimelineChanged: " + i);
                    TBLExoPlayer tBLExoPlayer2 = TBLExoPlayer.this;
                    if (tBLExoPlayer2.isExoPlayerMediaItemsChanged(tBLExoPlayer2.mInternalPlayer.getCurrentTimeline())) {
                        TBLExoPlayer tBLExoPlayer3 = TBLExoPlayer.this;
                        tBLExoPlayer3.updatePlaylist(tBLExoPlayer3.mInternalPlayer.getCurrentTimeline());
                    }
                }
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onTracksChanged(@NonNull AnalyticsListener.EventTime eventTime, @NonNull TrackGroupArray trackGroupArray, @NonNull TrackSelectionArray trackSelectionArray) {
            MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo;
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onTracksChanged(eventTime, trackGroupArray, trackSelectionArray);
            }
            if (TBLExoPlayer.this.isPlayable() && trackGroupArray != TrackGroupArray.EMPTY) {
                if (Globals.isDetectCodecsCopyrightEnabled() && (currentMappedTrackInfo = TBLExoPlayer.this.mTrackSelector.getCurrentMappedTrackInfo()) != null) {
                    int typeSupport = currentMappedTrackInfo.getTypeSupport(2);
                    boolean z = true;
                    int typeSupport2 = currentMappedTrackInfo.getTypeSupport(1);
                    LogUtil.d(TBLExoPlayer.this.TAG, "videoRendererSupport " + typeSupport + ", audioRendererSupport " + typeSupport2);
                    if (!((typeSupport == 2 && typeSupport2 == 2) || (typeSupport == 0 && typeSupport2 == 1))) {
                        z = false;
                    }
                    if (z) {
                        LogUtil.d(TBLExoPlayer.this.TAG, "audio/video codec both have problem, stop.");
                        TBLExoPlayer.this.mInternalPlayer.stop();
                        TBLExoPlayer.this.maybeUpdatePlaybackState(0);
                        TBLExoPlayer.this.notifyOnError(0, ErrorCode.REASON_UNSUPPORT_FORMAT, "unsupported audio/video codec, unsupported file format");
                        return;
                    }
                    if (typeSupport == 2) {
                        LogUtil.d(TBLExoPlayer.this.TAG, "Video codec has copyright problem,notify.");
                        TBLExoPlayer.this.notifyOnInfo(30001, null);
                    }
                    if (typeSupport2 == 2) {
                        LogUtil.d(TBLExoPlayer.this.TAG, "Audio codec has copyright problem,notify.");
                        TBLExoPlayer.this.notifyOnInfo(30002, null);
                    }
                }
                TBLExoPlayer.this.notifyOnInfo(IMediaPlayer.MEDIA_INFO_TRACK_UPDATE, null);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onUpstreamDiscarded(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onUpstreamDiscarded(eventTime, mediaLoadData);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onVideoDecoderInitialized(AnalyticsListener.EventTime eventTime, String str, long j, boolean z) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onVideoDecoderInitialized(eventTime, str, j, z);
            }
            if (str.toUpperCase().contains("FFMPEG")) {
                TBLExoPlayer.this.isSoftwareDecoder = true;
                TBLExoPlayer.this.maybeNotifyVideoHighSpecInfo();
                return;
            }
            if (z && DeviceModelDetection.deviceNeedsNotifyHighSpecWorkaround()) {
                TBLExoPlayer.this.isVideoFormatExceededSpec = true;
                TBLExoPlayer.this.maybeNotifyVideoHighSpecInfo();
            }
            TBLExoPlayer.this.isSoftwareDecoder = false;
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onVideoDecoderReleased(AnalyticsListener.EventTime eventTime, String str) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onVideoDecoderReleased(eventTime, str);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onVideoDisabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onVideoDisabled(eventTime, decoderCounters);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onVideoEnabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onVideoEnabled(eventTime, decoderCounters);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onVideoFrameProcessingOffset(AnalyticsListener.EventTime eventTime, long j, int i) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onVideoFrameProcessingOffset(eventTime, j, i);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onVideoInputFormatChanged(@NonNull AnalyticsListener.EventTime eventTime, @NonNull Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onVideoInputFormatChanged(eventTime, format, decoderReuseEvaluation);
            }
            TBLExoPlayer.this.maybeNotifyHdrInfo(format);
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onVideoSizeChanged(@NonNull AnalyticsListener.EventTime eventTime, int i, int i2, int i3, float f) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onVideoSizeChanged(eventTime, i, i2, i3, f);
            }
            TBLExoPlayer.this.videoWidth = i;
            TBLExoPlayer.this.videoHeight = i2;
            LogUtil.dfmt(TBLExoPlayer.this.TAG, "onVideoSizeChanged: [%d, %d, %d, %f]", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Float.valueOf(f));
            TBLExoPlayer.this.notifyOnVideoSizeChanged(i, i2, i3, f);
            if (i3 > 0) {
                TBLExoPlayer.this.notifyOnInfo(10001, Integer.valueOf(i3));
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onVideoStucked(AnalyticsListener.EventTime eventTime, VideoStuckResult videoStuckResult) {
            StuckReport stuckReport;
            String str = TBLExoPlayer.this.TAG;
            LogUtil.d(str, "onVideoStucked:" + videoStuckResult);
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onVideoStucked(eventTime, videoStuckResult);
            }
            SDKAnalyticsMonitorManager sDKAnalyticsMonitorManager = TBLExoPlayer.this.mSDKAnalyticsMonitorManager;
            if (sDKAnalyticsMonitorManager != null && (stuckReport = sDKAnalyticsMonitorManager.getStuckReport()) != null) {
                DcsUploader.report(TBLExoPlayer.this.mAppContext, stuckReport);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onVolumeChanged(AnalyticsListener.EventTime eventTime, float f) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onVolumeChanged(eventTime, f);
            }
        }

        public void removeListener(AnalyticsListener analyticsListener) {
            this.listeners.remove(analyticsListener);
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onAudioInputFormatChanged(AnalyticsListener.EventTime eventTime, Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onAudioInputFormatChanged(eventTime, format, decoderReuseEvaluation);
            }
        }

        @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
        public void onVideoInputFormatChanged(AnalyticsListener.EventTime eventTime, Format format) {
            Iterator<AnalyticsListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                it.next().onVideoInputFormatChanged(eventTime, format);
            }
        }
    }

    public TBLExoPlayer(Context context, @NonNull PlayerConfiguration playerConfiguration) {
        this.TAG = "TBLExoPlayer_ins_" + Thread.currentThread().getId();
        this.mediaUrl = null;
        this.mediaSource = null;
        this.videoWidth = -1;
        this.videoHeight = -1;
        this.videoFramerate = -1.0f;
        this.videoBitrate = -1;
        boolean z = false;
        this.isBuffering = false;
        this.mLoadingState = 0;
        this.pendingStart = false;
        this.renderedFirstFrame = false;
        this.pendingSeek = false;
        this.isRetryPlayback = false;
        this.hasRetryPlayback = false;
        this.isMiniViewEnabled = false;
        this.dropFramePolicy = 0;
        this.isSoftwareDecoder = false;
        this.mIsStreamingMode = false;
        this.isVideoFormatExceededSpec = false;
        this.hasNotifyPlaybackResult = false;
        this.isGetReportAtActiveMode = true;
        this.mNeedFfmpegVideoDecoderWorkaround = false;
        LogUtil.d(this.TAG, "TBLExoPlayer: create");
        this.mAppContext = context.getApplicationContext();
        this.mEventHandler = new Handler(Util.getCurrentOrMainLooper());
        this.playerConfiguration = (PlayerConfiguration) Assertions.checkNotNull(playerConfiguration);
        TraceUtil.beginSection("TBLExoPlayer.createPlayer");
        this.mInternalPlayer = createInternalPlayer();
        TraceUtil.endSection();
        AssertUtil.checkState(this.mInternalPlayer != null ? true : z, "Create internal player failed.");
        this.mCurrentState = 1;
        attachAnalyticsListener();
        attachAnalyticsMonitor();
        attachSDKMonitor();
        this.fallbackRenderers = new ArrayList(2);
        this.rollupRenderers = new ArrayList(2);
        this.exoPlayerPlaylist = new ArrayList();
        this.mediaUrlList = new ArrayList();
        enableDropFramePolicy(true);
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public boolean addPlaylistItem(int i, @NonNull MediaUrl mediaUrl) {
        MediaSource mediaSource;
        if (!AssertUtil.checkState(this.mInternalPlayer != null) || (mediaSource = this.mediaSource) == null || !(mediaSource instanceof ConcatenatingMediaSource)) {
            return false;
        }
        MediaUrl mediaUrl2 = (MediaUrl) Assertions.checkNotNull(mediaUrl);
        ConcatenatingMediaSource concatenatingMediaSource = (ConcatenatingMediaSource) this.mediaSource;
        int constrainValue = Util.constrainValue(i, 0, concatenatingMediaSource.getSize());
        DataSource.Factory buildDataSourceFactory = buildDataSourceFactory(mediaUrl2);
        PlayerConfiguration playerConfiguration = this.playerConfiguration;
        MediaSource buildMediaSource = TBLSourceManager.buildMediaSource(buildDataSourceFactory, mediaUrl2, playerConfiguration.mExtractorMode, playerConfiguration.exoTsExtractorTimestampSearchBytes, playerConfiguration.mSubtitleEnabled);
        String str = this.TAG;
        LogUtil.d(str, "addPlaylistItem: index " + constrainValue + ", url " + mediaUrl2);
        concatenatingMediaSource.addMediaSource(constrainValue, buildMediaSource);
        return true;
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public boolean addPlaylistItems(@IntRange(from = 0) int i, @NonNull List<MediaUrl> list) {
        MediaSource mediaSource;
        if (!AssertUtil.checkState(this.mInternalPlayer != null) || (mediaSource = this.mediaSource) == null || !(mediaSource instanceof ConcatenatingMediaSource)) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            MediaUrl mediaUrl = (MediaUrl) Util.castNonNull(list.get(i2));
            DataSource.Factory buildDataSourceFactory = buildDataSourceFactory(mediaUrl);
            PlayerConfiguration playerConfiguration = this.playerConfiguration;
            arrayList.add(TBLSourceManager.buildMediaSource(buildDataSourceFactory, mediaUrl, playerConfiguration.mExtractorMode, playerConfiguration.exoTsExtractorTimestampSearchBytes, playerConfiguration.mSubtitleEnabled));
        }
        ConcatenatingMediaSource concatenatingMediaSource = (ConcatenatingMediaSource) this.mediaSource;
        int constrainValue = Util.constrainValue(i, 0, concatenatingMediaSource.getSize());
        LogUtil.d(this.TAG, "addPlayListItems: index is" + constrainValue + "playlist is " + list);
        concatenatingMediaSource.addMediaSources(constrainValue, arrayList);
        return true;
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public boolean applyTrackSelection(int i, int i2, boolean z, ITrackInfo.SelectionOverride selectionOverride) {
        AssertUtil.checkArgument(TrackInfoProvider.isValidTrackType(i));
        if (!AssertUtil.checkState(isPlayable())) {
            return false;
        }
        DefaultTrackSelector defaultTrackSelector = this.mTrackSelector;
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = defaultTrackSelector == null ? null : defaultTrackSelector.getCurrentMappedTrackInfo();
        if (currentMappedTrackInfo == null) {
            LogUtil.w(this.TAG, "Mapped track info is null, do nothing.");
            return false;
        }
        if (i2 == -1) {
            i2 = TrackInfoProvider.getRendererIndexByType(i, currentMappedTrackInfo);
        }
        if (i2 == -1) {
            return false;
        }
        TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(i2);
        DefaultTrackSelector.ParametersBuilder buildUponParameters = this.mTrackSelector.buildUponParameters();
        buildUponParameters.setRendererDisabled(i2, z);
        if (selectionOverride != null) {
            buildUponParameters.setSelectionOverride(i2, trackGroups, TrackInfoProvider.toSelectorOverride(selectionOverride));
        } else {
            buildUponParameters.clearSelectionOverrides(i2);
        }
        this.mTrackSelector.setParameters(buildUponParameters);
        return true;
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void enableMiniView(boolean z, int i) {
        verifyApplicationThread("enableMiniView");
        String str = this.TAG;
        StringBuilder a2 = ddo.a("enableMiniView: enable: ", z, ", policy:");
        a2.append(LogUtil.getVideoDropFramePolicyString(i));
        LogUtil.d(str, a2.toString());
        if (this.isMiniViewEnabled == z && i == this.dropFramePolicy) {
            LogUtil.d(this.TAG, "set same miniview status, do nothing");
            return;
        }
        this.isMiniViewEnabled = z;
        this.dropFramePolicy = i;
        if (this.mCurrentState != 4) {
            setTrackRendererDisable(1, z);
        }
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            TBLLoadControl tBLLoadControl = this.mLoadControl;
            if (tBLLoadControl != null) {
                simpleExoPlayer.createMessage(tBLLoadControl).setType(10004).setPayload(Boolean.valueOf(this.isMiniViewEnabled)).send();
            }
            this.mInternalPlayer.setDropFramePolicy(this.isMiniViewEnabled ? this.dropFramePolicy : 0);
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setDataSource(String str) {
        setDataSource(Uri.parse((String) Assertions.checkNotNull(str)));
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void enableDropFramePolicy(boolean z, int i) {
        verifyApplicationThread("enableDropFramePolicy");
        String str = this.TAG;
        StringBuilder a2 = ddo.a("enableDropFramePolicy: enable: ", z, ", policy: ");
        a2.append(LogUtil.getVideoDropFramePolicyString(i));
        LogUtil.d(str, a2.toString());
        if (i == this.dropFramePolicy) {
            LogUtil.d(this.TAG, "set same drop frame policy, do nothing");
            return;
        }
        this.dropFramePolicy = i;
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            if (!z) {
                i = 0;
            }
            simpleExoPlayer.setDropFramePolicy(i);
        }
        if (!z) {
            this.dropFramePolicy = 0;
        }
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setDataSource(FileDescriptor fileDescriptor) {
        setDataSource(fileDescriptor, 0, Long.MAX_VALUE);
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setDataSource(FileDescriptor fileDescriptor, long j, long j2) {
        AssertUtil.checkNotNull(fileDescriptor);
        AssertUtil.checkArgumentNonnegative(j);
        AssertUtil.checkArgumentNonnegative(j2);
        setMediaUrlInternal(new MediaUrl.Builder(Uri.EMPTY).setFileDescriptor(ParcelFileDescriptor.dup(fileDescriptor), j, j2).build());
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public boolean removePlaylistItem(@IntRange(from = 0) int i, @IntRange(from = 0) int i2) {
        MediaSource mediaSource;
        ConcatenatingMediaSource concatenatingMediaSource;
        int size;
        if (!AssertUtil.checkState(this.mInternalPlayer != null) || (mediaSource = this.mediaSource) == null || !(mediaSource instanceof ConcatenatingMediaSource) || i >= (size = (concatenatingMediaSource = (ConcatenatingMediaSource) mediaSource).getSize()) || i2 > size) {
            return false;
        }
        if (i == i2) {
            return true;
        }
        String str = this.TAG;
        LogUtil.d(str, "remove playlist item from index " + i + "to index" + i2);
        concatenatingMediaSource.removeMediaSourceRange(i, i2);
        return true;
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setDataSource(Uri uri) {
        MediaUrl mediaUrl;
        if (this.playerConfiguration.retryWithHttpUrl) {
            mediaUrl = new MediaUrl.Builder((Uri) Assertions.checkNotNull(uri)).addBackupSourceUrl(uri).build();
        } else {
            mediaUrl = new MediaUrl.Builder((Uri) Assertions.checkNotNull(uri)).build();
        }
        setMediaUrlInternal(mediaUrl);
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setDataSource(Uri uri, Map<String, String> map) {
        MediaUrl mediaUrl;
        if (this.playerConfiguration.retryWithHttpUrl) {
            mediaUrl = new MediaUrl.Builder((Uri) Assertions.checkNotNull(uri)).setHeaders(map).addBackupSourceUrl(uri).build();
        } else {
            mediaUrl = new MediaUrl.Builder((Uri) Assertions.checkNotNull(uri)).setHeaders(map).build();
        }
        setMediaUrlInternal(mediaUrl);
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setDataSource(@NonNull IDataChannel iDataChannel) {
        int i = this.mCurrentState;
        if (AssertUtil.checkState((i & 1) != 0 || i == 0, "setDataSource called in state %s", LogUtil.getPlayerStateString(i))) {
            String str = this.TAG;
            LogUtil.d(str, "setDataSource with data channel: " + iDataChannel);
            this.mediaUrl = (MediaUrl) Assertions.checkNotNull(MediaUrl.fromUri(Uri.EMPTY));
            this.trafficMonitor = new TrafficStatisticMonitor();
            configPlayerWithStreamingMode();
            this.mIsStreamingMode = true;
            this.mediaSource = new ProgressiveMediaSource.Factory(new DataSource.Factory() { // from class: com.oplus.aiunit.vision.lpl
                @Override // com.oplus.tbl.exoplayer2.upstream.DataSource.Factory
                public final DataSource createDataSource() {
                    return TBLExoPlayer.lambda$setDataSource$0(IDataChannel.this);
                }
            }, (ExtractorsFactory) Util.castNonNull((ExtractorsFactory) ReflectUtil.getConstField("com.oplus.tblplayer.streaming.FrameStreamingExtractor", ExtractorsFactory.class, "FACTORY"))).createMediaSource(MediaItem.fromUri(this.mediaUrl.getUri()).buildUpon().setTag(new DefaultStreamingSpeedControl()).build());
            maybeUpdatePlaybackState(2);
            FrameTimeRecorder.getInstance().setOnDetectedStuckListener(new FrameTimeRecorder.StuckDetectListener() { // from class: com.oplus.tblplayer.TBLExoPlayer.1
                @Override // com.oplus.tbl.exoplayer2.FrameTimeRecorder.StuckDetectListener
                public void detectedStuck(StreamingStuckResult streamingStuckResult) {
                    String str2 = TBLExoPlayer.this.TAG;
                    LogUtil.d(str2, "DetectedStuck " + streamingStuckResult);
                    TBLExoPlayer.this.maybeNotifyStreamingStuck(streamingStuckResult);
                }

                @Override // com.oplus.tbl.exoplayer2.FrameTimeRecorder.StuckDetectListener
                public void normalReport(StreamingStuckResult streamingStuckResult) {
                    String str2 = TBLExoPlayer.this.TAG;
                    LogUtil.d(str2, "normalReport " + streamingStuckResult);
                    TBLExoPlayer.this.maybeNotifyStreamingNormalReport(streamingStuckResult);
                }
            });
        }
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setVideoEffects(List<Effect> list) {
        verifyApplicationThread("setVideoEffects");
        if (AssertUtil.checkState(this.mInternalPlayer != null) && this.playerConfiguration.videoEffectModeEnabled) {
            String str = this.TAG;
            LogUtil.d(str, "setVideoEffects: videoEffects " + list.toString());
            this.mInternalPlayer.setVideoEffects(list);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DataSource lambda$setDataSource$0(IDataChannel iDataChannel) {
        return iDataChannel;
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setAudioFFTSpeed(int i) {
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setKeepInBackground(boolean z) {
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setLogEnabled(boolean z) {
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setNetworkType(int i) {
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean z) {
    }

    @Override // com.oplus.tblplayer.AbstractMediaPlayer, com.oplus.tblplayer.IMediaPlayer
    public void setVideoOverSpecFlag(boolean z) {
    }

    @Override // com.oplus.tblplayer.IMediaPlayer
    public void setWakeMode(int i) {
    }
}
