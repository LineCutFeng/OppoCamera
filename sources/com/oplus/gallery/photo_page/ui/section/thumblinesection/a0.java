package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineLayoutManager.kt */
/* loaded from: classes9.dex */
public final class a0 extends Lambda implements Function0<String> {
    final /* synthetic */ Pair<Integer, Integer> $layoutRange;
    final /* synthetic */ ThumbLineLayoutManager.a $postLayoutInfo;
    final /* synthetic */ RecyclerView.State $state;
    final /* synthetic */ ThumbLineLayoutManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Pair<Integer, Integer> pair, RecyclerView.State state, ThumbLineLayoutManager.a aVar, ThumbLineLayoutManager thumbLineLayoutManager) {
        super(0);
        this.$layoutRange = pair;
        this.$state = state;
        this.$postLayoutInfo = aVar;
        this.this$0 = thumbLineLayoutManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[layoutByAnchorPosition] range:");
        sb.append(this.$layoutRange);
        sb.append(" is invalid, ignore layout. preLayout:");
        RecyclerView.State state = this.$state;
        sb.append(state != null ? Boolean.valueOf(state.isPreLayout()) : null);
        sb.append(",postLayoutInfo:");
        sb.append(this.$postLayoutInfo);
        sb.append(", lastLayoutInfo:");
        sb.append(this.this$0.k.c);
        return sb.toString();
    }
}
