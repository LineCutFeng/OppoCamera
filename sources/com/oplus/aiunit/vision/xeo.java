package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.olc.OlcManager;
import com.customer.feedback.sdk.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;

/* loaded from: classes4.dex */
public final class xeo {
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0056  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean a() {
        /*
            java.lang.String r0 = "LogKitUtil"
            r1 = 0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x002b
            int r2 = com.oplus.os.OplusBuild.VERSION.SDK_VERSION     // Catch: all -> 0x002b
            r3 = 33
            if (r2 >= r3) goto L_0x0011
            java.lang.String r2 = "canSendToLogKit: isBelow 14.1"
            com.customer.feedback.sdk.util.LogUtil.d(r0, r2)     // Catch: all -> 0x002b
            return r1
        L_0x0011:
            boolean r2 = com.oplus.aiunit.vision.seo.h()     // Catch: all -> 0x002b
            if (r2 == 0) goto L_0x001d
            java.lang.String r2 = "canSendToLogKit: isExpVersion"
            com.customer.feedback.sdk.util.LogUtil.d(r0, r2)     // Catch: all -> 0x002b
            return r1
        L_0x001d:
            boolean r2 = com.customer.feedback.sdk.feedbacka.c     // Catch: all -> 0x002b
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0026
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r3)     // Catch: all -> 0x0026
            goto L_0x003a
        L_0x0026:
            r3 = move-exception
            r5 = r3
            r3 = r2
            r2 = r5
            goto L_0x002d
        L_0x002b:
            r2 = move-exception
            r3 = r1
        L_0x002d:
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)
            r5 = r3
            r3 = r2
            r2 = r5
        L_0x003a:
            java.lang.Throwable r3 = kotlin.Result.m102exceptionOrNullimpl(r3)
            if (r3 == 0) goto L_0x0056
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "sendEvent error:"
            r2.<init>(r4)
            java.lang.String r3 = r3.getMessage()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.customer.feedback.sdk.util.LogUtil.e(r0, r2)
            goto L_0x0057
        L_0x0056:
            r1 = r2
        L_0x0057:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "canSendToLogKit: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            com.customer.feedback.sdk.util.LogUtil.d(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xeo.a():boolean");
    }

    @JvmStatic
    public static final void b(Bundle bundle) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            int sendEvent = OlcManager.sendEvent(bundle);
            LogUtil.d("LogKitUtil", "sendEvent result:" + sendEvent);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            LogUtil.e("LogKitUtil", "sendEvent error:" + r3.getMessage());
        }
    }
}
