package com.oplus.gallery.albumsetpage.personpet;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.aze;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rmn;
import com.oplus.aiunit.vision.vye;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/albumsetpage/personpet/PersonPetAlbumSetHeaderViewDataBinding$getAdapter$1", "Lcom/oplus/gallery/standard_lib/baselist/view/BaseListAdapter;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PersonPetAlbumSetHeaderViewDataBinding$getAdapter$1 extends BaseListAdapter<AlbumViewData> {
    public final /* synthetic */ vye B;

    /* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSelectionModeChanged.skip. isEditMode=false,isAnimating=true";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PersonPetAlbumSetHeaderViewDataBinding$getAdapter$1(vye vye, jlb jlb, aze aze) {
        super(jlb, aze);
        this.B = vye;
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter
    @SuppressLint({"NotifyDataSetChanged"})
    public final void V() {
        boolean z;
        boolean z2 = false;
        if (rmn.b(this.t)) {
            RecyclerView recyclerView = this.e;
            if (recyclerView == null || !(!recyclerView.isComputingLayout())) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                notifyItemRangeChanged(0, getItemCount());
                return;
            }
        }
        if (!this.h.c()) {
            RecyclerView recyclerView2 = this.e;
            if (recyclerView2 != null && recyclerView2.isAnimating()) {
                z2 = true;
            }
            if (z2) {
                kg8.c("BaseListAdapter", 3, a.INSTANCE);
            } else {
                U(null, new b(this));
            }
        }
    }

    /* renamed from: Y */
    public final void W(BaseListViewHolder<AlbumViewData> baseListViewHolder, int i, AlbumViewData albumViewData) {
        Bundle supportedAbilities;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "baseListViewHolder");
        if (!(this.B.n || albumViewData == null || (supportedAbilities = albumViewData.getSupportedAbilities()) == null)) {
            supportedAbilities.putBoolean("isSelected", this.w);
        }
        super.Q(baseListViewHolder, i, albumViewData);
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter, com.oplus.aiunit.vision.mma
    public final void m(int i) {
        if (this.t != i) {
            this.t = i;
            V();
        }
    }

    /* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<Integer, BaseListViewHolder<AlbumViewData>, Unit> {
        final /* synthetic */ PersonPetAlbumSetHeaderViewDataBinding$getAdapter$1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PersonPetAlbumSetHeaderViewDataBinding$getAdapter$1 personPetAlbumSetHeaderViewDataBinding$getAdapter$1) {
            super(2);
            this.this$0 = personPetAlbumSetHeaderViewDataBinding$getAdapter$1;
        }

        public final void invoke(int i, BaseListViewHolder<AlbumViewData> baseListViewHolder) {
            Intrinsics.checkNotNullParameter(baseListViewHolder, "baseListViewHolder");
            Object tag = baseListViewHolder.f15517a.getTag();
            this.this$0.W(baseListViewHolder, i, tag instanceof AlbumViewData ? (AlbumViewData) tag : null);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, BaseListViewHolder<AlbumViewData> baseListViewHolder) {
            invoke(num.intValue(), baseListViewHolder);
            return Unit.INSTANCE;
        }
    }
}
