package com.oplus.tblplayer.upstream;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.base.Predicate;
import com.oplus.tbl.exoplayer2.upstream.DataSpec;
import com.oplus.tbl.exoplayer2.upstream.HttpDataSource;
import com.oplus.tbl.exoplayer2.upstream.TransferListener;
import com.oplus.tbl.exoplayer2.upstream.cache.Cache;
import com.oplus.tbl.exoplayer2.upstream.cache.ContentMetadataMutations;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tblplayer.Constants;
import com.oplus.tblplayer.utils.LogUtil;
import com.oplus.tblplayer.utils.ReflectUtil;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okio.Buffer;
import okio.Source;

/* loaded from: classes8.dex */
public class TBLOkHttpDataSource extends OkHttpDataSource2 {
    private static final long HTTP_SUBRANGE_REQUEST_BYTES = 1048576;
    private static final long MAX_BYTES_TO_DRAIN = 2048;
    private static final String METADATA_NAME_REDIRECTED_URI = "exo_redir";
    private static final String OKHTTP_ABSTRACT_SOURCE_CLASS = "okhttp3.internal.http1.Http1Codec$AbstractSource";
    private static final String OKHTTP_FIXED_LENGTH_SOURCE_CLASS = "okhttp3.internal.http1.Http1Codec$FixedLengthSource";
    private static final String OKHTTP_REAL_CALL_CLASS = "okhttp3.RealCall";
    private static final String TAG = "TBLOkHttpDataSource";
    private Cache cache;
    private long closeAtTimestamp;
    private DataSpec currentSubrangeDataSpec;
    private long firstReadTime;
    private boolean hasFirstRead;
    private long openAtTimestamp;
    private int originalTransferredCount;
    private boolean preferRedirectAddress;
    private boolean preferSubrangeRequest;
    private DataSpec rawDataSpec;
    private Call realCall;
    private int redirectTransferredCount;
    private String redirectedAddress;
    private int redirectingCount;
    private long resourceLength;
    private long subrangeBytesRead;
    private long totalBytesRead;

    /* loaded from: classes8.dex */
    public class InnerCallEventListener extends EventListener {
        private InnerCallEventListener() {
        }

        @Override // okhttp3.EventListener
        public void responseHeadersEnd(Call call, Response response) {
            if (response != null && response.isRedirect()) {
                String header = response.header("Location");
                HttpUrl url = response.request().url();
                if (TBLOkHttpDataSource.this.preferRedirectAddress) {
                    LogUtil.dfmt(TBLOkHttpDataSource.TAG, "Http response is redirect, from %s to %s", url.toString(), header);
                    TBLOkHttpDataSource tBLOkHttpDataSource = TBLOkHttpDataSource.this;
                    tBLOkHttpDataSource.progressRedirecting(TBLOkHttpDataSource.access$104(tBLOkHttpDataSource), url.toString(), header);
                }
            }
        }
    }

    public TBLOkHttpDataSource(Call.Factory factory, @Nullable String str, @Nullable Predicate<String> predicate) {
        this(factory, str, predicate, null, null);
    }

    public static /* synthetic */ int access$104(TBLOkHttpDataSource tBLOkHttpDataSource) {
        int i = tBLOkHttpDataSource.redirectingCount + 1;
        tBLOkHttpDataSource.redirectingCount = i;
        return i;
    }

    private long advanceSubrangeDataSpec(@NonNull DataSpec dataSpec, long j) {
        long min = Math.min(this.resourceLength - (dataSpec.position + j), 1048576L);
        if (min <= 0) {
            return -1;
        }
        closeInternal(false);
        DataSpec subrange = dataSpec.subrange(j, min);
        this.currentSubrangeDataSpec = subrange;
        return openWithRetry(subrange);
    }

