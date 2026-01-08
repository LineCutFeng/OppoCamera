package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import androidx.recyclerview.widget.DiffUtil;
import com.oplus.aiunit.vision.fue;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SortPreviewAdapter.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/albumsetpage/selection/pictures/ui/SortPreviewAdapter$diffCallback$1", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SortPreviewAdapter$diffCallback$1 extends DiffUtil.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SortPreviewAdapter f13425a;

    public SortPreviewAdapter$diffCallback$1(SortPreviewAdapter sortPreviewAdapter) {
        this.f13425a = sortPreviewAdapter;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        SortPreviewAdapter sortPreviewAdapter = this.f13425a;
        ArrayList arrayList = sortPreviewAdapter.c;
        List<fue> list = sortPreviewAdapter.d;
        if (list == null) {
            list = arrayList;
        }
        return Intrinsics.areEqual(arrayList.get(i), list.get(i2));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        SortPreviewAdapter sortPreviewAdapter = this.f13425a;
        ArrayList arrayList = sortPreviewAdapter.c;
        List<fue> list = sortPreviewAdapter.d;
        if (list == null) {
            list = arrayList;
        }
        return Intrinsics.areEqual(arrayList.get(i), list.get(i2));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        SortPreviewAdapter sortPreviewAdapter = this.f13425a;
        List<fue> list = sortPreviewAdapter.d;
        if (list != null) {
            return list.size();
        }
        return sortPreviewAdapter.c.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.f13425a.c.size();
    }
}
