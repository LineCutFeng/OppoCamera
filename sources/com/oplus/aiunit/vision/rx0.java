package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import com.oplus.aiunit.vision.jca;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AnimationControl.kt */
/* loaded from: classes9.dex */
public final class rx0 extends Lambda implements Function1<hpm<?>, Unit> {
    final /* synthetic */ jca $interpolatorConfig;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rx0(jca jca) {
        super(1);
        this.$interpolatorConfig = jca;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(hpm<?> hpm) {
        invoke(hpm);
        return Unit.INSTANCE;
    }

    public final void invoke(hpm<?> hpm) {
        Intrinsics.checkNotNullParameter(hpm, "$this$applyAnimatorChange");
        Interpolator interpolator = ((jca.a) this.$interpolatorConfig).f5834a;
        hpm.getClass();
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        xan xan = hpm.h;
        xan.getClass();
        Intrinsics.checkNotNullParameter(interpolator, "<set-?>");
        xan.f5406a = interpolator;
        l38 l38 = hpm.i;
        l38.getClass();
        Intrinsics.checkNotNullParameter(interpolator, "<set-?>");
        l38.f5406a = interpolator;
        l38 l382 = hpm.j;
        l382.getClass();
        Intrinsics.checkNotNullParameter(interpolator, "<set-?>");
        l382.f5406a = interpolator;
    }
}
