package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.JsonObject;
import com.oplus.aiunit.core.protocol.common.ErrorCode;

/* compiled from: RSChecker.java */
/* loaded from: classes.dex */
public abstract class dei {
    public static String a(ErrorCode errorCode, String str) {
        return str + errorCode;
    }

    public abstract void c(Context context);

    public abstract void d(JsonObject jsonObject);

    public void b(Context context) {
    }
}
