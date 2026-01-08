package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.util.Log;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class v61 {
    public static int a(UInt uInt, int i) {
        return UInt.m194constructorimpl(uInt.m246unboximpl() + i);
    }

    public static String b(Cursor cursor, int i, String str, String str2) {
        String string = cursor.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, str);
        Intrinsics.checkNotNullParameter(string, str2);
        return string;
    }

    public static void c(StringBuilder sb, long j, String str) {
        sb.append(j);
        Log.d(str, sb.toString());
    }
}
