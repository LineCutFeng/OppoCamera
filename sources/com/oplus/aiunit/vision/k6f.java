package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoAlphaSpringAnimation.kt */
/* loaded from: classes9.dex */
public abstract class k6f {

    /* renamed from: a */
    public final View f6176a;

    public k6f(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f6176a = view;
    }

    public static /* synthetic */ void c(k6f k6f, float f, float f2, nzg nzg, Function1 function1, iqg iqg, int i) {
        nzg nzg2;
        Function1 function12;
        iqg iqg2;
        if ((i & 4) != 0) {
            nzg2 = null;
        } else {
            nzg2 = nzg;
        }
        if ((i & 8) != 0) {
            function12 = null;
        } else {
            function12 = function1;
        }
        if ((i & 16) != 0) {
            iqg2 = null;
        } else {
            iqg2 = iqg;
        }
        k6f.b(f, f2, nzg2, function12, iqg2);
    }

    public static /* synthetic */ void h(k6f k6f, float f, float f2, Function0 function0, Function1 function1, Function2 function2, float f3, int i) {
        Function0 function02;
        Function1 function12;
        Function2 function22;
        float f4;
        if ((i & 4) != 0) {
            function02 = null;
        } else {
            function02 = function0;
        }
        if ((i & 8) != 0) {
            function12 = null;
        } else {
            function12 = function1;
        }
        if ((i & 16) != 0) {
            function22 = null;
        } else {
            function22 = function2;
        }
        if ((i & 32) != 0) {
            f4 = 1.0f;
        } else {
            f4 = f3;
        }
        k6f.g(f, f2, f4, function02, function12, function22);
    }

    public abstract void a();

    public abstract void b(float f, float f2, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, Function2<? super COUISpringAnimation, ? super Float, Unit> function2);

    public abstract boolean d();

    public abstract boolean e();

    public abstract boolean f();

    public abstract void g(float f, float f2, float f3, Function0 function0, Function1 function1, Function2 function2);
}
