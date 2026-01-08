package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.m2d;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PoiModelLoadingTemplate.kt */
/* loaded from: classes9.dex */
public final class lgh extends hm4 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lgh(Context context, kgh kgh, m2d.a aVar) {
        super(context, kgh, aVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kgh, "modelConfig");
    }

    @Override // com.oplus.aiunit.vision.rn
    public final String c() {
        return "PoiModelLoadingTemplate";
    }

    @Override // com.oplus.aiunit.vision.b3d
    public final String m() {
        return "PoiAddressSource";
    }
}
