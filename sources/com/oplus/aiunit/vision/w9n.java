package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;

/* compiled from: Utils.java */
/* loaded from: classes4.dex */
public final class w9n {
    static {
        boolean z = b0c.f2168a;
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new String(Base64.decode(str, 0));
        } catch (Exception e) {
            String a2 = sn4.a("decodeBase64 e", e);
            boolean z = b0c.f2168a;
            Log.e("WallpaperSetter.WS.Utils", a2);
            return null;
        }
    }
}
