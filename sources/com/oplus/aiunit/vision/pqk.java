package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SimpleMediaItemListConvert.kt */
/* loaded from: classes8.dex */
public final class pqk implements s7a<Cursor, List<r7c>> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final List<r7c> convert(Cursor cursor) {
        fue c;
        Cursor cursor2 = cursor;
        ArrayList arrayList = new ArrayList();
        if (cursor2 != null && cursor2.getCount() > 0) {
            while (cursor2.moveToNext()) {
                int i = cursor2.getInt(0);
                int i2 = cursor2.getInt(2);
                if (i2 == 1) {
                    c = uvb.q0.c(i);
                } else if (i2 == 3) {
                    c = lxb.n0.c(i);
                }
                Intrinsics.checkNotNullParameter(c, "path");
                r7c r7c = new r7c();
                r7c.f9309a = cursor2.getInt(0);
                cursor2.getInt(1);
                r7c.b = cursor2.getInt(2);
                cursor2.getLong(3);
                r7c.c = cursor2.getInt(4);
                r7c.d = cursor2.getDouble(5);
                r7c.e = cursor2.getDouble(6);
                r7c.f = c;
                arrayList.add(r7c);
            }
        }
        return arrayList;
    }
}
