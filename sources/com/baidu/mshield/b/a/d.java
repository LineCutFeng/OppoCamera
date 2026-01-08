package com.baidu.mshield.b.a;

import android.content.Context;
import android.net.NetworkInfo;
import com.baidu.mshield.b.c.a;
import com.baidu.mshield.b.e.b;
import com.baidu.mshield.b.e.c;
import com.baidu.sec.privacy.f.e;

/* compiled from: MShieldUtil.java */
/* loaded from: classes.dex */
public class d {
    public static String a(Context context) {
        try {
            return c.a(context, context.getPackageName(), 0).versionName;
        } catch (Throwable th) {
            a.a(th);
            return "";
        }
    }

    public static boolean b(Context context) {
        try {
            if (!e.a(context, new String[]{"android.permission.ACCESS_NETWORK_STATE"})) {
                return true;
            }
            NetworkInfo a2 = b.a(context);
            if (a2 == null) {
                return false;
            }
            return a2.isConnected();
        } catch (Throwable th) {
            a.a(th);
            return false;
        }
    }

    public static boolean c(Context context) {
        NetworkInfo a2;
        try {
            if (!e.a(context, new String[]{"android.permission.ACCESS_NETWORK_STATE"}) || (a2 = b.a(context)) == null) {
                return false;
            }
            if (1 == a2.getType()) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            a.a(th);
        }
        return false;
    }
}
