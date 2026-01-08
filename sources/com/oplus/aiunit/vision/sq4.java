package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import okio.Path;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class sq4 implements s7a {
    public static String a(String str, Path path) {
        return str + path;
    }

    public static ArrayList b(String str, LinkedHashMap linkedHashMap, ArrayList arrayList, String str2) {
        ArrayList arrayList2 = new ArrayList();
        x16.c(str, linkedHashMap, arrayList, str2);
        return arrayList2;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Void r2 = (Void) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("invalid", (Integer) 1);
        return contentValues;
    }
}
