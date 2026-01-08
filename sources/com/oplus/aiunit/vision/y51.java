package com.oplus.aiunit.vision;

import com.google.crypto.tink.config.TinkConfig;
import kotlin.jvm.JvmStatic;

/* compiled from: AppsSecurityUtil.kt */
/* loaded from: classes9.dex */
public final class y51 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f12407a;

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0068  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.x51 a(java.lang.String r6) {
        /*
            java.lang.String r0 = "AppsSecurityUtil"
            r1 = 0
            if (r6 == 0) goto L_0x006a
            boolean r2 = kotlin.text.StringsKt.isBlank(r6)
            if (r2 == 0) goto L_0x0013
            r6 = 3
            java.lang.String r2 = "rsa is blank."
            com.oplus.aiunit.vision.kg8.l(r0, r6, r2, r1)
            goto L_0x0064
        L_0x0013:
            b()
            r2 = 256(0x100, float:3.59E-43)
            javax.crypto.SecretKey r2 = com.oplus.aiunit.vision.v51.d(r2)
            byte[] r2 = r2.getEncoded()
            java.util.Base64$Encoder r3 = java.util.Base64.getEncoder()
            java.lang.String r3 = r3.encodeToString(r2)
            java.util.Base64$Decoder r4 = java.util.Base64.getDecoder()
            byte[] r6 = r4.decode(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.String r4 = "UTF-8"
            java.nio.charset.Charset r4 = java.nio.charset.Charset.forName(r4)
            java.lang.String r5 = "forName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            byte[] r3 = r3.getBytes(r4)
            java.lang.String r4 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            byte[] r6 = com.oplus.aiunit.vision.w51.f(r3, r6)
            if (r6 == 0) goto L_0x0064
            java.util.Base64$Encoder r3 = java.util.Base64.getEncoder()
            java.lang.String r6 = r3.encodeToString(r6)
            com.oplus.aiunit.vision.x51 r3 = new com.oplus.aiunit.vision.x51
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r3.<init>(r2, r6)
            goto L_0x0065
        L_0x0064:
            r3 = r1
        L_0x0065:
            if (r3 != 0) goto L_0x0068
            goto L_0x006a
        L_0x0068:
            r1 = r3
            goto L_0x0070
        L_0x006a:
            java.lang.String r6 = "rsa is null. maybe current status is debug, bug use release apk."
            com.oplus.aiunit.vision.kg8.o(r0, r6, r1)
        L_0x0070:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.y51.a(java.lang.String):com.oplus.aiunit.vision.x51");
    }

    @JvmStatic
    public static final synchronized void b() {
        synchronized (y51.class) {
            if (!f12407a) {
                s6o.b();
                try {
                    kg8.e("AppsSecurityUtil", "init", null);
                    TinkConfig.register();
                    f12407a = true;
                } catch (Exception e) {
                    kg8.o("AppsSecurityUtil", "e = " + e, null);
                }
            }
        }
    }
}
