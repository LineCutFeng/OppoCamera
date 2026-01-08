package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: BrightenCompareComponent.kt */
/* loaded from: classes9.dex */
public final class ed2 extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ View $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ed2(View view) {
        super(1);
        this.$it = view;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        this.$it.setAlpha(f);
    }
}
