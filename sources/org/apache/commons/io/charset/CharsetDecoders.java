package org.apache.commons.io.charset;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;

/* loaded from: classes3.dex */
public final class CharsetDecoders {
    private CharsetDecoders() {
    }

    public static CharsetDecoder toCharsetDecoder(CharsetDecoder charsetDecoder) {
        if (charsetDecoder != null) {
            return charsetDecoder;
        }
        return Charset.defaultCharset().newDecoder();
    }
}
