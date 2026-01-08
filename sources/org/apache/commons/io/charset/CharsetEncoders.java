package org.apache.commons.io.charset;

import com.oplus.aiunit.vision.sdi;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.function.Supplier;

/* loaded from: classes3.dex */
public final class CharsetEncoders {
    private CharsetEncoders() {
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CharsetEncoder lambda$toCharsetEncoder$0() {
        return Charset.defaultCharset().newEncoder();
    }

    public static CharsetEncoder toCharsetEncoder(CharsetEncoder charsetEncoder) {
        return toCharsetEncoder(charsetEncoder, new sdi(1));
    }

    public static CharsetEncoder toCharsetEncoder(CharsetEncoder charsetEncoder, Supplier<CharsetEncoder> supplier) {
        return charsetEncoder != null ? charsetEncoder : supplier.get();
    }
}
