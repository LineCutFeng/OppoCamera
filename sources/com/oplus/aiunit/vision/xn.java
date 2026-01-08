package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.content.res.Resources;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class xn {
    public static ContentValues a(String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(str, str2);
        return contentValues;
    }

    public static Resources b(String str, Charset charset, String str2, FileOutputStream fileOutputStream, Context context) {
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, str2);
        fileOutputStream.write(bytes);
        return context.getResources();
    }

    public static void c(long j, StringBuilder sb, String str, Throwable th) {
        sb.append(System.currentTimeMillis() - j);
        kg8.e(str, sb.toString(), th);
    }
}
