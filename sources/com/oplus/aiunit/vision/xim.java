package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.AbsListView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ToolbarHelper.kt */
/* loaded from: classes8.dex */
public final class xim extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ View $targetView;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xim(View view) {
        super(1);
        this.$targetView = view;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        View view = this.$targetView;
        if (view != null) {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), view.getPaddingBottom());
            if (view instanceof AbsListView) {
                ((AbsListView) view).setClipToPadding(false);
                view.scrollBy(0, -i);
            } else if (view instanceof RecyclerView) {
                ((RecyclerView) view).setClipToPadding(false);
                view.scrollBy(0, -i);
            }
        }
    }
}
