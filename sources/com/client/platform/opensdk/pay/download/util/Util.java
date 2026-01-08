package com.client.platform.opensdk.pay.download.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.oplus.aiunit.vision.fu;
import java.io.File;

/* loaded from: classes5.dex */
public class Util {
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x0031 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: byte */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: int */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2 */
    public static String Utf8URLencode(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt < 0 || charAt > 255) {
                byte[] bArr = new byte[0];
                try {
                    bArr = Character.toString(charAt).getBytes("UTF-8");
                } catch (Exception unused) {
                }
                for (byte b : bArr) {
                    if (b < 0) {
                        b += 256;
                    }
                    stringBuffer.append("%" + Integer.toHexString(b == true ? 1 : 0).toUpperCase());
                }
            } else {
                stringBuffer.append(charAt);
            }
        }
        return stringBuffer.toString();
    }

    public static String getDownloadPath(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir());
        String str = File.separator;
        String a2 = fu.a(sb, str, "app", str, "temp.apk");
        File file = new File(context.getFilesDir() + str + "app");
        if (!file.exists()) {
            file.mkdirs();
        }
        return a2;
    }

    public static String getPackageName(Context context) {
        return context.getPackageName();
    }

    public static void installPayApk(Context context) {
        File file = new File(getDownloadPath(context));
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setFlags(268435456);
        Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".fileProvider", file);
        intent.addFlags(1);
        intent.addFlags(2);
        intent.setDataAndType(uriForFile, "application/vnd.android.package-archive");
        context.startActivity(intent);
    }

    public static void shortToast(Context context, int i) {
        Toast.makeText(context, context.getString(i), 0).show();
    }
}
