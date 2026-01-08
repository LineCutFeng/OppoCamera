package org.apache.commons.io.input;

import com.oplus.aiunit.vision.e4n;
import com.oplus.aiunit.vision.f4n;
import com.oplus.aiunit.vision.pnk;
import com.oplus.aiunit.vision.rnk;
import com.oplus.aiunit.vision.s8n;
import com.oplus.aiunit.vision.snk;
import com.oplus.aiunit.vision.vnk;
import com.oplus.aiunit.vision.wnk;
import com.oplus.aiunit.vision.xnk;
import com.oplus.aiunit.vision.znk;
import java.io.BufferedReader;
import java.io.Reader;
import java.nio.CharBuffer;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.io.function.IORunnable;
import org.apache.commons.io.function.Uncheck;
import org.apache.commons.io.input.UncheckedBufferedReader;

/* loaded from: classes3.dex */
public final class UncheckedBufferedReader extends BufferedReader {

    /* loaded from: classes3.dex */
    public static class Builder extends AbstractStreamBuilder<UncheckedBufferedReader, Builder> {
        public /* synthetic */ UncheckedBufferedReader lambda$get$0() {
            return new UncheckedBufferedReader(getReader(), getBufferSize());
        }

        @Override // org.apache.commons.io.function.IOSupplier
        public UncheckedBufferedReader get() {
            return (UncheckedBufferedReader) Uncheck.get(new s8n(this));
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

    public /* synthetic */ String lambda$readLine$6() {
        return super.readLine();
    }

    public /* synthetic */ Boolean lambda$ready$7() {
        return Boolean.valueOf(super.ready());
    }

    public /* synthetic */ void lambda$reset$8() {
        super.reset();
    }

    public /* synthetic */ Long lambda$skip$9(long j) {
        return Long.valueOf(super.skip(j));
    }

    @Override // java.io.BufferedReader, java.io.Closeable, java.io.Reader, java.lang.AutoCloseable
    public void close() {
        Uncheck.run(new IORunnable() { // from class: com.oplus.aiunit.vision.g4n
            @Override // org.apache.commons.io.function.IORunnable
            public final void run() {
                UncheckedBufferedReader.this.lambda$close$0();
            }
        });
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public void mark(int i) {
        Uncheck.accept(new f4n(this, 0), Integer.valueOf(i));
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public int read() {
        return ((Integer) Uncheck.get(new znk(this))).intValue();
    }

    @Override // java.io.BufferedReader
    public String readLine() {
        return (String) Uncheck.get(new vnk(this));
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public boolean ready() {
        return ((Boolean) Uncheck.get(new xnk(this, 3))).booleanValue();
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public void reset() {
        Uncheck.run(new e4n(this, 0));
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public long skip(long j) {
        return ((Long) Uncheck.apply(new rnk(this, 5), Long.valueOf(j))).longValue();
    }

    private UncheckedBufferedReader(Reader reader, int i) {
        super(reader, i);
    }

    @Override // java.io.Reader
    public int read(char[] cArr) {
        return ((Integer) Uncheck.apply(new wnk(this, 6), cArr)).intValue();
    }

    @Override // java.io.BufferedReader, java.io.Reader
    public int read(char[] cArr, int i, int i2) {
        return ((Integer) Uncheck.apply(new pnk(this), cArr, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }

    @Override // java.lang.Readable, java.io.Reader
    public int read(CharBuffer charBuffer) {
        return ((Integer) Uncheck.apply(new snk(this), charBuffer)).intValue();
    }
}
