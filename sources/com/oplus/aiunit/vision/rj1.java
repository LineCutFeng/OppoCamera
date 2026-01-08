package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.graphics.Color;
import com.oplus.gallery.basebiz.transition.PhotoBackgroundDrawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransition.kt */
/* loaded from: classes8.dex */
public final class rj1 extends Lambda implements Function1<Animator, Unit> {
    final /* synthetic */ PhotoBackgroundDrawable $backgroundDrawable;
    final /* synthetic */ Color $endColor;
    final /* synthetic */ Function0<Unit> $onEnd;
    final /* synthetic */ pj1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rj1(pj1 pj1, PhotoBackgroundDrawable photoBackgroundDrawable, Color color, Function0<Unit> function0) {
        super(1);
        this.this$0 = pj1;
        this.$backgroundDrawable = photoBackgroundDrawable;
        this.$endColor = color;
        this.$onEnd = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Animator animator) {
        invoke(animator);
        return Unit.INSTANCE;
    }

    public final void invoke(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "it");
        if (this.this$0.d instanceof dri) {
            this.$backgroundDrawable.setForegroundAlpha(this.$endColor.alpha());
        }
        this.$onEnd.invoke();
    }
}
