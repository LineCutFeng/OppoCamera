package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class dr2 extends Lambda implements Function0<odj> {
    public static final dr2 INSTANCE = new dr2();

    public dr2() {
        super(0);
    }

    /* access modifiers changed from: private */
    public static final float invoke$lambda$0(Function1 function1, float f) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Number) function1.invoke(Float.valueOf(f))).floatValue();
    }

    /* access modifiers changed from: private */
    public static final float invoke$lambda$1(Function1 function1, float f) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Number) function1.invoke(Float.valueOf(f))).floatValue();
    }

    /* access modifiers changed from: private */
    public static final float invoke$lambda$2(Function1 function1, float f) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Number) function1.invoke(Float.valueOf(f))).floatValue();
    }

    @Override // kotlin.jvm.functions.Function0
    public final odj invoke() {
        d.b bVar = d.e;
        return new odj(new dhj(new Interpolator() { // from class: com.oplus.aiunit.vision.ar2
            {
                d.b bVar2 = d.e;
            }

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                return dr2.b(d.e, f);
            }
        }), new dhj(new Interpolator() { // from class: com.oplus.aiunit.vision.br2
            {
                d.b bVar2 = d.e;
            }

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                return dr2.c(d.e, f);
            }
        }), new dhj(new Interpolator() { // from class: com.oplus.aiunit.vision.cr2
            {
                d.b bVar2 = d.e;
            }

            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                return dr2.a(d.e, f);
            }
        }));
    }
}
