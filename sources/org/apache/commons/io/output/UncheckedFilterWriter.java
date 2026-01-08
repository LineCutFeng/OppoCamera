package org.apache.commons.io.output;

import com.oplus.aiunit.vision.e4n;
import com.oplus.aiunit.vision.f4n;
import com.oplus.aiunit.vision.pnk;
import com.oplus.aiunit.vision.rnk;
import com.oplus.aiunit.vision.unk;
import com.oplus.aiunit.vision.vf9;
import com.oplus.aiunit.vision.vnk;
import java.io.FilterWriter;
import java.io.Writer;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.function.IORunnable;
import org.apache.commons.io.function.Uncheck;
import org.apache.commons.io.output.UncheckedFilterWriter;

/* loaded from: classes3.dex */
public final class UncheckedFilterWriter extends FilterWriter {

    /* loaded from: classes3.dex */
    public static class Builder extends AbstractStreamBuilder<UncheckedFilterWriter, Builder> {
        @Override // org.apache.commons.io.function.IOSupplier
        public UncheckedFilterWriter get() {
            return new UncheckedFilterWriter(getWriter());
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public /* synthetic */ Writer lambda$append$0(char c) {
        return super.append(c);
    }

    public /* synthetic */ Writer lambda$append$1(CharSequence charSequence) {
        return super.append(charSequence);
    }

    public /* synthetic */ Writer lambda$append$2(CharSequence charSequence, int i, int i2) {
        return super.append(charSequence, i, i2);
    }

    public /* synthetic */ void lambda$close$3() {
        super.close();
    }

    public /* synthetic */ void lambda$flush$4() {
        super.flush();
    }

    public /* synthetic */ void lambda$write$5(char[] cArr) {
        super.write(cArr);
    }

    public /* synthetic */ void lambda$write$6(char[] cArr, int i, int i2) {
        super.write(cArr, i, i2);
    }

    public /* synthetic */ void lambda$write$7(int i) {
        super.write(i);
    }

    public /* synthetic */ void lambda$write$8(String str) {
        super.write(str);
    }

    public /* synthetic */ void lambda$write$9(String str, int i, int i2) {
        super.write(str, i, i2);
    }

    @Override // java.io.FilterWriter, java.io.Closeable, java.io.Writer, java.lang.AutoCloseable
    public void close() {
        Uncheck.run(new e4n(this, 1));
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Flushable
    public void flush() {
        Uncheck.run(new IORunnable() { // from class: com.oplus.aiunit.vision.s4n
            @Override // org.apache.commons.io.function.IORunnable
            public final void run() {
                UncheckedFilterWriter.this.lambda$flush$4();
            }
        });
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        Uncheck.accept(new IOConsumer() { // from class: com.oplus.aiunit.vision.r4n
            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                UncheckedFilterWriter.this.lambda$write$5((char[]) obj);
            }
        }, cArr);
    }

    private UncheckedFilterWriter(Writer writer) {
        super(writer);
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        Uncheck.accept(new pnk(this), cArr, Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(int i) {
        Uncheck.accept(new IOConsumer() { // from class: com.oplus.aiunit.vision.q4n
            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                UncheckedFilterWriter.this.lambda$write$7(((Integer) obj).intValue());
            }
        }, Integer.valueOf(i));
    }

    @Override // java.lang.Appendable, java.io.Writer
    public Writer append(char c) {
        return (Writer) Uncheck.apply(new rnk(this, 6), Character.valueOf(c));
    }

    @Override // java.io.Writer
    public void write(String str) {
        Uncheck.accept(new f4n(this, 1), str);
    }

    @Override // java.lang.Appendable, java.io.Writer
    public Writer append(CharSequence charSequence) {
        return (Writer) Uncheck.apply(new vf9(this, 6), charSequence);
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(String str, int i, int i2) {
        Uncheck.accept(new vnk(this), str, Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // java.lang.Appendable, java.io.Writer
    public Writer append(CharSequence charSequence, int i, int i2) {
        return (Writer) Uncheck.apply(new unk(this), charSequence, Integer.valueOf(i), Integer.valueOf(i2));
    }
}
