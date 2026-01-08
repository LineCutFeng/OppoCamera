package com.oplus.aiunit.vision;

import android.app.Service;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.yu2;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* compiled from: PredecodeManager.kt */
@VisibleForTesting
@SourceDebugExtension({"SMAP\nPredecodeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PredecodeManager.kt\ncom/oplus/gallery/business/predecode/PredecodeManager\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,258:1\n236#1:259\n236#1:264\n236#1:267\n29#2:260\n29#2:262\n29#2:265\n29#2:268\n81#3:261\n81#3:263\n81#3:266\n81#3:269\n*S KotlinDebug\n*F\n+ 1 PredecodeManager.kt\ncom/oplus/gallery/business/predecode/PredecodeManager\n*L\n206#1:259\n138#1:264\n175#1:267\n206#1:260\n236#1:262\n138#1:265\n175#1:268\n206#1:261\n236#1:263\n138#1:266\n175#1:269\n*E\n"})
/* loaded from: classes8.dex */
public final class cmh {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2901a;
    public boolean b;
    public volatile int c;
    public final iwh d = tb5.f10271a.c(3, "PredecodeManager");
    public final Object e = new Object();
    public cy2 f;

    public cmh(Service service) {
        Intrinsics.checkNotNullParameter(service, "context");
        this.f2901a = service;
    }

    @VisibleForTesting(otherwise = 2)
    public static long a(vlh vlh) {
        boolean z;
        Intrinsics.checkNotNullParameter(vlh, Constants.MessagerConstants.ARGS_KEY);
        String str = vlh.b;
        if (str == null || StringsKt.isBlank(str)) {
            z = true;
        } else {
            z = false;
        }
        long j = vlh.c;
        if (z) {
            return j;
        }
        long lastModified = new File(str).lastModified();
        if (lastModified == 0 || lastModified == j) {
            return j;
        }
        return lastModified;
    }

