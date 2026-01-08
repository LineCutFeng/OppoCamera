package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewMaskContract.kt */
/* loaded from: classes9.dex */
public final class guh extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isForce;
    final /* synthetic */ int $position;
    final /* synthetic */ boolean $shouldSkipAppear;
    final /* synthetic */ xth this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public guh(boolean z, xth xth, int i, boolean z2) {
        super(0);
        this.$isForce = z;
        this.this$0 = xth;
        this.$position = i;
        this.$shouldSkipAppear = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryAppearPreviewMask] isForce=" + this.$isForce + ", position=[" + this.this$0.j + " --> " + this.$position + "], shouldSkip=" + this.$shouldSkipAppear;
    }
}
