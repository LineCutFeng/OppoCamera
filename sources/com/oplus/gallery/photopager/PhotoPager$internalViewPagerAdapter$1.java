package com.oplus.gallery.photopager;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.eqh;
import com.oplus.aiunit.vision.kxk;
import com.oplus.aiunit.vision.lxk;
import com.oplus.aiunit.vision.mxk;
import com.oplus.aiunit.vision.n85;
import com.oplus.aiunit.vision.oxk;
import com.oplus.aiunit.vision.qxk;
import com.oplus.aiunit.vision.zmg;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPager.kt */
@Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/photopager/PhotoPager$internalViewPagerAdapter$1", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/photopager/PhotoItemHolder;", "photopager_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes10.dex */
public final class PhotoPager$internalViewPagerAdapter$1 extends RecyclerView.Adapter<PhotoItemHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPager f15185a;

    public PhotoPager$internalViewPagerAdapter$1(PhotoPager photoPager) {
        this.f15185a = photoPager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        zmg adapter = this.f15185a.getAdapter();
        if (adapter != null) {
            return adapter.b();
        }
        return 0;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(PhotoItemHolder photoItemHolder, int i) {
        boolean z;
        PhotoItemHolder photoItemHolder2 = photoItemHolder;
        Intrinsics.checkNotNullParameter(photoItemHolder2, "holder");
        photoItemHolder2.b.setTranslationX(0.0f);
        photoItemHolder2.b.setTranslationY(0.0f);
        e slotScratch = this.f15185a.getSlotScratch();
        slotScratch.getClass();
        Intrinsics.checkNotNullParameter(photoItemHolder2, "holder");
        n85.b("SlotScratch", new mxk(photoItemHolder2));
        d dVar = photoItemHolder2.e;
        if (dVar == null || !Intrinsics.areEqual(dVar, slotScratch.g.get(Integer.valueOf(photoItemHolder2.getAdapterPosition())))) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            d dVar2 = photoItemHolder2.e;
            if (dVar2 != null) {
                n85.b("SlotScratch", new kxk(dVar2));
                dVar2.e.l();
            }
        } else {
            slotScratch.d("requestBindSlotHolder", photoItemHolder2);
            HashSet hashSet = slotScratch.f;
            hashSet.removeIf(new eqh(new qxk(photoItemHolder2, slotScratch), 2));
            hashSet.add(photoItemHolder2);
            slotScratch.c();
        }
        n85.b("PhotoPager", new b(i, photoItemHolder2));
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final PhotoItemHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "parent.context");
        PhotoItemHolder photoItemHolder = new PhotoItemHolder(context);
        n85.b("PhotoPager", c.INSTANCE);
        return photoItemHolder;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(PhotoItemHolder photoItemHolder) {
        PhotoItemHolder photoItemHolder2 = photoItemHolder;
        Intrinsics.checkNotNullParameter(photoItemHolder2, "holder");
        e slotScratch = this.f15185a.getSlotScratch();
        slotScratch.getClass();
        Intrinsics.checkNotNullParameter(photoItemHolder2, "holder");
        d dVar = photoItemHolder2.e;
        if (dVar != null) {
            if (n85.f7485a.c) {
                n85.b("SlotScratch", new lxk(dVar));
            }
            dVar.s = true;
            dVar.t = true;
            Function4<? super Integer, ? super d, ? super Boolean, ? super Boolean, Unit> function4 = slotScratch.d;
            if (function4 != null) {
                function4.invoke(Integer.valueOf(dVar.b), dVar, Boolean.valueOf(dVar.s), Boolean.valueOf(dVar.t));
            }
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(PhotoItemHolder photoItemHolder) {
        PhotoItemHolder photoItemHolder2 = photoItemHolder;
        Intrinsics.checkNotNullParameter(photoItemHolder2, "holder");
        e slotScratch = this.f15185a.getSlotScratch();
        slotScratch.getClass();
        Intrinsics.checkNotNullParameter(photoItemHolder2, "holder");
        d dVar = photoItemHolder2.e;
        if (dVar != null) {
            if (n85.f7485a.c) {
                n85.b("SlotScratch", new oxk(dVar));
            }
            dVar.s = false;
            Function4<? super Integer, ? super d, ? super Boolean, ? super Boolean, Unit> function4 = slotScratch.d;
            if (function4 != null) {
                function4.invoke(Integer.valueOf(dVar.b), dVar, Boolean.valueOf(dVar.s), Boolean.valueOf(dVar.t));
            }
        }
    }
}
