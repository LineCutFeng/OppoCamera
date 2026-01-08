package com.oplus.tblplayer.mediainfo;

import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public class OffsetChannelWrapper implements SeekableByteChannel {
    private SeekableByteChannel mChannel;
    private long mLength;
    private long mStartOffset;

    public OffsetChannelWrapper(SeekableByteChannel seekableByteChannel, long j, long j2) {
        if (seekableByteChannel != null) {
            this.mChannel = seekableByteChannel;
            this.mStartOffset = j;
            this.mLength = j2;
            if (j >= 0) {
                long size = seekableByteChannel.size();
                long j3 = this.mStartOffset;
                if (size >= j3) {
                    this.mChannel.position(j3);
                    return;
                }
            }
            throw new IOException("Start offset is invalid.");
        }
        throw new IOException("Input channel is null.");
    }

    private boolean isLengthInvalid() {
        long j = this.mLength;
        if (j <= 0 || j == Long.MAX_VALUE) {
            return true;
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
        this.mChannel.close();
        this.mChannel = null;
        this.mStartOffset = 0;
        this.mLength = 0;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        SeekableByteChannel seekableByteChannel = this.mChannel;
        if (seekableByteChannel == null || !seekableByteChannel.isOpen()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.tblplayer.mediainfo.SeekableByteChannel
    public long position() {
        return 0;
    }

    @Override // com.oplus.tblplayer.mediainfo.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        SeekableByteChannel seekableByteChannel = this.mChannel;
        if (seekableByteChannel != null) {
            return seekableByteChannel.read(byteBuffer);
        }
        throw new IOException("Input stream has closed.");
    }

    @Override // com.oplus.tblplayer.mediainfo.SeekableByteChannel
    public long size() {
        if (isLengthInvalid()) {
            return this.mChannel.size() - this.mStartOffset;
        }
        return this.mLength;
    }

    @Override // com.oplus.tblplayer.mediainfo.SeekableByteChannel
    public SeekableByteChannel truncate(long j) {
        return null;
    }

    @Override // com.oplus.tblplayer.mediainfo.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        return 0;
    }

    @Override // com.oplus.tblplayer.mediainfo.SeekableByteChannel
    public SeekableByteChannel position(long j) {
        if (this.mChannel != null) {
            long j2 = this.mStartOffset + j;
            if (!isLengthInvalid()) {
                if (j >= this.mLength) {
                    throw new IOException("New position is invalid.");
                }
            } else if (j2 >= this.mChannel.size()) {
                throw new IOException("New position is invalid.");
            }
            this.mChannel.position(j2);
            return this;
        }
        throw new IOException("Input stream has closed.");
    }
}
