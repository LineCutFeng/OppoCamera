package org.apache.commons.io.input;

import java.io.FilterInputStream;
import java.io.InputStream;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* loaded from: classes3.dex */
public class AutoCloseInputStream extends ProxyInputStream {

    /* loaded from: classes3.dex */
    public static class Builder extends AbstractStreamBuilder<AutoCloseInputStream, Builder> {
        @Override // org.apache.commons.io.function.IOSupplier
        public AutoCloseInputStream get() {
            return new AutoCloseInputStream(getInputStream());
        }
    }

    @Deprecated
    public AutoCloseInputStream(InputStream inputStream) {
        super(inputStream);
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override // org.apache.commons.io.input.ProxyInputStream
    public void afterRead(int i) {
        if (i == -1) {
            close();
        }
    }

    @Override // org.apache.commons.io.input.ProxyInputStream, java.io.FilterInputStream, java.io.Closeable, java.lang.AutoCloseable, java.io.InputStream
    public void close() {
        ((FilterInputStream) this).in.close();
        ((FilterInputStream) this).in = ClosedInputStream.INSTANCE;
    }

    @Override // java.lang.Object
    public void finalize() {
        close();
        super.finalize();
    }
}
