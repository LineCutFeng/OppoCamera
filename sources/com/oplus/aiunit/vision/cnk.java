package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SimilarFeatureModelConfig.kt */
/* loaded from: classes9.dex */
public final class cnk extends rxj {
    public final String k = "similar_feature_component_default_version";
    public final String l = "similar_feature.model";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cnk(Context context) {
        super(context, "SimilarFeatureSource");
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
