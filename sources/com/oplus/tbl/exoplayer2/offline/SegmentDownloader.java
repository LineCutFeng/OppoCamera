package com.oplus.tbl.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.oplus.tbl.exoplayer2.MediaItem;
import com.oplus.tbl.exoplayer2.offline.Downloader;
import com.oplus.tbl.exoplayer2.offline.FilterableManifest;
import com.oplus.tbl.exoplayer2.upstream.DataSource;
import com.oplus.tbl.exoplayer2.upstream.DataSpec;
import com.oplus.tbl.exoplayer2.upstream.ParsingLoadable;
import com.oplus.tbl.exoplayer2.upstream.cache.Cache;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSource;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheKeyFactory;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheWriter;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.PriorityTaskManager;
import com.oplus.tbl.exoplayer2.util.RunnableFutureTask;
import com.oplus.tbl.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public abstract class SegmentDownloader<M extends FilterableManifest<M>> implements Downloader {
    private static final int BUFFER_SIZE_BYTES = 131072;
    private static final long MAX_MERGED_SEGMENT_START_TIME_DIFF_US = 20000000;
    private final ArrayList<RunnableFutureTask<?, ?>> activeRunnables = new ArrayList<>();
    private final Cache cache;
    private final CacheDataSource.Factory cacheDataSourceFactory;
    private final CacheKeyFactory cacheKeyFactory;
    private final Executor executor;
    private volatile boolean isCanceled;
    private final DataSpec manifestDataSpec;
    private final ParsingLoadable.Parser<M> manifestParser;
    @Nullable
    private final PriorityTaskManager priorityTaskManager;
    private final ArrayList<StreamKey> streamKeys;

    /* loaded from: classes11.dex */
    public static final class ProgressNotifier implements CacheWriter.ProgressListener {
        private long bytesDownloaded;
        private final long contentLength;
        private final Downloader.ProgressListener progressListener;
        private int segmentsDownloaded;
        private final int totalSegments;

        public ProgressNotifier(Downloader.ProgressListener progressListener, long j, int i, long j2, int i2) {
            this.progressListener = progressListener;
            this.contentLength = j;
            this.totalSegments = i;
            this.bytesDownloaded = j2;
            this.segmentsDownloaded = i2;
        }

        private float getPercentDownloaded() {
            float f;
            float f2;
            long j = this.contentLength;
            if (j == -1 || j == 0) {
                int i = this.totalSegments;
                if (i == 0) {
                    return -1.0f;
                }
                f = ((float) this.segmentsDownloaded) * 100.0f;
                f2 = (float) i;
            } else {
                f = ((float) this.bytesDownloaded) * 100.0f;
                f2 = (float) j;
            }
            return f / f2;
        }

        @Override // com.oplus.tbl.exoplayer2.upstream.cache.CacheWriter.ProgressListener
        public void onProgress(long j, long j2, long j3) {
            long j4 = this.bytesDownloaded + j3;
            this.bytesDownloaded = j4;
            this.progressListener.onProgress(this.contentLength, j4, getPercentDownloaded());
        }

        public void onSegmentDownloaded() {
            this.segmentsDownloaded++;
            this.progressListener.onProgress(this.contentLength, this.bytesDownloaded, getPercentDownloaded());
        }
    }

    /* loaded from: classes11.dex */
    public static class Segment implements Comparable<Segment> {
        public final DataSpec dataSpec;
        public final long startTimeUs;

        public Segment(long j, DataSpec dataSpec) {
            this.startTimeUs = j;
            this.dataSpec = dataSpec;
        }

        public int compareTo(Segment segment) {
            return Util.compareLong(this.startTimeUs, segment.startTimeUs);
        }
    }

    /* loaded from: classes11.dex */
    public static final class SegmentDownloadRunnable extends RunnableFutureTask<Void, IOException> {
        private final CacheWriter cacheWriter;
        public final CacheDataSource dataSource;
        @Nullable
        private final ProgressNotifier progressNotifier;
        public final Segment segment;
        public final byte[] temporaryBuffer;

        public SegmentDownloadRunnable(Segment segment, CacheDataSource cacheDataSource, @Nullable ProgressNotifier progressNotifier, byte[] bArr) {
            this.segment = segment;
            this.dataSource = cacheDataSource;
            this.progressNotifier = progressNotifier;
            this.temporaryBuffer = bArr;
            this.cacheWriter = new CacheWriter(cacheDataSource, segment.dataSpec, false, bArr, progressNotifier);
        }

        @Override // com.oplus.tbl.exoplayer2.util.RunnableFutureTask
        public void cancelWork() {
            this.cacheWriter.cancel();
        }

        @Override // com.oplus.tbl.exoplayer2.util.RunnableFutureTask
        public Void doWork() {
            this.cacheWriter.cache();
            ProgressNotifier progressNotifier = this.progressNotifier;
            if (progressNotifier == null) {
                return null;
            }
            progressNotifier.onSegmentDownloaded();
            return null;
        }
    }

    public SegmentDownloader(MediaItem mediaItem, ParsingLoadable.Parser<M> parser, CacheDataSource.Factory factory, Executor executor) {
        Assertions.checkNotNull(mediaItem.playbackProperties);
        this.manifestDataSpec = getCompressibleDataSpec(mediaItem.playbackProperties.uri);
        this.manifestParser = parser;
        this.streamKeys = new ArrayList<>(mediaItem.playbackProperties.streamKeys);
        this.cacheDataSourceFactory = factory;
        this.executor = executor;
        this.cache = (Cache) Assertions.checkNotNull(factory.getCache());
        this.cacheKeyFactory = factory.getCacheKeyFactory();
        this.priorityTaskManager = factory.getUpstreamPriorityTaskManager();
    }

    private <T> void addActiveRunnable(RunnableFutureTask<T, ?> runnableFutureTask) {
        synchronized (this.activeRunnables) {
            if (!this.isCanceled) {
                this.activeRunnables.add(runnableFutureTask);
            } else {
                throw new InterruptedException();
            }
        }
    }

    private static boolean canMergeSegments(DataSpec dataSpec, DataSpec dataSpec2) {
        if (dataSpec.uri.equals(dataSpec2.uri)) {
            long j = dataSpec.length;
            if (j != -1 && dataSpec.position + j == dataSpec2.position && Util.areEqual(dataSpec.key, dataSpec2.key) && dataSpec.flags == dataSpec2.flags && dataSpec.httpMethod == dataSpec2.httpMethod && dataSpec.httpRequestHeaders.equals(dataSpec2.httpRequestHeaders)) {
                return true;
            }
        }
        return false;
    }

    public static DataSpec getCompressibleDataSpec(Uri uri) {
        return new DataSpec.Builder().setUri(uri).setFlags(1).build();
    }

    private static void mergeSegments(List<Segment> list, CacheKeyFactory cacheKeyFactory) {
        Segment segment;
        HashMap hashMap = new HashMap();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Segment segment2 = list.get(i2);
            String buildCacheKey = cacheKeyFactory.buildCacheKey(segment2.dataSpec);
            Integer num = (Integer) hashMap.get(buildCacheKey);
            if (num == null) {
                segment = null;
            } else {
                segment = list.get(num.intValue());
            }
            if (segment == null || segment2.startTimeUs > segment.startTimeUs + MAX_MERGED_SEGMENT_START_TIME_DIFF_US || !canMergeSegments(segment.dataSpec, segment2.dataSpec)) {
                hashMap.put(buildCacheKey, Integer.valueOf(i));
                list.set(i, segment2);
                i++;
            } else {
                long j = segment2.dataSpec.length;
                long j2 = -1;
                if (j != -1) {
                    j2 = segment.dataSpec.length + j;
                }
                list.set(((Integer) Assertions.checkNotNull(num)).intValue(), new Segment(segment.startTimeUs, segment.dataSpec.subrange(0, j2)));
            }
        }
        Util.removeRange(list, i, list.size());
    }

    private void removeActiveRunnable(RunnableFutureTask<?, ?> runnableFutureTask) {
        synchronized (this.activeRunnables) {
            this.activeRunnables.remove(runnableFutureTask);
        }
    }

    @Override // com.oplus.tbl.exoplayer2.offline.Downloader
    public void cancel() {
        synchronized (this.activeRunnables) {
            this.isCanceled = true;
            for (int i = 0; i < this.activeRunnables.size(); i++) {
                this.activeRunnables.get(i).cancel(true);
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:97:0x0017 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.oplus.tbl.exoplayer2.offline.SegmentDownloader] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01a6 A[LOOP:4: B:81:0x019e->B:83:0x01a6, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01bf A[LOOP:5: B:85:0x01bd->B:86:0x01bf, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01d4  */
    @Override // com.oplus.tbl.exoplayer2.offline.Downloader
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void download(@androidx.annotation.Nullable com.oplus.tbl.exoplayer2.offline.Downloader.ProgressListener r26) {
        /*
        // Method dump skipped, instructions count: 474
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbl.exoplayer2.offline.SegmentDownloader.download(com.oplus.tbl.exoplayer2.offline.Downloader$ProgressListener):void");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:22|36|23|(2:26|(2:28|44)(3:42|30|31))(2:25|45)|29) */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0040, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0042, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0043, code lost:
        r0 = (java.lang.Throwable) com.oplus.tbl.exoplayer2.util.Assertions.checkNotNull(r4.getCause());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004f, code lost:
        if ((r0 instanceof com.oplus.tbl.exoplayer2.util.PriorityTaskManager.PriorityTooLowException) == false) goto L_0x0052;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0054, code lost:
        if ((r0 instanceof java.io.IOException) == false) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0056, code lost:
        com.oplus.tbl.exoplayer2.util.Util.sneakyThrow(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0062, code lost:
        throw ((java.io.IOException) r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0063, code lost:
        r3.blockUntilFinished();
        r2.removeActiveRunnable((com.oplus.tbl.exoplayer2.util.RunnableFutureTask<?, ?>) r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0069, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T> T execute(com.oplus.tbl.exoplayer2.util.RunnableFutureTask<T, ?> r3, boolean r4) {
        /*
            r2 = this;
            if (r4 == 0) goto L_0x0020
            r3.run()
            java.lang.Object r2 = r3.get()     // Catch: ExecutionException -> 0x000a
            return r2
        L_0x000a:
            r4 = move-exception
            java.lang.Throwable r0 = r4.getCause()
            java.lang.Object r0 = com.oplus.tbl.exoplayer2.util.Assertions.checkNotNull(r0)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            boolean r1 = r0 instanceof java.io.IOException
            if (r1 != 0) goto L_0x001d
            com.oplus.tbl.exoplayer2.util.Util.sneakyThrow(r4)
            goto L_0x0020
        L_0x001d:
            java.io.IOException r0 = (java.io.IOException) r0
            throw r0
        L_0x0020:
            boolean r4 = r2.isCanceled
            if (r4 != 0) goto L_0x006a
            com.oplus.tbl.exoplayer2.util.PriorityTaskManager r4 = r2.priorityTaskManager
            if (r4 == 0) goto L_0x002d
            r0 = -1000(0xfffffffffffffc18, float:NaN)
            r4.proceed(r0)
        L_0x002d:
            r2.addActiveRunnable(r3)
            java.util.concurrent.Executor r4 = r2.executor
            r4.execute(r3)
            java.lang.Object r4 = r3.get()     // Catch: ExecutionException -> 0x0042, all -> 0x0040
            r3.blockUntilFinished()
            r2.removeActiveRunnable(r3)
            return r4
        L_0x0040:
            r4 = move-exception
            goto L_0x0063
        L_0x0042:
            r4 = move-exception
            java.lang.Throwable r0 = r4.getCause()     // Catch: all -> 0x0040
            java.lang.Object r0 = com.oplus.tbl.exoplayer2.util.Assertions.checkNotNull(r0)     // Catch: all -> 0x0040
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch: all -> 0x0040
            boolean r1 = r0 instanceof com.oplus.tbl.exoplayer2.util.PriorityTaskManager.PriorityTooLowException     // Catch: all -> 0x0040
            if (r1 == 0) goto L_0x0052
            goto L_0x0059
        L_0x0052:
            boolean r1 = r0 instanceof java.io.IOException     // Catch: all -> 0x0040
            if (r1 != 0) goto L_0x0060
            com.oplus.tbl.exoplayer2.util.Util.sneakyThrow(r4)     // Catch: all -> 0x0040
        L_0x0059:
            r3.blockUntilFinished()
            r2.removeActiveRunnable(r3)
            goto L_0x0020
        L_0x0060:
            java.io.IOException r0 = (java.io.IOException) r0     // Catch: all -> 0x0040
            throw r0     // Catch: all -> 0x0040
        L_0x0063:
            r3.blockUntilFinished()
            r2.removeActiveRunnable(r3)
            throw r4
        L_0x006a:
            java.lang.InterruptedException r2 = new java.lang.InterruptedException
            r2.<init>()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbl.exoplayer2.offline.SegmentDownloader.execute(com.oplus.tbl.exoplayer2.util.RunnableFutureTask, boolean):java.lang.Object");
    }

    public final M getManifest(final DataSource dataSource, final DataSpec dataSpec, boolean z) {
        return (M) ((FilterableManifest) execute(new RunnableFutureTask<M, IOException>() { // from class: com.oplus.tbl.exoplayer2.offline.SegmentDownloader.1
            @Override // com.oplus.tbl.exoplayer2.util.RunnableFutureTask
            public M doWork() {
                return (M) ((FilterableManifest) ParsingLoadable.load(dataSource, SegmentDownloader.this.manifestParser, dataSpec, 4));
            }
        }, z));
    }

    public abstract List<Segment> getSegments(DataSource dataSource, M m, boolean z);

    @Override // com.oplus.tbl.exoplayer2.offline.Downloader
    public final void remove() {
        try {
            CacheDataSource createDataSourceForRemovingDownload = this.cacheDataSourceFactory.createDataSourceForRemovingDownload();
            try {
                List<Segment> segments = getSegments(createDataSourceForRemovingDownload, getManifest(createDataSourceForRemovingDownload, this.manifestDataSpec, true), true);
                for (int i = 0; i < segments.size(); i++) {
                    this.cache.removeResource(this.cacheKeyFactory.buildCacheKey(segments.get(i).dataSpec));
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception unused2) {
            }
        } finally {
            this.cache.removeResource(this.cacheKeyFactory.buildCacheKey(this.manifestDataSpec));
        }
    }

    private void removeActiveRunnable(int i) {
        synchronized (this.activeRunnables) {
            this.activeRunnables.remove(i);
        }
    }
}
