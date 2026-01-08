package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocationManager.kt */
/* loaded from: classes8.dex */
public final class tyb {

    /* renamed from: a  reason: collision with root package name */
    public static final tyb f10576a = new tyb();
    public static xyb b;
    public static volatile Locale c;

    public final wyb a() {
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Locale a2 = xxb.a(context);
        if (b == null || !Intrinsics.areEqual(a2, c)) {
            synchronized (this) {
                if (b == null || !Intrinsics.areEqual(a2, c)) {
                    c = a2;
                    Context context3 = zt4.f13129a;
                    if (context3 != null) {
                        context2 = context3;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    b = new xyb(context2);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        xyb xyb = b;
        Intrinsics.checkNotNull(xyb);
        return xyb;
    }

    public final eq4 b(double d, double d2, int i) {
        return a().b(d, d2, i);
    }
}
