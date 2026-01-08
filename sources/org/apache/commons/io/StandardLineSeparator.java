package org.apache.commons.io;

import com.baidu.mapapi.http.HttpClient;
import java.nio.charset.Charset;
import java.util.Objects;

/* loaded from: classes3.dex */
public enum StandardLineSeparator {
    CR("\r"),
    CRLF(HttpClient.NEWLINE),
    LF("\n");
    
    private final String lineSeparator;

    StandardLineSeparator(String str) {
        Objects.requireNonNull(str, "lineSeparator");
        this.lineSeparator = str;
    }

    public byte[] getBytes(Charset charset) {
        return this.lineSeparator.getBytes(charset);
    }

    public String getString() {
        return this.lineSeparator;
    }
}
