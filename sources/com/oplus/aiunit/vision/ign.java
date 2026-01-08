package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoLabelModelConfig.kt */
/* loaded from: classes9.dex */
public final class ign extends y1d {
    public final String j = "has_video_label_model_update_success";

    public ign() {
        super("VideoLabelScanSourceV2");
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final int e() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return zn4.c(context, "video_label_component_version", 0);
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final String g() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final void q(int i) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        zn4.f(context, "video_label_component_version", i);
    }
}
