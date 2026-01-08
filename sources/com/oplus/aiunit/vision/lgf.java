package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class lgf extends Lambda implements Function2<COUISpringAnimation, Float, Unit> {
    final /* synthetic */ Function2<COUISpringAnimation, Float, Unit> $onUpdate;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation, ? super java.lang.Float, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lgf(Function2<? super COUISpringAnimation, ? super Float, Unit> function2) {
        super(2);
        this.$onUpdate = function2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(COUISpringAnimation cOUISpringAnimation, Float f) {
        invoke(cOUISpringAnimation, f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(COUISpringAnimation cOUISpringAnimation, float f) {
        Function2<COUISpringAnimation, Float, Unit> function2 = this.$onUpdate;
        if (function2 != null) {
            function2.invoke(cOUISpringAnimation, Float.valueOf(f));
        }
    }
}
