package com.oplus.gallery.photoeditor.widget;

import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.el7;
import com.oplus.aiunit.vision.gn7;
import com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: BestTakeChoosePopView.kt */
/* loaded from: classes10.dex */
public final class d extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ el7 $item;
    final /* synthetic */ int $position;
    final /* synthetic */ BestTakeChoosePopView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(BestTakeChoosePopView bestTakeChoosePopView, int i, el7 el7) {
        super(1);
        this.this$0 = bestTakeChoosePopView;
        this.$position = i;
        this.$item = el7;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        BestTakeChoosePopView.ExpressionItemAdapter expressionItemAdapter;
        if (z) {
            COUIRecyclerView cOUIRecyclerView = this.this$0.f15143a;
            if ((cOUIRecyclerView != null && !cOUIRecyclerView.isComputingLayout()) && (expressionItemAdapter = this.this$0.c) != null) {
                expressionItemAdapter.notifyItemChanged(this.$position);
            }
        }
        Function1<? super gn7, Unit> function1 = this.this$0.g;
        if (function1 != null) {
            function1.invoke(this.$item.f3741a);
        }
        d3c.a(new StringBuilder("setOnProgressFinishedListener position: "), this.$position, "BestTakeChoosePopView", null);
    }
}
