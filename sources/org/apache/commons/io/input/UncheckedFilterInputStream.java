package org.apache.commons.io.input;

import com.oplus.aiunit.vision.bok;
import com.oplus.aiunit.vision.cok;
import com.oplus.aiunit.vision.dok;
import com.oplus.aiunit.vision.eok;
import com.oplus.aiunit.vision.gok;
import com.oplus.aiunit.vision.hok;
import java.io.FilterInputStream;
import java.io.InputStream;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.io.function.IORunnable;
import org.apache.commons.io.function.Uncheck;
import org.apache.commons.io.input.UncheckedFilterInputStream;

/* loaded from: classes3.dex */
public final class UncheckedFilterInputStream extends FilterInputStream {

    /* loaded from: classes3.dex */
    public static class Builder extends AbstractStreamBuilder<UncheckedFilterInputStream, Builder> {
        public /* synthetic */ UncheckedFilterInputStream lambda$get$0() {
            return new UncheckedFilterInputStream(getInputStream());
        }

        @Override // org.apache.commons.io.function.IOSupplier
        public UncheckedFilterInputStream get() {
            return (UncheckedFilterInputStream) Uncheck.get(new hok(this, 9));
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public /* synthetic */ Integer lambda$available$0() {
        return Integer.valueOf(super.available());
    }

    public /* synthetic */ void lambda$close$1() {
        super.close();
    }

    public /* synthetic */ Integer lambda$read$2() {
        return Integer.valueOf(super.read());
    }

    public /* synthetic */ Integer lambda$read$3(byte[] bArr) {
        return Integer.valueOf(super.read(bArr));
    }

    public /* synthetic */ Integer lambda$read$4(byte[] bArr, int i, int i2) {
        return Integer.valueOf(super.read(bArr, i, i2));
    }

    public /* synthetic */ void lambda$reset$5() {
        super.reset();
    }

    public /* synthetic */ Long lambda$skip$6(long j) {
        return Long.valueOf(super.skip(j));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        return ((Integer) Uncheck.get(new dok(this))).intValue();
    }

    @Override // java.io.FilterInputStream, java.io.Closeable, java.lang.AutoCloseable, java.io.InputStream
    public void close() {
        Uncheck.run(new IORunnable() { // from class: com.oplus.aiunit.vision.i4n
            @Override // org.apache.commons.io.function.IORunnable
            public final void run() {
                UncheckedFilterInputStream.this.lambda$close$1();
            }
        });
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        return ((Integer) Uncheck.get(new eok(this, 6))).intValue();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        Uncheck.run(new IORunnable() { // from class: com.oplus.aiunit.vision.h4n
            @Override // org.apache.commons.io.function.IORunnable
            public final void run() {
                UncheckedFilterInputStream.this.lambda$reset$5();
            }
        });
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) {
        return ((Long) Uncheck.apply(new bok(this), Long.valueOf(j))).longValue();
    }

    private UncheckedFilterInputStream(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return ((Integer) Uncheck.apply(new cok(this), bArr)).intValue();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        return ((Integer) Uncheck.apply(new gok(this), bArr, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }
}