    public final Bitmap b(vlh vlh) {
        String str;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(vlh, Constants.MessagerConstants.ARGS_KEY);
        Bitmap bitmap2 = null;
        try {
            Result.Companion companion = Result.Companion;
            long a2 = a(vlh);
            Uri parse = Uri.parse(vlh.f11319a);
            Intrinsics.checkNotNull(parse);
            String str2 = vlh.b;
            long j = a2 / ((long) 1000);
            int i = vlh.d;
            qlc g = fwb.g(parse);
            Context context = this.f2901a;
            if (g != null) {
                str = jkn.a(g);
            } else {
                str = jkn.j(context, parse);
            }
            Intrinsics.checkNotNullParameter(parse, "uri");
            dmh dmh = new dmh(parse, str2, j, i, str);
            rxi rxi = new rxi(m6m.b(), 0, 0, tjd.f10378a, yu2.c.b, null, 38);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(dka.class);
            } else {
                autoCloseable = null;
            }
            dka dka = (dka) autoCloseable;
            if (dka == null) {
                return null;
            }
            pxa a3 = dka.a.a(dka, dmh, rxi, null, 12);
            if (a3 != null) {
                bitmap = (Bitmap) a3.f8733a;
            } else {
                bitmap = null;
            }
            AutoCloseableKt.closeFinally(dka, null);
            return bitmap;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Object r0 = Result.m99constructorimpl(ResultKt.createFailure(th));
            Throwable r2 = Result.m102exceptionOrNullimpl(r0);
            if (r2 != null) {
                jq.a("[loadBitmap] ", r2, "PredecodeManager", r2);
            }
            if (!Result.m105isFailureimpl(r0)) {
                bitmap2 = r0;
            }
            return bitmap2;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0095, code lost:
        if (r4 == false) goto L_0x0097;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(com.oplus.aiunit.vision.vlh r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            java.lang.String r2 = "args"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x00bd
            long r2 = a(r21)     // Catch: all -> 0x00bd
            java.lang.String r4 = r1.f11319a     // Catch: all -> 0x00bd
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch: all -> 0x00bd
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: all -> 0x00bd
            java.lang.String r7 = r1.b     // Catch: all -> 0x00bd
            r5 = 1000(0x3e8, float:1.401E-42)
            long r5 = (long) r5     // Catch: all -> 0x00bd
            long r8 = r2 / r5
            int r10 = r1.d     // Catch: all -> 0x00bd
            com.oplus.aiunit.vision.qlc r1 = com.oplus.aiunit.vision.fwb.g(r4)     // Catch: all -> 0x00bd
            if (r1 == 0) goto L_0x002c
            java.lang.String r1 = com.oplus.aiunit.vision.jkn.a(r1)     // Catch: all -> 0x00bd
            goto L_0x0032
        L_0x002c:
            android.content.Context r1 = r0.f2901a     // Catch: all -> 0x00bd
            java.lang.String r1 = com.oplus.aiunit.vision.jkn.j(r1, r4)     // Catch: all -> 0x00bd
        L_0x0032:
            r11 = r1
            java.lang.String r1 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)     // Catch: all -> 0x00bd
            com.oplus.aiunit.vision.dmh r1 = new com.oplus.aiunit.vision.dmh     // Catch: all -> 0x00bd
            r5 = r1
            r6 = r4
            r5.<init>(r6, r7, r8, r10, r11)     // Catch: all -> 0x00bd
            int r13 = com.oplus.aiunit.vision.m6m.b()     // Catch: all -> 0x00bd
            com.oplus.aiunit.vision.yu2$h r2 = com.oplus.aiunit.vision.yu2.h.b     // Catch: all -> 0x00bd
            java.lang.String r3 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)     // Catch: all -> 0x00bd
            com.oplus.aiunit.vision.yu2$a r2 = new com.oplus.aiunit.vision.yu2$a     // Catch: all -> 0x00bd
            r3 = 15
            r2.<init>(r3)     // Catch: all -> 0x00bd
            com.oplus.aiunit.vision.tjd r16 = com.oplus.aiunit.vision.tjd.f10378a     // Catch: all -> 0x00bd
            com.oplus.aiunit.vision.rxi r3 = new com.oplus.aiunit.vision.rxi     // Catch: all -> 0x00bd
            r14 = 0
            r15 = 0
            r18 = 0
            r19 = 38
            r12 = r3
            r17 = r2
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)     // Catch: all -> 0x00bd
            boolean r2 = r0.b     // Catch: all -> 0x00bd
            if (r2 == 0) goto L_0x0097
            r2 = 0
            com.oplus.aiunit.vision.fue r2 = com.oplus.aiunit.vision.j45.c(r4, r2)     // Catch: all -> 0x00bd
            r4 = 0
            com.oplus.aiunit.vision.qlc r5 = com.oplus.aiunit.vision.fwb.i(r2, r4, r4)     // Catch: all -> 0x00bd
            r6 = 1
            if (r5 == 0) goto L_0x0084
            int r7 = r5.y()     // Catch: all -> 0x00bd
            if (r7 == 0) goto L_0x0080
            int r7 = r5.R()     // Catch: all -> 0x00bd
            if (r7 != 0) goto L_0x0084
        L_0x0080:
            com.oplus.aiunit.vision.qlc r5 = com.oplus.aiunit.vision.fwb.i(r2, r6, r4)     // Catch: all -> 0x00bd
        L_0x0084:
            boolean r2 = com.oplus.aiunit.vision.xlc.a(r5)     // Catch: all -> 0x00bd
            if (r2 == 0) goto L_0x0095
            com.oplus.aiunit.vision.amh r2 = new com.oplus.aiunit.vision.amh     // Catch: all -> 0x00bd
            r2.<init>(r1, r3)     // Catch: all -> 0x00bd
            com.oplus.aiunit.vision.iwh r4 = r0.d     // Catch: all -> 0x00bd
            r4.h(r2)     // Catch: all -> 0x00bd
            r4 = r6
        L_0x0095:
            if (r4 != 0) goto L_0x00b3
        L_0x0097:
            com.oplus.aiunit.vision.cy2 r2 = new com.oplus.aiunit.vision.cy2     // Catch: all -> 0x00bd
            r2.<init>()     // Catch: all -> 0x00bd
            java.lang.Object r4 = r0.e     // Catch: all -> 0x00bd
            monitor-enter(r4)     // Catch: all -> 0x00bd
            com.oplus.aiunit.vision.cy2 r5 = r0.f     // Catch: all -> 0x00ba
            if (r5 == 0) goto L_0x00a6
            r5.a()     // Catch: all -> 0x00ba
        L_0x00a6:
            r0.f = r2     // Catch: all -> 0x00ba
            com.oplus.aiunit.vision.iwh r5 = r0.d     // Catch: all -> 0x00ba
            com.oplus.aiunit.vision.bmh r6 = new com.oplus.aiunit.vision.bmh     // Catch: all -> 0x00ba
            r6.<init>(r1, r3, r2)     // Catch: all -> 0x00ba
            r5.h(r6)     // Catch: all -> 0x00ba
            monitor-exit(r4)     // Catch: all -> 0x00bd
        L_0x00b3:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00bd
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x00bd
            goto L_0x00c8
        L_0x00ba:
            r0 = move-exception
            monitor-exit(r4)     // Catch: all -> 0x00bd
            throw r0     // Catch: all -> 0x00bd
        L_0x00bd:
            r0 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
        L_0x00c8:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x00d5
            java.lang.String r1 = "PredecodeManager"
            java.lang.String r2 = "[postPredecode] "
            com.oplus.aiunit.vision.jq.a(r2, r0, r1, r0)
        L_0x00d5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cmh.c(com.oplus.aiunit.vision.vlh):void");
    }
}
