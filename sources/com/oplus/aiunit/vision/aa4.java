package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollageFloatActionBarViewBinder.kt */
@SourceDebugExtension({"SMAP\nCollageFloatActionBarViewBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageFloatActionBarViewBinder.kt\ncom/oplus/gallery/collagepage/ui/menu/CollageFloatActionBarViewBinder$bind$toolBarAnimation$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,373:1\n262#2,2:374\n*S KotlinDebug\n*F\n+ 1 CollageFloatActionBarViewBinder.kt\ncom/oplus/gallery/collagepage/ui/menu/CollageFloatActionBarViewBinder$bind$toolBarAnimation$1\n*L\n82#1:374,2\n*E\n"})
/* loaded from: classes8.dex */
public final class aa4 extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ View $actionBarContainer;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aa4(View view) {
        super(1);
        this.$actionBarContainer = view;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        View view = this.$actionBarContainer;
        Intrinsics.checkNotNullExpressionValue(view, "$actionBarContainer");
        int i = 0;
        if (!(f > 0.0f)) {
            i = 8;
        }
        view.setVisibility(i);
        float f2 = (1.0f * f) + 0.0f;
        this.$actionBarContainer.setScaleX(f2);
        this.$actionBarContainer.setScaleY(f2);
        this.$actionBarContainer.setAlpha(f2);
    }
}
