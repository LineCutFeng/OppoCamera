package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageFloatActionBarViewModel.kt */
/* loaded from: classes8.dex */
public final class la4 extends Lambda implements Function0<String> {
    final /* synthetic */ CollageViewModel.FragmentState $fragmentState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public la4(CollageViewModel.FragmentState fragmentState) {
        super(0);
        this.$fragmentState = fragmentState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[supportFloatActionBar] not support for fragmentState: " + this.$fragmentState;
    }
}
