package com.oplus.aiunit.vision;

import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class cak extends Lambda implements Function2<Integer, Integer, Unit> {
    final /* synthetic */ ShareInnerViewModel $viewModel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cak(ShareInnerViewModel shareInnerViewModel) {
        super(2);
        this.$viewModel = shareInnerViewModel;
    }

    public final void invoke(int i, int i2) {
        this.$viewModel.setVisibleRange(i, i2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }
}
