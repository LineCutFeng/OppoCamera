package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEditVM.kt */
/* loaded from: classes10.dex */
public final class hdn extends Lambda implements Function0<Float> {
    final /* synthetic */ cdn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hdn(cdn cdn) {
        super(0);
        this.this$0 = cdn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        Float f;
        cdn cdn = this.this$0;
        List<Integer> list = cdn.U;
        xpa xpa = cdn.c;
        return Float.valueOf((xpa == null || (f = (Float) han.b(xpa, "PreviewVM/HdrSdrRatio")) == null) ? 1.0f : f.floatValue());
    }
}
