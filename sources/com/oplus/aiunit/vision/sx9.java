package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.http.detector.NetworkDetectorManager;
import com.heytap.okhttp.extension.HeyConfig;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: HeyCenterHelper.kt */
/* loaded from: classes6.dex */
public final class sx9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HeyConfig f10125a;
    public final /* synthetic */ qx9 b;
    public final /* synthetic */ iha c;
    public final /* synthetic */ j0c d;

    public sx9(HeyConfig heyConfig, qx9 qx9, kha kha, j0c j0c) {
        this.f10125a = heyConfig;
        this.b = qx9;
        this.c = kha;
        this.d = j0c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qx9 qx9 = this.b;
        HeyConfig heyConfig = this.f10125a;
        CloudConfigCtrl a2 = uu7.a(qx9, heyConfig);
        if (heyConfig.iPv6Config.a()) {
            Intrinsics.checkNotNull(a2);
            String str = heyConfig.cloudProductId;
            Intrinsics.checkNotNullExpressionValue(str, "cloudProductId");
            this.c.b(a2, qx9, str);
        }
        if (heyConfig.appTraceConfig.a()) {
            Lazy lazy = vkm.f11311a;
            String str2 = heyConfig.cloudProductId;
            Intrinsics.checkNotNullExpressionValue(str2, "cloudProductId");
            wkm a3 = vkm.a(str2, this.d);
            Intrinsics.checkNotNull(a2);
            a3.c(a2);
        }
        Boolean bool = heyConfig.enableNetDetect;
        Intrinsics.checkNotNullExpressionValue(bool, "enableNetDetect");
        if (bool.booleanValue()) {
            try {
                Lazy lazy2 = l0a.f6568a;
                Context context = heyConfig.context;
                String str3 = heyConfig.cloudProductId;
                Intrinsics.checkNotNullExpressionValue(str3, "cloudProductId");
                Intrinsics.checkNotNull(a2);
                qx9.d(NetworkDetectorManager.class, l0a.b(context, str3, a2));
                ig5 ig5 = heyConfig.detectListener;
                if (ig5 != null) {
                    qx9.d(ig5.class, ig5);
                }
            } catch (Throwable unused) {
            }
        }
        String str4 = heyConfig.cloudProductId;
        Intrinsics.checkNotNullExpressionValue(str4, "cloudProductId");
        if (!StringsKt.isBlank(str4)) {
            Lazy lazy3 = x4j.f11968a;
            String str5 = heyConfig.cloudProductId;
            Intrinsics.checkNotNullExpressionValue(str5, "cloudProductId");
            w4j a4 = x4j.a(str5);
            qx9.d(w4j.class, a4);
            Intrinsics.checkNotNull(a2);
            a4.a(a2);
        }
        String str6 = heyConfig.cloudProductId;
        Intrinsics.checkNotNullExpressionValue(str6, "cloudProductId");
        if (!StringsKt.isBlank(str6)) {
            Lazy lazy4 = hg9.f5053a;
            String str7 = heyConfig.cloudProductId;
            Intrinsics.checkNotNullExpressionValue(str7, "cloudProductId");
            gg9 a5 = hg9.a(str7);
            Intrinsics.checkNotNull(a2);
            a5.a(a2, qx9);
        }
        Boolean bool2 = heyConfig.enableCollector;
        Intrinsics.checkNotNullExpressionValue(bool2, "enableCollector");
        if (bool2.booleanValue()) {
            pmm pmm = pmm.c;
            Context context2 = heyConfig.context;
            pmm.getClass();
            pmm.a((long) 20214, context2);
        }
    }
}
