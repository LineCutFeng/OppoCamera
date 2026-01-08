package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.dmp.sdk.aiask.data.Reference;
import com.oplus.support.dmp.aiask.adapter.MoreTextViewHolder;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MainResultAdapter.kt */
/* loaded from: classes8.dex */
public final class o3c extends Lambda implements Function1<View, Unit> {
    final /* synthetic */ RecyclerView.ViewHolder $holder;
    final /* synthetic */ q3c this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o3c(q3c q3c, RecyclerView.ViewHolder viewHolder) {
        super(1);
        this.this$0 = q3c;
        this.$holder = viewHolder;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke(view);
        return Unit.INSTANCE;
    }

    public final void invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        q3c q3c = this.this$0;
        q3c.f8798a.B(new nw((Reference) CollectionsKt.first((List<? extends Object>) q3c.c), this.$holder instanceof MoreTextViewHolder));
    }
}
