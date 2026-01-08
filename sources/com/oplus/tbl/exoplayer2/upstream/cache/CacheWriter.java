package com.oplus.tbl.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.oplus.tbl.exoplayer2.upstream.DataSpec;
import java.io.InterruptedIOException;

/* loaded from: classes5.dex */
public final class CacheWriter {
    public static final int DEFAULT_BUFFER_SIZE_BYTES = 131072;
    private final boolean allowShortContent;
    private long bytesCached;
    private final Cache cache;
    private final String cacheKey;
    private final CacheDataSource dataSource;
    private final DataSpec dataSpec;
    private long endPosition;
    private boolean initialized;
    private volatile boolean isCanceled;
    private long nextPosition;
    @Nullable
    private final ProgressListener progressListener;
    private final byte[] temporaryBuffer;

    /* loaded from: classes5.dex */
    public interface ProgressListener {
        void onProgress(long j, long j2, long j3);
    }

    public CacheWriter(CacheDataSource cacheDataSource, DataSpec dataSpec, boolean z, @Nullable byte[] bArr, @Nullable ProgressListener progressListener) {
        this.dataSource = cacheDataSource;
        this.cache = cacheDataSource.getCache();
        this.dataSpec = dataSpec;
        this.allowShortContent = z;
        this.temporaryBuffer = bArr == null ? new byte[131072] : bArr;
        this.progressListener = progressListener;
        this.cacheKey = cacheDataSource.getCacheKeyFactory().buildCacheKey(dataSpec);
        this.nextPosition = dataSpec.position;
    }

    private long getLength() {
        long j = this.endPosition;
        if (j == -1) {
            return -1;
        }
        return j - this.dataSpec.position;
    }

    private void onNewBytesCached(long j) {
        this.bytesCached += j;
        ProgressListener progressListener = this.progressListener;
        if (progressListener != null) {
            progressListener.onProgress(getLength(), this.bytesCached, j);
        }
    }

