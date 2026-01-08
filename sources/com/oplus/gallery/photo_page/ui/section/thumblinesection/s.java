package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.j0;
import com.oplus.gallery.photo_page.widget.recyclerview.ThumbLineRecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class s implements j0.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoThumbLineSection f14553a;

    public s(PhotoThumbLineSection photoThumbLineSection) {
        this.f14553a = photoThumbLineSection;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.j0.b
    public final void b(int i) {
        ThumbLineRecyclerView thumbLineRecyclerView = this.f14553a.g;
        if (thumbLineRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
            thumbLineRecyclerView = null;
        }
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = thumbLineRecyclerView.findViewHolderForAdapterPosition(i);
        if (findViewHolderForAdapterPosition instanceof ThumbLineAdapter.BaseVH) {
            ThumbLineAdapter.BaseVH baseVH = (ThumbLineAdapter.BaseVH) findViewHolderForAdapterPosition;
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.j0.b
    public final void c(int i) {
        ThumbLineRecyclerView thumbLineRecyclerView = this.f14553a.g;
        ThumbLineAdapter.BaseVH baseVH = null;
        if (thumbLineRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
            thumbLineRecyclerView = null;
        }
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = thumbLineRecyclerView.findViewHolderForAdapterPosition(i);
        if (findViewHolderForAdapterPosition instanceof ThumbLineAdapter.BaseVH) {
            baseVH = (ThumbLineAdapter.BaseVH) findViewHolderForAdapterPosition;
        }
        if (baseVH != null) {
            baseVH.F(i);
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.j0.b
    public final void d(int i, b bVar) {
        ThumbLineRecyclerView thumbLineRecyclerView = this.f14553a.g;
        ThumbLineAdapter.BaseVH baseVH = null;
        if (thumbLineRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
            thumbLineRecyclerView = null;
        }
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = thumbLineRecyclerView.findViewHolderForAdapterPosition(i);
        if (findViewHolderForAdapterPosition instanceof ThumbLineAdapter.BaseVH) {
            baseVH = (ThumbLineAdapter.BaseVH) findViewHolderForAdapterPosition;
        }
        if (baseVH != null) {
            baseVH.D(i, bVar);
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.j0.b
    public final void e(int i) {
        ThumbLineRecyclerView thumbLineRecyclerView = this.f14553a.g;
        if (thumbLineRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvThumbLine");
            thumbLineRecyclerView = null;
        }
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = thumbLineRecyclerView.findViewHolderForAdapterPosition(i);
        if (findViewHolderForAdapterPosition instanceof ThumbLineAdapter.BaseVH) {
            ThumbLineAdapter.BaseVH baseVH = (ThumbLineAdapter.BaseVH) findViewHolderForAdapterPosition;
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.j0.b
    public final void a() {
    }
}
