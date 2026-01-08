package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* compiled from: CloudFixedSizeSink.java */
/* loaded from: classes6.dex */
public final class rf3 implements BufferedSink {

    /* renamed from: a  reason: collision with root package name */
    public final Buffer f9441a = new Buffer();
    public final int b = 1024;

    @Override // okio.BufferedSink
    public final Buffer buffer() {
        return this.f9441a;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        this.f9441a.close();
    }

    @Override // okio.BufferedSink
    public final BufferedSink emit() {
        this.f9441a.emit();
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink emitCompleteSegments() {
        this.f9441a.emitCompleteSegments();
        return this;
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public final void flush() {
        this.f9441a.flush();
    }

    @Override // okio.BufferedSink
    @NonNull
    public final Buffer getBuffer() {
        return this.f9441a;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return this.f9441a.isOpen();
    }

    @Override // okio.BufferedSink
    public final OutputStream outputStream() {
        return this.f9441a.outputStream();
    }

    @Override // okio.Sink
    public final Timeout timeout() {
        return this.f9441a.timeout();
    }

    @Override // okio.BufferedSink
    @NonNull
    public final BufferedSink write(ByteString byteString) {
        write(byteString.toByteArray());
        return this;
    }

    @Override // okio.BufferedSink
    @NonNull
    public final long writeAll(Source source) {
        write(source, (long) this.b);
        return this.f9441a.size();
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeByte(int i) {
        this.f9441a.writeByte(i);
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeDecimalLong(long j) {
        this.f9441a.writeDecimalLong(j);
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeHexadecimalUnsignedLong(long j) {
        this.f9441a.writeHexadecimalUnsignedLong(j);
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeInt(int i) {
        this.f9441a.writeInt(i);
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeIntLe(int i) {
        this.f9441a.writeIntLe(i);
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeLong(long j) {
        this.f9441a.writeLong(j);
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeLongLe(long j) {
        this.f9441a.writeLongLe(j);
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeShort(int i) {
        this.f9441a.writeShort(i);
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeShortLe(int i) {
        this.f9441a.writeShortLe(i);
        return this;
    }

    @Override // okio.BufferedSink
    @NonNull
    public final BufferedSink writeString(String str, Charset charset) {
        this.f9441a.writeString(str, charset);
        return this;
    }

    @Override // okio.BufferedSink
    @NonNull
    public final BufferedSink writeUtf8(String str) {
        this.f9441a.writeUtf8(str);
        return this;
    }

    @Override // okio.BufferedSink
    @NonNull
    public final BufferedSink writeUtf8CodePoint(int i) {
        this.f9441a.writeUtf8CodePoint(i);
        return this;
    }

    @Override // okio.BufferedSink
    @NonNull
    public final BufferedSink writeString(String str, int i, int i2, Charset charset) {
        this.f9441a.writeString(str, i, i2, charset);
        return this;
    }

    @Override // okio.BufferedSink
    @NonNull
    public final BufferedSink writeUtf8(String str, int i, int i2) {
        this.f9441a.writeUtf8(str, i, i2);
        return this;
    }

    @Override // okio.BufferedSink
    @NonNull
    public final BufferedSink write(byte[] bArr) {
        write(bArr, 0, bArr.length);
        return this;
    }

    @Override // okio.BufferedSink
    @NonNull
    public final BufferedSink write(byte[] bArr, int i, int i2) {
        Buffer buffer = this.f9441a;
        int min = Math.min(i2, (int) (((long) this.b) - buffer.size()));
        if (min > 0) {
            buffer.write(bArr, i, min);
        }
        return this;
    }

    @Override // okio.BufferedSink
    @NonNull
    public final BufferedSink write(@NonNull ByteString byteString, int i, int i2) {
        write(byteString.toByteArray(), i, i2);
        return this;
    }

    @Override // okio.BufferedSink
    @NonNull
    public final BufferedSink write(Source source, long j) {
        Buffer buffer = this.f9441a;
        long min = Math.min(j, ((long) this.b) - buffer.size());
        long min2 = Math.min(min, 4096L);
        long j2 = 0;
        while (j2 < min) {
            j2 = source.read(buffer, min2);
            if (j2 == -1) {
                break;
            }
        }
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        Buffer buffer = this.f9441a;
        int size = this.b - ((int) buffer.size());
        if (size >= byteBuffer.remaining()) {
            return buffer.write(byteBuffer);
        }
        byte[] bArr = new byte[size];
        byteBuffer.get(bArr);
        write(bArr, 0, size);
        return size;
    }

    @Override // okio.Sink
    @NonNull
    public final void write(Buffer buffer, long j) {
        Buffer buffer2 = this.f9441a;
        buffer2.write(buffer, Math.min(j, ((long) this.b) - buffer2.size()));
    }
}
