package com.oplus.aiunit.vision;

import com.oplus.gallery.sharepage.moreshare.EditItemFragment;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditItemFragment.kt */
/* loaded from: classes10.dex */
public final class n26 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ ShareInnerViewModel $vm;
    final /* synthetic */ EditItemFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n26(ShareInnerViewModel shareInnerViewModel, EditItemFragment editItemFragment) {
        super(1);
        this.$vm = shareInnerViewModel;
        this.this$0 = editItemFragment;
    }

    public final void invoke(int i) {
        mq.b("onViewCreated:delete：", i, "EditItemFragment", 3);
        ShareInnerViewModel shareInnerViewModel = this.$vm;
        shareInnerViewModel.e0.add(shareInnerViewModel.d0.get(i));
        this.$vm.d0.remove(i);
        EditItemFragment.G2(this.this$0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
