package com.oplus.aiunit.vision;

import android.net.Uri;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class zxh {
    public static String a(String str, Uri uri) {
        return str + uri;
    }

    public static void b(String str, Charset charset, String str2, FileOutputStream fileOutputStream) {
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, str2);
        fileOutputStream.write(bytes);
    }
}
