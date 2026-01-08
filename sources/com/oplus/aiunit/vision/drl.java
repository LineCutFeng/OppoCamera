package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: TabImmersiveBlockLayouter.kt */
/* loaded from: classes10.dex */
public class drl extends aza {
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public drl(com.oplus.aiunit.vision.glb r3, com.oplus.aiunit.vision.bme r4, kotlinx.coroutines.CoroutineScope r5) {
        /*
            r2 = this;
            kotlinx.coroutines.Dispatchers r0 = kotlinx.coroutines.Dispatchers.INSTANCE
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            kotlin.Lazy<kotlinx.coroutines.ExecutorCoroutineDispatcher> r0 = com.oplus.gallery.business_lib.timeline.layout.BaseLayouter.Q
            java.lang.Object r0 = r0.getValue()
            kotlinx.coroutines.CoroutineDispatcher r0 = (kotlinx.coroutines.CoroutineDispatcher) r0
            java.lang.String r1 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            java.lang.String r1 = "coroutineScope"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            java.lang.String r1 = "dispatcher"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r2.<init>(r3, r4, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.drl.<init>(com.oplus.aiunit.vision.glb, com.oplus.aiunit.vision.bme, kotlinx.coroutines.CoroutineScope):void");
    }

    @Override // com.oplus.aiunit.vision.aza
    public final int B0() {
        boolean z;
        okd okd = (okd) CollectionsKt.firstOrNull((List<? extends Object>) this.s);
        if (okd == null) {
            return 0;
        }
        boolean B = B();
        int b = b();
        int i = this.d.b;
        if (b > i) {
            z = true;
        } else {
            z = false;
        }
        int i2 = (i - (okd.i % i)) - 1;
        if (!this.f) {
            return 0;
        }
        if ((B || !z) && z) {
            return 0;
        }
        return -i2;
    }
}
