package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlurViewHelper.kt */
/* loaded from: classes8.dex */
public final class z82 extends Lambda implements Function0<String> {
    final /* synthetic */ int $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z82(int i) {
        super(0);
        this.$width = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isViewInLeftHalfOrCenterScreen : widthPixels : " + this.$width;
    }
}
