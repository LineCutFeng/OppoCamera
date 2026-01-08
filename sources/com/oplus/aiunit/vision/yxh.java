package com.oplus.aiunit.vision;

import android.content.res.Resources;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class yxh {
    public static StringBuilder a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void b(Resources resources, int i, String str, Charset charset, String str2, FileOutputStream fileOutputStream) {
        String string = resources.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, str);
        byte[] bytes = string.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, str2);
        fileOutputStream.write(bytes);
    }
}
