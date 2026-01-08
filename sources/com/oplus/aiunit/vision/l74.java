package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageActivity.kt */
/* loaded from: classes8.dex */
public final class l74 extends Lambda implements Function0<String> {
    final /* synthetic */ CollageViewModel.FragmentState $state;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l74(CollageViewModel.FragmentState fragmentState) {
        super(0);
        this.$state = fragmentState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateFragmentState] state = " + this.$state;
    }
}
