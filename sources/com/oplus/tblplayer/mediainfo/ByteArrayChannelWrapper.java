package com.oplus.tblplayer.mediainfo;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public class ByteArrayChannelWrapper implements SeekableByteChannel {
    private ByteArrayInputStream inputStream;
    private long size;

    public ByteArrayChannelWrapper(ByteArrayInputStream byteArrayInputStream) {
        if (byteArrayInputStream != null) {
            this.inputStream = byteArrayInputStream;
            byteArrayInputStream.mark(0);
            this.size = (long) byteArrayInputStream.available();
            return;
        }
        throw new IOException("Input stream is null.");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
        this.inputStream.close();
        this.inputStream = null;
        this.size = 0;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        if (this.inputStream != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.tblplayer.mediainfo.SeekableByteChannel
    public long position() {
        return 0;
    }

    @Override // com.oplus.tblplayer.mediainfo.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        if (this.inputStream != null) {
            byte[] bArr = new byte[byteBuffer.remaining()];
            int read = this.inputStream.read(bArr);
            if (read > 0) {
                byteBuffer.put(bArr, 0, read);
            }
            return read;
        }
        throw new IOException("Input stream has closed.");
    }

    @Override // com.oplus.tblplayer.mediainfo.SeekableByteChannel
    public long size() {
        return this.size;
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
        ByteArrayInputStream byteArrayInputStream = this.inputStream;
        if (byteArrayInputStream != null) {
            byteArrayInputStream.reset();
            if (this.inputStream.skip(j) == j) {
                return this;
            }
            throw new IOException("Byte array set position failed.");
        }
        throw new IOException("Input stream has closed.");
    }
}
