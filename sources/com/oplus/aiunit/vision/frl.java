package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TabImmersiveDayPresentation.kt */
/* loaded from: classes10.dex */
public final class frl extends bza {
    public final String S;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public frl(glb glb, LifecycleCoroutineScope lifecycleCoroutineScope) {
        super(glb, lifecycleCoroutineScope);
        Intrinsics.checkNotNullParameter(glb, "layoutConfig");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "coroutineScope");
        this.S = "TIMELINE.TabImmersiveDayPresentation#" + glb.f4628a;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final String m() {
        return this.S;
    }

    @Override // com.oplus.aiunit.vision.jt1
    public final BaseLayouter t() {
        return new drl(this.i, new erl(this), this.D);
    }
}
