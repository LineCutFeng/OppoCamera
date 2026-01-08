package com.oplus.tblplayer.mediainfo;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: classes10.dex */
public class FileChannelWrapper implements SeekableByteChannel {
    private final FileChannel ch;

    public FileChannelWrapper(FileChannel fileChannel) {
        this.ch = fileChannel;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
        this.ch.close();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.ch.isOpen();
    }

    @Override // com.oplus.tblplayer.mediainfo.SeekableByteChannel
    public long position() {
        return this.ch.position();
    }

    @Override // com.oplus.tblplayer.mediainfo.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return this.ch.read(byteBuffer);
    }

    @Override // com.oplus.tblplayer.mediainfo.SeekableByteChannel
    public long size() {
        return this.ch.size();
    }

    @Override // com.oplus.tblplayer.mediainfo.SeekableByteChannel
    public SeekableByteChannel truncate(long j) {
        this.ch.truncate(j);
        return this;
    }

    @Override // com.oplus.tblplayer.mediainfo.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        return this.ch.write(byteBuffer);
    }

    @Override // com.oplus.tblplayer.mediainfo.SeekableByteChannel
    public SeekableByteChannel position(long j) {
        this.ch.position(j);
        return this;
    }
}
