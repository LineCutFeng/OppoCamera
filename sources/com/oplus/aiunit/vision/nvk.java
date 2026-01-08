package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SlimmingStrategy.kt */
/* loaded from: classes9.dex */
public final class nvk {
    @JvmStatic
    public static final DownloadSpec a(DownloadSpec downloadSpec, int i, boolean z, long j, String str, String str2) {
        boolean z2;
        Intrinsics.checkNotNullParameter(downloadSpec, "expectDownloadSpec");
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(str2, "mimeType");
        if (downloadSpec.isOrigin()) {
            return downloadSpec;
        }
        boolean z3 = true;
        if (i != 1) {
            return downloadSpec;
        }
        int i2 = (j > (((long) ht8.b().n) * 1024) ? 1 : (j == (((long) ht8.b().n) * 1024) ? 0 : -1));
        boolean z4 = false;
        if (i2 >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && !TextUtils.isEmpty(str)) {
            try {
                Result.Companion companion = Result.Companion;
                if (!c(str, str2) || !z) {
                    z3 = false;
                }
                z4 = z3;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Throwable c = vp1.c(th);
                if (c != null) {
                    jq.a("[isSupportDownloadCompressedImage] Exception=", c, "SlimmingStrategy", null);
                }
            }
        }
        if (!z4) {
            return DownloadSpec.ORIGIN;
        }
        return downloadSpec;
    }

    @JvmStatic
    public static final boolean b(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "imageFile");
        try {
            Result.Companion companion = Result.Companion;
            if (pf3.e(aVar)) {
                return false;
            }
            if (!pf3.d(aVar)) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                jq.a("[isFileContentSupportCompressed] Exception=", c, "SlimmingStrategy", null);
            }
            return false;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean c(java.lang.String r4, java.lang.String r5) {
        /*
            boolean r0 = com.oplus.aiunit.vision.t0d.h(r5)
            r1 = 0
            if (r0 != 0) goto L_0x0046
            boolean r5 = com.oplus.aiunit.vision.t0d.f(r5)
            if (r5 != 0) goto L_0x0046
            java.lang.String r5 = "toLowerCase(...)"
            r0 = 1
            if (r4 == 0) goto L_0x0028
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r2 = r4.toLowerCase(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)
            if (r2 == 0) goto L_0x0028
            java.lang.String r3 = ".gif"
            boolean r2 = kotlin.text.StringsKt.i(r2, r3)
            if (r2 != 0) goto L_0x0028
            r2 = r0
            goto L_0x0029
        L_0x0028:
            r2 = r1
        L_0x0029:
            if (r2 == 0) goto L_0x0046
            if (r4 == 0) goto L_0x0042
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r4 = r4.toLowerCase(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            if (r4 == 0) goto L_0x0042
            java.lang.String r5 = ".bmp"
            boolean r4 = kotlin.text.StringsKt.i(r4, r5)
            if (r4 != 0) goto L_0x0042
            r4 = r0
            goto L_0x0043
        L_0x0042:
            r4 = r1
        L_0x0043:
            if (r4 == 0) goto L_0x0046
            r1 = r0
        L_0x0046:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nvk.c(java.lang.String, java.lang.String):boolean");
    }
}
