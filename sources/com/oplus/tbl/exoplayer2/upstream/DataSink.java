package com.oplus.tbl.exoplayer2.upstream;

/* loaded from: classes5.dex */
public interface DataSink {

    /* loaded from: classes5.dex */
    public interface Factory {
        DataSink createDataSink();
    }

    void close();

    void open(DataSpec dataSpec);

    void write(byte[] bArr, int i, int i2);
}
