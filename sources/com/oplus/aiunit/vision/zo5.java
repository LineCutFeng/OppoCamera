package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class zo5 implements s7a {
    public static String a(String str, ArrayList arrayList) {
        return str + arrayList;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Cursor cursor = (Cursor) obj;
        HashMap hashMap = new HashMap();
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    Integer valueOf = Integer.valueOf(cursor3.getInt(0));
                    String string = cursor3.getString(1);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    hashMap.put(valueOf, string);
                }
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return hashMap;
    }
}
