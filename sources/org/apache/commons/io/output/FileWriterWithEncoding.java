package org.apache.commons.io.output;

import com.oplus.dmp.sdk.BusinessConstants;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.Objects;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* loaded from: classes3.dex */
public class FileWriterWithEncoding extends ProxyWriter {

    /* loaded from: classes3.dex */
    public static class Builder extends AbstractStreamBuilder<FileWriterWithEncoding, Builder> {
        private boolean append;
        private CharsetEncoder charsetEncoder = super.getCharset().newEncoder();

        public Builder setAppend(boolean z) {
            this.append = z;
            return this;
        }

        public Builder setCharsetEncoder(CharsetEncoder charsetEncoder) {
            this.charsetEncoder = charsetEncoder;
            return this;
        }

        @Override // org.apache.commons.io.function.IOSupplier
        public FileWriterWithEncoding get() {
            if (this.charsetEncoder == null || getCharset() == null || this.charsetEncoder.charset().equals(getCharset())) {
                Object obj = this.charsetEncoder;
                if (obj == null) {
                    obj = getCharset();
                }
                return new FileWriterWithEncoding(FileWriterWithEncoding.initWriter(checkOrigin().getFile(), obj, this.append));
            }
            throw new IllegalStateException(String.format("Mismatched Charset(%s) and CharsetEncoder(%s)", getCharset(), this.charsetEncoder.charset()));
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    /* access modifiers changed from: private */
    public static OutputStreamWriter initWriter(File file, Object obj, boolean z) {
        Objects.requireNonNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        boolean exists = file.exists();
        try {
            OutputStream newOutputStream = FileUtils.newOutputStream(file, z);
            if (obj != null && !(obj instanceof Charset)) {
                if (obj instanceof CharsetEncoder) {
                    return new OutputStreamWriter(newOutputStream, (CharsetEncoder) obj);
                }
                return new OutputStreamWriter(newOutputStream, (String) obj);
            }
            return new OutputStreamWriter(newOutputStream, Charsets.toCharset((Charset) obj));
        } catch (IOException | RuntimeException e) {
            try {
                IOUtils.close((Closeable) null);
            } catch (IOException e2) {
                e.addSuppressed(e2);
            }
            if (!exists) {
                FileUtils.deleteQuietly(file);
            }
            throw e;
        }
    }

    @Deprecated
    public FileWriterWithEncoding(File file, Charset charset) {
        this(file, charset, false);
    }

    @Deprecated
    public FileWriterWithEncoding(File file, Charset charset, boolean z) {
        this(initWriter(file, charset, z));
    }

    @Deprecated
    public FileWriterWithEncoding(File file, CharsetEncoder charsetEncoder) {
        this(file, charsetEncoder, false);
    }

    @Deprecated
    public FileWriterWithEncoding(File file, CharsetEncoder charsetEncoder, boolean z) {
        this(initWriter(file, charsetEncoder, z));
    }

    @Deprecated
    public FileWriterWithEncoding(File file, String str) {
        this(file, str, false);
    }

    @Deprecated
    public FileWriterWithEncoding(File file, String str, boolean z) {
        this(initWriter(file, str, z));
    }

    private FileWriterWithEncoding(OutputStreamWriter outputStreamWriter) {
        super(outputStreamWriter);
    }

    @Deprecated
    public FileWriterWithEncoding(String str, Charset charset) {
        this(new File(str), charset, false);
    }

    @Deprecated
    public FileWriterWithEncoding(String str, Charset charset, boolean z) {
        this(new File(str), charset, z);
    }

    @Deprecated
    public FileWriterWithEncoding(String str, CharsetEncoder charsetEncoder) {
        this(new File(str), charsetEncoder, false);
    }

    @Deprecated
    public FileWriterWithEncoding(String str, CharsetEncoder charsetEncoder, boolean z) {
        this(new File(str), charsetEncoder, z);
    }

    @Deprecated
    public FileWriterWithEncoding(String str, String str2) {
        this(new File(str), str2, false);
    }

    @Deprecated
    public FileWriterWithEncoding(String str, String str2, boolean z) {
        this(new File(str), str2, z);
    }
}
