package org.apache.commons.io.input;

import com.oplus.aiunit.vision.eq;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.io.InputStream;
import java.util.Objects;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* loaded from: classes3.dex */
public class UnsynchronizedByteArrayInputStream extends InputStream {
    public static final int END_OF_STREAM = -1;
    private final byte[] data;
    private final int eod;
    private int markedOffset;
    private int offset;

    /* loaded from: classes3.dex */
    public static class Builder extends AbstractStreamBuilder<UnsynchronizedByteArrayInputStream, Builder> {
        private int length;
        private int offset;

        public Builder setLength(int i) {
            if (i >= 0) {
                this.length = i;
                return this;
            }
            throw new IllegalArgumentException("length cannot be negative");
        }

        public Builder setOffset(int i) {
            if (i >= 0) {
                this.offset = i;
                return this;
            }
            throw new IllegalArgumentException("offset cannot be negative");
        }

        @Override // org.apache.commons.io.function.IOSupplier
        public UnsynchronizedByteArrayInputStream get() {
            return new UnsynchronizedByteArrayInputStream(checkOrigin().getByteArray(), this.offset, this.length);
        }

        @Override // org.apache.commons.io.build.AbstractOriginSupplier
        public Builder setByteArray(byte[] bArr) {
            Objects.requireNonNull(bArr, "origin");
            this.length = bArr.length;
            return (Builder) super.setByteArray(bArr);
        }
    }

    @Deprecated
    public UnsynchronizedByteArrayInputStream(byte[] bArr) {
        this(bArr, bArr.length, 0, 0);
    }

    public static Builder builder() {
        return new Builder();
    }

    private static int minPosLen(byte[] bArr, int i) {
        int i2;
        requireNonNegative(i, IndexProtocol.CONFIG_DFT_VAL);
        if (bArr.length > 0) {
            i2 = bArr.length;
        } else {
            i2 = i;
        }
        return Math.min(i, i2);
    }

    private static int requireNonNegative(int i, String str) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException(eq.a(str, " cannot be negative"));
    }

    @Override // java.io.InputStream
    public int available() {
        int i = this.offset;
        int i2 = this.eod;
        if (i < i2) {
            return i2 - i;
        }
        return 0;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.markedOffset = this.offset;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        int i = this.offset;
        if (i >= this.eod) {
            return -1;
        }
        byte[] bArr = this.data;
        this.offset = i + 1;
        return bArr[i] & 255;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.offset = this.markedOffset;
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        if (j >= 0) {
            int i = this.eod;
            int i2 = this.offset;
            long j2 = (long) (i - i2);
            if (j < j2) {
                j2 = j;
            }
            this.offset = Math.addExact(i2, Math.toIntExact(j));
            return j2;
        }
        throw new IllegalArgumentException("Skipping backward is not supported");
    }

    @Deprecated
    public UnsynchronizedByteArrayInputStream(byte[] bArr, int i) {
        this(bArr, bArr.length, Math.min(requireNonNegative(i, "offset"), minPosLen(bArr, i)), minPosLen(bArr, i));
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        Objects.requireNonNull(bArr, "dest");
        return read(bArr, 0, bArr.length);
    }

    @Deprecated
    public UnsynchronizedByteArrayInputStream(byte[] bArr, int i, int i2) {
        requireNonNegative(i, "offset");
        requireNonNegative(i2, SearchProtocol.QUERY_LENGTH);
        Objects.requireNonNull(bArr, "data");
        this.data = bArr;
        this.eod = Math.min(minPosLen(bArr, i) + i2, bArr.length);
        this.offset = minPosLen(bArr, i);
        this.markedOffset = minPosLen(bArr, i);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        Objects.requireNonNull(bArr, "dest");
        if (i < 0 || i2 < 0 || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = this.offset;
        int i4 = this.eod;
        if (i3 >= i4) {
            return -1;
        }
        int i5 = i4 - i3;
        if (i2 >= i5) {
            i2 = i5;
        }
        if (i2 <= 0) {
            return 0;
        }
        System.arraycopy(this.data, i3, bArr, i, i2);
        this.offset += i2;
        return i2;
    }

    private UnsynchronizedByteArrayInputStream(byte[] bArr, int i, int i2, int i3) {
        Objects.requireNonNull(bArr, "data");
        this.data = bArr;
        this.eod = i;
        this.offset = i2;
        this.markedOffset = i3;
    }
}
