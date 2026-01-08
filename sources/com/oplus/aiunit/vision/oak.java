package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class oak extends Lambda implements Function1<ListViewModel<qlc, vbb>.a, Unit> {
    final /* synthetic */ ShareViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oak(ShareViewBinding shareViewBinding) {
        super(1);
        this.this$0 = shareViewBinding;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ListViewModel<qlc, vbb>.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(ListViewModel<qlc, vbb>.a aVar) {
        mj5 mj5;
        ShareGalleryAdapter.d dVar;
        fu1<qlc, vbb> fu1;
        fu1<qlc, vbb> fu12;
        vei vei;
        ShareGalleryAdapter.d dVar2;
        ShareViewBinding shareViewBinding = this.this$0;
        Intrinsics.checkNotNull(aVar);
        ShareGalleryAdapter shareGalleryAdapter = shareViewBinding.m;
        Integer valueOf = (shareGalleryAdapter == null || (dVar2 = shareGalleryAdapter.r) == null) ? null : Integer.valueOf(dVar2.f15469a);
        ShareInnerViewModel shareInnerViewModel = shareViewBinding.T;
        int i = 0;
        int totalSize = shareInnerViewModel != null ? shareInnerViewModel.getTotalSize() : 0;
        kg8.c("ShareViewBinding", 3, new dbk(totalSize, valueOf, aVar));
        boolean z = (totalSize == 0 || valueOf == null || valueOf.intValue() != totalSize) && mhc.e(aVar.b);
        ShareGalleryAdapter shareGalleryAdapter2 = shareViewBinding.m;
        if (!(shareGalleryAdapter2 == null || (dVar = shareGalleryAdapter2.r) == null)) {
            ShareInnerViewModel shareInnerViewModel2 = shareViewBinding.T;
            IntRange empty = (shareInnerViewModel2 == null || (fu12 = shareInnerViewModel2.v) == null || (vei = fu12.j) == null) ? IntRange.Companion.getEMPTY() : vei.e();
            ArrayList arrayList = new ArrayList();
            CollectionsKt.addAll(arrayList, aVar.f13734a);
            Unit unit = Unit.INSTANCE;
            ShareInnerViewModel shareInnerViewModel3 = shareViewBinding.T;
            if (!(shareInnerViewModel3 == null || (fu1 = shareInnerViewModel3.v) == null)) {
                i = fu1.n;
            }
            Intrinsics.checkNotNullParameter(empty, "activeRange");
            Intrinsics.checkNotNullParameter(arrayList, "activeData");
            dVar.f15469a = totalSize;
            dVar.b = empty;
            dVar.c = arrayList;
            dVar.d = i;
        }
        if (z) {
            ShareGalleryAdapter shareGalleryAdapter3 = shareViewBinding.m;
            if (shareGalleryAdapter3 != null) {
                shareGalleryAdapter3.notifyDataSetChanged();
                return;
            }
            return;
        }
        SectionDiffer<qlc> sectionDiffer = aVar.b;
        if (!(sectionDiffer == null || (mj5 = shareViewBinding.n) == null)) {
            sectionDiffer.b(mj5);
        }
        ShareGalleryAdapter shareGalleryAdapter4 = shareViewBinding.m;
        if (shareGalleryAdapter4 != null) {
            shareGalleryAdapter4.B();
        }
    }
}
