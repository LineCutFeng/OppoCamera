package com.oplus.decoder;

import com.oplus.aiunit.vision.tsb;

/* loaded from: classes7.dex */
public class CommonCodec {
    static {
        tsb.b("oplus_gifdecoder");
    }

    public static native byte[] decodeByteArray(byte[] bArr);

    public static native void dumpLstat(String str);

    public static native byte[] encodeByteArray(byte[] bArr);
}
