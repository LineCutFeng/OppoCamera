package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.view.View;
import com.oplus.gallery.photo_page.ui.section.brighten.BrightenCompareComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BrightenCompareComponent.kt */
/* loaded from: classes9.dex */
public final class id2 extends Lambda implements Function1<Animator, Unit> {
    final /* synthetic */ Function0<Unit> $onStart;
    final /* synthetic */ View $view;
    final /* synthetic */ BrightenCompareComponent this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public id2(Function0<Unit> function0, BrightenCompareComponent brightenCompareComponent, View view) {
        super(1);
        this.$onStart = function0;
        this.this$0 = brightenCompareComponent;
        this.$view = view;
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
        this.$onStart.invoke();
        this.this$0.j = false;
        this.$view.setAlpha(1.0f);
    }
}
