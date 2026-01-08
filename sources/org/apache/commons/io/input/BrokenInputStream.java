package org.apache.commons.io.input;

import com.oplus.aiunit.vision.qf2;
import java.io.IOException;
import java.io.InputStream;
import java.util.function.Supplier;
import org.apache.commons.io.function.Erase;
import org.apache.commons.io.input.BrokenInputStream;

/* loaded from: classes3.dex */
public class BrokenInputStream extends InputStream {
    public static final BrokenInputStream INSTANCE = new BrokenInputStream();
    private final Supplier<Throwable> exceptionSupplier;

    public BrokenInputStream() {
        this(new qf2());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Throwable lambda$new$0() {
        return new IOException("Broken input stream");
    }

    private RuntimeException rethrow() {
        return Erase.rethrow(this.exceptionSupplier.get());
    }

    @Override // java.io.InputStream
    public int available() {
        throw rethrow();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw rethrow();
    }

    @Override // java.io.InputStream
    public int read() {
        throw rethrow();
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        throw rethrow();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        throw rethrow();
    }

    @Deprecated
    public BrokenInputStream(IOException iOException) {
        this(new Supplier(iOException) { // from class: com.oplus.aiunit.vision.rf2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ IOException f9440a;

            {
                this.f9440a = r1;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return BrokenInputStream.lambda$new$1(this.f9440a);
            }
        });
    }

    public BrokenInputStream(Supplier<Throwable> supplier) {
        this.exceptionSupplier = supplier;
    }

    public BrokenInputStream(Throwable th) {
        this(new Supplier(th) { // from class: com.oplus.aiunit.vision.sf2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Throwable f9885a;

            {
                this.f9885a = r1;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return BrokenInputStream.lambda$new$2(this.f9885a);
            }
        });
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Throwable lambda$new$1(IOException iOException) {
        return iOException;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Throwable lambda$new$2(Throwable th) {
        return th;
    }
}
