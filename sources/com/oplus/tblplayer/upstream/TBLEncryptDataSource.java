package com.oplus.tblplayer.upstream;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.tbl.exoplayer2.upstream.BaseDataSource;
import com.oplus.tbl.exoplayer2.upstream.DataSpec;
import com.oplus.tblplayer.utils.LogUtil;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class TBLEncryptDataSource extends BaseDataSource {
    private static final String TAG = "TBLEncryptDataSource";
    private int bytesRemaining;
    private final byte[] data;
    @Nullable
    private final IOException error;
    private boolean opened;
    private int readPosition;
    @Nullable
    private Uri uri;

    public TBLEncryptDataSource(byte[] bArr, @Nullable IOException iOException) {
        super(false);
        this.data = bArr;
        this.error = iOException;
    }

    private void maybeThrowInitializationError() {
        IOException iOException = this.error;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.upstream.DataSource, com.oplus.tbl.exoplayer2.upstream.HttpDataSource
    public void close() {
        if (this.opened) {
            this.opened = false;
            transferEnded();
        }
        this.uri = null;
    }

    @Override // com.oplus.tbl.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return this.uri;
    }

    @Override // com.oplus.tbl.exoplayer2.upstream.DataSource, com.oplus.tbl.exoplayer2.upstream.HttpDataSource
    public long open(DataSpec dataSpec) {
        LogUtil.d(TAG, "open: " + dataSpec);
        maybeThrowInitializationError();
        this.uri = dataSpec.uri;
        transferInitializing(dataSpec);
        long j = dataSpec.position;
        int i = (int) j;
        this.readPosition = i;
        long j2 = dataSpec.length;
        if (j2 == -1) {
            j2 = ((long) this.data.length) - j;
        }
        int i2 = (int) j2;
        this.bytesRemaining = i2;
        if (i2 <= 0 || i + i2 > this.data.length) {
            throw new IOException("Unsatisfiable range: [" + this.readPosition + ", " + dataSpec.length + "], length: " + this.data.length);
        }
        this.opened = true;
        transferStarted(dataSpec);
        return (long) this.bytesRemaining;
    }

    @Override // com.oplus.tbl.exoplayer2.upstream.DataReader, com.oplus.tbl.exoplayer2.upstream.HttpDataSource
    public int read(@NonNull byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.bytesRemaining;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        System.arraycopy(this.data, this.readPosition, bArr, i, min);
        this.readPosition += min;
        this.bytesRemaining -= min;
        bytesTransferred(min);
        return min;
    }
}
