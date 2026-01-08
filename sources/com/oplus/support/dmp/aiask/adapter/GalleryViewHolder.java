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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/support/dmp/aiask/adapter/GalleryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "aiaskui_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class GalleryViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public final View f16036a;
    public final COUIRoundImageView b;
    public final TextView c;
    public final TextView d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryViewHolder(View view, AIAskViewModel aIAskViewModel) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aIAskViewModel, "viewModel");
        this.f16036a = view;
        View findViewById = view.findViewById(R$id.ai_ask_item_gallery_result_iv);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.b = (COUIRoundImageView) findViewById;
        View findViewById2 = view.findViewById(R$id.ai_ask_item_gallery_result_title);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.c = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R$id.ai_ask_item_gallery_result_desc);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.d = (TextView) findViewById3;
    }
}
