package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.util.Log;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class zr2 {
    public static int a(CharSequence charSequence, String str, Function1 function1, String str2) {
        Intrinsics.checkNotNullParameter(charSequence, str);
        Intrinsics.checkNotNullParameter(function1, str2);
        return charSequence.length();
    }

    public static void b(Cursor cursor, String str, ContentValues contentValues, String str2) {
        contentValues.put(str2, Integer.valueOf(cursor.getInt(cursor.getColumnIndex(str))));
    }

    public static void c(String str, int i, String str2) {
        Log.d(str2, str + i);
    }

    public static void d(String str, String str2, String str3) {
        com.oplus.tbl.exoplayer2.util.Log.w(str3, str + str2);
    }

    public static void e(StringBuilder sb, String str, String str2, Throwable th) {
        sb.append(str);
        kg8.e(str2, sb.toString(), th);
    }
}
