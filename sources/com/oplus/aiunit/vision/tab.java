package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IqaQualityModelConfig.kt */
/* loaded from: classes9.dex */
public final class tab extends rxj {
    public final String k = "iqa_quality_component_default_version";
    public final String l = "iqa_quality.model";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tab(Context context) {
        super(context, "QualitySource");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.rxj
    public final String r() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.rxj
    public final String s() {
        return this.l;
    }
}
