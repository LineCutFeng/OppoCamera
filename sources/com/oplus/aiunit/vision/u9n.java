package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import com.oplus.aiunit.core.data.ConfigKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Utils.kt */
/* loaded from: classes11.dex */
public final class u9n {
    @JvmStatic
    public static final Intent a(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        if (d(context) != -1) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("com.oplus.aiunit", "pkgName");
        boolean parseBoolean = Boolean.parseBoolean(c(context, "com.oplus.aiunit", "supportAIUnitAndOcrService"));
        String str = "oplus.intent.action.OCR_SERVICE";
        if (Build.VERSION.SDK_INT >= 34) {
            if (parseBoolean) {
                intent.setAction("oplus.intent.action.AIUNIT_OCR_SERVICE");
                intent.setComponent(new ComponentName("com.oplus.aiunit", "com.coloros.ocrservice.service.OcrService"));
                return intent;
            } else if (z) {
                if (!f()) {
                    str = "coloros.intent.action.OCR_SERVICE";
                }
                intent.setAction(str);
                intent.setComponent(new ComponentName(ConfigKt.OCRSERVICE_PACKAGE_NAME, "com.coloros.ocrservice.service.OcrService"));
                return intent;
            }
        } else if (z) {
            if (!f()) {
                str = "coloros.intent.action.OCR_SERVICE";
            }
            intent.setAction(str);
            intent.setComponent(new ComponentName(ConfigKt.OCRSERVICE_PACKAGE_NAME, "com.coloros.ocrservice.service.OcrService"));
            return intent;
        } else if (parseBoolean) {
            intent.setAction("oplus.intent.action.AIUNIT_OCR_SERVICE");
            intent.setComponent(new ComponentName("com.oplus.aiunit", "com.coloros.ocrservice.service.OcrService"));
            return intent;
        }
        return null;
    }

    @JvmStatic
    public static final String b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (d(context) != -1) {
            return ConfigKt.OCRSERVICE_PACKAGE_NAME;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("com.oplus.aiunit", "pkgName");
        if (Boolean.parseBoolean(c(context, "com.oplus.aiunit", "supportAIUnitAndOcrService"))) {
            return "com.oplus.aiunit";
        }
        return null;
    }

    @JvmStatic
    public static final String c(Context context, String str, String str2) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "pkgName");
        Intrinsics.checkNotNullParameter(str2, "key");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (!(bundle == null || (obj = bundle.get(str2)) == null)) {
                String obj2 = obj.toString();
                if (obj2 != null) {
                    return obj2;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return "";
    }

    @JvmStatic
    public static final int d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ConfigKt.OCRSERVICE_PACKAGE_NAME, "pkgName");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            return packageManager.getPackageInfo(ConfigKt.OCRSERVICE_PACKAGE_NAME, 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    @JvmStatic
    public static final boolean e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (d(context) == -1 || !Boolean.parseBoolean(c(context, ConfigKt.OCRSERVICE_PACKAGE_NAME, "supportOplusOcr"))) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean f() {
        int intValue;
        Object invoke;
        try {
            Class<?> cls = Class.forName("com.oplus.os.OplusBuild");
            Object obj = cls.getField("OplusOS_11_3").get(null);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            intValue = ((Integer) obj).intValue();
            invoke = cls.getMethod("getOplusOSVERSION", new Class[0]).invoke(null, new Object[0]);
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.Int");
        } catch (Exception e) {
            pz9.a(3, "Utils", "Get OsVersion Exception : " + e);
        }
        if (((Integer) invoke).intValue() >= intValue) {
            return true;
        }
        return false;
    }
}
