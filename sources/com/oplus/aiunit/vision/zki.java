package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecycleItemsConvert.kt */
/* loaded from: classes8.dex */
public final class zki implements s7a<Cursor, List<? extends qlc>> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final List<? extends qlc> convert(Cursor cursor) {
        fue c;
        Cursor cursor2 = cursor;
        if (cursor2 != null) {
            ArrayList arrayList = new ArrayList();
            if (cursor2.getCount() <= 0) {
                kg8.K("RecycleItemsConvert", "convert cursor is empty!", null);
            } else {
                while (cursor2.moveToNext()) {
                    int i = cursor2.getInt(39);
                    int i2 = cursor2.getInt(14);
                    if (i2 == 1) {
                        c = z1l.b.c(i);
                    } else if (i2 != 3) {
                        bm9.a("convert mediaType incorrect:", i2, "RecycleItemsConvert", null);
                    } else {
                        c = z1l.c.c(i);
                    }
                    qwb j0 = qwb.j0(c, cursor2);
                    Intrinsics.checkNotNullExpressionValue(j0, "loadOrUpdateItem(...)");
                    arrayList.add(j0);
                }
            }
            return arrayList;
        }
        kg8.o("RecycleItemsConvert", "convert cursor is null!", null);
        return null;
    }
}
