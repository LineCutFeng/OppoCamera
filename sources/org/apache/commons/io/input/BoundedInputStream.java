package org.apache.commons.io.input;

import java.io.FilterInputStream;
import java.io.InputStream;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* loaded from: classes3.dex */
public class BoundedInputStream extends ProxyInputStream {
    private long count;
    private long mark;
    private final long maxCount;
    private boolean propagateClose;

    /* loaded from: classes3.dex */
    public static abstract class AbstractBuilder<T extends AbstractBuilder<T>> extends AbstractStreamBuilder<BoundedInputStream, T> {
        private long count;
        private long maxCount = -1;
        private boolean propagateClose = true;

        public long getCount() {
            return this.count;
        }

        public long getMaxCount() {
            return this.maxCount;
        }

        public boolean isPropagateClose() {
            return this.propagateClose;
        }

        public T setCount(long j) {
            this.count = Math.max(0L, j);
            return (T) ((AbstractBuilder) asThis());
        }

        public T setMaxCount(long j) {
            this.maxCount = Math.max(-1L, j);
            return (T) ((AbstractBuilder) asThis());
        }

        public T setPropagateClose(boolean z) {
            this.propagateClose = z;
            return (T) ((AbstractBuilder) asThis());
        }
    }

    /* loaded from: classes3.dex */
    public static class Builder extends AbstractBuilder<Builder> {
        /* Return type fixed from 'org.apache.commons.io.input.BoundedInputStream$AbstractBuilder' to match base method */
        /* JADX WARN: Type inference failed for: r0v1, types: [org.apache.commons.io.input.BoundedInputStream$AbstractBuilder, org.apache.commons.io.input.BoundedInputStream$Builder] */
        @Override // org.apache.commons.io.input.BoundedInputStream.AbstractBuilder
        public /* bridge */ /* synthetic */ Builder setCount(long j) {
            return super.setCount(j);
        }

        /* Return type fixed from 'org.apache.commons.io.input.BoundedInputStream$AbstractBuilder' to match base method */
        /* JADX WARN: Type inference failed for: r0v1, types: [org.apache.commons.io.input.BoundedInputStream$AbstractBuilder, org.apache.commons.io.input.BoundedInputStream$Builder] */
        @Override // org.apache.commons.io.input.BoundedInputStream.AbstractBuilder
        public /* bridge */ /* synthetic */ Builder setMaxCount(long j) {
            return super.setMaxCount(j);
        }

        /* Return type fixed from 'org.apache.commons.io.input.BoundedInputStream$AbstractBuilder' to match base method */
        /* JADX WARN: Type inference failed for: r0v1, types: [org.apache.commons.io.input.BoundedInputStream$AbstractBuilder, org.apache.commons.io.input.BoundedInputStream$Builder] */
        @Override // org.apache.commons.io.input.BoundedInputStream.AbstractBuilder
        public /* bridge */ /* synthetic */ Builder setPropagateClose(boolean z) {
            return super.setPropagateClose(z);
        }

        @Override // org.apache.commons.io.function.IOSupplier
        public BoundedInputStream get() {
            return new BoundedInputStream(getInputStream(), getCount(), getMaxCount(), isPropagateClose());
        }
    }

    @Deprecated
    public BoundedInputStream(InputStream inputStream) {
        this(inputStream, -1);
    }

    public static Builder builder() {
        return new Builder();
    }

    private boolean isMaxCount() {
        if (this.maxCount < 0 || getCount() < this.maxCount) {
            return false;
        }
        return true;
    }

    private long toReadLen(long j) {
        long j2 = this.maxCount;
        if (j2 >= 0) {
            return Math.min(j, j2 - getCount());
        }
        return j;
    }

    @Override // org.apache.commons.io.input.ProxyInputStream
    public synchronized void afterRead(int i) {
        if (i != -1) {
            this.count += (long) i;
        }
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int available() {
        if (!isMaxCount()) {
            return ((FilterInputStream) this).in.available();
        }
        onMaxLength(this.maxCount, getCount());
        return 0;
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.Closeable, java.lang.AutoCloseable, java.io.InputStream
    public void close() {
        if (this.propagateClose) {
            ((FilterInputStream) this).in.close();
        }
    }

    public synchronized long getCount() {
        return this.count;
    }

    public long getMaxCount() {
        return this.maxCount;
    }

    @Deprecated
    public long getMaxLength() {
        return this.maxCount;
    }

    public long getRemaining() {
        return Math.max(0L, getMaxCount() - getCount());
    }

    public boolean isPropagateClose() {
        return this.propagateClose;
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        ((FilterInputStream) this).in.mark(i);
        this.mark = this.count;
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return ((FilterInputStream) this).in.markSupported();
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (!isMaxCount()) {
            return super.read();
        }
        onMaxLength(this.maxCount, getCount());
        return -1;
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        ((FilterInputStream) this).in.reset();
        this.count = this.mark;
    }

    @Deprecated
    public void setPropagateClose(boolean z) {
        this.propagateClose = z;
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) {
        long skip;
        skip = super.skip(toReadLen(j));
        this.count += skip;
        return skip;
    }

    @Override // java.lang.Object
    public String toString() {
        return ((FilterInputStream) this).in.toString();
    }

    @Deprecated
    public BoundedInputStream(InputStream inputStream, long j) {
        this(inputStream, 0, j, true);
    }

    public BoundedInputStream(InputStream inputStream, long j, long j2, boolean z) {
        super(inputStream);
        this.count = j;
        this.maxCount = j2;
        this.propagateClose = z;
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        if (!isMaxCount()) {
            return super.read(bArr, i, (int) toReadLen((long) i2));
        }
        onMaxLength(this.maxCount, getCount());
        return -1;
    }

    public void onMaxLength(long j, long j2) {
    }
}
