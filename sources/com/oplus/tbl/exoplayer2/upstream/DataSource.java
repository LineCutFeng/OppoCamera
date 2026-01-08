package com.oplus.tbl.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public interface DataSource extends DataReader {

    /* loaded from: classes5.dex */
    public interface Factory {
        DataSource createDataSource();
    }

    void addTransferListener(TransferListener transferListener);

    @Override // com.oplus.tbl.exoplayer2.upstream.HttpDataSource
    void close();

    @Override // com.oplus.tbl.exoplayer2.upstream.HttpDataSource
    default Map<String, List<String>> getResponseHeaders() {
        return Collections.emptyMap();
    }

    @Nullable
    Uri getUri();

    @Override // com.oplus.tbl.exoplayer2.upstream.HttpDataSource
    long open(DataSpec dataSpec);
}
