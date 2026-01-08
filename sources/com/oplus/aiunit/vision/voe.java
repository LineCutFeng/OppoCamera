package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.SigningInfo;
import android.os.Bundle;
import android.util.LruCache;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PackageInfoUtils.kt */
@SourceDebugExtension({"SMAP\nPackageInfoUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PackageInfoUtils.kt\ncom/oplus/gallery/foundation/util/systemcore/PackageInfoUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,292:1\n1#2:293\n1855#3,2:294\n*S KotlinDebug\n*F\n+ 1 PackageInfoUtils.kt\ncom/oplus/gallery/foundation/util/systemcore/PackageInfoUtils\n*L\n284#1:294,2\n*E\n"})
/* loaded from: classes9.dex */
public final class voe {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f11360a = LazyKt.lazy(b.INSTANCE);
    public static final LruCache<String, a> b = new LruCache<>(20);
    public static final LruCache<String, a> c = new LruCache<>(20);
    public static final LruCache<String, Boolean> d = new LruCache<>(20);

    /* compiled from: PackageInfoUtils.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final PackageInfo f11361a;

        public a(PackageInfo packageInfo) {
            this.f11361a = packageInfo;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f11361a, ((a) obj).f11361a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            PackageInfo packageInfo = this.f11361a;
            if (packageInfo == null) {
                return 0;
            }
            return packageInfo.hashCode();
        }

        public final String toString() {
            return "PackInfo(packageInfo=" + this.f11361a + ')';
        }
    }

    /* compiled from: PackageInfoUtils.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Object obj;
            Lazy lazy = voe.f11360a;
            try {
                Result.Companion companion = Result.Companion;
                Context context = zt4.f13129a;
                Context context2 = null;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                PackageManager packageManager = context.getPackageManager();
                Context context3 = zt4.f13129a;
                if (context3 != null) {
                    context2 = context3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                SigningInfo signingInfo = packageManager.getPackageInfo(context2.getPackageName(), 134217728).signingInfo;
                obj = Result.m99constructorimpl(Boolean.valueOf(signingInfo != null ? signingInfo.hasPastSigningCertificates() : false));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.K("PackageInfoUtils", "isDoubleSignature, error:", r0);
            }
            obj = Boolean.FALSE;
            if (Result.m105isFailureimpl(obj)) {
            }
            return (Boolean) obj;
        }
    }

    @JvmStatic
    public static final String a(Context context, String[] strArr) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(strArr, "packageNames");
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                str = null;
                break;
            }
            str = strArr[i];
            if (h(context, str)) {
                break;
            }
            i++;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @JvmStatic
    public static final boolean b(String str, String str2) {
        Object obj;
        Boolean bool;
        Intrinsics.checkNotNullParameter(str2, "name");
        Boolean bool2 = null;
        try {
            Result.Companion companion = Result.Companion;
            Bundle c2 = c(str);
            if (c2 != null) {
                bool = Boolean.valueOf(c2.getBoolean(str2));
            } else {
                bool = null;
            }
            obj = Result.m99constructorimpl(bool);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.o("PackageInfoUtils", "getBooleanFromMetaData, failed", r4);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bool2 = obj;
        }
        Boolean bool3 = bool2;
        if (bool3 != null) {
            return bool3.booleanValue();
        }
        return false;
    }

    @JvmStatic
    public static final Bundle c(String str) {
        boolean z;
        Object obj;
        Bundle bundle;
        ApplicationInfo applicationInfo;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Bundle bundle2 = null;
        if (z) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            LruCache<String, a> lruCache = c;
            a aVar = lruCache.get(str);
            if (aVar == null) {
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                aVar = new a(e(context, 128, str));
                lruCache.put(str, aVar);
            }
            PackageInfo packageInfo = aVar.f11361a;
            if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) {
                bundle = null;
            } else {
                bundle = applicationInfo.metaData;
            }
            obj = Result.m99constructorimpl(bundle);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.o("PackageInfoUtils", "getMetaData, failed", r0);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bundle2 = obj;
        }
        return bundle2;
    }

    @JvmStatic
    public static final <T> T d(String str, String str2) {
        T t;
        Intrinsics.checkNotNullParameter(str, "packageName");
        Bundle c2 = c(str);
        if (c2 != null) {
            t = (T) c2.get(str2);
        } else {
            t = null;
        }
        if (t == null) {
            return null;
        }
        return t;
    }

    @JvmStatic
    public static final PackageInfo e(Context context, int i, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, i);
        } catch (PackageManager.NameNotFoundException e) {
            kg8.l("PackageInfoUtils", 3, "getPackageInfo " + e, null);
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final String f(Context context, String str) {
        boolean z;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str3 = "";
        if (z) {
            return str3;
        }
        try {
            Result.Companion companion = Result.Companion;
            str2 = Result.m99constructorimpl(context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 128)).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            str2 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(str2) != null) {
            kg8.K("PackageInfoUtils", "getPackageLabel, package not found!", null);
        }
        if (!Result.m105isFailureimpl(str2)) {
            str3 = str2;
        }
        return str3;
    }

    @JvmStatic
    public static final boolean g(Context context, String str) {
        boolean z;
        Boolean bool;
        ApplicationInfo applicationInfo;
        Boolean bool2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            LruCache<String, Boolean> lruCache = d;
            Boolean bool3 = lruCache.get(str);
            if (bool3 == null) {
                try {
                    applicationInfo = context.getPackageManager().getApplicationInfo(str, 512);
                } catch (PackageManager.NameNotFoundException e) {
                    kg8.l("PackageInfoUtils", 3, "getApplicationInfo " + e, null);
                    applicationInfo = null;
                }
                if (applicationInfo != null) {
                    bool2 = Boolean.valueOf(applicationInfo.enabled);
                } else {
                    bool2 = Boolean.FALSE;
                }
                bool3 = bool2;
                lruCache.put(str, bool3);
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(bool3.booleanValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(bool) != null) {
            kg8.K("PackageInfoUtils", "isPackageEnabled, package not found!", null);
        }
        Boolean bool4 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool4;
        }
        return ((Boolean) bool).booleanValue();
    }

    @JvmStatic
    public static final boolean h(Context context, String str) {
        boolean z;
        Boolean bool;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z2 = true;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            LruCache<String, a> lruCache = b;
            a aVar = lruCache.get(str);
            if (aVar == null) {
                aVar = new a(e(context, 0, str));
                lruCache.put(str, aVar);
            }
            if (aVar.f11361a == null) {
                z2 = false;
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(bool);
        if (r5 != null) {
            kg8.K("PackageInfoUtils", "isPackageExist: ", r5);
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }

    @JvmStatic
    public static final boolean i(Context context, String str) {
        boolean z;
        Object obj;
        Boolean bool;
        ApplicationInfo applicationInfo;
        boolean z2 = true;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || context == null) {
            return false;
        }
        Boolean bool2 = null;
        try {
            Result.Companion companion = Result.Companion;
            LruCache<String, a> lruCache = b;
            a aVar = lruCache.get(str);
            if (aVar == null) {
                aVar = new a(e(context, 0, str));
                lruCache.put(str, aVar);
            }
            PackageInfo packageInfo = aVar.f11361a;
            if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null) {
                bool = null;
            } else {
                int i = applicationInfo.flags;
                if ((i & 1) == 0 && (i & 128) == 0) {
                    z2 = false;
                }
                bool = Boolean.valueOf(z2);
            }
            obj = Result.m99constructorimpl(bool);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.o("PackageInfoUtils", "isSystemApp, failed", r6);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bool2 = obj;
        }
        Boolean bool3 = bool2;
        if (bool3 != null) {
            return bool3.booleanValue();
        }
        return false;
    }
}
