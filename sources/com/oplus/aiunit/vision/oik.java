package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.nik;
import java.util.ArrayList;
import java.util.List;

/* compiled from: SharedMediaItemListConvert.kt */
/* loaded from: classes8.dex */
public final class oik implements s7a<Cursor, List<? extends qlc>> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final List<? extends qlc> convert(Cursor cursor) {
        Cursor cursor2 = cursor;
        ArrayList a2 = pf0.a(cursor2, "cursor");
        if (cursor2.getCount() > 0) {
            while (cursor2.moveToNext()) {
                try {
                    int i = nik.g0;
                    nik a3 = nik.a.a(cursor2);
                    if (a3 != null) {
                        a2.add(a3);
                    }
                } catch (IllegalArgumentException e) {
                    kg8.o("SharedMediaItemListConvert", "convert error", e);
                }
            }
        }
        return a2;
    }
}
