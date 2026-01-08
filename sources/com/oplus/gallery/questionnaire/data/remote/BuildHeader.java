package com.oplus.gallery.questionnaire.data.remote;

import android.content.Context;
import android.os.Build;
import com.oplus.aiunit.vision.j51;
import com.oplus.aiunit.vision.j7i;
import com.oplus.aiunit.vision.lzb;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BuildHeader.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0013j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/remote/BuildHeader;", "", "()V", "ANDROID_VERSION", "", "APP_ID", "BRAND", "CLIENT_PACKAGE", "CLIENT_VERSION_CODE", "CONNECT_CHAR", "LANGUAGE", "MODEL", "OPENID", "OPLUS_OS_VERSION", "SECOND", "", "SIGN", "TS", "generateHeader", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "appContext", "Landroid/content/Context;", "dUid", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class BuildHeader {
    private static final String ANDROID_VERSION = "androidVersion";
    private static final String APP_ID = "appId";
    private static final String BRAND = "brand";
    private static final String CLIENT_PACKAGE = "clientPackage";
    private static final String CLIENT_VERSION_CODE = "clientVersionCode";
    public static final String CONNECT_CHAR = "&";
    public static final BuildHeader INSTANCE = new BuildHeader();
    private static final String LANGUAGE = "uLang";
    private static final String MODEL = "model";
    private static final String OPENID = "openId";
    private static final String OPLUS_OS_VERSION = "oplusOSVersion";
    public static final long SECOND = 1000;
    public static final String SIGN = "sign";
    public static final String TS = "ts";

    private BuildHeader() {
    }

    public final HashMap<String, String> generateHeader(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("ts", String.valueOf(System.currentTimeMillis() / 1000));
        hashMap.put(OPLUS_OS_VERSION, (String) j7i.e.getValue());
        hashMap.put(ANDROID_VERSION, (String) j7i.d.getValue());
        hashMap.put("model", (String) j7i.b.getValue());
        String str2 = j51.f5752a;
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        try {
            i = (int) context.getPackageManager().getPackageInfo(context.getPackageName(), 0).getLongVersionCode();
        } catch (Exception e) {
            int i2 = lzb.f6985a;
            String str3 = j51.f5752a;
            Intrinsics.checkNotNullExpressionValue(str3, "TAG");
            lzb.b(str3, e.getMessage());
        }
        hashMap.put(CLIENT_VERSION_CODE, String.valueOf(i));
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        hashMap.put(CLIENT_PACKAGE, packageName);
        String packageName2 = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
        hashMap.put(APP_ID, packageName2);
        if (str == null) {
            str = "";
        }
        hashMap.put("openId", str);
        hashMap.put(SIGN, "");
        String str4 = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(str4, "BRAND");
        hashMap.put("brand", str4);
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        hashMap.put(LANGUAGE, language);
        return hashMap;
    }
}
