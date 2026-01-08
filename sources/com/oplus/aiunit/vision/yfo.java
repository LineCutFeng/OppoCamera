package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* compiled from: ReflectHelp.java */
/* loaded from: classes.dex */
public final class yfo {
    public static Method a(Class cls, String str, Class[] clsArr) {
        if (cls != null && !TextUtils.isEmpty(str)) {
            try {
                try {
                    return cls.getDeclaredMethod(str, clsArr);
                } catch (Exception unused) {
                    return cls.getMethod(str, clsArr);
                }
            } catch (Exception unused2) {
                if (cls.getSuperclass() != null) {
                    return a(cls.getSuperclass(), str, clsArr);
                }
            }
        }
        return null;
    }
}
