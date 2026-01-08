package com.heytap.cloudkit.libsync.io.file;

/* loaded from: classes6.dex */
public interface IReadFileSlice {
    void close();

    byte[] readFileSlice(long j, byte[] bArr);
}
