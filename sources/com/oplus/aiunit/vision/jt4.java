package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContentPoseExt.kt */
/* loaded from: classes8.dex */
public final class jt4 extends Lambda implements Function0<String> {
    final /* synthetic */ int $roundedLeftWidth;
    final /* synthetic */ int $roundedRightWidth;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jt4(int i, int i2) {
        super(0);
        this.$roundedLeftWidth = i;
        this.$roundedRightWidth = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cfi.a("[ContentPose.width] the content pose isn't orthogonal any more, the width of left border is ", this.$roundedLeftWidth, ", but the width of right border is ", this.$roundedRightWidth);
    }
}
