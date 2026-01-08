package com.oplus.aiunit.vision;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: OptvDevUtil.java */
/* loaded from: classes6.dex */
public final class wie {

    /* renamed from: a  reason: collision with root package name */
    public static x7a f11708a;
    public static final String b = bba.a("T25lUGx1c1RW");

    /* compiled from: OptvDevUtil.java */
    /* loaded from: classes6.dex */
    public static class a {
        public static String a(String str) {
            StringBuilder sb = new StringBuilder();
            if (str != null && !str.equals("")) {
                try {
                    for (byte b : MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(str.getBytes())) {
                        String upperCase = Integer.toHexString(b & 255).toUpperCase();
                        if (upperCase.length() == 1) {
                            sb.append("0");
                            sb.append(upperCase);
                        } else {
                            sb.append(upperCase);
                        }
                    }
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            return sb.toString();
        }
    }
}
