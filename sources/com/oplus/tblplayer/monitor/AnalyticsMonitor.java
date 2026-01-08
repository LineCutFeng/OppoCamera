package com.oplus.tblplayer.monitor;

import android.os.Process;
import android.os.SystemClock;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.xr4;
import com.oplus.tbl.exoplayer2.ExoPlaybackException;
import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.Renderer;
import com.oplus.tbl.exoplayer2.SimpleExoPlayer;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import com.oplus.tbl.exoplayer2.audio.MediaCodecAudioRenderer;
import com.oplus.tbl.exoplayer2.decoder.DecoderCounters;
import com.oplus.tbl.exoplayer2.mediacodec.MediaCodecRenderer;
import com.oplus.tbl.exoplayer2.metadata.Metadata;
import com.oplus.tbl.exoplayer2.metadata.MetadataRenderer;
import com.oplus.tbl.exoplayer2.source.TrackGroup;
import com.oplus.tbl.exoplayer2.source.TrackGroupArray;
import com.oplus.tbl.exoplayer2.text.TextRenderer;
import com.oplus.tbl.exoplayer2.trackselection.DefaultTrackSelector;
import com.oplus.tbl.exoplayer2.trackselection.MappingTrackSelector;
import com.oplus.tbl.exoplayer2.trackselection.TrackSelection;
import com.oplus.tbl.exoplayer2.trackselection.TrackSelectionArray;
import com.oplus.tbl.exoplayer2.util.Util;
import com.oplus.tblplayer.Constants;
import com.oplus.tblplayer.misc.MediaInfo;
import com.oplus.tblplayer.misc.MediaUrl;
import com.oplus.tblplayer.monitor.Report;
import com.oplus.tblplayer.render.TBLMediaCodecVideoRenderer;
import com.oplus.tblplayer.utils.LogUtil;
import com.oplus.tblplayer.utils.NetSpeedUtil;
import com.oplus.tblplayer.utils.ReflectUtil;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class AnalyticsMonitor implements AnalyticsListener, ErrorCode {
    private static final String TAG = "AnalyticsMonitor";
    private long alreadyPreCacheBytes;
    private boolean audioRendererHasFailed;
    private boolean hasRenderFirstFrame;
    private TrackGroupArray lastSeenTrackGroupArray;
    private SimpleExoPlayer mExoPlayer;
    private MediaInfo mMediaInfo;
    private MediaUrl mMediaUrl;
    private Report.Builder mReportBuilder;
    private boolean rebuffering;
    private long rebufferingStartTimeMs;
    private long startTimeMs;
    private long totalRebufferCount;
    private long totalRebufferTimeMs;
    private DefaultTrackSelector trackSelector;
    private boolean videoRendererHasFailed;
    private long firstRenderTimeMs = 0;
    private long lastTotalRxBytes = 0;
    private long lastTimeStamp = 0;
    private boolean isStarted = false;

    public AnalyticsMonitor(SimpleExoPlayer simpleExoPlayer, DefaultTrackSelector defaultTrackSelector) {
        this.mExoPlayer = simpleExoPlayer;
        this.trackSelector = defaultTrackSelector;
    }

    private static String getAdaptiveSupportString(int i, int i2) {
        if (i < 2) {
            return "N/A";
        }
        if (i2 == 0) {
            return "NO";
        }
        if (i2 == 8) {
            return "YES_NOT_SEAMLESS";
        }
        if (i2 != 16) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "YES";
    }

    private static String getFormatSupportString(int i) {
        if (i == 0) {
            return "NO";
        }
        if (i == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i == 4) {
            return "YES";
        }
        if (i != 5) {
            return Constants.STRING_VALUE_UNSET;
        }
        return "NO_UNSUPPORTED_COPYRIGHT_TYPE";
    }

    public static float getFrameLossRate(DecoderCounters decoderCounters) {
        float f = 0.0f;
        if (decoderCounters != null) {
            try {
                decoderCounters.ensureUpdated();
                LogUtil.d(TAG, "VideoDecoderCounters: " + LogUtil.getDecoderCountersString(decoderCounters));
                long j = (long) decoderCounters.droppedBufferCount;
                long j2 = ((long) decoderCounters.renderedOutputBufferCount) + j;
                if (j2 > 0 && j > 0) {
                    f = ((float) j) / ((float) j2);
                }
            } catch (Exception unused) {
            }
        }
        return ((float) Math.round(f * 1000.0f)) / 1000.0f;
    }

    private static String getTrackStatusString(boolean z) {
        return z ? "[Y]" : "[ ]";
    }

    private synchronized int getTrackTypeRendererSupport(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, int i) {
        int typeSupport = mappedTrackInfo.getTypeSupport(i);
        int i2 = 1;
        if (typeSupport != 0) {
            if (typeSupport == 1) {
                i2 = 2;
            } else {
                if (typeSupport == 4 || typeSupport == 3) {
                    Renderer[] rendererArr = (Renderer[]) ReflectUtil.getField(this.mExoPlayer, Renderer[].class, "renderers");
                    if (this.videoRendererHasFailed || rendererArr == null) {
                        i2 = 4;
                    } else {
                        for (int i3 = 0; i3 < mappedTrackInfo.getRendererCount(); i3++) {
                            if (i == mappedTrackInfo.getRendererType(i3)) {
                                if (rendererArr[i3] instanceof MediaCodecRenderer) {
                                    if (mappedTrackInfo.getRendererSupport(i3) == 4) {
                                        return 3;
                                    }
                                } else if (mappedTrackInfo.getRendererSupport(i3) == 4) {
                                    return 5;
                                }
                            }
                        }
                    }
                }
                i2 = 0;
            }
        }
        return i2;
    }

    private void maybeAdvanceRebufferCount(boolean z) {
        if (checkSessionStateValid() && z) {
            LogUtil.d(TAG, "maybeAdvanceRebufferCount");
            this.totalRebufferCount++;
            this.totalRebufferTimeMs = (SystemClock.elapsedRealtime() - this.rebufferingStartTimeMs) + this.totalRebufferTimeMs;
        }
    }

    private synchronized void maybeUpdateRebufferInfo(boolean z, int i) {
        if (checkSessionStateValid() && this.hasRenderFirstFrame) {
            if (z && i == 2 && !this.rebuffering) {
                this.rebuffering = true;
                this.rebufferingStartTimeMs = SystemClock.elapsedRealtime();
            } else if (i == 3 && this.rebuffering) {
                maybeAdvanceRebufferCount(true);
                this.rebuffering = false;
            }
        }
    }

    private synchronized void maybeUpdateRenderedFirstFrame(long j) {
        if (checkSessionStateValid() && !this.hasRenderFirstFrame) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.startTimeMs;
            this.firstRenderTimeMs = elapsedRealtime;
            this.mReportBuilder.setRenderedFirstFrameTimeMs(elapsedRealtime);
            this.hasRenderFirstFrame = true;
            LogUtil.d(TAG, "RenderedFirstFrameTimeMs[" + this.firstRenderTimeMs + "]");
        }
    }

    private void printMetadata(Metadata metadata, String str) {
        for (int i = 0; i < metadata.length(); i++) {
            StringBuilder a2 = wdo.a(str);
            a2.append(metadata.get(i));
            LogUtil.d(TAG, a2.toString());
        }
    }

    private void printTrackGroupInfo(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, TrackSelectionArray trackSelectionArray) {
        String str;
        int i;
        MappingTrackSelector.MappedTrackInfo mappedTrackInfo2 = mappedTrackInfo;
        if (mappedTrackInfo2 == null) {
            LogUtil.d(TAG, "printTrackGroupInfo: mappedTrackInfo is null");
            return;
        }
        LogUtil.d(TAG, "printTrackGroupInfo: [");
        int rendererCount = mappedTrackInfo.getRendererCount();
        int i2 = 0;
        while (true) {
            str = "    Group:";
            if (i2 >= rendererCount) {
                break;
            }
            TrackGroupArray trackGroups = mappedTrackInfo2.getTrackGroups(i2);
            TrackSelection trackSelection = trackSelectionArray.get(i2);
            if (trackGroups.length > 0) {
                i = rendererCount;
                LogUtil.d(TAG, "  Renderer:" + i2 + " [");
                int i3 = 0;
                while (i3 < trackGroups.length) {
                    TrackGroup trackGroup = trackGroups.get(i3);
                    String adaptiveSupportString = getAdaptiveSupportString(trackGroup.length, mappedTrackInfo2.getAdaptiveSupport(i2, i3, false));
                    LogUtil.d(TAG, str + i3 + ", adaptive_supported=" + adaptiveSupportString + " [");
                    int i4 = 0;
                    while (i4 < trackGroup.length) {
                        String trackStatusString = getTrackStatusString(trackSelection, trackGroup, i4);
                        String formatSupportString = getFormatSupportString(mappedTrackInfo2.getTrackSupport(i2, i3, i4));
                        StringBuilder b = xr4.b("      ", trackStatusString, " Track:", i4, ", ");
                        b.append(Format.toLogString(trackGroup.getFormat(i4)));
                        b.append(", supported=");
                        b.append(formatSupportString);
                        LogUtil.d(TAG, b.toString());
                        i4++;
                        mappedTrackInfo2 = mappedTrackInfo;
                    }
                    LogUtil.d(TAG, "    ]");
                    i3++;
                    mappedTrackInfo2 = mappedTrackInfo;
                    trackGroups = trackGroups;
                    str = str;
                }
                if (trackSelection != null) {
                    for (int i5 = 0; i5 < trackSelection.length(); i5++) {
                        Metadata metadata = trackSelection.getFormat(i5).metadata;
                        if (metadata != null) {
                            LogUtil.d(TAG, "    Metadata [");
                            printMetadata(metadata, "      ");
                            LogUtil.d(TAG, "    ]");
                            break;
                        }
                    }
                }
                LogUtil.d(TAG, "  ]");
            } else {
                i = rendererCount;
            }
            i2++;
            mappedTrackInfo2 = mappedTrackInfo;
            rendererCount = i;
        }
        String str2 = str;
        TrackGroupArray unmappedTrackGroups = mappedTrackInfo.getUnmappedTrackGroups();
        if (unmappedTrackGroups.length > 0) {
            LogUtil.d(TAG, "  Renderer:None [");
            int i6 = 0;
            while (i6 < unmappedTrackGroups.length) {
                LogUtil.d(TAG, str2 + i6 + " [");
                TrackGroup trackGroup2 = unmappedTrackGroups.get(i6);
                for (int i7 = 0; i7 < trackGroup2.length; i7++) {
                    String trackStatusString2 = getTrackStatusString(false);
                    String formatSupportString2 = getFormatSupportString(0);
                    StringBuilder b2 = xr4.b("      ", trackStatusString2, " Track:", i7, ", ");
                    b2.append(Format.toLogString(trackGroup2.getFormat(i7)));
                    b2.append(", supported=");
                    b2.append(formatSupportString2);
                    LogUtil.d(TAG, b2.toString());
                }
                LogUtil.d(TAG, "    ]");
                i6++;
                str2 = str2;
            }
            LogUtil.d(TAG, "  ]");
        }
        LogUtil.d(TAG, "]");
    }

    public synchronized boolean checkSessionStateValid() {
        boolean z;
        if (this.isStarted) {
            if (this.mReportBuilder != null) {
                z = true;
            }
        }
        z = false;
        return z;
    }

    public synchronized Report endSession(boolean z, boolean z2, Map<String, List<String>> map, int i) {
        LogUtil.d(TAG, "endSession: checkState is " + checkSessionStateValid());
        if (!checkSessionStateValid()) {
            return null;
        }
        maybeAdvanceRebufferCount(this.rebuffering);
        Report build = this.mReportBuilder.setAliveDuration(SystemClock.elapsedRealtime() - this.startTimeMs).setMediaInfo(this.mMediaInfo).setRebufferCount(this.totalRebufferCount, this.totalRebufferTimeMs).setVideoFLR(getFrameLossRate(this.mExoPlayer.getVideoDecoderCounters())).setResponseHeaders(map).setResponseCode(i).build();
        if (!z) {
            reset();
        } else if (!z2) {
            this.isStarted = false;
        }
        return build;
    }

    public void formatMediaInfo(int i, Format format) {
        MediaInfo mediaInfo = this.mMediaInfo;
        if (mediaInfo != null && format != null) {
            if (i == 1) {
                mediaInfo.audioSampleRate = format.sampleRate;
                mediaInfo.audioMimeType = format.sampleMimeType;
            } else if (i == 2) {
                mediaInfo.width = format.width;
                mediaInfo.height = format.height;
                mediaInfo.videoMimeType = format.sampleMimeType;
                mediaInfo.videoFps = format.frameRate;
            }
        }
    }

    public MediaInfo getMediaInfo() {
        return this.mMediaInfo;
    }

    public long getNetSpeed(int i) {
        if (!checkSessionStateValid()) {
            return 0;
        }
        long totalRxBytes = NetSpeedUtil.getTotalRxBytes(i);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.lastTimeStamp;
        if (j <= 0) {
            return 0;
        }
        long j2 = ((totalRxBytes - this.lastTotalRxBytes) * 1000) / j;
        this.lastTimeStamp = elapsedRealtime;
        this.lastTotalRxBytes = totalRxBytes;
        return j2;
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
    public void onDecoderDisabled(AnalyticsListener.EventTime eventTime, int i, DecoderCounters decoderCounters) {
        LogUtil.d(TAG, "onDecoderDisabled: " + LogUtil.getDecoderCountersString(decoderCounters));
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
    public void onDecoderInitialized(AnalyticsListener.EventTime eventTime, int i, String str, long j) {
        LogUtil.d(TAG, "onDecoderInitialized: decoderName = " + str + " initializationDurationMs " + j);
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
    public void onDecoderInputFormatChanged(AnalyticsListener.EventTime eventTime, int i, Format format) {
        LogUtil.d(TAG, "onDecoderInputFormatChanged: " + Format.toLogString(format));
        if (checkSessionStateValid()) {
            formatMediaInfo(i, format);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
    public void onPlayerStateChanged(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        StringBuilder a2 = ddo.a("onPlayerStateChanged: playWhenReady = ", z, ", state = ");
        a2.append(LogUtil.getExoPlayerStateString(i));
        LogUtil.d(TAG, a2.toString());
        maybeUpdateRebufferInfo(z, i);
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
    public void onRenderedFirstFrame(AnalyticsListener.EventTime eventTime, @Nullable Surface surface) {
        LogUtil.d(TAG, "onRenderedFirstFrame: " + surface);
        maybeUpdateRenderedFirstFrame(eventTime.realtimeMs);
    }

    @Override // com.oplus.tbl.exoplayer2.analytics.AnalyticsListener
    public void onTracksChanged(AnalyticsListener.EventTime eventTime, TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        MediaInfo mediaInfo;
        if (checkSessionStateValid() && trackGroupArray != this.lastSeenTrackGroupArray) {
            MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = this.trackSelector.getCurrentMappedTrackInfo();
            if (!(currentMappedTrackInfo == null || (mediaInfo = this.mMediaInfo) == null)) {
                mediaInfo.videoRendererSupport = getTrackTypeRendererSupport(currentMappedTrackInfo, 2);
                this.mMediaInfo.audioRendererSupport = getTrackTypeRendererSupport(currentMappedTrackInfo, 1);
            }
            this.lastSeenTrackGroupArray = trackGroupArray;
            printTrackGroupInfo(currentMappedTrackInfo, trackSelectionArray);
        }
    }

    public synchronized void reset() {
        this.totalRebufferTimeMs = 0;
        this.totalRebufferCount = 0;
        this.rebuffering = false;
        this.alreadyPreCacheBytes = 0;
        this.mReportBuilder = null;
        this.mMediaUrl = null;
        this.mMediaInfo = null;
        this.startTimeMs = 0;
        this.firstRenderTimeMs = 0;
        this.hasRenderFirstFrame = false;
        this.isStarted = false;
        this.lastTimeStamp = 0;
        this.lastTotalRxBytes = 0;
        this.audioRendererHasFailed = false;
        this.videoRendererHasFailed = false;
    }

    public synchronized void startSession(MediaUrl mediaUrl) {
        LogUtil.d(TAG, "startSession: checkSessionStateValid is " + checkSessionStateValid());
        if (!checkSessionStateValid() && mediaUrl != null) {
            reset();
            MediaUrl mediaUrl2 = (MediaUrl) Util.castNonNull(mediaUrl);
            this.mMediaUrl = mediaUrl2;
            this.mMediaInfo = new MediaInfo(mediaUrl2.getUri().toString(), this.mMediaUrl.inferContentType());
            this.mReportBuilder = new Report.Builder();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.startTimeMs = elapsedRealtime;
            this.lastTimeStamp = elapsedRealtime;
            this.lastTotalRxBytes = NetSpeedUtil.getTotalRxBytes(Process.myUid());
            this.isStarted = true;
        }
    }

    public synchronized void updateCurrentEventInfo(int i, long j, long j2) {
        if (checkSessionStateValid()) {
            this.mReportBuilder.setCurrentPlaybackState(i).setCurrentPlaybackPositionMs(j).setTotalBufferedDurationMs(j2);
        }
    }

    public synchronized void updateFirstReadingFromCache(boolean z) {
        if (checkSessionStateValid()) {
            this.mReportBuilder.setFirstReadingFromCache(z);
        }
    }

    public synchronized void updatePlaybackErrorInfo(int i, Renderer[] rendererArr, ExoPlaybackException exoPlaybackException) {
        if (checkSessionStateValid()) {
            String str = "None";
            if (exoPlaybackException.type == 1) {
                int i2 = exoPlaybackException.rendererIndex;
                Renderer renderer = null;
                if (rendererArr != null && i2 >= 0 && i2 < rendererArr.length) {
                    renderer = rendererArr[i2];
                }
                if (renderer != null) {
                    if (renderer instanceof TBLMediaCodecVideoRenderer) {
                        str = MediaInfo.RENDERER_TYPE_MC_VIDEO;
                        this.videoRendererHasFailed = true;
                    } else if (renderer instanceof MediaCodecAudioRenderer) {
                        str = MediaInfo.RENDERER_TYPE_MC_AUDIO;
                        this.audioRendererHasFailed = true;
                    } else {
                        str = renderer instanceof TextRenderer ? MediaInfo.RENDERER_TYPE_TEXT : renderer instanceof MetadataRenderer ? MediaInfo.RENDERER_TYPE_METADATA : MediaInfo.RENDERER_TYPE_UNKNOWN;
                    }
                }
            }
            this.mReportBuilder.setErrorCode(i).setException(exoPlaybackException).setErrorRenderer(str);
        }
    }

    private static String getTrackStatusString(@Nullable TrackSelection trackSelection, TrackGroup trackGroup, int i) {
        return getTrackStatusString((trackSelection == null || trackSelection.getTrackGroup() != trackGroup || trackSelection.indexOf(i) == -1) ? false : true);
    }
}
