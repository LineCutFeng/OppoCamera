package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class sgf extends Lambda implements Function2<COUISpringAnimation, Float, Unit> {
    final /* synthetic */ e.b $decorationState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sgf(e.b bVar) {
        super(2);
        this.$decorationState = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(COUISpringAnimation cOUISpringAnimation, Float f) {
        invoke(cOUISpringAnimation, f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(COUISpringAnimation cOUISpringAnimation, float f) {
        Float f2 = this.$decorationState.d;
        if (f2 != null && f <= f2.floatValue() && cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
    }
}
