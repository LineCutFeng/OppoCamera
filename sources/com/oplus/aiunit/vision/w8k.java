package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class w8k implements s7a {
    public static void a(String str, String str2, String str3, int i) {
        kg8.b(str3, i, str + str2);
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Cursor cursor = (Cursor) obj;
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(Integer.valueOf(cursor.getInt(0)));
        }
        return arrayList;
    }
}
