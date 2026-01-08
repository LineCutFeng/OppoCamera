package org.apache.commons.io.input.buffer;

import com.oplus.aiunit.vision.bic;
import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.Objects;
import org.apache.commons.io.IOUtils;

/* loaded from: classes3.dex */
public class CircularBufferInputStream extends FilterInputStream {
    protected final CircularByteBuffer buffer;
    protected final int bufferSize;
    private boolean eof;

    public CircularBufferInputStream(InputStream inputStream) {
        this(inputStream, 8192);
    }

    @Override // java.io.FilterInputStream, java.io.Closeable, java.lang.AutoCloseable, java.io.InputStream
    public void close() {
        super.close();
        this.eof = true;
        this.buffer.clear();
    }

    public void fillBuffer() {
        if (!this.eof) {
            int space = this.buffer.getSpace();
            byte[] byteArray = IOUtils.byteArray(space);
            while (space > 0) {
                int read = ((FilterInputStream) this).in.read(byteArray, 0, space);
                if (read == -1) {
                    this.eof = true;
                    return;
                } else if (read > 0) {
                    this.buffer.add(byteArray, 0, read);
                    space -= read;
                }
            }
        }
    }

    public boolean haveBytes(int i) {
        if (this.buffer.getCurrentNumberOfBytes() < i) {
            fillBuffer();
        }
        return this.buffer.hasBytes();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (!haveBytes(1)) {
            return -1;
        }
        return this.buffer.read() & 255;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CircularBufferInputStream(InputStream inputStream, int i) {
        super(inputStream);
        Objects.requireNonNull(inputStream, "inputStream");
        if (i > 0) {
            this.buffer = new CircularByteBuffer(i);
            this.bufferSize = i;
            this.eof = false;
            return;
        }
        throw new IllegalArgumentException(bic.a("Illegal bufferSize: ", i));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        Objects.requireNonNull(bArr, "targetBuffer");
        if (i < 0) {
            throw new IllegalArgumentException("Offset must not be negative");
        } else if (i2 < 0) {
            throw new IllegalArgumentException("Length must not be negative");
        } else if (!haveBytes(i2)) {
            return -1;
        } else {
            int min = Math.min(i2, this.buffer.getCurrentNumberOfBytes());
            for (int i3 = 0; i3 < min; i3++) {
                bArr[i + i3] = this.buffer.read();
            }
            return min;
        }
    }
}
