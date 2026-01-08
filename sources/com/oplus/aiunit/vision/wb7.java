package com.oplus.aiunit.vision;

import com.heytap.httpdns.env.ApiEnv;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HttpDnsConfig.kt */
/* loaded from: classes6.dex */
public final class wb7 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f11631a;
    public final boolean b;
    public final ApiEnv c;
    public final String d;

    public wb7(ApiEnv apiEnv, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(apiEnv, "apiEnv");
        Intrinsics.checkNotNullParameter(str, "region");
        this.c = apiEnv;
        this.d = str;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "Locale.getDefault()");
        if (str != null) {
            String upperCase = str.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase(locale)");
            this.f11631a = Intrinsics.areEqual(upperCase, "CN");
            if (apiEnv == ApiEnv.RELEASE) {
                z = true;
            } else {
                z = false;
            }
            this.b = z;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final ApiEnv a() {
        return this.c;
    }

    public final String b() {
        return this.d;
    }
}
