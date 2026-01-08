package com.oplus.tblplayer.managers;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.bic;
import com.oplus.tbl.exoplayer2.C;
import com.oplus.tbl.exoplayer2.MediaItem;
import com.oplus.tbl.exoplayer2.ext.okhttp.OkHttpDataSource;
import com.oplus.tbl.exoplayer2.source.ClippingMediaSource;
import com.oplus.tbl.exoplayer2.source.LoopingMediaSource;
import com.oplus.tbl.exoplayer2.source.MediaSource;
import com.oplus.tbl.exoplayer2.source.MediaSourceFactory;
import com.oplus.tbl.exoplayer2.source.ProgressiveMediaSource;
import com.oplus.tbl.exoplayer2.source.dash.DashMediaSource;
import com.oplus.tbl.exoplayer2.source.hls.HlsMediaSource;
import com.oplus.tbl.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.oplus.tbl.exoplayer2.upstream.DataSource;
import com.oplus.tbl.exoplayer2.upstream.DefaultDataSourceFactory;
import com.oplus.tbl.exoplayer2.upstream.DefaultHttpDataSource;
import com.oplus.tbl.exoplayer2.upstream.FileDataSource;
import com.oplus.tbl.exoplayer2.upstream.HttpDataSource;
import com.oplus.tbl.exoplayer2.upstream.TransferListener;
import com.oplus.tbl.exoplayer2.upstream.cache.Cache;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSink;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSource;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tblplayer.config.Globals;
import com.oplus.tblplayer.extractor.TBLExtractorsFactory;
import com.oplus.tblplayer.misc.MediaUrl;
import com.oplus.tblplayer.upstream.TBLOkHttpDataSourceFactory;
import com.oplus.tblplayer.utils.FormatUtil;
import com.oplus.tblplayer.utils.LogUtil;
import okhttp3.CacheControl;
import okhttp3.Call;

/* loaded from: classes10.dex */
public class TBLSourceManager {
    private static final String TAG = "TBLSourceManager";

    public static DataSource.Factory buildCacheDataSourceFactory(DataSource.Factory factory, Cache cache) {
        return buildCacheDataSourceFactory(factory, cache, null);
    }

    private static MediaSource buildDashMediaSource(@NonNull DataSource.Factory factory, @NonNull MediaItem mediaItem) {
        try {
            return ((MediaSourceFactory) DashMediaSource.Factory.class.asSubclass(MediaSourceFactory.class).getConstructor(DataSource.Factory.class).newInstance(factory)).createMediaSource(mediaItem);
        } catch (Exception unused) {
            return null;
        }
    }

    private static MediaSource buildHlsMediaSource(@NonNull DataSource.Factory factory, @NonNull MediaItem mediaItem) {
        try {
            return ((MediaSourceFactory) HlsMediaSource.Factory.class.asSubclass(MediaSourceFactory.class).getConstructor(DataSource.Factory.class).newInstance(factory)).createMediaSource(mediaItem);
        } catch (Exception unused) {
            return null;
        }
    }

    public static HttpDataSource.Factory buildHttpDataSourceFactory(String str) {
        return buildHttpDataSourceFactory(str, null);
    }

    public static MediaSource buildMediaSource(@NonNull DataSource.Factory factory, @NonNull MediaUrl mediaUrl, int i, int i2, boolean z) {
        int inferContentType = mediaUrl.inferContentType();
        LogUtil.d(TAG, "buildMediaSource: Url infer content type is " + inferContentType);
        MediaItem build = new MediaItem.Builder().setUri(mediaUrl.getUri()).setCustomCacheKey(mediaUrl.getCustomCacheKey()).build();
        switch (inferContentType) {
            case 0:
                return (MediaSource) Assertions.checkNotNull(buildDashMediaSource(factory, build), "No suitable media source found for dash content type.");
            case 1:
                return (MediaSource) Assertions.checkNotNull(buildSsMediaSource(factory, build), "No suitable media source found for smoothstreaming content type.");
            case 2:
                return (MediaSource) Assertions.checkNotNull(buildHlsMediaSource(factory, build), "No suitable media source found for hls content type.");
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return (MediaSource) Assertions.checkNotNull(buildProgressiveMediaSource(factory, build, mediaUrl, i, i2, z), "No suitable media source found for progressive content type.");
            default:
                throw new UnsupportedOperationException(bic.a("Unsupported type: ", inferContentType));
        }
    }

    public static HttpDataSource.Factory buildOkHttpDataSourceFactory(String str, Call.Factory factory, CacheControl cacheControl) {
        return buildOkHttpDataSourceFactory(str, factory, cacheControl, null);
    }

