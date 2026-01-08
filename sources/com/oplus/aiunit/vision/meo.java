package com.oplus.aiunit.vision;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class meo {

    /* renamed from: a  reason: collision with root package name */
    public static final String f7154a;

    static {
        StringBuilder sb = new StringBuilder("ro.build.version.");
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        sb.append(new String("oppo".getBytes(), charset));
        sb.append("rom");
        f7154a = sb.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String a(java.lang.String r6) {
        /*
            java.lang.String r0 = ""
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x003d
            java.lang.String r2 = "android.os.SystemProperties"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: all -> 0x003d
            r3 = 2
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: all -> 0x003d
            r5 = 0
            r4[r5] = r1     // Catch: all -> 0x003d
            r5 = 1
            r4[r5] = r1     // Catch: all -> 0x003d
            java.lang.String r1 = "get"
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r3)     // Catch: all -> 0x003d
            java.lang.Class[] r4 = (java.lang.Class[]) r4     // Catch: all -> 0x003d
            java.lang.reflect.Method r1 = r2.getMethod(r1, r4)     // Catch: all -> 0x003d
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r0}     // Catch: all -> 0x003d
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r3)     // Catch: all -> 0x003d
            java.lang.Object r6 = r1.invoke(r2, r6)     // Catch: all -> 0x003d
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r1)     // Catch: all -> 0x003d
            java.lang.String r6 = (java.lang.String) r6     // Catch: all -> 0x003d
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x003b
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)     // Catch: all -> 0x003b
            goto L_0x004a
        L_0x003b:
            r1 = move-exception
            goto L_0x0040
        L_0x003d:
            r6 = move-exception
            r1 = r6
            r6 = 0
        L_0x0040:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)
        L_0x004a:
            java.lang.Throwable r1 = kotlin.Result.m102exceptionOrNullimpl(r1)
            if (r1 == 0) goto L_0x0051
            goto L_0x0052
        L_0x0051:
            r0 = r6
        L_0x0052:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.meo.a(java.lang.String):java.lang.String");
    }
}
