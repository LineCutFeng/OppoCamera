package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEngine.kt */
/* loaded from: classes10.dex */
public final class xen extends Lambda implements Function0<Boolean> {
    public static final xen INSTANCE = new xen();

    public xen() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z = false;
        if (h01.c() && bq4.e("feature_is_support_edit_video_hdr_brighten", false, 6)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
