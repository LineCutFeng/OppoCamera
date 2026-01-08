package com.accountservice;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.tools.ApkInfoHelper;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcApkUtils.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0007J\u0018\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/platform/usercenter/common/util/AcApkUtils;", "", "()V", "ACCOUNT_APK_VERSION_CODE_82300", "", "TAG", "", "USER_CENTER_PROVIDER_AUTHORITY", "acPkg", "getAccountPkgByProvider", "context", "Landroid/content/Context;", "getAccountPkgName", "getAccountPkgVersion", "hasAPK", "", "packageName", "hasActivityLabel", "isOpDevice", "isSupportOp", "isVersionBeforeV82300", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a  reason: collision with root package name */
    public static final c0 f422a = new c0();
    public static String b;

    @JvmStatic
    public static final int b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(a(context), 0);
            Intrinsics.checkNotNullExpressionValue(packageInfo, "manager.getPackageInfo(pkg, 0)");
            return packageInfo.versionCode;
        } catch (Exception e) {
            AcLogUtil.e("AcApkUtils", "getAccountPkgVersion failed! exception: " + e);
            return 0;
        }
    }

    @Deprecated(message = "")
    public final boolean a(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNull(str);
            packageManager.getPackageInfo(str, 1);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @JvmStatic
    public static final String a(Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        String str2 = b;
        if (str2 != null) {
            return str2;
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext");
        d0 d0Var = d0.f424a;
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        String str3 = null;
        String str4 = d0.f424a.c(applicationContext) ? d0.e : null;
        if (str4 != null) {
            b = str4;
            return str4;
        }
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        ProviderInfo resolveContentProvider = applicationContext.getPackageManager().resolveContentProvider("com.usercenter.authorities.provider.open", PackageManager.ComponentInfoFlags.of(0));
        if (resolveContentProvider != null) {
            str3 = resolveContentProvider.packageName;
        }
        if (str3 != null) {
            b = str3;
            return str3;
        }
        if (ApkInfoHelper.hasAPK(applicationContext, AcConstants.getPackageNameNewUserCenterXor8())) {
            str = AcConstants.getPackageNameNewUserCenterXor8();
            Intrinsics.checkNotNullExpressionValue(str, "getPackageNameNewUserCenterXor8()");
        } else if (ApkInfoHelper.hasAPK(applicationContext, AcConstants.getHTPackageName())) {
            str = AcConstants.getHTPackageName();
            Intrinsics.checkNotNullExpressionValue(str, "getHTPackageName()");
        } else if (ApkInfoHelper.hasAPK(applicationContext, AcConstants.getGreenPackageName())) {
            str = AcConstants.getGreenPackageName();
            Intrinsics.checkNotNullExpressionValue(str, "getGreenPackageName()");
        } else {
            String str5 = AcConstants.PACKAGE_NAME_OPUSERCENTER;
            if (ApkInfoHelper.hasAPK(applicationContext, str5)) {
                Intrinsics.checkNotNullExpressionValue(str5, "PACKAGE_NAME_OPUSERCENTER");
            } else {
                str5 = AcConstants.PACKAGE_NAME_OPS_ACCOUNT;
                if (ApkInfoHelper.hasAPK(applicationContext, str5)) {
                    Intrinsics.checkNotNullExpressionValue(str5, "PACKAGE_NAME_OPS_ACCOUNT");
                } else if (ApkInfoHelper.hasAPK(applicationContext, AcConstants.getPackageNameNewAccountUserCenterXor8())) {
                    str = AcConstants.getPackageNameNewAccountUserCenterXor8();
                    Intrinsics.checkNotNullExpressionValue(str, "getPackageNameNewAccountUserCenterXor8()");
                } else {
                    str = "";
                }
            }
            str = str5;
        }
        b = str;
        return str;
    }
}
