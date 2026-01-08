package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.lang.reflect.Field;
import org.json.JSONObject;

/* compiled from: ExceptionInterceptor.java */
/* loaded from: classes11.dex */
public final class fd7 {

    /* renamed from: a  reason: collision with root package name */
    public final long f4085a;
    public final v9a b;
    public String c;

    public fd7(long j, v9a v9a) {
        this.f4085a = j;
        this.b = v9a;
    }

    public static JSONObject a(yc7 yc7) {
        if (yc7 == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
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
                    jSONObject.put(value, String.valueOf(field.get(yc7)));
                }
            }
            cls = cls.getSuperclass();
            if (cls == null) {
                break;
            }
        } while (cls != Object.class);
        return jSONObject;
    }
}
