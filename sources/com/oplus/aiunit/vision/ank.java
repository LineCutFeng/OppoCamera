package com.oplus.aiunit.vision;

import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: SignatureHelper.java */
/* loaded from: classes11.dex */
public final class ank {
    public static String a(Object obj) {
        int i;
        boolean z;
        ArrayList arrayList = new ArrayList();
        Class<?> cls = obj.getClass();
        while (true) {
            if (cls == null) {
                break;
            }
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (Modifier.isTransient(field.getModifiers()) || Modifier.isStatic(field.getModifiers()) || field.isAnnotationPresent(ikd.class)) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    field.setAccessible(true);
                    arrayList.add(field);
                }
            }
            cls = cls.getSuperclass();
        }
        zmk zmk = new zmk();
        Object[] array = arrayList.toArray();
        Arrays.sort(array, zmk);
        ListIterator listIterator = arrayList.listIterator();
        for (Object obj2 : array) {
            listIterator.next();
            listIterator.set((Field) obj2);
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Field field2 = (Field) it.next();
            try {
                Object obj3 = field2.get(obj);
                if (obj3 != null && !"".equals(obj3)) {
                    sb.append(field2.getName());
                    sb.append("=");
                    if (field2.isAnnotationPresent(dhd.class)) {
                        sb.append("[");
                        sb.append(a(obj3));
                        sb.append("]");
                    } else {
                        sb.append(obj3);
                    }
                    sb.append(BuildHeader.CONNECT_CHAR);
                }
            } catch (IllegalAccessException | IllegalArgumentException e) {
                throw new RuntimeException(e);
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }
}
