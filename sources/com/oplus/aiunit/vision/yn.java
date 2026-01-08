package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class yn {
    public static Bundle a(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        return bundle;
    }

    public static void b(Context context, int i, String str, Charset charset, String str2, FileOutputStream fileOutputStream) {
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, str);
        byte[] bytes = string.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, str2);
        fileOutputStream.write(bytes);
    }

    public static void c(StringBuilder sb, Integer num, String str, Throwable th) {
        sb.append(num);
        kg8.e(str, sb.toString(), th);
    }
}
