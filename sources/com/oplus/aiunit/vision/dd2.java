package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.animation.OplusAsyncAnimatorUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: BrightenCompareComponent.kt */
/* loaded from: classes9.dex */
public final class dd2 extends Lambda implements Function2<Float, Float, Unit> {
    final /* synthetic */ View $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dd2(View view) {
        super(2);
        this.$it = view;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
        invoke(f.floatValue(), f2.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f, float f2) {
        OplusAsyncAnimatorUtils.setAlpha(this.$it, f);
    }
}
