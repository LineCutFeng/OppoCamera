package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppUtils.kt */
/* loaded from: classes4.dex */
public final class i51 {
    @JvmStatic
    public static final PackageInfo a(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "pkgName");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, PackageManager.PackageInfoFlags.of(131072));
        } catch (PackageManager.NameNotFoundException e) {
            String a2 = if3.a("Get package [", str, "] failed.");
            if (!d0c.f()) {
                return null;
            }
            String str2 = d0c.f3073a;
            Log.d(str2, "[AppUtils](" + Thread.currentThread().getName() + ")" + a2, e);
            return null;
        }
    }
}
