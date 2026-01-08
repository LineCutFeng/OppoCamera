package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.standard_lib.ui.toolbar.behavior.HeaderTipScrollBehavior;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeaderTipScrollBehavior.kt */
/* loaded from: classes10.dex */
public final class yu9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ View $currentTipView;
    final /* synthetic */ View $newTipView;
    final /* synthetic */ Function0<Unit> $onEndCallBack;
    final /* synthetic */ HeaderTipScrollBehavior this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yu9(HeaderTipScrollBehavior headerTipScrollBehavior, View view, View view2, Function0<Unit> function0) {
        super(0);
        this.this$0 = headerTipScrollBehavior;
        this.$currentTipView = view;
        this.$newTipView = view2;
        this.$onEndCallBack = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        HeaderTipScrollBehavior.c(this.this$0, this.$currentTipView, this.$newTipView);
        Function0<Unit> function0 = this.$onEndCallBack;
        if (function0 == null) {
            return null;
        }
        function0.invoke();
        return Unit.INSTANCE;
    }
}
