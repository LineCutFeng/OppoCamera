package com.oua.classifier.util;

import android.content.Context;
import android.os.Environment;
import com.oua.util.OUAFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class Util {
    public static final String ROOT = Environment.getExternalStorageDirectory() + "/oua_classifier/";

    public static List<String[]> a(String str, String str2, Context context, String str3) {
        String file2String = OUAFile.file2String(str, str2, context, str3);
        ArrayList arrayList = new ArrayList();
        for (String str4 : file2String.split("\\n")) {
            arrayList.add(str4.trim().split("\\s*,\\s*"));
        }
        return arrayList;
    }

    public static ByteBuffer b(String str, String str2, Context context, String str3) {
        return OUAFile.file2DirectBuffer(str, str2, context, str3);
    }
}
