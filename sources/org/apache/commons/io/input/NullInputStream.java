package org.apache.commons.io.input;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class NullInputStream extends InputStream {
    public static final NullInputStream INSTANCE = new NullInputStream();
    private boolean eof;
    private long mark;
    private final boolean markSupported;
    private long position;
    private long readLimit;
    private final long size;
    private final boolean throwEofException;

    public NullInputStream() {
        this(0, true, false);
    }

    private void checkThrowEof(String str) {
        if (this.throwEofException) {
            throw new EOFException(str);
        }
    }

    private int handleEof() {
        this.eof = true;
        checkThrowEof("handleEof()");
        return -1;
    }

    @Override // java.io.InputStream
    public int available() {
        long j = this.size - this.position;
        if (j <= 0) {
            return 0;
        }
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.eof = false;
        this.position = 0;
        this.mark = -1;
    }

    public long getPosition() {
        return this.position;
    }

    public long getSize() {
        return this.size;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        if (this.markSupported) {
            this.mark = this.position;
            this.readLimit = (long) i;
        } else {
            throw UnsupportedOperationExceptions.mark();
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.markSupported;
    }

    public int processByte() {
        return 0;
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.eof) {
            checkThrowEof("read()");
            return -1;
        }
        long j = this.position;
        if (j == this.size) {
            return handleEof();
        }
        this.position = j + 1;
        return processByte();
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        if (this.markSupported) {
            long j = this.mark;
            if (j < 0) {
                throw new IOException("No position has been marked");
            } else if (this.position <= this.readLimit + j) {
                this.position = j;
                this.eof = false;
            } else {
                throw new IOException("Marked position [" + this.mark + "] is no longer valid - passed the read limit [" + this.readLimit + "]");
            }
        } else {
            throw UnsupportedOperationExceptions.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        if (this.eof) {
            checkThrowEof("skip(long)");
            return -1;
        }
        long j2 = this.position;
        long j3 = this.size;
        if (j2 == j3) {
            return (long) handleEof();
        }
        long j4 = j2 + j;
        this.position = j4;
        if (j4 <= j3) {
            return j;
        }
        long j5 = j - (j4 - j3);
        this.position = j3;
        return j5;
    }

    public NullInputStream(long j) {
        this(j, true, false);
    }

    public NullInputStream(long j, boolean z, boolean z2) {
        this.mark = -1;
        this.size = j;
        this.markSupported = z;
        this.throwEofException = z2;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        if (this.eof) {
            checkThrowEof("read(byte[], int, int)");
            return -1;
        }
        long j = this.position;
        long j2 = this.size;
        if (j == j2) {
            return handleEof();
        }
        long j3 = j + ((long) i2);
        this.position = j3;
        if (j3 > j2) {
            i2 -= (int) (j3 - j2);
            this.position = j2;
        }
        processBytes(bArr, i, i2);
        return i2;
    }

    public void processBytes(byte[] bArr, int i, int i2) {
    }
}
