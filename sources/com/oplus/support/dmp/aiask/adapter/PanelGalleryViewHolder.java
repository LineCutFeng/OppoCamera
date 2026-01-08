package com.oplus.support.dmp.aiask.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.oplus.support.dmp.aiask.R$id;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderFactory.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/support/dmp/aiask/adapter/PanelGalleryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "aiaskui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PanelGalleryViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public final View f16042a;
    public final COUIRoundImageView b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PanelGalleryViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.f16042a = view;
        View findViewById = view.findViewById(R$id.ai_ask_panel_item_grid_iv);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.b = (COUIRoundImageView) findViewById;
    }
}
