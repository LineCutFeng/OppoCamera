package com.oplus.tblplayer.mediainfo;

import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;

/* loaded from: classes10.dex */
public interface SeekableByteChannel extends ByteChannel {
    long position();

    SeekableByteChannel position(long j);

    @Override // java.nio.channels.ReadableByteChannel
    int read(ByteBuffer byteBuffer);

    long size();

    SeekableByteChannel truncate(long j);

    @Override // java.nio.channels.WritableByteChannel
    int write(ByteBuffer byteBuffer);
}
