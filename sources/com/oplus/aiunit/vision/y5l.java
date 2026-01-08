package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SsaQualityModelLoadingTemplate.kt */
/* loaded from: classes9.dex */
public final class y5l extends sxj {
    public final String s = "SsaQualityModelLoadingTemplate";
    public final String t = "SsaQualitySource";
    public final String u = "ssa_quality.model";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y5l(Context context, x5l x5l) {
        super(context, x5l);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(x5l, "modelConfig");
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
