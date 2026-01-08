package com.oplus.aiunit.vision;

import android.animation.ArgbEvaluator;
import android.content.Context;
import com.oplus.gallery.foundation.ui.R$color;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BasicTintAnimationElement.kt */
/* loaded from: classes9.dex */
public class bz1 extends dk5 {
    public static final Lazy<Integer> h = LazyKt.lazy(c.INSTANCE);
    public static final Lazy<Integer> i = LazyKt.lazy(a.INSTANCE);
    public static final Lazy<Integer> j = LazyKt.lazy(b.INSTANCE);
    public static final ArgbEvaluator k = new ArgbEvaluator();
    public final int f = h.getValue().intValue();
    public final int g = i.getValue().intValue();

    /* compiled from: BasicTintAnimationElement.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getColor(R$color.tint_color_85_black));
        }
    }

    /* compiled from: BasicTintAnimationElement.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getColor(R$color.tint_color_black));
        }
    }

    /* compiled from: BasicTintAnimationElement.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getColor(R$color.tint_color_white));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bz1(gja<Boolean> gja) {
        super(gja);
        Intrinsics.checkNotNullParameter(gja, "changer");
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final void d(float f) {
        boolean z;
        if (!c()) {
            boolean z2 = true;
            if (f == 1.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (f != 0.0f) {
                    z2 = false;
                }
                if (!z2) {
                    return;
                }
            }
        }
        Object evaluate = k.evaluate(f, Integer.valueOf(i()), Integer.valueOf(h()));
        Intrinsics.checkNotNull(evaluate, "null cannot be cast to non-null type kotlin.Int");
        j(((Integer) evaluate).intValue());
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final void e(float f) {
        boolean z;
        if (!c()) {
            boolean z2 = true;
            if (f == 1.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (f != 0.0f) {
                    z2 = false;
                }
                if (!z2) {
                    return;
                }
            }
        }
        Object evaluate = k.evaluate(f, Integer.valueOf(h()), Integer.valueOf(i()));
        Intrinsics.checkNotNull(evaluate, "null cannot be cast to non-null type kotlin.Int");
        k(((Integer) evaluate).intValue());
    }

    public int h() {
        return this.g;
    }

    public int i() {
        return this.f;
    }

    public void j(int i2) {
        throw null;
    }

    public void k(int i2) {
        throw null;
    }
}
