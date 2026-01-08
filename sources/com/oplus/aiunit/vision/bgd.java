package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.recyclerview.widget.COUIRecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MyAlbumsViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class bgd extends Lambda implements Function0<Integer> {
    final /* synthetic */ COUIRecyclerView $this_apply;
    final /* synthetic */ xfd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bgd(xfd xfd, COUIRecyclerView cOUIRecyclerView) {
        super(0);
        this.this$0 = xfd;
        this.$this_apply = cOUIRecyclerView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        Context context = this.$this_apply.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return Integer.valueOf(this.this$0.d.invoke().e(context));
    }
}
