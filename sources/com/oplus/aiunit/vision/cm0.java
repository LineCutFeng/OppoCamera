package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.LinkedHashMap;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class cm0 {
    public static Integer a(LinkedHashMap linkedHashMap, String str, Integer num, Cursor cursor, String str2) {
        linkedHashMap.put(str, num);
        return Integer.valueOf(cursor.getColumnIndex(str2));
    }

    public static void b(StringBuilder sb, boolean z, String str, boolean z2, String str2) {
        sb.append(z);
        sb.append(str);
        sb.append(z2);
        sb.append(str2);
    }
}
