package com.baidu.mshield.x0.d;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.x0.EngineImpl;
import com.baidu.mshield.x0.l.c;

/* compiled from: DeviceUtil.java */
/* loaded from: classes.dex */
public final class e {
    public static String a(Context context) {
        return EngineImpl.getInstance(context).getPropertyByType("arid");
    }

    public static String b(Context context) {
        try {
            String f = new c(context).f();
            if (!TextUtils.isEmpty(f)) {
                return f;
            }
            return "";
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }
}
