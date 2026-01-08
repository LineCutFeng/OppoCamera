package org.apache.commons.io.output;

import com.oplus.aiunit.vision.yi4;
import java.io.IOException;
import java.io.Writer;
import java.util.function.Supplier;
import org.apache.commons.io.function.Erase;
import org.apache.commons.io.output.BrokenWriter;

/* loaded from: classes3.dex */
public class BrokenWriter extends Writer {
    public static final BrokenWriter INSTANCE = new BrokenWriter();
    private final Supplier<Throwable> exceptionSupplier;

    public BrokenWriter() {
        this(new yi4(1));
    }

    public static /* synthetic */ Throwable lambda$new$0() {
        return new IOException("Broken writer");
    }

    private RuntimeException rethrow() {
        return Erase.rethrow(this.exceptionSupplier.get());
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw rethrow();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        throw rethrow();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        throw rethrow();
    }

    @Deprecated
    public BrokenWriter(IOException iOException) {
        this(new Supplier(iOException) { // from class: com.oplus.aiunit.vision.xf2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ IOException f12083a;

            {
                this.f12083a = r1;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return BrokenWriter.lambda$new$1(this.f12083a);
            }
        });
    }

    public BrokenWriter(Supplier<Throwable> supplier) {
        this.exceptionSupplier = supplier;
    }

    public BrokenWriter(Throwable th) {
        this(new Supplier(th) { // from class: com.oplus.aiunit.vision.yf2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Throwable f12532a;

            {
                this.f12532a = r1;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return BrokenWriter.lambda$new$2(this.f12532a);
            }
        });
    }

    public static /* synthetic */ Throwable lambda$new$1(IOException iOException) {
        return iOException;
    }

    public static /* synthetic */ Throwable lambda$new$2(Throwable th) {
        return th;
    }
}
