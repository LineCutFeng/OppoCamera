package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseAlbumSetFooterViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class hm1 extends Lambda implements Function0<String> {
    final /* synthetic */ fm1<BaseFooterAlbumSetViewModel<?>> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hm1(fm1<BaseFooterAlbumSetViewModel<?>> fm1) {
        super(0);
        this.this$0 = fm1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("removeAllItemDecorations, itemDecorationCount = ");
        COUIRecyclerView cOUIRecyclerView = this.this$0.n;
        sb.append(cOUIRecyclerView != null ? Integer.valueOf(cOUIRecyclerView.getItemDecorationCount()) : null);
        return sb.toString();
    }
}
