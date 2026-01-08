package org.apache.commons.io.build;

import com.oplus.aiunit.vision.hq;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.function.IntUnaryOperator;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.io.file.PathUtils;

/* loaded from: classes3.dex */
public abstract class AbstractStreamBuilder<T, B extends AbstractStreamBuilder<T, B>> extends AbstractOriginSupplier<T, B> {
    private static final int DEFAULT_MAX_VALUE = Integer.MAX_VALUE;
    private static final OpenOption[] DEFAULT_OPEN_OPTIONS = PathUtils.EMPTY_OPEN_OPTION_ARRAY;
    private IntUnaryOperator bufferSizeChecker;
    private final IntUnaryOperator defaultSizeChecker;
    private int bufferSize = 8192;
    private int bufferSizeDefault = 8192;
    private int bufferSizeMax = Integer.MAX_VALUE;
    private Charset charset = Charset.defaultCharset();
    private Charset charsetDefault = Charset.defaultCharset();
    private OpenOption[] openOptions = DEFAULT_OPEN_OPTIONS;

    public AbstractStreamBuilder() {
        hq hqVar = new IntUnaryOperator() { // from class: com.oplus.aiunit.vision.hq
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i) {
                return AbstractStreamBuilder.this.lambda$new$0(i);
            }
        };
        this.defaultSizeChecker = hqVar;
        this.bufferSizeChecker = hqVar;
    }

    private int checkBufferSize(int i) {
        return this.bufferSizeChecker.applyAsInt(i);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int lambda$new$0(int i) {
        int i2 = this.bufferSizeMax;
        if (i > i2) {
            return throwIae(i, i2);
        }
        return i;
    }

    private int throwIae(int i, int i2) {
        throw new IllegalArgumentException(String.format("Request %,d exceeds maximum %,d", Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public int getBufferSize() {
        return this.bufferSize;
    }

    public int getBufferSizeDefault() {
        return this.bufferSizeDefault;
    }

    public CharSequence getCharSequence() {
        return checkOrigin().getCharSequence(getCharset());
    }

    public Charset getCharset() {
        return this.charset;
    }

    public Charset getCharsetDefault() {
        return this.charsetDefault;
    }

    public InputStream getInputStream() {
        return checkOrigin().getInputStream(getOpenOptions());
    }

    public OpenOption[] getOpenOptions() {
        return this.openOptions;
    }

    public OutputStream getOutputStream() {
        return checkOrigin().getOutputStream(getOpenOptions());
    }

    public Path getPath() {
        return checkOrigin().getPath();
    }

    public Reader getReader() {
        return checkOrigin().getReader(getCharset());
    }

    public Writer getWriter() {
        return checkOrigin().getWriter(getCharset(), getOpenOptions());
    }

    public B setBufferSize(int i) {
        if (i <= 0) {
            i = this.bufferSizeDefault;
        }
        this.bufferSize = checkBufferSize(i);
        return (B) ((AbstractStreamBuilder) asThis());
    }

    public B setBufferSizeChecker(IntUnaryOperator intUnaryOperator) {
        if (intUnaryOperator == null) {
            intUnaryOperator = this.defaultSizeChecker;
        }
        this.bufferSizeChecker = intUnaryOperator;
        return (B) ((AbstractStreamBuilder) asThis());
    }

    public B setBufferSizeDefault(int i) {
        this.bufferSizeDefault = i;
        return (B) ((AbstractStreamBuilder) asThis());
    }

    public B setBufferSizeMax(int i) {
        if (i <= 0) {
            i = Integer.MAX_VALUE;
        }
        this.bufferSizeMax = i;
        return (B) ((AbstractStreamBuilder) asThis());
    }

    public B setCharset(Charset charset) {
        this.charset = Charsets.toCharset(charset, this.charsetDefault);
        return (B) ((AbstractStreamBuilder) asThis());
    }

    public B setCharsetDefault(Charset charset) {
        this.charsetDefault = charset;
        return (B) ((AbstractStreamBuilder) asThis());
    }

    public B setOpenOptions(OpenOption... openOptionArr) {
        if (openOptionArr == null) {
            openOptionArr = DEFAULT_OPEN_OPTIONS;
        }
        this.openOptions = openOptionArr;
        return (B) ((AbstractStreamBuilder) asThis());
    }

    public B setBufferSize(Integer num) {
        setBufferSize(num != null ? num.intValue() : this.bufferSizeDefault);
        return (B) ((AbstractStreamBuilder) asThis());
    }

    public B setCharset(String str) {
        return setCharset(Charsets.toCharset(str, this.charsetDefault));
    }
}
