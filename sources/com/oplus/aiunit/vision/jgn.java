package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoLabelModelLoadingTemplate.kt */
/* loaded from: classes9.dex */
public final class jgn extends hm4 {
    public final String s = "VideoLabelModelLoadingTemplate";
    public final String t = "VideoLabelScanSourceV2";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jgn(Context context, ign ign) {
        super(context, ign, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ign, "modelConfig");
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
