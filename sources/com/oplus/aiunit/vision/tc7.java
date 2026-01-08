package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.statistics.NearMeStatistics;
import com.heytap.statistics.event.CustomEvent;
import java.lang.reflect.Field;
import java.util.HashMap;

/* compiled from: ExceptionAdapterV1.java */
/* loaded from: classes6.dex */
public final class tc7 extends mm1 {

    /* compiled from: ExceptionAdapterV1.java */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final tc7 f10286a = new tc7();
    }

    public static HashMap e(xnm xnm) {
        if (xnm == null) {
            return null;
        }
        Class<?> cls = xnm.getClass();
        HashMap hashMap = new HashMap();
        do {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                vmm vmm = (vmm) field.getAnnotation(vmm.class);
                if (vmm != null) {
                    String value = vmm.value();
                    if (TextUtils.isEmpty(value)) {
                        value = field.getName();
                    }
                    field.setAccessible(true);
                    hashMap.put(value, String.valueOf(field.get(xnm)));
                }
            }
            cls = cls.getSuperclass();
            if (cls == null) {
                break;
            }
        } while (cls != Object.class);
        return hashMap;
    }

    public final boolean f(ExceptionEntity exceptionEntity) {
        try {
            NearMeStatistics.onBaseEvent(yfj.s(), (int) exceptionEntity.b, new CustomEvent("01_0000", "01_0000_01", e(exceptionEntity)));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