    private void closeInternal(boolean z) {
        Object obj;
        if (this.preferSubrangeRequest && this.currentSubrangeDataSpec != null) {
            LogUtil.d(TAG, "closeInternal: last subrange has read bytes: " + this.subrangeBytesRead);
            this.subrangeBytesRead = 0;
            this.currentSubrangeDataSpec = null;
        }
        this.closeAtTimestamp = SystemClock.elapsedRealtime();
        if (this.opened) {
            maybeDiscardRemainingBytes(z);
        }
        Response response = this.response;
        super.close();
        StringBuilder sb = new StringBuilder("OKHttp has closed, http protocol: ");
        if (response != null) {
            obj = response.protocol();
        } else {
            obj = Constants.STRING_VALUE_UNSET;
        }
        sb.append(obj);
        sb.append(", cost time: ");
        sb.append(SystemClock.elapsedRealtime() - this.closeAtTimestamp);
        sb.append(", exist time: ");
        sb.append(SystemClock.elapsedRealtime() - this.openAtTimestamp);
        LogUtil.d(TAG, sb.toString());
    }

    private static Uri getCachedRedirectedUri(Cache cache, String str) {
        String str2;
        if (cache == null || TextUtils.isEmpty(str) || (str2 = cache.getContentMetadata(str).get("exo_redir", (String) null)) == null) {
            return null;
        }
        return Uri.parse(str2);
    }

    private synchronized void maybeCacheRedirectAddress(DataSpec dataSpec) {
        Uri uri;
        Response response = this.response;
        if (response != null) {
            String httpUrl = response.request().url().toString();
            if (!TextUtils.isEmpty(httpUrl) && (uri = dataSpec.uri) != null && !httpUrl.equals(uri.toString()) && !Uri.decode(httpUrl).equals(dataSpec.uri.toString())) {
                this.redirectedAddress = httpUrl;
                LogUtil.d(TAG, "Maybe cache redirect address.");
                setCachedRedirectedUri(this.cache, this.rawDataSpec.key, Uri.parse(httpUrl));
            }
        }
    }

    private DataSpec maybeRedirectDataSpec(@NonNull DataSpec dataSpec) {
        Uri cachedRedirectedUri;
        if (!this.preferRedirectAddress) {
            return dataSpec;
        }
        if (!(this.redirectedAddress != null || (cachedRedirectedUri = getCachedRedirectedUri(this.cache, dataSpec.key)) == null || cachedRedirectedUri.compareTo(this.rawDataSpec.uri) == 0)) {
            this.redirectedAddress = cachedRedirectedUri.toString();
        }
        String str = this.redirectedAddress;
        if (str == null || dataSpec.uri.compareTo(Uri.parse(str)) == 0) {
            return dataSpec;
        }
        LogUtil.d(TAG, "Open media source will use redirected address.");
        return dataSpec.withUri(Uri.parse(this.redirectedAddress));
    }

    private void maybeTerminateSource(Source source) {
        try {
            if (ReflectUtil.checkIsType(OKHTTP_FIXED_LENGTH_SOURCE_CLASS, source)) {
                Long l = (Long) ReflectUtil.getField(source, Long.class, "bytesRemaining");
                if (l == null || l.longValue() > 2048) {
                    ReflectUtil.setField(source, Long.class, "bytesRemaining", 0);
                    ReflectUtil.invoke(OKHTTP_ABSTRACT_SOURCE_CLASS, source, "endOfInput", new Class[]{Boolean.TYPE, IOException.class}, Boolean.FALSE, null);
                }
            }
        } catch (Exception unused) {
        }
    }

    private long openInternal(@NonNull DataSpec dataSpec) {
        int i;
        if (this.preferRedirectAddress) {
            if (this.rawDataSpec.uri.compareTo(dataSpec.uri) != 0) {
                if (this.originalTransferredCount != 0 && (i = this.redirectTransferredCount) == 0) {
                    this.redirectTransferredCount = i + 1;
                }
                int i2 = this.redirectTransferredCount + 1;
                this.redirectTransferredCount = i2;
                redirectTransferred(i2, this.rawDataSpec.uri.toString(), dataSpec.uri.toString());
            } else {
                int i3 = this.originalTransferredCount + 1;
                this.originalTransferredCount = i3;
                originalTransferred(i3, this.rawDataSpec.uri.toString());
            }
        }
        return super.open(dataSpec);
    }

