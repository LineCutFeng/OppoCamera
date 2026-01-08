package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MediaItemListConvert.java */
/* loaded from: classes8.dex */
public final class wlc implements s7a<Cursor, List<qlc>> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final List<qlc> convert(Cursor cursor) {
        fue c;
        Cursor cursor2 = cursor;
        ArrayList arrayList = new ArrayList();
        if (cursor2 != null && cursor2.getCount() > 0) {
            while (cursor2.moveToNext()) {
                int i = cursor2.getInt(0);
                int i2 = cursor2.getInt(14);
                if (i2 == 1) {
                    c = uvb.q0.c(i);
                } else if (i2 == 3) {
                    c = lxb.n0.c(i);
                }
                arrayList.add(qwb.j0(c, cursor2));
            }
        }
        return arrayList;
    }
}
