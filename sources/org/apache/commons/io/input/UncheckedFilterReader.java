package org.apache.commons.io.input;

import com.oplus.aiunit.vision.f67;
import com.oplus.aiunit.vision.kok;
import com.oplus.aiunit.vision.mok;
import com.oplus.aiunit.vision.nok;
import com.oplus.aiunit.vision.ook;
import com.oplus.aiunit.vision.qum;
import com.oplus.aiunit.vision.rok;
import java.io.FilterReader;
import java.io.Reader;
import java.nio.CharBuffer;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.function.IORunnable;
import org.apache.commons.io.function.Uncheck;
import org.apache.commons.io.input.UncheckedFilterReader;

/* loaded from: classes3.dex */
public final class UncheckedFilterReader extends FilterReader {

    /* loaded from: classes3.dex */
    public static class Builder extends AbstractStreamBuilder<UncheckedFilterReader, Builder> {
        public /* synthetic */ UncheckedFilterReader lambda$get$0() {
            return new UncheckedFilterReader(getReader());
        }

        @Override // org.apache.commons.io.function.IOSupplier
        public UncheckedFilterReader get() {
            return (UncheckedFilterReader) Uncheck.get(new rok(this));
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public /* synthetic */ void lambda$close$0() {
        super.close();
    }

    public /* synthetic */ void lambda$mark$1(int i) {
        super.mark(i);
    }

    public /* synthetic */ Integer lambda$read$2() {
        return Integer.valueOf(super.read());
    }

    public /* synthetic */ Integer lambda$read$3(char[] cArr) {
        return Integer.valueOf(super.read(cArr));
    }

    public /* synthetic */ Integer lambda$read$4(char[] cArr, int i, int i2) {
        return Integer.valueOf(super.read(cArr, i, i2));
    }

    public /* synthetic */ Integer lambda$read$5(CharBuffer charBuffer) {
        return Integer.valueOf(super.read(charBuffer));
    }

    public /* synthetic */ Boolean lambda$ready$6() {
        return Boolean.valueOf(super.ready());
    }

    public /* synthetic */ void lambda$reset$7() {
        super.reset();
    }

    public /* synthetic */ Long lambda$skip$8(long j) {
        return Long.valueOf(super.skip(j));
    }

    @Override // java.io.FilterReader, java.io.Closeable, java.io.Reader, java.lang.AutoCloseable
    public void close() {
        Uncheck.run(new IORunnable() { // from class: com.oplus.aiunit.vision.o4n
            @Override // org.apache.commons.io.function.IORunnable
            public final void run() {
                UncheckedFilterReader.this.lambda$close$0();
            }
        });
    }

    @Override // java.io.FilterReader, java.io.Reader
    public void mark(int i) {
        Uncheck.accept(new IOConsumer() { // from class: com.oplus.aiunit.vision.p4n
            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                UncheckedFilterReader.this.lambda$mark$1(((Integer) obj).intValue());
            }
        }, Integer.valueOf(i));
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read() {
        return ((Integer) Uncheck.get(new ook(this))).intValue();
    }

    @Override // java.io.FilterReader, java.io.Reader
    public boolean ready() {
        return ((Boolean) Uncheck.get(new mok(this, 12))).booleanValue();
    }

    @Override // java.io.FilterReader, java.io.Reader
    public void reset() {
        Uncheck.run(new IORunnable() { // from class: com.oplus.aiunit.vision.n4n
            @Override // org.apache.commons.io.function.IORunnable
            public final void run() {
                UncheckedFilterReader.this.lambda$reset$7();
            }
        });
    }

    @Override // java.io.FilterReader, java.io.Reader
    public long skip(long j) {
        return ((Long) Uncheck.apply(new qum(this), Long.valueOf(j))).longValue();
    }

    private UncheckedFilterReader(Reader reader) {
        super(reader);
    }

    @Override // java.io.Reader
    public int read(char[] cArr) {
        return ((Integer) Uncheck.apply(new kok(this, 7), cArr)).intValue();
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read(char[] cArr, int i, int i2) {
        return ((Integer) Uncheck.apply(new f67(this), cArr, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }

    @Override // java.lang.Readable, java.io.Reader
    public int read(CharBuffer charBuffer) {
        return ((Integer) Uncheck.apply(new nok(this), charBuffer)).intValue();
    }
}
