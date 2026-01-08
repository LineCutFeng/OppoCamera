package com.oplus.aiunit.vision;

import java.nio.charset.Charset;
import org.apache.commons.codec.CharEncoding;

/* loaded from: classes4.dex */
public final class jeo {
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f5871a = Charset.forName("UTF-16");
    @Deprecated
    public static final Charset b = Charset.forName(CharEncoding.UTF_16BE);
    @Deprecated
    public static final Charset c = Charset.forName("UTF-16LE");
    @Deprecated
    public static final Charset d = Charset.forName("UTF-8");

    static {
        Charset.forName("ISO-8859-1");
        Charset.forName("US-ASCII");
    }
}
