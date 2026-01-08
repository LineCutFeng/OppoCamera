package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCommonViewModel.kt */
/* loaded from: classes7.dex */
public final class edf extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ View $view;
    final /* synthetic */ fdf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public edf(View view, fdf fdf) {
        super(1);
        this.$view = view;
        this.this$0 = fdf;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        this.$view.setOnDragListener(null);
        this.this$0.f.setValue(Boolean.FALSE);
    }
}
