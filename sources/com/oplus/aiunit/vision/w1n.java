package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SimpleAnimaScene.kt */
/* loaded from: classes8.dex */
public final class w1n extends Lambda implements Function0<Unit> {
    final /* synthetic */ View $it;
    final /* synthetic */ Function1<Animator, Unit> $onCompleted;
    final /* synthetic */ y1n this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super android.animation.Animator, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w1n(View view, y1n y1n, Function1<? super Animator, Unit> function1) {
        super(0);
        this.$it = view;
        this.this$0 = y1n;
        this.$onCompleted = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$it.measure(View.MeasureSpec.makeMeasureSpec(this.$it.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        y1n y1n = this.this$0;
        y1n.o.add(y1n.d(12, this.$it));
        this.this$0.f(this.$onCompleted);
    }
}
