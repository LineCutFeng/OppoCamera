package org.apache.commons.io.output;

import com.oplus.aiunit.vision.fd3;
import java.io.FilterOutputStream;
import java.io.OutputStream;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.function.IORunnable;
import org.apache.commons.io.function.Uncheck;
import org.apache.commons.io.output.UncheckedFilterOutputStream;

/* loaded from: classes3.dex */
public final class UncheckedFilterOutputStream extends FilterOutputStream {

    /* loaded from: classes3.dex */
    public static class Builder extends AbstractStreamBuilder<UncheckedFilterOutputStream, Builder> {
        @Override // org.apache.commons.io.function.IOSupplier
        public UncheckedFilterOutputStream get() {
            return new UncheckedFilterOutputStream(getOutputStream());
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public /* synthetic */ void lambda$close$0() {
        super.close();
    }

    public /* synthetic */ void lambda$flush$1() {
        super.flush();
    }

    public /* synthetic */ void lambda$write$2(byte[] bArr) {
        super.write(bArr);
    }

    public /* synthetic */ void lambda$write$3(byte[] bArr, int i, int i2) {
        super.write(bArr, i, i2);
    }

    public /* synthetic */ void lambda$write$4(int i) {
        super.write(i);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Uncheck.run(new IORunnable() { // from class: com.oplus.aiunit.vision.j4n
            @Override // org.apache.commons.io.function.IORunnable
            public final void run() {
                UncheckedFilterOutputStream.this.lambda$close$0();
            }
        });
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() {
        Uncheck.run(new IORunnable() { // from class: com.oplus.aiunit.vision.l4n
            @Override // org.apache.commons.io.function.IORunnable
            public final void run() {
                UncheckedFilterOutputStream.this.lambda$flush$1();
            }
        });
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) {
        Uncheck.accept(new IOConsumer() { // from class: com.oplus.aiunit.vision.m4n
            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                UncheckedFilterOutputStream.this.lambda$write$2((byte[]) obj);
            }
        }, bArr);
    }

    private UncheckedFilterOutputStream(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        Uncheck.accept(new fd3(this, 6), bArr, Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) {
        Uncheck.accept(new IOConsumer() { // from class: com.oplus.aiunit.vision.k4n
            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                UncheckedFilterOutputStream.this.lambda$write$4(((Integer) obj).intValue());
            }
        }, Integer.valueOf(i));
    }
}
