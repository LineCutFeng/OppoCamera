package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.WorkerThread;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import kotlin.jvm.functions.Function1;

/* compiled from: MosaicTrackHelper.kt */
/* loaded from: classes9.dex */
public final class b7d {

    /* renamed from: a  reason: collision with root package name */
    public static volatile boolean f2239a = false;
    public static volatile boolean b = false;
    public static String c;

    public static String a(String str) {
        if (TextUtils.isEmpty(c)) {
            return "";
        }
        String str2 = new String(Base64.decode(c, 2), Charset.forName("UTF-8"));
        Character valueOf = Character.valueOf(str2.charAt(0));
        Character valueOf2 = Character.valueOf(str2.charAt(1));
        return String.format(str, "" + valueOf + valueOf2 + valueOf2 + valueOf);
    }

    public static boolean b() {
        Object obj;
        if (f2239a) {
            return b;
        }
        try {
            Field declaredField = Class.forName("com.oplus.os.OplusBuild".getClass().getName()).getDeclaredField("OplusOS_11_3");
            declaredField.setAccessible(true);
            obj = declaredField.get("com.oplus.os.OplusBuild");
        } catch (Exception e) {
            s65.a(e, new StringBuilder("getFieldValue exception "), "CloudReflectUtil");
            obj = null;
        }
        if (obj == null) {
            f2239a = true;
            b = false;
            return b;
        }
        if (((Integer) tr4.f("com.oplus.os.OplusBuild", "getOplusOSVERSION", null, null)).intValue() >= ((Integer) obj).intValue()) {
            b = true;
        }
        f2239a = true;
        return b;
    }

    public static void c(String str, @WorkerThread Function1 function1) {
        ynm.c(kom.b, str, "2006024", null, false, function1, 12);
    }
}
