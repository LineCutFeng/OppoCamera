package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionTabFragment;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionTabFragment.kt */
/* loaded from: classes8.dex */
public final class quj extends Lambda implements Function1<BaseFragment, Unit> {
    final /* synthetic */ SelectionTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public quj(SelectionTabFragment selectionTabFragment) {
        super(1);
        this.this$0 = selectionTabFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(BaseFragment baseFragment) {
        invoke(baseFragment);
        return Unit.INSTANCE;
    }

    public final void invoke(BaseFragment baseFragment) {
        Intrinsics.checkNotNullParameter(baseFragment, "it");
        baseFragment.setArguments(this.this$0.getArguments());
    }
}
