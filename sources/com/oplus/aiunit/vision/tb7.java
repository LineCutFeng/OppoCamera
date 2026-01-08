package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.sb7;
import com.oplus.tblplayer.misc.MediaInfo;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* compiled from: EntrySchema.java */
/* loaded from: classes9.dex */
public final class tb7 {
    public static final String[] d = {MediaInfo.RENDERER_TYPE_TEXT, "INTEGER", "INTEGER", "INTEGER", "INTEGER", "REAL", "REAL", "NONE"};

    /* renamed from: a  reason: collision with root package name */
    public final String f10273a;
    public final a[] b;
    public final boolean c;

    /* compiled from: EntrySchema.java */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f10274a;
        public final int b;
        public final boolean c;
        public final boolean d;
        public final boolean e;
        public final String f;

        public a(String str, int i, boolean z, boolean z2, boolean z3, String str2, Field field) {
            this.f10274a = str.toLowerCase();
            this.b = i;
            this.c = z;
            this.d = z2;
            this.e = z3;
            this.f = str2;
            field.setAccessible(true);
        }
    }

    public tb7() {
        String str;
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        Class cls = ts5.class;
        while (true) {
            if (cls != null) {
                Field[] declaredFields = cls.getDeclaredFields();
                for (int i3 = 0; i3 != declaredFields.length; i3++) {
                    Field field = declaredFields[i3];
                    sb7.a aVar = (sb7.a) field.getAnnotation(sb7.a.class);
                    if (aVar != null) {
                        Class<?> type = field.getType();
                        if (type == String.class) {
                            i = 0;
                        } else {
                            if (type == Boolean.TYPE) {
                                i2 = 1;
                            } else if (type == Short.TYPE) {
                                i2 = 2;
                            } else if (type == Integer.TYPE) {
                                i2 = 3;
                            } else if (type == Long.TYPE) {
                                i2 = 4;
                            } else if (type == Float.TYPE) {
                                i2 = 5;
                            } else if (type == Double.TYPE) {
                                i2 = 6;
                            } else if (type == byte[].class) {
                                i2 = 7;
                            } else {
                                throw new IllegalArgumentException("Unsupported field type for column: ".concat(type.getName()));
                            }
                            i = i2;
                        }
                        arrayList.size();
                        arrayList.add(new a(aVar.value(), i, aVar.indexed(), aVar.unique(), aVar.fullText(), aVar.defaultValue(), field));
                    }
                }
                cls = cls.getSuperclass();
            } else {
                int size = arrayList.size();
                a[] aVarArr = new a[size];
                arrayList.toArray(aVarArr);
                sb7.b bVar = (sb7.b) ts5.class.getAnnotation(sb7.b.class);
                if (bVar == null) {
                    str = null;
                } else {
                    str = bVar.value();
                }
                this.f10273a = str;
                this.b = aVarArr;
                String[] strArr = new String[size];
                boolean z = false;
                for (int i4 = 0; i4 != size; i4++) {
                    a aVar2 = aVarArr[i4];
                    strArr[i4] = aVar2.f10274a;
                    if (aVar2.e) {
                        z = true;
                    }
                }
                this.c = z;
                return;
            }
        }
    }
}
