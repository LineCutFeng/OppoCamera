package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.support.appcompat.R$attr;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SystemUtils.kt */
/* loaded from: classes5.dex */
public final class jpl {
    public static final boolean a(Context context, String str) {
        Object obj;
        PackageManager packageManager;
        ApplicationInfo applicationInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "pkgName");
        try {
            Result.Companion companion = Result.Companion;
            packageManager = context.getPackageManager();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (packageManager != null) {
            Intrinsics.checkNotNull(packageManager);
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (!(packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null)) {
                Intrinsics.checkNotNull(applicationInfo);
                return applicationInfo.enabled;
            }
            return false;
        }
        obj = Result.m99constructorimpl(null);
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            c0c.a("SystemUtils", "checkInstalledApp error, " + r2.getMessage());
        }
        return false;
    }

    public static final String b(String str) {
        if (TextUtils.isEmpty(str) || str == null) {
            return "";
        }
        if (str.length() <= 4) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String substring = str.substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        sb.append(substring);
        sb.append("***");
        String substring2 = str.substring(str.length() - 2, str.length());
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        sb.append(substring2);
        return sb.toString();
    }

    public static final int c(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int themeAttrColor = COUIThemeUtils.getThemeAttrColor(context, R$attr.couiColorPrimary) & 16777215;
        if (themeAttrColor == 2965737) {
            themeAttrColor = 4680959;
        }
        return (i << 24) | themeAttrColor;
    }
}
