package com.oplus.support.dmp.aiask.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.support.dmp.aiask.R$id;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderFactory.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/support/dmp/aiask/adapter/PanelMoreTextViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "aiaskui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PanelMoreTextViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public final View f16043a;
    public final TextView b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PanelMoreTextViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.f16043a = view;
        View findViewById = view.findViewById(R$id.ai_ask_panel_more_result_tv);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.b = (TextView) findViewById;
    }
}
