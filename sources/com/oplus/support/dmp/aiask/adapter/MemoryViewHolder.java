package com.oplus.support.dmp.aiask.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.oplus.support.dmp.aiask.R$id;
import com.oplus.support.dmp.aiask.viewmodel.AIAskViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderFactory.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/support/dmp/aiask/adapter/MemoryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "aiaskui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MemoryViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public final View f16038a;
    public final boolean b;
    public final COUIRoundImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryViewHolder(View view, AIAskViewModel aIAskViewModel, boolean z) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aIAskViewModel, "viewModel");
        this.f16038a = view;
        this.b = z;
        View findViewById = view.findViewById(R$id.ai_ask_item_memory_result_icon);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.c = (COUIRoundImageView) findViewById;
        View findViewById2 = view.findViewById(R$id.ai_ask_item_memory_result_one_tv);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.d = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R$id.ai_ask_item_memory_result_two_tv);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.e = (TextView) findViewById3;
        View findViewById4 = view.findViewById(R$id.ai_ask_item_memory_result_three_tv);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.f = (TextView) findViewById4;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0040, code lost:
        if (r0 != null) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x005c, code lost:
        if (r6 != null) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00ca, code lost:
        if (r0 != null) goto L_0x00ce;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void D(com.oplus.dmp.sdk.aiask.data.MemoryReference r13) {
        /*
        // Method dump skipped, instructions count: 305
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.support.dmp.aiask.adapter.MemoryViewHolder.D(com.oplus.dmp.sdk.aiask.data.MemoryReference):void");
    }
}
