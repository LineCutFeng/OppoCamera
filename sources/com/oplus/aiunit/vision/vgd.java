package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: NavigationBarController.kt */
/* loaded from: classes9.dex */
public final class vgd {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f11253a = LazyKt.lazy(b.INSTANCE);
    public static final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: NavigationBarController.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<aea> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final aea invoke() {
            Lazy lazy = vgd.f11253a;
            return new ugd();
        }
    }

    /* compiled from: NavigationBarController.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z;
            Integer a2;
            try {
                aea aea = (aea) vgd.b.getValue();
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                a2 = aea.a(context);
            } catch (Exception e) {
                kg8.o("NavigationBarController", "hasNavigationBar e = ", e);
            }
            if (a2 != null) {
                z = n4o.c(a2.intValue());
                return Boolean.valueOf(z);
            }
            z = false;
            return Boolean.valueOf(z);
        }
    }

    public static int a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            resources.getValue(identifier, typedValue, true);
        }
        if (typedValue.type != 5) {
            return 0;
        }
        int i = typedValue.data;
        DisplayMetrics a2 = md5.a(context);
        if (a2 == null) {
            a2 = context.getResources().getDisplayMetrics();
        }
        return TypedValue.complexToDimensionPixelSize(i, a2);
    }

    public static boolean b() {
        return ((Boolean) f11253a.getValue()).booleanValue();
    }
}
