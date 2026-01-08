package org.apache.commons.io.input;

import com.oplus.aiunit.vision.wf2;
import java.io.IOException;
import java.io.Reader;
import java.util.function.Supplier;
import org.apache.commons.io.function.Erase;
import org.apache.commons.io.input.BrokenReader;

/* loaded from: classes3.dex */
public class BrokenReader extends Reader {
    public static final BrokenReader INSTANCE = new BrokenReader();
    private final Supplier<Throwable> exceptionSupplier;

    public BrokenReader() {
        this(new wf2());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Throwable lambda$new$0() {
        return new IOException("Broken reader");
    }

    private RuntimeException rethrow() {
        return Erase.rethrow(this.exceptionSupplier.get());
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw rethrow();
    }

    @Override // java.io.Reader
    public void mark(int i) {
        throw rethrow();
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i, int i2) {
        throw rethrow();
    }

    @Override // java.io.Reader
    public boolean ready() {
        throw rethrow();
    }

    @Override // java.io.Reader
    public void reset() {
        throw rethrow();
    }

    @Override // java.io.Reader
    public long skip(long j) {
        throw rethrow();
    }

    @Deprecated
    public BrokenReader(IOException iOException) {
        this(new Supplier(iOException) { // from class: com.oplus.aiunit.vision.uf2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ IOException f10780a;

            {
                this.f10780a = r1;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return BrokenReader.lambda$new$1(this.f10780a);
            }
        });
    }

    public BrokenReader(Supplier<Throwable> supplier) {
        this.exceptionSupplier = supplier;
    }

    public BrokenReader(Throwable th) {
        this(new Supplier(th) { // from class: com.oplus.aiunit.vision.vf2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Throwable f11229a;

            {
                this.f11229a = r1;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return BrokenReader.lambda$new$2(this.f11229a);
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
