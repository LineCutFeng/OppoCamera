package com.oplus.aiunit.vision;

import android.util.Base64;

/* compiled from: IGPFileAccessor.kt */
/* loaded from: classes9.dex */
public final class bba {
    public static String a(String str) {
        try {
            return new String(Base64.decode(str, 0), "UTF-8");
        } catch (Exception e) {
            e.getMessage();
            return "";
        }
    }
}
