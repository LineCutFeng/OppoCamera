package com.oplus.aiunit.vision;

import java.lang.reflect.Field;
import java.util.HashMap;

/* compiled from: SystemServiceMap.java */
/* loaded from: classes11.dex */
public final class gpl implements vna {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<Integer, String> f4696a = new HashMap<>();
    public final String b;

    public gpl(String str) {
        this.b = str;
        try {
            Class<?> cls = Class.forName(str + "$Stub");
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (field.getName().startsWith("TRANSACTION_")) {
                    field.setAccessible(true);
                    this.f4696a.put(Integer.valueOf(field.getInt(cls)), field.getName().replaceFirst("TRANSACTION_", ""));
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    @Override // com.oplus.aiunit.vision.vna
    public final String a(int i) {
        HashMap<Integer, String> hashMap = this.f4696a;
        if (hashMap.containsKey(Integer.valueOf(i))) {
            return hashMap.get(Integer.valueOf(i));
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.vna
    public final String getServiceName() {
        return this.b;
    }
}
