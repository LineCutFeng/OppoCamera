package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class rgf extends Lambda implements Function2<COUISpringAnimation, Float, Unit> {
    final /* synthetic */ Function2<COUISpringAnimation, Float, Unit> $cancelAnimationIfNeed;
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation, ? super java.lang.Float, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rgf(Function2<? super COUISpringAnimation, ? super Float, Unit> function2, PhotoContainerSection photoContainerSection) {
        super(2);
        this.$cancelAnimationIfNeed = function2;
        this.this$0 = photoContainerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(COUISpringAnimation cOUISpringAnimation, Float f) {
        invoke(cOUISpringAnimation, f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(COUISpringAnimation cOUISpringAnimation, float f) {
        PhotoMenuSection s0;
        this.$cancelAnimationIfNeed.invoke(cOUISpringAnimation, Float.valueOf(f));
        PhotoContainerSection photoContainerSection = this.this$0;
        if ((photoContainerSection.o || Intrinsics.areEqual(PhotoContainerSection.c0(photoContainerSection).S().U.getValue(), Boolean.TRUE)) && (s0 = this.this$0.s0()) != null) {
            s0.s0(null);
        }
    }
}
