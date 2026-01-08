package com.platform.usercenter.common.util;

import android.content.Context;
import android.os.Looper;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.oplus.aiunit.vision.d1b;
import com.oplus.aiunit.vision.dei;
import com.oplus.aiunit.vision.pu8;
import com.oplus.tbl.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.platform.usercenter.account.ams.apis.beans.AcEnvInfo;
import com.platform.usercenter.account.ams.apis.beans.AcEnvInfoPkg;
import com.platform.usercenter.account.ams.ipc.BasicInfoBean;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcEnvUtil.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J.\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006J.\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010 \u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010!\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R#\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\b8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/platform/usercenter/common/util/AcEnvUtil;", "", "()V", "ENV_MAX_LENGTH", "", "TAG", "", "gson", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "getGson", "()Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/Lazy;", "pkgName", "pkgVerCode", "", "Ljava/lang/Integer;", "pkgVersion", "getBasicInfo", "Lcom/platform/usercenter/account/ams/ipc/BasicInfoBean;", "context", "Landroid/content/Context;", "getEnvInfo", "appId", "appKey", "pkgSign", "deviceId", "getEnvInfoPkg", "accountPkgName", "accountPkgSign", "getEnvParams", "getPkgName", "getPkgVersion", "getPkgVersionCode", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcEnvUtil {
    private static final long ENV_MAX_LENGTH = 1048576;
    private static final String TAG = "AcEnvUtil";
    private static String pkgName;
    private static Integer pkgVerCode;
    private static String pkgVersion;
    public static final AcEnvUtil INSTANCE = new AcEnvUtil();
    private static final Lazy gson$delegate = LazyKt.lazy(AcEnvUtil$gson$2.INSTANCE);

    private AcEnvUtil() {
    }

    @JvmStatic
    public static final BasicInfoBean getBasicInfo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String pkgName2 = getPkgName(context);
        String pkgVersion2 = getPkgVersion(context);
        String sdkVersionName = AcAppHelper.getSdkVersionName();
        Intrinsics.checkNotNullExpressionValue(sdkVersionName, "sdkVersion");
        return new BasicInfoBean(pkgName2, pkgVersion2, sdkVersionName, null, null, null, 56, null);
    }

    private final String getEnvParams(Context context) {
        JsonObject jsonObject;
        boolean z = false;
        String str = null;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            pu8.c("cannot run on main thread");
        } else {
            d1b d1b = d1b.c;
            synchronized (d1b) {
                if (d1b.f3082a != null && System.currentTimeMillis() - d1b.b <= SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US) {
                    jsonObject = d1b.a();
                }
                d1b.b(context);
                JsonObject a2 = d1b.a();
                for (dei dei : d1b.f3082a) {
                    try {
                        dei.b(context);
                    } catch (Exception e) {
                        pu8.c(e.toString());
                    }
                }
                jsonObject = a2;
            }
            int length = jsonObject.toString().getBytes().length;
            jsonObject.toString();
            System.currentTimeMillis();
            try {
                String encode = URLEncoder.encode(jsonObject.toString(), "UTF-8");
                int length2 = encode.getBytes().length;
                str = encode;
            } catch (Exception e2) {
                pu8.c(e2.toString());
            }
            System.currentTimeMillis();
        }
        if (str == null || str.length() == 0) {
            z = true;
        }
        if (z) {
            return "";
        }
        Intrinsics.checkNotNullExpressionValue(str, "envJson");
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        byte[] bytes = str.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        if (((long) bytes.length) > 1048576) {
            return "";
        }
        return str;
    }

    private final Gson getGson() {
        return (Gson) gson$delegate.getValue();
    }

    @JvmStatic
    public static final String getPkgName(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = pkgName;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return str;
        }
        String packageName = context.getPackageName();
        pkgName = packageName;
        Intrinsics.checkNotNullExpressionValue(packageName, "{\n            val temp =…           temp\n        }");
        return packageName;
    }

    @JvmStatic
    public static final String getPkgVersion(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = pkgVersion;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return str;
        }
        String versionName = AcApkInfoHelper.getVersionName(context, getPkgName(context));
        pkgVersion = versionName;
        Intrinsics.checkNotNullExpressionValue(versionName, "{\n            val pkgNam…           temp\n        }");
        return versionName;
    }

    @JvmStatic
    public static final int getPkgVersionCode(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (pkgVerCode != null) {
            return 0;
        }
        int versionCode = AcApkInfoHelper.getVersionCode(context, getPkgName(context));
        pkgVerCode = Integer.valueOf(versionCode);
        return versionCode;
    }

    public final String getEnvInfo(Context context, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str2, "appKey");
        Intrinsics.checkNotNullParameter(str3, "pkgSign");
        Intrinsics.checkNotNullParameter(str4, "deviceId");
        try {
            String json = getGson().toJson(new AcEnvInfo(str, str2, context.getPackageName(), str3, str4, getEnvParams(context)));
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(\n           …          )\n            )");
            return json;
        } catch (Exception e) {
            AcLogUtil.e(TAG, "getEnvInfo error, ", e);
            return "";
        }
    }

    public final String getEnvInfoPkg(Context context, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str2, "deviceId");
        Intrinsics.checkNotNullParameter(str3, "accountPkgName");
        Intrinsics.checkNotNullParameter(str4, "accountPkgSign");
        try {
            String json = getGson().toJson(new AcEnvInfoPkg(str, str2, str3, str4, getEnvParams(context)));
            Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(\n           …          )\n            )");
            return json;
        } catch (Exception e) {
            AcLogUtil.e(TAG, "getEnvInfoPkg error, ", e);
            return "";
        }
    }
}
