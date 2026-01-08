package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class u1o implements s7a {
    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        Cursor cursor = (Cursor) obj;
        ArrayList arrayList = new ArrayList();
        int columnIndex = cursor.getColumnIndex("_data");
        int columnIndex2 = cursor.getColumnIndex("invalid");
        while (cursor.moveToNext()) {
            String string = cursor.getString(columnIndex);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(new cm5(string, cursor.getInt(columnIndex2)));
        }
        return arrayList;
    }
}
