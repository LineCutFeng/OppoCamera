package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: ScanOcrResultConvert.kt */
/* loaded from: classes8.dex */
public final class kej implements s7a<Cursor, List<yej>> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final List<yej> convert(Cursor cursor) {
        fue c;
        Cursor cursor2 = cursor;
        ArrayList arrayList = new ArrayList();
        if (cursor2 != null && cursor2.getCount() > 0) {
            int columnIndex = cursor2.getColumnIndex("ocrContent");
            Ref.IntRef intRef = new Ref.IntRef();
            while (cursor2.moveToNext()) {
                boolean z = false;
                int i = cursor2.getInt(0);
                int i2 = cursor2.getInt(14);
                String string = cursor2.getString(columnIndex);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (i2 == 1) {
                    c = uvb.q0.c(i);
                } else if (i2 == 3) {
                    c = lxb.n0.c(i);
                }
                intRef.element++;
                if (string.length() > 0) {
                    z = true;
                }
                if (z) {
                    qwb j0 = qwb.j0(c, cursor2);
                    Intrinsics.checkNotNullExpressionValue(j0, "loadOrUpdateItem(...)");
                    arrayList.add(new yej(j0, string));
                }
            }
            kg8.c("ScanOcrResultConvert", 3, new jej(intRef, arrayList));
        }
        return arrayList;
    }
}
