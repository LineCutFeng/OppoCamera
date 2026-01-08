package com.oplus.tbl.exoplayer2.util;

@UnstableApi
/* loaded from: classes5.dex */
public interface TimestampIterator {
    TimestampIterator copyOf();

    boolean hasNext();

    long next();
}
