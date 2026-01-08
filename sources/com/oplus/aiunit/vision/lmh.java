package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreferenceViewTipFragment.kt */
/* loaded from: classes10.dex */
public final class lmh extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isTablet;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lmh(boolean z) {
        super(0);
        this.$isTablet = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "setPhotoText: isTablet = " + this.$isTablet;
    }
}
