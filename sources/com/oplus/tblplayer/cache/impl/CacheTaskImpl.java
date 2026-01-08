package com.oplus.tblplayer.cache.impl;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.q2i;
import com.oplus.tbl.exoplayer2.upstream.DataSpec;
import com.oplus.tbl.exoplayer2.upstream.cache.Cache;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSource;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheWriter;
import com.oplus.tbl.exoplayer2.util.PriorityTaskManager;
import com.oplus.tbl.exoplayer2.util.Util;
import com.oplus.tblplayer.cache.DownloadRequest;
import com.oplus.tblplayer.cache.ICacheListener;
import com.oplus.tblplayer.cache.ICacheTask;
import com.oplus.tblplayer.utils.executor.SafeRunnable;
import java.io.EOFException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public class CacheTaskImpl extends SafeRunnable implements ICacheTask {
    private static final String TAG;
    private long alreadyCachedBytes;
    @NonNull
    private final Cache cache;
    @Nullable
    private final ICacheListener cacheListener;
    @NonNull
    private final CacheWriter cacheWriter;
    private long contentLength;
    @NonNull
    private final DownloadRequest downloadRequest;
    private final AtomicBoolean isCanceled = new AtomicBoolean();
    private final AtomicBoolean isFinished = new AtomicBoolean();
    @Nullable
    private final PriorityTaskManager priorityTaskManager;

    public CacheTaskImpl(@NonNull DownloadRequest downloadRequest, @Nullable ICacheListener iCacheListener, @NonNull CacheDataSource.Factory factory, @Nullable PriorityTaskManager priorityTaskManager) {
        this.downloadRequest = (DownloadRequest) Util.castNonNull(downloadRequest);
        this.cacheListener = iCacheListener;
        this.priorityTaskManager = priorityTaskManager;
        this.cache = (Cache) Util.castNonNull(factory.getCache());
        this.cacheWriter = new CacheWriter(factory.createDataSource(), createDataSpec((DownloadRequest) Util.castNonNull(downloadRequest)), true, null, new q2i(this, 7));
    }

    private static DataSpec createDataSpec(@NonNull DownloadRequest downloadRequest) {
        return new DataSpec.Builder().setUri((Uri) Util.castNonNull(downloadRequest.mediaUrl.getUri())).setKey(downloadRequest.mediaUrl.getCustomCacheKey()).setPosition(downloadRequest.position).setLength(downloadRequest.length).setFlags(4).build();
    }

    private boolean isEOFException(Exception exc) {
        if ((exc instanceof EOFException) || (exc.getCause() != null && (exc.getCause() instanceof EOFException))) {
            return true;
        }
        return false;
    }

    private void onCacheCancel() {
        ICacheListener iCacheListener = this.cacheListener;
        if (iCacheListener != null) {
            iCacheListener.onCacheCancel(this.downloadRequest.mediaUrl);
        }
    }

    private void onCacheError(String str) {
        ICacheListener iCacheListener = this.cacheListener;
        if (iCacheListener != null) {
            iCacheListener.onCacheError(this.downloadRequest.mediaUrl, 0, str);
        }
    }

    private void onCacheFinish(long j, long j2, long j3, long j4) {
        ICacheListener iCacheListener = this.cacheListener;
        if (iCacheListener != null) {
            iCacheListener.onCacheFinish(this.downloadRequest.mediaUrl, j, j2, j3, j4);
        }
    }

    private void onCacheStart() {
        ICacheListener iCacheListener = this.cacheListener;
        if (iCacheListener != null) {
            iCacheListener.onCacheStart(this.downloadRequest.mediaUrl);
        }
    }

    public void onProgress(long j, long j2, long j3) {
        this.contentLength = j;
        this.alreadyCachedBytes = j2;
    }

    @Override // com.oplus.tblplayer.cache.ICacheTask
    public void cancel() {
        Thread.currentThread().interrupt();
        this.isCanceled.set(true);
        this.cacheWriter.cancel();
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.downloadRequest.mediaUrl.equals(((CacheTaskImpl) obj).downloadRequest.mediaUrl);
    }

    @Override // com.oplus.tblplayer.cache.ICacheTask
    @NonNull
    public String getKey() {
        String customCacheKey = this.downloadRequest.mediaUrl.getCustomCacheKey();
        if (customCacheKey == null) {
            return this.downloadRequest.mediaUrl.toString();
        }
        return customCacheKey;
    }

    @Override // java.lang.Object
    public int hashCode() {
        return this.downloadRequest.hashCode();
    }

    @Override // com.oplus.tblplayer.cache.ICacheTask
    public boolean isFinished() {
        return this.isFinished.get();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00c0, code lost:
        if (r0 != null) goto L_0x0109;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0107, code lost:
        if (r0 == null) goto L_0x0136;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0109, code lost:
        r0.remove(r14.downloadRequest.priority);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0133, code lost:
        if (r0 == null) goto L_0x0136;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x013c, code lost:
        if (r14.isFinished.get() == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x013e, code lost:
        r8 = android.os.SystemClock.elapsedRealtime() - r11;
        r0 = com.oplus.tblplayer.cache.impl.CacheTaskImpl.TAG;
        com.oplus.tblplayer.utils.LogUtil.d(r0, "TASK [" + r14.downloadRequest.id + "] : Cache finished. Already cached " + r14.alreadyCachedBytes + " bytes, content length is " + r14.contentLength + ", total cost " + r8 + " ms.");
        onCacheFinish(r14.contentLength, 0, r14.alreadyCachedBytes, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0184, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:?, code lost:
        return;
     */
    @Override // com.oplus.tblplayer.utils.executor.SafeRunnable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void safeRun() {
        /*
        // Method dump skipped, instructions count: 401
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tblplayer.cache.impl.CacheTaskImpl.safeRun():void");
    }

    @Override // java.lang.Object
    public String toString() {
        return "CacheTaskImpl {" + this.downloadRequest.id + "} @" + Integer.toHexString(hashCode());
    }
}
