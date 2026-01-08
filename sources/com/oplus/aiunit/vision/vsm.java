package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy.PresentationTransformStrategy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class vsm extends Lambda implements Function2<Float, Float, Unit> {
    final /* synthetic */ PresentationTransformStrategy $transformStrategy;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vsm(PresentationTransformStrategy presentationTransformStrategy) {
        super(2);
        this.$transformStrategy = presentationTransformStrategy;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
        invoke(f.floatValue(), f2.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f, float f2) {
        this.$transformStrategy.g(f, f2);
    }
}
