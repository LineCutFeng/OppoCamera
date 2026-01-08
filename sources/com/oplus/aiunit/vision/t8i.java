package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PullHandler.kt */
/* loaded from: classes9.dex */
public final class t8i implements hja {
    @Override // com.oplus.aiunit.vision.hja
    public final boolean A1(View view) {
        Intrinsics.checkNotNullParameter(view, "v");
        return !view.canScrollVertically(-1);
    }

    @Override // com.oplus.aiunit.vision.hja
    public final boolean p1(View view) {
        Intrinsics.checkNotNullParameter(view, "v");
        return true ^ view.canScrollVertically(1);
    }
}
