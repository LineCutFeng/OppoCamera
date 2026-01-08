package com.oplus.gallery.photopagerindicator;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.n85;
import com.oplus.gallery.photopagerindicator.PhotoPagerIndicator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPagerIndicator.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photopagerindicator/PhotoPagerIndicator$ScrollHelper$indicatorScrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "photopager_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes10.dex */
public final class PhotoPagerIndicator$ScrollHelper$indicatorScrollListener$1 extends RecyclerView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LinearSnapHelper f15231a;
    public final /* synthetic */ PhotoPagerIndicator.a b;

    public PhotoPagerIndicator$ScrollHelper$indicatorScrollListener$1(LinearSnapHelper linearSnapHelper, PhotoPagerIndicator.a aVar) {
        this.f15231a = linearSnapHelper;
        this.b = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        PhotoPagerIndicator.b bVar;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        PhotoPagerIndicator.a aVar = this.b;
        if (i == 0) {
            bVar = PhotoPagerIndicator.b.SCROLL_FROM_NONE;
        } else if (i != 1) {
            bVar = aVar.b;
        } else {
            bVar = PhotoPagerIndicator.b.SCROLL_FROM_INDICATOR;
        }
        aVar.b = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        int i3;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        View findSnapView = this.f15231a.findSnapView(recyclerView.getLayoutManager());
        RecyclerView.LayoutParams layoutParams2 = null;
        if (findSnapView != null) {
            layoutParams = findSnapView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof RecyclerView.LayoutParams) {
            layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
        }
        if (layoutParams2 != null) {
            i3 = layoutParams2.getViewAdapterPosition();
        } else {
            i3 = 0;
        }
        PhotoPagerIndicator.a aVar = this.b;
        if (aVar.f15232a.b(i3) && aVar.b != PhotoPagerIndicator.b.SCROLL_FROM_PAGER) {
            aVar.f15232a.a(i3);
        }
        StringBuilder a2 = be8.a("[onScrolled] position: ", i3, ", scrollSourceState: ");
        a2.append(aVar.b);
        n85.a("PhotoPagerIndicator", a2.toString());
    }
}
