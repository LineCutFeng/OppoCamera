package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.lang.reflect.Field;
import org.json.JSONObject;

/* compiled from: ExceptionInterceptor.java */
/* loaded from: classes6.dex */
public final class gd7 {

    /* renamed from: a  reason: collision with root package name */
    public final long f4537a;
    public final IExceptionProcess b;
    public String c;

    public gd7(long j, IExceptionProcess iExceptionProcess) {
        this.f4537a = j;
        this.b = iExceptionProcess;
    }

    public static JSONObject a(xnm xnm) {
        if (xnm == null) {
            return null;
        }
        Class<?> cls = xnm.getClass();
        JSONObject jSONObject = new JSONObject();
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
                    jSONObject.put(value, String.valueOf(field.get(xnm)));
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
