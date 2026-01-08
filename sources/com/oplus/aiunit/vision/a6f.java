package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import android.text.TextUtils;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: PhoneMsgUtil.kt */
@SuppressLint({"DefaultLocale"})
/* loaded from: classes11.dex */
public final class a6f {
    public static final String c;
    public static final int d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final int i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final Lazy m;
    public static final Lazy n;

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ KProperty[] f1803a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(a6f.class), "context", "getContext()Landroid/content/Context;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(a6f.class), "appUuid", "getAppUuid()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(a6f.class), "multiDeviceSn", "getMultiDeviceSn()Ljava/lang/String;"))};
    public static final a6f o = new a6f();
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);

    /* compiled from: PhoneMsgUtil.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String string = l8k.b().getString("app_uuid", null);
            if (string != null) {
                return string;
            }
            KProperty[] kPropertyArr = a6f.f1803a;
            String uuid = UUID.randomUUID().toString();
            l8k.b().b("app_uuid", uuid);
            Intrinsics.checkExpressionValueIsNotNull(uuid, "run {\n            UUID.r…)\n            }\n        }");
            return uuid;
        }
    }

    /* compiled from: PhoneMsgUtil.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<Context> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Context invoke() {
            return h79.b();
        }
    }

    /* compiled from: PhoneMsgUtil.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            try {
                a6f.o.getClass();
                Object systemService = a6f.a().getSystemService("user");
                if (!(systemService instanceof UserManager)) {
                    systemService = null;
                }
                UserManager userManager = (UserManager) systemService;
                if (userManager != null) {
                    String valueOf = String.valueOf(userManager.getSerialNumberForUser(Process.myUserHandle()));
                    if (valueOf != null) {
                        return valueOf;
                    }
                }
            } catch (Exception e) {
                i0c.d(tmm.f10424a, "PhoneMsgUtil", tmm.b(e), null, 12);
            }
            return "";
        }
    }

    static {
        boolean z;
        String str;
        boolean z2;
        boolean z3;
        PackageInfo packageInfo;
        String str2;
        ApplicationInfo applicationInfo;
        int i2 = 0;
        int i3 = 1;
        Pattern compile = Pattern.compile("^[MT]{2}[a-zA-Z0-9]{0,10}$");
        String str3 = Build.MODEL;
        Intrinsics.checkExpressionValueIsNotNull(str3, "Build.MODEL");
        if (str3.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        CharSequence charSequence = null;
        String str4 = "0";
        if (z) {
            Intrinsics.checkExpressionValueIsNotNull(str3, "Build.MODEL");
            str = str3.toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(str, "(this as java.lang.String).toUpperCase()");
        } else {
            i0c.m(tmm.f10424a, "PhoneMsgUtil", "No MODEL.", null, 12);
            str = str4;
        }
        c = str;
        String str5 = Build.BOARD;
        Intrinsics.checkExpressionValueIsNotNull(str5, "Build.BOARD");
        if (str5.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            String str6 = Build.BOARD;
            Intrinsics.checkExpressionValueIsNotNull(str6, "Build.BOARD");
            if (str6 != null) {
                Intrinsics.checkExpressionValueIsNotNull(str6.toUpperCase(), "(this as java.lang.String).toUpperCase()");
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        } else {
            i0c.m(tmm.f10424a, "PhoneMsgUtil", "No BOARD.", null, 12);
        }
        String str7 = Build.HARDWARE;
        Intrinsics.checkExpressionValueIsNotNull(str7, "Build.HARDWARE");
        if (str7.length() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            Intrinsics.checkExpressionValueIsNotNull(str7, "Build.HARDWARE");
            str4 = str7.toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(str4, "(this as java.lang.String).toUpperCase()");
        } else {
            i0c.m(tmm.f10424a, "PhoneMsgUtil", "No HARDWARE INFO.", null, 12);
        }
        if (Intrinsics.areEqual("QCOM", str4)) {
            i3 = 2;
        } else if (!compile.matcher(str4).find()) {
            i3 = 0;
        }
        d = i3;
        e = dpl.b(HeaderInfoHelper.RO_BUILD_ID);
        String str8 = Build.VERSION.RELEASE;
        Intrinsics.checkExpressionValueIsNotNull(str8, "Build.VERSION.RELEASE");
        f = str8;
        g = w0m.b();
        h = w0m.a();
        try {
            packageInfo = a().getPackageManager().getPackageInfo(a().getPackageName(), 0);
        } catch (Exception e2) {
            i0c.d(tmm.f10424a, "PhoneMsgUtil", tmm.b(e2), null, 12);
            packageInfo = null;
        }
        if (packageInfo != null) {
            i2 = (int) packageInfo.getLongVersionCode();
        }
        i = i2;
        if (packageInfo == null || (str2 = packageInfo.versionName) == null) {
            str2 = "";
        }
        j = str2;
        if (!(packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null)) {
            charSequence = applicationInfo.loadLabel(a().getPackageManager());
        }
        k = String.valueOf(charSequence);
        h79.a().a();
        l = "";
        m = LazyKt.lazy(a.INSTANCE);
        n = LazyKt.lazy(c.INSTANCE);
    }

    public static Context a() {
        KProperty kProperty = f1803a[0];
        return (Context) b.getValue();
    }

    public static String b() {
        t8l c2;
        String str;
        if (h79.a().c() == null || (c2 = h79.a().c()) == null || (str = c2.f10252a) == null) {
            return "";
        }
        return str;
    }

    public static String c() {
        t8l c2;
        String str;
        if (h79.a().c() == null || (c2 = h79.a().c()) == null || (str = c2.b) == null) {
            return "";
        }
        return str;
    }

    public static String d() {
        boolean z;
        Class<?> cls = dpl.f3374a;
        String a2 = dpl.a(sr4.e);
        boolean z2 = false;
        if (a2 == null || StringsKt.isBlank(a2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            a2 = dpl.a(sr4.d);
        }
        if (a2 == null) {
            return null;
        }
        if (!TextUtils.isEmpty(a2) && !(StringsKt__StringsJVMKt.equals("0", a2, true))) {
            return a2;
        }
        String str = Build.VERSION.RELEASE;
        Intrinsics.checkExpressionValueIsNotNull(str, "Build.VERSION.RELEASE");
        if (str.length() > 0) {
            z2 = true;
        }
        if (z2) {
            Intrinsics.checkExpressionValueIsNotNull(str, "Build.VERSION.RELEASE");
            String upperCase = str.toUpperCase();
            Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase()");
            return upperCase;
        }
        i0c.m(tmm.f10424a, "PhoneMsgUtil", "No OS VERSION.", null, 12);
        return "0";
    }
}