    private long openWithRetry(@NonNull DataSpec dataSpec) {
        try {
            return openInternal(dataSpec);
        } catch (IOException e) {
            if (!this.shouldIgnoreException(e.getCause()) || this.rawDataSpec.uri.compareTo(dataSpec.uri) == 0) {
                throw e;
            }
            setCachedRedirectedUri(this.cache, this.rawDataSpec.key, null);
            this.redirectedAddress = null;
            return this.openInternal(dataSpec.withUri(this.rawDataSpec.uri));
        }
    }

    private int readInternal(byte[] bArr, int i, int i2) {
        return super.read(bArr, i, i2);
    }

    private static void setCachedRedirectedUri(Cache cache, String str, Uri uri) {
        if (cache != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
                    if (uri != null) {
                        contentMetadataMutations.set("exo_redir", uri.toString());
                    } else {
                        contentMetadataMutations.remove("exo_redir");
                    }
                    cache.applyContentMetadataMutations(str, contentMetadataMutations);
                }
            } catch (IOException e) {
                LogUtil.e(TAG, "Set redirected uri failed. " + e.getMessage());
            }
        }
    }

    private boolean shouldIgnoreException(Throwable th) {
        LogUtil.d(TAG, "shouldIgnoreException: ", th);
        if (th instanceof SocketTimeoutException) {
            return true;
        }
        return !(th instanceof InterruptedIOException);
    }

    private static long skipAll(Source source, int i, TimeUnit timeUnit) {
        long j;
        long nanoTime = System.nanoTime();
        if (source.timeout().hasDeadline()) {
            j = source.timeout().deadlineNanoTime() - nanoTime;
        } else {
            j = Long.MAX_VALUE;
        }
        try {
            source.timeout().deadlineNanoTime(Math.min(j, timeUnit.toNanos((long) i)) + nanoTime);
            long j2 = 0;
            try {
                Buffer buffer = new Buffer();
                while (source.read(buffer, 8192) != -1) {
                    j2 += buffer.size();
                    buffer.clear();
                }
                if (j == Long.MAX_VALUE) {
                    source.timeout().clearDeadline();
                } else {
                    source.timeout().deadlineNanoTime(nanoTime + j);
                }
                return j2;
            } catch (InterruptedIOException e) {
                LogUtil.w(TAG, "Out of time before exhausting the source with " + e.getMessage());
                if (j == Long.MAX_VALUE) {
                    source.timeout().clearDeadline();
                } else {
                    source.timeout().deadlineNanoTime(nanoTime + j);
                }
                return j2;
            }
        } catch (Throwable th) {
            if (j == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
            } else {
                source.timeout().deadlineNanoTime(nanoTime + j);
            }
            throw th;
        }
    }

    public final void bytesDiscarded(long j, boolean z) {
        Integer num = (Integer) ReflectUtil.getField(this, Integer.class, "listenerCount");
        ArrayList arrayList = (ArrayList) ReflectUtil.getField(this, ArrayList.class, "listeners");
        if (!(num == null || arrayList == null)) {
            for (int i = 0; i < num.intValue(); i++) {
                TransferListener transferListener = (TransferListener) arrayList.get(i);
                if (transferListener instanceof RedirectTransferListener) {
                    ((RedirectTransferListener) transferListener).onBytesDiscarded(this, j, z);
                }
            }
        }
    }

    @Override // com.oplus.tblplayer.upstream.OkHttpDataSource2, com.oplus.tbl.exoplayer2.upstream.DataSource, com.oplus.tbl.exoplayer2.upstream.HttpDataSource
    public void close() {
        closeInternal(true);
        transferState(true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00d3, code lost:
        if (r3 == null) goto L_0x00d8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00dd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long maybeDiscardRemainingBytes(boolean r9) {
        /*
            r8 = this;
            java.lang.String r0 = "OKHttp[HTTP/1.1] bytesDiscarded = "
            java.lang.String r1 = "OKHttp[HTTP/2] bytesDiscarded = "
            java.lang.String r2 = "Skip source failed when close. "
            okhttp3.Response r3 = r8.response
            r4 = 0
            if (r3 == 0) goto L_0x00e2
            okhttp3.ResponseBody r3 = r3.body()
            if (r3 != 0) goto L_0x0014
            goto L_0x00e2
        L_0x0014:
            okhttp3.Response r3 = r8.response
            okhttp3.ResponseBody r3 = r3.body()
            okio.BufferedSource r3 = r3.source()
            java.lang.Class<okio.Source> r6 = okio.Source.class
            java.lang.String r7 = "source"
            java.lang.Object r3 = com.oplus.tblplayer.utils.ReflectUtil.getField(r3, r6, r7)
            okio.Source r3 = (okio.Source) r3
            okhttp3.Response r6 = r8.response
            okhttp3.Protocol r6 = r6.protocol()
            okhttp3.Protocol r7 = okhttp3.Protocol.HTTP_2
            if (r6 != r7) goto L_0x006d
            boolean r9 = r3 instanceof okio.ForwardingSource
            if (r9 == 0) goto L_0x006a
            okio.ForwardingSource r3 = (okio.ForwardingSource) r3
            okio.Source r9 = r3.delegate()
            if (r9 == 0) goto L_0x006a
            monitor-enter(r9)
            java.lang.Class<okio.Buffer> r0 = okio.Buffer.class
            java.lang.String r2 = "readBuffer"
            java.lang.Object r0 = com.oplus.tblplayer.utils.ReflectUtil.getField(r9, r0, r2)     // Catch: all -> 0x0067
            okio.Buffer r0 = (okio.Buffer) r0     // Catch: all -> 0x0067
            if (r0 == 0) goto L_0x0063
            long r2 = r0.size()     // Catch: all -> 0x0067
            java.lang.String r0 = "TBLOkHttpDataSource"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x0067
            r6.<init>(r1)     // Catch: all -> 0x0067
            r6.append(r2)     // Catch: all -> 0x0067
            java.lang.String r1 = r6.toString()     // Catch: all -> 0x0067
            com.oplus.tblplayer.utils.LogUtil.d(r0, r1)     // Catch: all -> 0x0067
            goto L_0x0064
        L_0x0063:
            r2 = r4
        L_0x0064:
            monitor-exit(r9)     // Catch: all -> 0x0067
            goto L_0x00d9
        L_0x0067:
            r8 = move-exception
            monitor-exit(r9)     // Catch: all -> 0x0067
            throw r8
        L_0x006a:
            r2 = r4
            goto L_0x00d9
        L_0x006d:
            if (r3 == 0) goto L_0x00d2
            java.lang.String r1 = "okhttp3.internal.http1.Http1Codec$FixedLengthSource"
            boolean r1 = com.oplus.tblplayer.utils.ReflectUtil.checkIsType(r1, r3)     // Catch: Exception -> 0x00b6, all -> 0x00b4
            if (r1 == 0) goto L_0x00d2
            java.lang.Class<java.lang.Long> r1 = java.lang.Long.class
            java.lang.String r6 = "bytesRemaining"
            java.lang.Object r1 = com.oplus.tblplayer.utils.ReflectUtil.getField(r3, r1, r6)     // Catch: Exception -> 0x00b6, all -> 0x00b4
            java.lang.Long r1 = (java.lang.Long) r1     // Catch: Exception -> 0x00b6, all -> 0x00b4
            if (r9 == 0) goto L_0x00d2
            if (r1 == 0) goto L_0x00d2
            long r6 = r1.longValue()     // Catch: Exception -> 0x00b6, all -> 0x00b4
            int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r9 == 0) goto L_0x00d2
            okhttp3.Response r9 = r8.response     // Catch: Exception -> 0x00b6, all -> 0x00b4
            okhttp3.ResponseBody r9 = r9.body()     // Catch: Exception -> 0x00b6, all -> 0x00b4
            okio.BufferedSource r9 = r9.source()     // Catch: Exception -> 0x00b6, all -> 0x00b4
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: Exception -> 0x00b6, all -> 0x00b4
            r6 = 100
            long r6 = skipAll(r9, r6, r1)     // Catch: Exception -> 0x00b6, all -> 0x00b4
            java.lang.String r9 = "TBLOkHttpDataSource"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: Exception -> 0x00b2, all -> 0x00b4
            r1.<init>(r0)     // Catch: Exception -> 0x00b2, all -> 0x00b4
            r1.append(r6)     // Catch: Exception -> 0x00b2, all -> 0x00b4
            java.lang.String r0 = r1.toString()     // Catch: Exception -> 0x00b2, all -> 0x00b4
            com.oplus.tblplayer.utils.LogUtil.d(r9, r0)     // Catch: Exception -> 0x00b2, all -> 0x00b4
            goto L_0x00d3
        L_0x00b2:
            r9 = move-exception
            goto L_0x00b8
        L_0x00b4:
            r9 = move-exception
            goto L_0x00ce
        L_0x00b6:
            r9 = move-exception
            r6 = r4
        L_0x00b8:
            java.lang.String r0 = "TBLOkHttpDataSource"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: all -> 0x00b4
            r1.<init>(r2)     // Catch: all -> 0x00b4
            java.lang.String r9 = r9.getMessage()     // Catch: all -> 0x00b4
            r1.append(r9)     // Catch: all -> 0x00b4
            java.lang.String r9 = r1.toString()     // Catch: all -> 0x00b4
            com.oplus.tblplayer.utils.LogUtil.w(r0, r9)     // Catch: all -> 0x00b4
            goto L_0x00d5
        L_0x00ce:
            r8.maybeTerminateSource(r3)
            throw r9
        L_0x00d2:
            r6 = r4
        L_0x00d3:
            if (r3 == 0) goto L_0x00d8
        L_0x00d5:
            r8.maybeTerminateSource(r3)
        L_0x00d8:
            r2 = r6
        L_0x00d9:
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 <= 0) goto L_0x00e1
            r9 = 1
            r8.bytesDiscarded(r2, r9)
        L_0x00e1:
            return r2
        L_0x00e2:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tblplayer.upstream.TBLOkHttpDataSource.maybeDiscardRemainingBytes(boolean):long");
    }

    @Override // com.oplus.tblplayer.upstream.OkHttpDataSource2
    public Call newCall(Request request) {
        Call newCall = super.newCall((Request) Assertions.checkNotNull(request));
        this.realCall = newCall;
        if (ReflectUtil.checkIsType(OKHTTP_REAL_CALL_CLASS, newCall)) {
            ReflectUtil.setField(this.realCall, EventListener.class, "eventListener", new InnerCallEventListener());
        }
        return this.realCall;
    }

    @Override // com.oplus.tblplayer.upstream.OkHttpDataSource2, com.oplus.tbl.exoplayer2.upstream.DataSource, com.oplus.tbl.exoplayer2.upstream.HttpDataSource
    public long open(@NonNull DataSpec dataSpec) {
        this.openAtTimestamp = SystemClock.elapsedRealtime();
        this.rawDataSpec = (DataSpec) Assertions.checkNotNull(dataSpec);
        transferState(false);
        long j = dataSpec.length;
        if (!this.preferSubrangeRequest || j == -1) {
            dataSpec = maybeRedirectDataSpec(dataSpec);
            j = openWithRetry(dataSpec);
            maybeCacheRedirectAddress(dataSpec);
        }
        if (this.preferSubrangeRequest) {
            this.resourceLength = dataSpec.position + j;
            advanceSubrangeDataSpec(maybeRedirectDataSpec(dataSpec), 0);
        }
        LogUtil.d(TAG, "OkHttp data source open cost time is " + (SystemClock.elapsedRealtime() - this.openAtTimestamp) + " ms");
        return j;
    }

    public final void originalTransferred(int i, String str) {
        Integer num = (Integer) ReflectUtil.getField(this, Integer.class, "listenerCount");
        ArrayList arrayList = (ArrayList) ReflectUtil.getField(this, ArrayList.class, "listeners");
        if (!(num == null || arrayList == null)) {
            for (int i2 = 0; i2 < num.intValue(); i2++) {
                TransferListener transferListener = (TransferListener) arrayList.get(i2);
                if (transferListener instanceof RedirectTransferListener) {
                    ((RedirectTransferListener) transferListener).onOriginalTransferred(this, i, str);
                }
            }
        }
    }

    public final void progressRedirecting(int i, String... strArr) {
        Integer num = (Integer) ReflectUtil.getField(this, Integer.class, "listenerCount");
        ArrayList arrayList = (ArrayList) ReflectUtil.getField(this, ArrayList.class, "listeners");
        if (!(num == null || arrayList == null)) {
            for (int i2 = 0; i2 < num.intValue(); i2++) {
                TransferListener transferListener = (TransferListener) arrayList.get(i2);
                if (transferListener instanceof RedirectTransferListener) {
                    ((RedirectTransferListener) transferListener).onRedirecting(this, i, strArr);
                }
            }
        }
    }

    @Override // com.oplus.tblplayer.upstream.OkHttpDataSource2, com.oplus.tbl.exoplayer2.upstream.DataReader, com.oplus.tbl.exoplayer2.upstream.HttpDataSource
    public int read(byte[] bArr, int i, int i2) {
        DataSpec dataSpec;
        if (this.hasFirstRead) {
            this.firstReadTime = SystemClock.elapsedRealtime();
            this.hasFirstRead = false;
            LogUtil.d(TAG, "first read at " + LogUtil.getDateTimeString(this.firstReadTime));
        }
        try {
            int readInternal = readInternal(bArr, i, i2);
            if (this.preferSubrangeRequest && readInternal == -1 && (dataSpec = this.currentSubrangeDataSpec) != null) {
                advanceSubrangeDataSpec(maybeRedirectDataSpec(dataSpec), dataSpec.length);
                readInternal = readInternal(bArr, i, i2);
            }
            if (readInternal != -1) {
                long j = (long) readInternal;
                this.totalBytesRead += j;
                long j2 = this.subrangeBytesRead;
                if (!this.preferSubrangeRequest) {
                    j = 0;
                }
                this.subrangeBytesRead = j2 + j;
            }
            return readInternal;
        } catch (Throwable th) {
            if (!(th.getCause() instanceof InterruptedIOException)) {
                LogUtil.d(TAG, "read: ", th);
            }
            throw th;
        }
    }

    public final void redirectTransferred(int i, String... strArr) {
        Integer num = (Integer) ReflectUtil.getField(this, Integer.class, "listenerCount");
        ArrayList arrayList = (ArrayList) ReflectUtil.getField(this, ArrayList.class, "listeners");
        if (!(num == null || arrayList == null)) {
            for (int i2 = 0; i2 < num.intValue(); i2++) {
                TransferListener transferListener = (TransferListener) arrayList.get(i2);
                if (transferListener instanceof RedirectTransferListener) {
                    ((RedirectTransferListener) transferListener).onRedirectTransferred(this, i, strArr);
                }
            }
        }
    }

    public final void transferState(boolean z) {
        Integer num = (Integer) ReflectUtil.getField(this, Integer.class, "listenerCount");
        ArrayList arrayList = (ArrayList) ReflectUtil.getField(this, ArrayList.class, "listeners");
        if (!(num == null || arrayList == null)) {
            for (int i = 0; i < num.intValue(); i++) {
                TransferListener transferListener = (TransferListener) arrayList.get(i);
                if (transferListener instanceof RedirectTransferListener) {
                    ((RedirectTransferListener) transferListener).onTransferState(this, z);
                }
            }
        }
    }

    public TBLOkHttpDataSource(Call.Factory factory, @Nullable String str, @Nullable Predicate<String> predicate, @Nullable CacheControl cacheControl, @Nullable HttpDataSource.RequestProperties requestProperties) {
        this(factory, str, predicate, cacheControl, requestProperties, false, false, null);
    }

    public TBLOkHttpDataSource(Call.Factory factory, @Nullable String str, @Nullable Predicate<String> predicate, @Nullable CacheControl cacheControl, @Nullable HttpDataSource.RequestProperties requestProperties, boolean z, boolean z2, Cache cache) {
        super(factory, str, cacheControl, requestProperties, predicate);
        this.openAtTimestamp = 0;
        this.closeAtTimestamp = 0;
        this.hasFirstRead = true;
        this.firstReadTime = 0;
        this.totalBytesRead = 0;
        this.subrangeBytesRead = 0;
        this.redirectedAddress = null;
        this.resourceLength = -1;
        this.rawDataSpec = null;
        this.currentSubrangeDataSpec = null;
        this.preferRedirectAddress = z;
        this.preferSubrangeRequest = z2;
        this.cache = cache;
    }
}
