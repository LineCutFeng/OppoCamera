package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneAdapter;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SidePaneAdapter.kt */
/* loaded from: classes5.dex */
public final class hlk extends Lambda implements Function0<Unit> {
    final /* synthetic */ RecyclerView.ItemAnimator $oldItemAnimator;
    final /* synthetic */ SidePaneAdapter<uln> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hlk(SidePaneAdapter<uln> sidePaneAdapter, RecyclerView.ItemAnimator itemAnimator) {
        super(0);
        this.this$0 = sidePaneAdapter;
        this.$oldItemAnimator = itemAnimator;
    }

    public static final void invoke$lambda$0(SidePaneAdapter sidePaneAdapter, RecyclerView.ItemAnimator itemAnimator) {
        Intrinsics.checkNotNullParameter(sidePaneAdapter, "this$0");
        MultiTypeListAdapter.S(sidePaneAdapter, null, true, 1);
        int i = SidePaneAdapter.T;
        RecyclerView recyclerView = sidePaneAdapter.e;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(itemAnimator);
        }
        sidePaneAdapter.S = false;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        SidePaneAdapter<uln> sidePaneAdapter = this.this$0;
        int i = SidePaneAdapter.T;
        RecyclerView recyclerView = sidePaneAdapter.e;
        if (recyclerView != null) {
            recyclerView.post(new g9n(1, sidePaneAdapter, this.$oldItemAnimator));
        }
    }
}
