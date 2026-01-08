package com.oplus.aiunit.vision;

import android.database.Cursor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class mu4 {
    public static String a(Cursor cursor, String str, String str2) {
        String string = cursor.getString(cursor.getColumnIndex(str));
        Intrinsics.checkExpressionValueIsNotNull(string, str2);
        return string;
    }

    public static String b(String str, char c, String str2) {
        return str + c + str2;
    }

    public static void c(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }
}
