package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.gallery.basebiz.R$dimen;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MyAlbumsViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class agd extends Lambda implements Function0<Integer> {
    final /* synthetic */ COUIRecyclerView $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public agd(COUIRecyclerView cOUIRecyclerView) {
        super(0);
        this.$this_apply = cOUIRecyclerView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(this.$this_apply.getContext().getResources().getDimensionPixelSize(R$dimen.base_album_set_item_edge_margin));
    }
}
