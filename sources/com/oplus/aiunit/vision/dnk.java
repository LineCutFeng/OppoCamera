package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SimilarFeatureModelLoadingTemplate.kt */
/* loaded from: classes9.dex */
public final class dnk extends sxj {
    public final String s = "SimilarFeatureModelLoadingTemplate";
    public final String t = "SimilarFeatureSource";
    public final String u = "similar_feature.model";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dnk(Context context, cnk cnk) {
        super(context, cnk);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cnk, "modelConfig");
    }

    @Override // com.oplus.aiunit.vision.rn
    public final String c() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.b3d
    public final String m() {
        return this.t;
    }

    @Override // com.oplus.aiunit.vision.sxj
    public final String t() {
        return this.u;
    }
}
