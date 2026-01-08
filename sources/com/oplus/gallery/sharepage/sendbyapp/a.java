package com.oplus.gallery.sharepage.sendbyapp;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseResolverRecyclerAdapter.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ int $position;
    final /* synthetic */ BaseResolverRecyclerAdapter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(BaseResolverRecyclerAdapter baseResolverRecyclerAdapter, int i) {
        super(0);
        this.this$0 = baseResolverRecyclerAdapter;
        this.$position = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onBindViewHolder,itemCount = " + this.this$0.getItemCount() + ", position = " + this.$position;
    }
}
