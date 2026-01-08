package com.oplus.tblplayer.misc;

import java.io.Closeable;

/* loaded from: classes10.dex */
public abstract class IMediaDataSource implements Closeable {
    public abstract long getSize();

    public abstract int readAt(long j, byte[] bArr, int i, int i2);
}
