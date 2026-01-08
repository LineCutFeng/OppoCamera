package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.gfi;
import java.util.HashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;

/* compiled from: CardCaseTrackUtils.kt */
/* loaded from: classes8.dex */
public final class t63 {
    @JvmStatic
    public static final int a(String str, Function1<? super Set<Integer>, String> function1) {
        HashSet c = w63.c(str);
        int i = 0;
        if (c.isEmpty()) {
            kg8.e("CardCaseTrackUtils", "getCardCounts  cardCaseKey = " + str + " , types.isEmpty() so return 0", null);
            return 0;
        }
        String invoke = function1.invoke(c);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.f = invoke;
            aVar.g = null;
            aVar.h = new e93();
            Cursor cursor = (Cursor) new gfi(aVar).a();
            if (cursor != null) {
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.getCount() <= 0) {
                    kg8.e("CardCaseTrackUtils", "getMovableCardCount  it.count <= 0 ", null);
                    CloseableKt.closeFinally(cursor2, null);
                    return 0;
                }
                cursor3.moveToFirst();
                i = cursor3.getInt(0);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
            }
        } catch (Exception e) {
            kg8.o("CardCaseTrackUtils", "getCardCaseCardCount", e);
        }
        wy5.a(currentTimeMillis, xr4.b("getCardCounts cardCaseKey = ", str, " , count = ", i, ", cost time = "), "ms", "CardCaseTrackUtils", null);
        return i;
    }
}
