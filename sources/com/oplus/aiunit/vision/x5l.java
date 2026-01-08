package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SsaQualityModelConfig.kt */
/* loaded from: classes9.dex */
public final class x5l extends rxj {
    public final String k = "ssa_quality_component_default_version";
    public final String l = "ssa_quality.model";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x5l(Context context) {
        super(context, "SsaQualitySource");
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
