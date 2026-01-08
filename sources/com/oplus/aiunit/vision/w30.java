package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiFilterModelLoadingTemplate.kt */
/* loaded from: classes10.dex */
public final class w30 extends ls5 {
    public final String u = "AiFilterModelLoadingTemplate";
    public final String v = "AiFilterSource";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w30(Context context, t30 t30) {
        super(context, t30);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(t30, "modelConfig");
    }

    @Override // com.oplus.aiunit.vision.rn
    public final String c() {
        return this.u;
    }

    @Override // com.oplus.aiunit.vision.b3d
    public final String m() {
        return this.v;
    }
}
