package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.gallery.explorepage.ExplorerTabFragment;
import com.oplus.gallery.explorepage.R$layout;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExplorerTabFragment.kt */
/* loaded from: classes8.dex */
public final class eg7 extends Lambda implements Function1<ViewGroup, View> {
    final /* synthetic */ ExplorerTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eg7(ExplorerTabFragment explorerTabFragment) {
        super(1);
        this.this$0 = explorerTabFragment;
    }

    public final View invoke(ViewGroup viewGroup) {
        View inflate = z63.a(viewGroup, "it").inflate(R$layout.explore_memories_album_set_item, viewGroup, false);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
        ExplorerTabFragment explorerTabFragment = this.this$0;
        int i = ExplorerTabFragment.q0;
        explorerTabFragment.E3(constraintLayout);
        bt7.a(null, constraintLayout, new COUIPressFeedbackHelper(constraintLayout, 0));
        return constraintLayout;
    }
}
