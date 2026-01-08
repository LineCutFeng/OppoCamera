package com.oplus.aiunit.vision;

import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class lak extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ ShareInnerViewModel $this_apply;
    final /* synthetic */ ShareViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lak(ShareInnerViewModel shareInnerViewModel, ShareViewBinding shareViewBinding) {
        super(1);
        this.$this_apply = shareInnerViewModel;
        this.this$0 = shareViewBinding;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        kg8.b("ShareViewBinding", 3, "focusIndex: " + num);
        ShareInnerViewModel shareInnerViewModel = this.$this_apply;
        Intrinsics.checkNotNull(num);
        shareInnerViewModel.setVisibleRange(num.intValue(), num.intValue());
        ShareViewBinding shareViewBinding = this.this$0;
        int intValue = num.intValue();
        ShareGalleryRecyclerView shareGalleryRecyclerView = shareViewBinding.l;
        if (shareGalleryRecyclerView != null) {
            if (shareGalleryRecyclerView.getChildCount() != 0) {
                kg8.b("ShareViewBinding", 3, "snapItemToCenter: directly");
                shareGalleryRecyclerView.e.b(intValue, false);
                shareGalleryRecyclerView.setVisibility(0);
                return;
            }
            kg8.b("ShareViewBinding", 3, "snapItemToCenter: addOnLayoutChangeListener");
            shareGalleryRecyclerView.addOnLayoutChangeListener(new gbk(intValue, shareViewBinding, shareGalleryRecyclerView));
        }
    }
}
