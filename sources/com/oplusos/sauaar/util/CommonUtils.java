package com.oplusos.sauaar.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.aiunit.vision.z3l;

/* loaded from: classes4.dex */
public class CommonUtils {

    /* renamed from: a  reason: collision with root package name */
    private static final String f16249a = "CommonUtils";
    private static final String b = "14.1.0";
    private static Boolean c;

    public static boolean a(Context context) {
        String str;
        Bundle bundle;
        boolean z = false;
        if (context == null) {
            if (z3l.f12834a) {
                Log.v("SauAar", "CommonUtils: method isAfterWithCOUI141 context is null");
            }
            return false;
        }
        Boolean bool = c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                str = "";
            } else {
                str = bundle.getString("coui.support.appcompat.version");
            }
            if (TextUtils.isEmpty(str)) {
                z3l.c(f16249a, "coui versionStr is empty");
                return false;
            }
            if (b.compareTo(str) < 0) {
                z = true;
            }
            Boolean valueOf = Boolean.valueOf(z);
            c = valueOf;
            return valueOf.booleanValue();
        } catch (PackageManager.NameNotFoundException e) {
            z3l.c(f16249a, "get coui version metaData fail! error = " + e.getMessage());
            return false;
        }
    }
}
