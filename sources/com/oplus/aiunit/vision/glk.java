package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SidePaneAdapter.kt */
/* loaded from: classes5.dex */
public final class glk extends Lambda implements Function0<String> {
    final /* synthetic */ SidePaneAdapter<uln> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public glk(SidePaneAdapter<uln> sidePaneAdapter) {
        super(0);
        this.this$0 = sidePaneAdapter;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("startFoldOrExpandAnimation recyclerView?.isAnimating=");
        SidePaneAdapter<uln> sidePaneAdapter = this.this$0;
        int i = SidePaneAdapter.T;
        RecyclerView recyclerView = sidePaneAdapter.e;
        sb.append(recyclerView != null ? Boolean.valueOf(recyclerView.isAnimating()) : null);
        return sb.toString();
    }
}
