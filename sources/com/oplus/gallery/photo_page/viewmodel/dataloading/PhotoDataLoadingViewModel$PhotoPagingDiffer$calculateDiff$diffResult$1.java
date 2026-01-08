package com.oplus.gallery.photo_page.viewmodel.dataloading;

import androidx.recyclerview.widget.DiffUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoDataLoadingViewModel.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photo_page/viewmodel/dataloading/PhotoDataLoadingViewModel$PhotoPagingDiffer$calculateDiff$diffResult$1", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class PhotoDataLoadingViewModel$PhotoPagingDiffer$calculateDiff$diffResult$1 extends DiffUtil.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List<PhotoItemViewData> f14558a;
    public final /* synthetic */ List<PhotoItemViewData> b;

    public PhotoDataLoadingViewModel$PhotoPagingDiffer$calculateDiff$diffResult$1(List<PhotoItemViewData> list, List<PhotoItemViewData> list2) {
        this.f14558a = list;
        this.b = list2;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        return this.b.get(i2).h(this.f14558a.get(i));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return Intrinsics.areEqual(this.b.get(i2).c, this.f14558a.get(i).c);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.f14558a.size();
    }
}
