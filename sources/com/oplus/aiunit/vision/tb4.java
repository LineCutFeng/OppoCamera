package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.ui.CollageMenuFragment;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageMenuFragment.kt */
/* loaded from: classes8.dex */
public final class tb4 extends Lambda implements Function0<Unit> {
    final /* synthetic */ CollageMenuFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tb4(CollageMenuFragment collageMenuFragment) {
        super(0);
        this.this$0 = collageMenuFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        CollageMenuFragment collageMenuFragment = this.this$0;
        int i = CollageMenuFragment.f;
        CollageViewModel S1 = collageMenuFragment.S1();
        CollageViewModel.FragmentState fragmentState = CollageViewModel.FragmentState.DETAILS_MENU;
        S1.getClass();
        Intrinsics.checkNotNullParameter(fragmentState, "state");
        S1.v.setValue(fragmentState);
    }
}
