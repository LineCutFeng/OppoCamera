package org.apache.commons.io.output;

import com.oplus.aiunit.vision.pbc;
import com.oplus.aiunit.vision.qbc;
import java.io.IOException;
import java.io.OutputStream;
import java.util.function.Supplier;
import org.apache.commons.io.function.Erase;
import org.apache.commons.io.output.BrokenOutputStream;

/* loaded from: classes3.dex */
public class BrokenOutputStream extends OutputStream {
    public static final BrokenOutputStream INSTANCE = new BrokenOutputStream();
    private final Supplier<Throwable> exceptionSupplier;

    public BrokenOutputStream() {
        this(new qbc(1));
    }

    public static /* synthetic */ Throwable lambda$new$0() {
        return new IOException("Broken output stream");
    }

    private RuntimeException rethrow() {
        return Erase.rethrow(this.exceptionSupplier.get());
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw rethrow();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        throw rethrow();
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        throw rethrow();
    }

    @Deprecated
    public BrokenOutputStream(IOException iOException) {
        this(new pbc(iOException, 1));
    }

    public BrokenOutputStream(Supplier<Throwable> supplier) {
        this.exceptionSupplier = supplier;
    }

    public BrokenOutputStream(Throwable th) {
        this(new Supplier(th) { // from class: com.oplus.aiunit.vision.tf2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Throwable f10320a;

            {
                this.f10320a = r1;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return BrokenOutputStream.lambda$new$2(this.f10320a);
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
