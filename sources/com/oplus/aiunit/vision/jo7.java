package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.m2d;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaceModelLoadingTemplate.kt */
/* loaded from: classes9.dex */
public final class jo7 extends hm4 {
    public final String s = "FaceModelLoadingTemplate";
    public final String t = "FaceModelSource";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jo7(Context context, y1d y1d, m2d.a aVar) {
        super(context, y1d, aVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(y1d, "modelConfig");
    }

    @Override // com.oplus.aiunit.vision.rn
    public final String c() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.b3d
    public final String m() {
        return this.t;
    }
}
