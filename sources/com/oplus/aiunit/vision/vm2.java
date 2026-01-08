package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.graphics.Rect;
import java.util.ArrayList;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class vm2 implements s7a {
    public static int a(Rect rect, int i, int i2) {
        return (rect.hashCode() + i) * i2;
    }

    public static String b(String str, boolean z) {
        return str + z;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Cursor cursor = (Cursor) obj;
        ArrayList a2 = pf0.a(cursor, "cursor");
        while (cursor.moveToNext()) {
            boolean z = false;
            Integer valueOf = Integer.valueOf(cursor.getInt(0));
            String e = zhb.e(valueOf.intValue());
            if (e == null || e.length() == 0) {
                z = true;
            }
            if (!(!z)) {
                valueOf = null;
            }
            if (valueOf != null) {
                a2.add(Integer.valueOf(valueOf.intValue()));
            }
        }
        return a2;
    }
}
