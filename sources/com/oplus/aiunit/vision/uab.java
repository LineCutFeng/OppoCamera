package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IqaQualityModelLoadingTemplate.kt */
/* loaded from: classes9.dex */
public final class uab extends sxj {
    public final String s = "IqaQualityModelLoadingTemplate";
    public final String t = "QualitySource";
    public final String u = "iqa_quality.model";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uab(Context context, tab tab) {
        super(context, tab);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tab, "modelConfig");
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
