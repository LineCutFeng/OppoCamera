package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VisibleAreaCalculator.kt */
/* loaded from: classes10.dex */
public final class knn extends Lambda implements Function0<Unit> {
    final /* synthetic */ View $target;
    final /* synthetic */ mnn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public knn(mnn mnn, View view) {
        super(0);
        this.this$0 = mnn;
        this.$target = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.c.set(0, 0, Math.abs((int) (this.$target.getScaleX() * ((float) this.$target.getWidth()))), Math.abs((int) (this.$target.getScaleY() * ((float) this.$target.getHeight()))));
    }
}
