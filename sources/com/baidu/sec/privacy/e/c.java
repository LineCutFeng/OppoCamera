package com.baidu.sec.privacy.e;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.baidu.sec.privacy.d.a;

/* compiled from: PrvPackageManagerImpl.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static volatile c f1210a;
    public static Context b;

    public c(Context context) {
        b = context;
    }

    public static c a(Context context) {
        if (f1210a == null) {
            synchronized (c.class) {
                f1210a = new c(context);
            }
        }
        return f1210a;
    }

    public PackageInfo a(String str, int i) {
        try {
            if (!a.b(19)) {
                return null;
            }
            return b.getPackageManager().getPackageInfo(str, i);
        } catch (Throwable th) {
            com.baidu.sec.privacy.f.c.a(th);
            return null;
        }
    }
}
