package com.oplus.aiunit.vision;

import com.oplus.gallery.sharepage.sendbyapp.ResolverRecyclerAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ResolverRecyclerAdapter.kt */
/* loaded from: classes10.dex */
public final class wwi extends Lambda implements Function0<String> {
    final /* synthetic */ int $position;
    final /* synthetic */ ResolverRecyclerAdapter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wwi(int i, ResolverRecyclerAdapter resolverRecyclerAdapter) {
        super(0);
        this.$position = i;
        this.this$0 = resolverRecyclerAdapter;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "handleShareAction: position = " + this.$position + ", riList.size=" + this.this$0.getItemCount();
    }
}
