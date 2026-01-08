package com.oplus.aiunit.vision;

import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import javax.crypto.KeyGenerator;

/* compiled from: CloudAesUtils.java */
/* loaded from: classes6.dex */
public final class kd3 {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f6265a = Charset.forName("UTF-8");
    public static final byte[] b;
    public static final byte[] c;

    static {
        byte[] bArr;
        try {
            KeyGenerator instance = KeyGenerator.getInstance("AES");
            instance.init(256);
            bArr = instance.generateKey().getEncoded();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            bArr = null;
        }
        b = bArr;
        c = (System.currentTimeMillis() + "9006226459125874").substring(0, 16).getBytes(f6265a);
    }
}
