package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AppVersionUtils.kt */
@SourceDebugExtension({"SMAP\nAppVersionUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppVersionUtils.kt\ncom/oplus/gallery/foundation/util/version/AppVersionUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,160:1\n1864#2,3:161\n*S KotlinDebug\n*F\n+ 1 AppVersionUtils.kt\ncom/oplus/gallery/foundation/util/version/AppVersionUtils\n*L\n141#1:161,3\n*E\n"})
/* loaded from: classes9.dex */
public final class m51 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.lang.CharSequence] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008c  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.CharSequence a(android.content.Context r6) {
        /*
            java.lang.String r0 = "_"
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            r1 = 0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x007b
            android.content.pm.PackageManager r2 = r6.getPackageManager()     // Catch: all -> 0x007b
            java.lang.String r3 = "getPackageManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)     // Catch: all -> 0x007b
            java.lang.String r6 = r6.getPackageName()     // Catch: all -> 0x007b
            r3 = 128(0x80, float:1.8E-43)
            android.content.pm.PackageInfo r6 = r2.getPackageInfo(r6, r3)     // Catch: all -> 0x007b
            java.lang.String r2 = "getPackageInfo(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)     // Catch: all -> 0x007b
            android.content.pm.ApplicationInfo r2 = r6.applicationInfo     // Catch: all -> 0x007b
            if (r2 == 0) goto L_0x0029
            android.os.Bundle r2 = r2.metaData     // Catch: all -> 0x007b
            goto L_0x002a
        L_0x0029:
            r2 = r1
        L_0x002a:
            java.lang.String r3 = r6.versionName     // Catch: all -> 0x007b
            if (r2 == 0) goto L_0x0073
            java.lang.String r4 = "versionCommit"
            java.lang.Object r4 = r2.get(r4)     // Catch: all -> 0x0070
            if (r4 == 0) goto L_0x003c
            java.lang.String r4 = r4.toString()     // Catch: all -> 0x0070
            goto L_0x003d
        L_0x003c:
            r4 = r1
        L_0x003d:
            java.lang.String r5 = "versionDate"
            java.lang.Object r2 = r2.get(r5)     // Catch: all -> 0x0070
            if (r2 == 0) goto L_0x004a
            java.lang.String r1 = r2.toString()     // Catch: all -> 0x0070
        L_0x004a:
            boolean r2 = android.text.TextUtils.isEmpty(r4)     // Catch: all -> 0x0070
            if (r2 != 0) goto L_0x0073
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: all -> 0x0070
            if (r2 != 0) goto L_0x0073
            r2 = 5
            java.lang.CharSequence[] r2 = new java.lang.CharSequence[r2]     // Catch: all -> 0x0070
            java.lang.String r6 = r6.versionName     // Catch: all -> 0x0070
            r5 = 0
            r2[r5] = r6     // Catch: all -> 0x0070
            r6 = 1
            r2[r6] = r0     // Catch: all -> 0x0070
            r6 = 2
            r2[r6] = r4     // Catch: all -> 0x0070
            r6 = 3
            r2[r6] = r0     // Catch: all -> 0x0070
            r6 = 4
            r2[r6] = r1     // Catch: all -> 0x0070
            java.lang.CharSequence r6 = android.text.TextUtils.concat(r2)     // Catch: all -> 0x0070
            r1 = r6
            goto L_0x0074
        L_0x0070:
            r6 = move-exception
            r1 = r3
            goto L_0x007c
        L_0x0073:
            r1 = r3
        L_0x0074:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: all -> 0x007b
            java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)     // Catch: all -> 0x007b
            goto L_0x0086
        L_0x007b:
            r6 = move-exception
        L_0x007c:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)
        L_0x0086:
            java.lang.Throwable r6 = kotlin.Result.m102exceptionOrNullimpl(r6)
            if (r6 == 0) goto L_0x0093
            java.lang.String r0 = "AppVersionUtils"
            java.lang.String r2 = "getAppVersion"
            com.oplus.aiunit.vision.kg8.o(r0, r2, r6)
        L_0x0093:
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m51.a(android.content.Context):java.lang.CharSequence");
    }

    @JvmStatic
    public static final long b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return c(context, context.getPackageName());
    }

    @JvmStatic
    public static final long c(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return -1;
        }
        try {
            Result.Companion companion = Result.Companion;
            return context.getApplicationContext().getPackageManager().getPackageInfo(str, 0).getLongVersionCode();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.o("AppVersionUtils", "getLocalVersionCode", c);
            }
            return -1;
        }
    }

    @JvmStatic
    public static final String d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return e(context, context.getPackageName());
    }

    @JvmStatic
    public static final String e(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return "";
        }
        try {
            Result.Companion companion = Result.Companion;
            String str2 = context.getApplicationContext().getPackageManager().getPackageInfo(str, 0).versionName;
            if (str2 == null) {
                return "";
            }
            Intrinsics.checkNotNull(str2);
            return str2;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.o("AppVersionUtils", "getLocalVersionName", c);
            }
            return "";
        }
    }
}
