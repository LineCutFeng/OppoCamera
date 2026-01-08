package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.personpet.view.PersonPetAlbumSetHeaderView;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetGroupAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class gze extends Lambda implements Function1<ListViewModel<wmc, AlbumViewData>.a, Unit> {
    final /* synthetic */ PersonPetGroupAlbumSetViewModel $this_apply;
    final /* synthetic */ vye this$0;

    /* compiled from: PersonPetAlbumSetHeaderViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ ListViewModel<wmc, AlbumViewData>.a $activeDataInfo;
        final /* synthetic */ Ref.BooleanRef $needNotifyDataSetChanged;
        final /* synthetic */ vye this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vye vye, ListViewModel<wmc, AlbumViewData>.a aVar, Ref.BooleanRef booleanRef) {
            super(0);
            this.this$0 = vye;
            this.$activeDataInfo = aVar;
            this.$needNotifyDataSetChanged = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.s.R(ArraysKt.asList(this.$activeDataInfo.f13734a), mhc.e(this.$activeDataInfo.b));
            if (this.$needNotifyDataSetChanged.element) {
                this.this$0.s.notifyDataSetChanged();
                return;
            }
            SectionDiffer<wmc> sectionDiffer = this.$activeDataInfo.b;
            if (sectionDiffer != null) {
                sectionDiffer.b(this.this$0.t);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gze(vye vye, PersonPetGroupAlbumSetViewModel personPetGroupAlbumSetViewModel) {
        super(1);
        this.this$0 = vye;
        this.$this_apply = personPetGroupAlbumSetViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ListViewModel<wmc, AlbumViewData>.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(ListViewModel<wmc, AlbumViewData>.a aVar) {
        int i = this.this$0.s.f;
        int totalSize = this.$this_apply.getTotalSize();
        if (this.this$0.w || totalSize != 0 || i != 0) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            if (totalSize == 0 || i != totalSize || this.this$0.w) {
                vye vye = this.this$0;
                boolean z = false;
                vye.w = false;
                vye.s.T(totalSize);
                if (mhc.e(aVar.b)) {
                    booleanRef.element = true;
                }
                vye vye2 = this.this$0;
                vye2.getClass();
                if (totalSize <= 0) {
                    z = true;
                }
                PersonPetAlbumSetHeaderView personPetAlbumSetHeaderView = vye2.u;
                if (personPetAlbumSetHeaderView != null) {
                    personPetAlbumSetHeaderView.h(z);
                }
            }
            vye vye3 = this.this$0;
            vye3.z(new a(vye3, aVar, booleanRef));
        }
    }
}
