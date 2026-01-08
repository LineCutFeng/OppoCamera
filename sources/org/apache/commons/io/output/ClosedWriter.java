package org.apache.commons.io.output;

import com.oplus.aiunit.vision.cic;
import java.io.IOException;
import java.io.Writer;

/* loaded from: classes3.dex */
public class ClosedWriter extends Writer {
    @Deprecated
    public static final ClosedWriter CLOSED_WRITER;
    public static final ClosedWriter INSTANCE;

    static {
        ClosedWriter closedWriter = new ClosedWriter();
        INSTANCE = closedWriter;
        CLOSED_WRITER = closedWriter;
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        throw new IOException("flush() failed: stream is closed");
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        StringBuilder sb = new StringBuilder("write(");
        sb.append(new String(cArr));
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        throw new IOException(cic.a(sb, i2, ") failed: stream is closed"));
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