    private void onRequestEndPosition(long j) {
        if (this.endPosition != j) {
            this.endPosition = j;
            ProgressListener progressListener = this.progressListener;
            if (progressListener != null) {
                progressListener.onProgress(getLength(), this.bytesCached, 0);
            }
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x004b A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:10:0x0018, B:13:0x0034, B:16:0x003a, B:18:0x0040, B:19:0x0046, B:22:0x004b, B:26:0x006c, B:30:0x0075, B:32:0x0083, B:34:0x008b), top: B:39:0x0016, inners: #1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0075 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:10:0x0018, B:13:0x0034, B:16:0x003a, B:18:0x0040, B:19:0x0046, B:22:0x004b, B:26:0x006c, B:30:0x0075, B:32:0x0083, B:34:0x008b), top: B:39:0x0016, inners: #1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x008b A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:10:0x0018, B:13:0x0034, B:16:0x003a, B:18:0x0040, B:19:0x0046, B:22:0x004b, B:26:0x006c, B:30:0x0075, B:32:0x0083, B:34:0x008b), top: B:39:0x0016, inners: #1 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private long readBlockToCache(long r7, long r9) {
        /*
            r6 = this;
            long r0 = r7 + r9
            long r2 = r6.endPosition
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 == 0) goto L_0x0013
            int r0 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x0011
            goto L_0x0013
        L_0x0011:
            r0 = r2
            goto L_0x0014
        L_0x0013:
            r0 = r1
        L_0x0014:
            int r5 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x0047
            com.oplus.tbl.exoplayer2.upstream.DataSpec r5 = r6.dataSpec     // Catch: IOException -> 0x0033, all -> 0x0031
            com.oplus.tbl.exoplayer2.upstream.DataSpec$Builder r5 = r5.buildUpon()     // Catch: IOException -> 0x0033, all -> 0x0031
            com.oplus.tbl.exoplayer2.upstream.DataSpec$Builder r5 = r5.setPosition(r7)     // Catch: IOException -> 0x0033, all -> 0x0031
            com.oplus.tbl.exoplayer2.upstream.DataSpec$Builder r9 = r5.setLength(r9)     // Catch: IOException -> 0x0033, all -> 0x0031
            com.oplus.tbl.exoplayer2.upstream.DataSpec r9 = r9.build()     // Catch: IOException -> 0x0033, all -> 0x0031
            com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSource r10 = r6.dataSource     // Catch: IOException -> 0x0033, all -> 0x0031
            long r9 = r10.open(r9)     // Catch: IOException -> 0x0033, all -> 0x0031
            goto L_0x0049
        L_0x0031:
            r7 = move-exception
            goto L_0x0091
        L_0x0033:
            r9 = move-exception
            boolean r10 = r6.allowShortContent     // Catch: all -> 0x0031
            if (r10 == 0) goto L_0x0046
            if (r0 == 0) goto L_0x0046
            boolean r10 = com.oplus.tbl.exoplayer2.upstream.DataSourceException.isCausedByPositionOutOfRange(r9)     // Catch: all -> 0x0031
            if (r10 == 0) goto L_0x0046
            com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSource r9 = r6.dataSource     // Catch: all -> 0x0031
            com.oplus.tbl.exoplayer2.util.Util.closeQuietly(r9)     // Catch: all -> 0x0031
            goto L_0x0047
        L_0x0046:
            throw r9     // Catch: all -> 0x0031
        L_0x0047:
            r1 = r2
            r9 = r3
        L_0x0049:
            if (r1 != 0) goto L_0x0066
            r6.throwIfCanceled()     // Catch: all -> 0x0031
            com.oplus.tbl.exoplayer2.upstream.DataSpec r9 = r6.dataSpec     // Catch: all -> 0x0031
            com.oplus.tbl.exoplayer2.upstream.DataSpec$Builder r9 = r9.buildUpon()     // Catch: all -> 0x0031
            com.oplus.tbl.exoplayer2.upstream.DataSpec$Builder r9 = r9.setPosition(r7)     // Catch: all -> 0x0031
            com.oplus.tbl.exoplayer2.upstream.DataSpec$Builder r9 = r9.setLength(r3)     // Catch: all -> 0x0031
            com.oplus.tbl.exoplayer2.upstream.DataSpec r9 = r9.build()     // Catch: all -> 0x0031
            com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSource r10 = r6.dataSource     // Catch: all -> 0x0031
            long r9 = r10.open(r9)     // Catch: all -> 0x0031
        L_0x0066:
            if (r0 == 0) goto L_0x0070
            int r1 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x0070
            long r9 = r9 + r7
            r6.onRequestEndPosition(r9)     // Catch: all -> 0x0031
        L_0x0070:
            r9 = r2
            r10 = r9
        L_0x0072:
            r1 = -1
            if (r9 == r1) goto L_0x0089
            r6.throwIfCanceled()     // Catch: all -> 0x0031
            com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSource r9 = r6.dataSource     // Catch: all -> 0x0031
            byte[] r3 = r6.temporaryBuffer     // Catch: all -> 0x0031
            int r4 = r3.length     // Catch: all -> 0x0031
            int r9 = r9.read(r3, r2, r4)     // Catch: all -> 0x0031
            if (r9 == r1) goto L_0x0072
            long r3 = (long) r9     // Catch: all -> 0x0031
            r6.onNewBytesCached(r3)     // Catch: all -> 0x0031
            int r10 = r10 + r9
            goto L_0x0072
        L_0x0089:
            if (r0 == 0) goto L_0x0097
            long r0 = (long) r10     // Catch: all -> 0x0031
            long r7 = r7 + r0
            r6.onRequestEndPosition(r7)     // Catch: all -> 0x0031
            goto L_0x0097
        L_0x0091:
            com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSource r6 = r6.dataSource
            com.oplus.tbl.exoplayer2.util.Util.closeQuietly(r6)
            throw r7
        L_0x0097:
            long r7 = (long) r10
            com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSource r6 = r6.dataSource
            com.oplus.tbl.exoplayer2.util.Util.closeQuietly(r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbl.exoplayer2.upstream.cache.CacheWriter.readBlockToCache(long, long):long");
    }

    private void throwIfCanceled() {
        if (this.isCanceled) {
            throw new InterruptedIOException();
        }
    }

    @WorkerThread
    public void cache() {
        long j;
        throwIfCanceled();
        if (!this.initialized) {
            DataSpec dataSpec = this.dataSpec;
            long j2 = dataSpec.length;
            if (j2 != -1) {
                this.endPosition = dataSpec.position + j2;
            } else {
                long contentLength = ContentMetadata.getContentLength(this.cache.getContentMetadata(this.cacheKey));
                if (contentLength == -1) {
                    contentLength = -1;
                }
                this.endPosition = contentLength;
            }
            Cache cache = this.cache;
            String str = this.cacheKey;
            DataSpec dataSpec2 = this.dataSpec;
            this.bytesCached = cache.getCachedBytes(str, dataSpec2.position, dataSpec2.length);
            ProgressListener progressListener = this.progressListener;
            if (progressListener != null) {
                progressListener.onProgress(getLength(), this.bytesCached, 0);
            }
            this.initialized = true;
        }
        while (true) {
            long j3 = this.endPosition;
            if (j3 == -1 || this.nextPosition < j3) {
                throwIfCanceled();
                long j4 = this.endPosition;
                if (j4 == -1) {
                    j = Long.MAX_VALUE;
                } else {
                    j = j4 - this.nextPosition;
                }
                long cachedLength = this.cache.getCachedLength(this.cacheKey, this.nextPosition, j);
                if (cachedLength > 0) {
                    this.nextPosition += cachedLength;
                } else {
                    long j5 = -cachedLength;
                    if (j5 == Long.MAX_VALUE) {
                        j5 = -1;
                    }
                    long j6 = this.nextPosition;
                    this.nextPosition = j6 + readBlockToCache(j6, j5);
                }
            } else {
                return;
            }
        }
    }

    public void cancel() {
        this.isCanceled = true;
    }
}
