package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.dmp.sdk.aiask.data.CalendarReference;
import com.oplus.support.dmp.aiask.adapter.PanelResultAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PanelResultAdapter.kt */
/* loaded from: classes8.dex */
public final class lre extends Lambda implements Function1<View, Unit> {
    final /* synthetic */ CalendarReference $item;
    final /* synthetic */ PanelResultAdapter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lre(PanelResultAdapter panelResultAdapter, CalendarReference calendarReference) {
        super(1);
        this.this$0 = panelResultAdapter;
        this.$item = calendarReference;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke(view);
        return Unit.INSTANCE;
    }

    public final void invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        this.this$0.f.B(new nw(this.$item, false));
    }
}
