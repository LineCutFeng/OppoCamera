package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView;
import com.oplus.gallery.photoeditor.widget.c;
import com.oplus.gallery.photoeditor.widget.d;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class o12 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ el7 f7862a;
    public final /* synthetic */ BestTakeChoosePopView.ExpressionItemAdapter b;
    public final /* synthetic */ BestTakeChoosePopView c;
    public final /* synthetic */ int d;

    public /* synthetic */ o12(el7 el7, BestTakeChoosePopView.ExpressionItemAdapter expressionItemAdapter, BestTakeChoosePopView bestTakeChoosePopView, int i) {
        this.f7862a = el7;
        this.b = expressionItemAdapter;
        this.c = bestTakeChoosePopView;
        this.d = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        BestTakeChoosePopView.ExpressionItemAdapter expressionItemAdapter;
        el7 el7 = this.f7862a;
        Intrinsics.checkNotNullParameter(el7, "$item");
        BestTakeChoosePopView.ExpressionItemAdapter expressionItemAdapter2 = this.b;
        Intrinsics.checkNotNullParameter(expressionItemAdapter2, "this$0");
        BestTakeChoosePopView bestTakeChoosePopView = this.c;
        Intrinsics.checkNotNullParameter(bestTakeChoosePopView, "this$1");
        if (!e8k.h(200) && !el7.f3741a.c) {
            Iterator<T> it = expressionItemAdapter2.f15144a.iterator();
            while (true) {
                z = false;
                if (!it.hasNext()) {
                    break;
                }
                el7 el72 = (el7) it.next();
                el72.f3741a.c = false;
                el72.b = false;
                el72.d = false;
            }
            kg8.c("BestTakeChoosePopView", 3, new c(el7));
            gn7 gn7 = el7.f3741a;
            gn7.c = true;
            el7.b = true;
            el7.d = false;
            COUIRecyclerView cOUIRecyclerView = bestTakeChoosePopView.f15143a;
            if (cOUIRecyclerView != null && !cOUIRecyclerView.isComputingLayout()) {
                z = true;
            }
            if (z && (expressionItemAdapter = bestTakeChoosePopView.c) != null) {
                expressionItemAdapter.notifyDataSetChanged();
            }
            Function1<? super gn7, Unit> function1 = bestTakeChoosePopView.e;
            if (function1 != null) {
                function1.invoke(gn7);
            }
            ((e4) expressionItemAdapter2.b.getValue()).g = new d(bestTakeChoosePopView, this.d, el7);
        }
    }
}
