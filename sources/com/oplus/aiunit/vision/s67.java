package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EmptyLayouter.kt */
/* loaded from: classes8.dex */
public final class s67 extends BaseLayouter {
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public s67(com.oplus.aiunit.vision.glb r3, kotlinx.coroutines.CoroutineDispatcher r4) {
        /*
            r2 = this;
            com.oplus.aiunit.vision.y41 r0 = com.oplus.aiunit.vision.y41.f12395a
            java.lang.String r1 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            java.lang.String r1 = "coroutineScope"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r1 = "dispatcher"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            r1 = 0
            r2.<init>(r3, r1, r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.s67.<init>(com.oplus.aiunit.vision.glb, kotlinx.coroutines.CoroutineDispatcher):void");
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void N(boolean z, int i, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void P(boolean z, int i, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final boolean X(int i, List<okd> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "nodeParams");
        return false;
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final Pair r(int i, int i2, Rect rect, boolean z, boolean z2) {
        return new Pair(-1, -1);
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void G(int i, CoroutineScope coroutineScope) {
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void D(int i, int i2, boolean z) {
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void I(int i, int i2, boolean z, CoroutineScope coroutineScope, int i3) {
    }

    @Override // com.oplus.gallery.business_lib.timeline.layout.BaseLayouter
    public final void j(int i, int i2, boolean z, int i3, y9e y9e) {
    }
}
