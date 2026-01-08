package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.ui.details.CollageDetailsMenuFragment;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.collagepage.viewmodel.details.bounds.CollageDetailsMenuBoundsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageDetailsMenuFragment.kt */
/* loaded from: classes8.dex */
public final class c84 extends Lambda implements Function0<Unit> {
    final /* synthetic */ CollageDetailsMenuFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c84(CollageDetailsMenuFragment collageDetailsMenuFragment) {
        super(0);
        this.this$0 = collageDetailsMenuFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        CollageDetailsMenuFragment collageDetailsMenuFragment = this.this$0;
        int i = CollageDetailsMenuFragment.f;
        CollageDetailsMenuBoundsViewModel collageDetailsMenuBoundsViewModel = (CollageDetailsMenuBoundsViewModel) ((CollageViewModel) collageDetailsMenuFragment.e.getValue()).m.getValue();
        collageDetailsMenuBoundsViewModel.e = collageDetailsMenuBoundsViewModel.d.getValue();
        CollageViewModel collageViewModel = (CollageViewModel) this.this$0.e.getValue();
        CollageViewModel.FragmentState fragmentState = CollageViewModel.FragmentState.COLLAGE_EDIT;
        collageViewModel.getClass();
        Intrinsics.checkNotNullParameter(fragmentState, "state");
        collageViewModel.v.setValue(fragmentState);
    }
}
