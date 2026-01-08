package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilePathsConvert.kt */
/* loaded from: classes9.dex */
public class vv7 implements s7a {
    public vv7(sxk sxk, sxk sxk2) {
        Intrinsics.checkNotNullParameter(sxk, "actualState");
        Intrinsics.checkNotNullParameter(sxk2, "exceptState");
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Cursor cursor = (Cursor) obj;
        ArrayList arrayList = new ArrayList();
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    arrayList.add(cursor3.getString(0));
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
        return arrayList;
    }
}
