package com.oplus.aiunit.vision;

import java.lang.reflect.Field;
import java.util.HashMap;

/* compiled from: SystemServiceMap.java */
/* loaded from: classes6.dex */
public final class hpl {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<Integer, String> f5172a = new HashMap<>();

    public hpl(String str) {
        try {
            Class<?> cls = Class.forName(str + "$Stub");
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (field.getName().startsWith("TRANSACTION_")) {
                    field.setAccessible(true);
                    this.f5172a.put(Integer.valueOf(field.getInt(cls)), field.getName().replaceFirst("TRANSACTION_", ""));
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }
}
