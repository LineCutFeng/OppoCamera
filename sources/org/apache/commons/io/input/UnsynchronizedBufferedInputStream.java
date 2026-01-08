package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* loaded from: classes3.dex */
public final class UnsynchronizedBufferedInputStream extends UnsynchronizedFilterInputStream {
    protected volatile byte[] buffer;
    protected int count;
    protected int markLimit;
    protected int markPos;
    protected int pos;

    /* loaded from: classes3.dex */
    public static class Builder extends AbstractStreamBuilder<UnsynchronizedBufferedInputStream, Builder> {
        @Override // org.apache.commons.io.function.IOSupplier
        public UnsynchronizedBufferedInputStream get() {
            return new UnsynchronizedBufferedInputStream(getInputStream(), getBufferSize());
        }
    }

    private int fillBuffer(InputStream inputStream, byte[] bArr) {
        int i;
        int i2 = this.markPos;
        if (i2 == -1 || this.pos - i2 >= (i = this.markLimit)) {
            int read = inputStream.read(bArr);
            if (read > 0) {
                this.markPos = -1;
                this.pos = 0;
                this.count = read;
            }
            return read;
        }
        if (i2 == 0 && i > bArr.length) {
            int length = bArr.length * 2;
            if (length <= i) {
                i = length;
            }
            byte[] bArr2 = new byte[i];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.buffer = bArr2;
            bArr = bArr2;
        } else if (i2 > 0) {
            System.arraycopy(bArr, i2, bArr, 0, bArr.length - i2);
        }
        int i3 = this.pos - this.markPos;
        this.pos = i3;
        this.markPos = 0;
        this.count = 0;
        int read2 = inputStream.read(bArr, i3, bArr.length - i3);
        int i4 = this.pos;
        if (read2 > 0) {
            i4 += read2;
        }
        this.count = i4;
        return read2;
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public int available() {
        InputStream inputStream = this.inputStream;
        if (this.buffer == null || inputStream == null) {
            throw new IOException("Stream is closed");
        }
        return inputStream.available() + (this.count - this.pos);
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.buffer = null;
        InputStream inputStream = this.inputStream;
        this.inputStream = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public byte[] getBuffer() {
        return this.buffer;
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public void mark(int i) {
        this.markLimit = i;
        this.markPos = this.pos;
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public int read() {
        byte[] bArr = this.buffer;
        InputStream inputStream = this.inputStream;
        if (bArr == null || inputStream == null) {
            throw new IOException("Stream is closed");
        } else if (this.pos >= this.count && fillBuffer(inputStream, bArr) == -1) {
            return -1;
        } else {
            if (bArr == this.buffer || (bArr = this.buffer) != null) {
                int i = this.count;
                int i2 = this.pos;
                if (i - i2 <= 0) {
                    return -1;
                }
                this.pos = i2 + 1;
                return bArr[i2] & 255;
            }
            throw new IOException("Stream is closed");
        }
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public void reset() {
        if (this.buffer != null) {
            int i = this.markPos;
            if (-1 != i) {
                this.pos = i;
                return;
            }
            throw new IOException("Mark has been invalidated");
        }
        throw new IOException("Stream is closed");
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public long skip(long j) {
        byte[] bArr = this.buffer;
        InputStream inputStream = this.inputStream;
        if (bArr == null) {
            throw new IOException("Stream is closed");
        } else if (j < 1) {
            return 0;
        } else {
            if (inputStream != null) {
                int i = this.count;
                int i2 = this.pos;
                if (((long) (i - i2)) >= j) {
                    this.pos = i2 + ((int) j);
                    return j;
                }
                int i3 = i - i2;
                this.pos = i;
                if (this.markPos == -1 || j > ((long) this.markLimit)) {
                    long j2 = (long) i3;
                    return inputStream.skip(j - j2) + j2;
                } else if (fillBuffer(inputStream, bArr) == -1) {
                    return (long) i3;
                } else {
                    int i4 = this.count;
                    int i5 = this.pos;
                    if (((long) (i4 - i5)) >= j - ((long) i3)) {
                        this.pos = (((int) j) - i3) + i5;
                        return j;
                    }
                    this.pos = i4;
                    return (long) ((i4 - i5) + i3);
                }
            } else {
                throw new IOException("Stream is closed");
            }
        }
    }

    private UnsynchronizedBufferedInputStream(InputStream inputStream, int i) {
        super(inputStream);
        this.markPos = -1;
        if (i > 0) {
            this.buffer = new byte[i];
            return;
        }
        throw new IllegalArgumentException("Size must be > 0");
    }

    @Override // org.apache.commons.io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        byte[] bArr2 = this.buffer;
        if (bArr2 == null) {
            throw new IOException("Stream is closed");
        } else if (i > bArr.length - i2 || i < 0 || i2 < 0) {
            throw new IndexOutOfBoundsException();
        } else if (i2 == 0) {
            return 0;
        } else {
            InputStream inputStream = this.inputStream;
            if (inputStream != null) {
                int i5 = this.pos;
                int i6 = this.count;
                if (i5 < i6) {
                    int i7 = i6 - i5 >= i2 ? i2 : i6 - i5;
                    System.arraycopy(bArr2, i5, bArr, i, i7);
                    this.pos += i7;
                    if (i7 == i2 || inputStream.available() == 0) {
                        return i7;
                    }
                    i += i7;
                    i3 = i2 - i7;
                } else {
                    i3 = i2;
                }
                while (true) {
                    if (this.markPos == -1 && i3 >= bArr2.length) {
                        i4 = inputStream.read(bArr, i, i3);
                        if (i4 == -1) {
                            if (i3 == i2) {
                                return -1;
                            }
                            return i2 - i3;
                        }
                    } else if (fillBuffer(inputStream, bArr2) == -1) {
                        if (i3 == i2) {
                            return -1;
                        }
                        return i2 - i3;
                    } else if (bArr2 == this.buffer || (bArr2 = this.buffer) != null) {
                        int i8 = this.count;
                        int i9 = this.pos;
                        i4 = i8 - i9 >= i3 ? i3 : i8 - i9;
                        System.arraycopy(bArr2, i9, bArr, i, i4);
                        this.pos += i4;
                    } else {
                        throw new IOException("Stream is closed");
                    }
                    i3 -= i4;
                    if (i3 == 0) {
                        return i2;
                    }
                    if (inputStream.available() == 0) {
                        return i2 - i3;
                    }
                    i += i4;
                }
            } else {
                throw new IOException("Stream is closed");
            }
        }
    }
}
