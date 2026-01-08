package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.File;

/* compiled from: FileUtil.java */
/* loaded from: classes.dex */
public final class ow7 {
    public static String a(String... strArr) {
        int length = strArr.length;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < length - 1) {
            String str = strArr[i];
            if (str != null) {
                sb.append(str);
                sb.append("/");
            }
            i++;
        }
        sb.append(strArr[i]);
        return sb.toString();
    }

    public static File b(Context context, String str) {
        return new File(a(context.getFilesDir().getAbsolutePath(), "pkicryptosdk", str));
    }
}
