package com.baidu.mshield.b.e;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.baidu.mshield.b.c.a;

/* compiled from: PackageManagerUtil.java */
/* loaded from: classes.dex */
public class c {
    public static PackageInfo a(Context context, String str, int i) {
        try {
            a.a("---privacy getPackageInfo---" + System.currentTimeMillis());
            return com.baidu.sec.privacy.e.c.a(context).a(str, i);
        } catch (PackageManager.NameNotFoundException e) {
            a.a(e);
            return null;
        }
    }
}
