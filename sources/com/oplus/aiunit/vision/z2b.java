package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetModelRequest.kt */
/* loaded from: classes9.dex */
public final class z2b extends r09 {
    public final pmn h = new pmn();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z2b(Context context, ghd ghd, boolean z) {
        super(context, ghd, z);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ghd, "allowRequestRule");
    }

    @Override // com.oplus.aiunit.vision.r09, com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final lom getTrafficStrategy() {
        return this.h;
    }
}
