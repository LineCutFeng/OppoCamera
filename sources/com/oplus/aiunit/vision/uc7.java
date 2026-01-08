package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.statistics.NearMeStatistics;
import com.heytap.statistics.event.CustomEvent;
import java.lang.reflect.Field;
import java.util.HashMap;

/* compiled from: ExceptionAdapterV1.java */
/* loaded from: classes11.dex */
public final class uc7 extends lc {

    /* compiled from: ExceptionAdapterV1.java */
    /* loaded from: classes11.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final uc7 f10749a = new uc7();
    }

    public static HashMap j(yc7 yc7) {
        if (yc7 == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Class<yc7> cls = yc7.class;
        do {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                umm umm = (umm) field.getAnnotation(umm.class);
                if (umm != null) {
                    String value = umm.value();
                    if (TextUtils.isEmpty(value)) {
                        value = field.getName();
                    }
                    field.setAccessible(true);
                    hashMap.put(value, String.valueOf(field.get(yc7)));
                }
            }
            cls = cls.getSuperclass();
            if (cls == null) {
                break;
            }
        } while (cls != Object.class);
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.lc
    public final boolean h(yc7 yc7) {
        try {
            NearMeStatistics.onBaseEvent(xzb.c(), (int) yc7.moduleId, new CustomEvent("01_0000", "01_0000_01", j(yc7)));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
