package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* loaded from: classes3.dex */
public final class MemoryMappedFileInputStream extends InputStream {
    private static final int DEFAULT_BUFFER_SIZE = 262144;
    private static final ByteBuffer EMPTY_BUFFER = ByteBuffer.wrap(new byte[0]).asReadOnlyBuffer();
    private ByteBuffer buffer;
    private final int bufferSize;
    private final FileChannel channel;
    private boolean closed;
    private long nextBufferPosition;

    /* loaded from: classes3.dex */
    public static class Builder extends AbstractStreamBuilder<MemoryMappedFileInputStream, Builder> {
        public Builder() {
            setBufferSizeDefault(262144);
            setBufferSize(262144);
        }

        @Override // org.apache.commons.io.function.IOSupplier
        public MemoryMappedFileInputStream get() {
            return new MemoryMappedFileInputStream(getPath(), getBufferSize());
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private void cleanBuffer() {
        if (ByteBufferCleaner.isSupported() && this.buffer.isDirect()) {
            ByteBufferCleaner.clean(this.buffer);
        }
    }

    private void ensureOpen() {
        if (this.closed) {
            throw new IOException("Stream closed");
        }
    }

    private void nextBuffer() {
        long size = this.channel.size() - this.nextBufferPosition;
        if (size > 0) {
            long min = Math.min(size, (long) this.bufferSize);
            cleanBuffer();
            this.buffer = this.channel.map(FileChannel.MapMode.READ_ONLY, this.nextBufferPosition, min);
            this.nextBufferPosition += min;
            return;
        }
        this.buffer = EMPTY_BUFFER;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.buffer.remaining();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.closed) {
            cleanBuffer();
            this.buffer = null;
            this.channel.close();
            this.closed = true;
        }
    }

    public int getBufferSize() {
        return this.bufferSize;
    }

    @Override // java.io.InputStream
    public int read() {
        ensureOpen();
        if (!this.buffer.hasRemaining()) {
            nextBuffer();
            if (!this.buffer.hasRemaining()) {
                return -1;
            }
        }
        return Short.toUnsignedInt((short) this.buffer.get());
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        ensureOpen();
        if (j <= 0) {
            return 0;
        }
        if (j <= ((long) this.buffer.remaining())) {
            ByteBuffer byteBuffer = this.buffer;
            byteBuffer.position((int) (((long) byteBuffer.position()) + j));
            return j;
        }
        long min = Math.min(this.channel.size() - this.nextBufferPosition, j - ((long) this.buffer.remaining())) + ((long) this.buffer.remaining());
        this.nextBufferPosition = (min - ((long) this.buffer.remaining())) + this.nextBufferPosition;
        nextBuffer();
        return min;
    }

    private MemoryMappedFileInputStream(Path path, int i) {
        this.buffer = EMPTY_BUFFER;
        this.bufferSize = i;
        this.channel = FileChannel.open(path, StandardOpenOption.READ);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        ensureOpen();
        if (!this.buffer.hasRemaining()) {
            nextBuffer();
            if (!this.buffer.hasRemaining()) {
                return -1;
            }
        }
        int min = Math.min(this.buffer.remaining(), i2);
        this.buffer.get(bArr, i, min);
        return min;
    }
}
