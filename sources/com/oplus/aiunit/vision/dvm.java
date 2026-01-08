package com.oplus.aiunit.vision;

import android.os.Build;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransitionHelper.kt */
/* loaded from: classes8.dex */
public final class dvm {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f3441a = LazyKt.lazy(c.INSTANCE);
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);
    public static final Lazy c = LazyKt.lazy(a.INSTANCE);

    /* compiled from: TransitionHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_product_light", false, 6));
        }
    }

    /* compiled from: TransitionHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_pre_transition_disabled", false, 6));
        }
    }

    /* compiled from: TransitionHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_support_transition_render_anim", false, 6));
        }
    }

    public static boolean a() {
        boolean z;
        if (!((Boolean) f3441a.getValue()).booleanValue()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 35) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !((Boolean) c.getValue()).booleanValue() || ((Boolean) b.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }
}
