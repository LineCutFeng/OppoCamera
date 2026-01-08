package com.oplus.gallery.photo_page.ui.section.intelliRecommend;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.FuncAdapter;

/* compiled from: FuncAdapter.kt */
/* loaded from: classes9.dex */
public final class b extends ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FuncAdapter.FuncViewHolder f14402a;

    public b(FuncAdapter.FuncViewHolder funcViewHolder) {
        this.f14402a = funcViewHolder;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        if (view != null) {
            float dimension = this.f14402a.itemView.getContext().getResources().getDimension(R$dimen.photopage_intelli_func_radius);
            if (outline != null) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), dimension);
            }
        }
    }
}