    private static TBLExtractorsFactory buildProgressiveExtractorsFactory(@NonNull MediaUrl mediaUrl, int i, boolean z) {
        if (!mediaUrl.isLocalFileUri() || i != 0 || !FormatUtil.isFfmpegNativeLibraryAvailable()) {
            return new TBLExtractorsFactory(i, Globals.isBinauralCaptureVideoEnabled(), z);
        }
        return new TBLExtractorsFactory(3, Globals.isBinauralCaptureVideoEnabled(), z);
    }

    private static MediaSource buildProgressiveMediaSource(@NonNull DataSource.Factory factory, @NonNull MediaItem mediaItem, @NonNull MediaUrl mediaUrl, int i, int i2, boolean z) {
        int i3;
        TBLExtractorsFactory buildProgressiveExtractorsFactory = buildProgressiveExtractorsFactory(mediaUrl, i, z);
        buildProgressiveExtractorsFactory.setTsExtractorFlags(8);
        buildProgressiveExtractorsFactory.setTsExtractorTimestampSearchBytes(i2);
        if (mediaUrl.isHttpLiveFlv()) {
            buildProgressiveExtractorsFactory.setFlvExtractorFlags(1);
            i3 = 102400;
        } else {
            i3 = 1048576;
        }
        return maybeLoopingMediaSource(mediaUrl, maybeClipMediaSource(mediaUrl, new ProgressiveMediaSource.Factory(factory, buildProgressiveExtractorsFactory).setContinueLoadingCheckIntervalBytes(i3).createMediaSource(mediaItem)));
    }

    public static CacheDataSource.Factory buildReadOnlyCacheDataSource(DefaultDataSourceFactory defaultDataSourceFactory, Cache cache) {
        return new CacheDataSource.Factory().setCache(cache).setUpstreamDataSourceFactory(defaultDataSourceFactory).setCacheReadDataSourceFactory(new FileDataSource.Factory()).setCacheWriteDataSinkFactory(null).setFlags(2).setEventListener(null);
    }

    private static MediaSource buildSsMediaSource(@NonNull DataSource.Factory factory, @NonNull MediaItem mediaItem) {
        try {
            return ((MediaSourceFactory) SsMediaSource.Factory.class.asSubclass(MediaSourceFactory.class).getConstructor(DataSource.Factory.class).newInstance(factory)).createMediaSource(mediaItem);
        } catch (Exception unused) {
            return null;
        }
    }

    public static HttpDataSource.Factory buildTBLOkHttpDataSourceFactory(String str, Call.Factory factory, CacheControl cacheControl, TransferListener transferListener, boolean z, boolean z2, Cache cache) {
        return new TBLOkHttpDataSourceFactory(factory, str, transferListener, cacheControl, z, z2, cache);
    }

    private static MediaSource maybeClipMediaSource(@NonNull MediaUrl mediaUrl, MediaSource mediaSource) {
        if (mediaUrl.getClipStartPositionMs() == 0 && mediaUrl.getClipEndPositionMs() == Long.MIN_VALUE) {
            return mediaSource;
        }
        return new ClippingMediaSource(mediaSource, C.msToUs(mediaUrl.getClipStartPositionMs()), C.msToUs(mediaUrl.getClipEndPositionMs()));
    }

    private static MediaSource maybeLoopingMediaSource(@NonNull MediaUrl mediaUrl, MediaSource mediaSource) {
        if (mediaUrl.getLoopCount() <= 0) {
            return mediaSource;
        }
        return new LoopingMediaSource(mediaSource, mediaUrl.getLoopCount());
    }

    public static boolean shouldRequirePreCache(MediaUrl mediaUrl) {
        switch (mediaUrl.inferContentType()) {
            case 0:
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return false;
            case 3:
            default:
                return true;
        }
    }

    public static DataSource.Factory buildCacheDataSourceFactory(DataSource.Factory factory, Cache cache, CacheDataSource.EventListener eventListener) {
        return new CacheDataSource.Factory().setCache(cache).setUpstreamDataSourceFactory(factory).setCacheReadDataSourceFactory(new FileDataSource.Factory()).setCacheWriteDataSinkFactory(new CacheDataSink.Factory().setCache(cache).setFragmentSize(Globals.getMaxCacheFileSize())).setFlags(2).setEventListener(eventListener);
    }

    public static HttpDataSource.Factory buildHttpDataSourceFactory(String str, TransferListener transferListener) {
        return new DefaultHttpDataSource.Factory().setUserAgent(str).setTransferListener(transferListener);
    }

    public static HttpDataSource.Factory buildOkHttpDataSourceFactory(String str, Call.Factory factory, CacheControl cacheControl, TransferListener transferListener) {
        return new OkHttpDataSource.Factory(factory).setUserAgent(str).setTransferListener(transferListener).setCacheControl(cacheControl);
    }
}
