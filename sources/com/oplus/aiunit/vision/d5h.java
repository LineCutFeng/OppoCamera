package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PickedDayMediaItemListConvert.kt */
/* loaded from: classes8.dex */
public final class d5h implements s7a<Cursor, List<qlc>> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final List<qlc> convert(Cursor cursor) {
        Cursor cursor2 = cursor;
        ArrayList arrayList = new ArrayList();
        if (cursor2 != null && cursor2.getCount() > 0) {
            while (cursor2.moveToNext()) {
                int i = cursor2.getInt(0);
                int i2 = cursor2.getInt(14);
                float f = cursor2.getFloat(a5h.v0);
                int i3 = cursor2.getInt(a5h.w0);
                int i4 = cursor2.getInt(a5h.x0);
                if (i2 == 1) {
                    qwb.j0(uvb.q0.c(i), cursor2);
                    qwb j0 = qwb.j0(a5h.u0.c(i), cursor2);
                    Intrinsics.checkNotNull(j0, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.seniorpicked.PickedDayImage");
                    a5h a5h = (a5h) j0;
                    a5h.r0 = f;
                    a5h.s0 = i3;
                    a5h.t0 = i4;
                    arrayList.add(a5h);
                } else if (i2 == 3) {
                    qwb.j0(lxb.n0.c(i), cursor2);
                    qwb j02 = qwb.j0(u5h.r0.c(i), cursor2);
                    Intrinsics.checkNotNull(j02, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.seniorpicked.PickedDayVideo");
                    u5h u5h = (u5h) j02;
                    u5h.o0 = f;
                    u5h.p0 = i3;
                    u5h.q0 = i4;
                    arrayList.add(u5h);
                }
            }
        }
        return arrayList;
    }
}
