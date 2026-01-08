package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: FaceClusterUtil.kt */
/* loaded from: classes9.dex */
public final class en7 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $calculateOverlapArea;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public en7(Ref.IntRef intRef) {
        super(0);
        this.$calculateOverlapArea = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "compareList, updateCvFaceCluster calculateOverlapArea:" + this.$calculateOverlapArea.element;
    }
}
