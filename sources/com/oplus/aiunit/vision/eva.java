package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageQualityEnhanceVM.kt */
/* loaded from: classes10.dex */
public final class eva extends uz5 {
    public boolean i;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public eva(float r9, float r10, float r11, java.lang.String r12) {
        /*
            r8 = this;
            java.lang.String r0 = "command"
            java.lang.String r1 = "image_quality_enhance_plugin_cmd_enhance"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "id"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.oplus.gallery.framework.abilities.editing.effect.AvEffect$u r0 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.u.f14122a
            r0.getClass()
            java.lang.String r3 = com.oplus.gallery.framework.abilities.editing.effect.AvEffect.u.b
            r0 = 7
            kotlin.Pair[] r0 = new kotlin.Pair[r0]
            java.lang.String r2 = "global_key_execute_command"
            kotlin.Pair r2 = kotlin.TuplesKt.to(r2, r1)
            r4 = 0
            r0[r4] = r2
            java.lang.String r2 = "image_quality_enhance_key_focal_len"
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            kotlin.Pair r9 = kotlin.TuplesKt.to(r2, r9)
            r2 = 1
            r0[r2] = r9
            java.lang.String r9 = "image_quality_enhance_key_focal_len_35MM"
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            kotlin.Pair r9 = kotlin.TuplesKt.to(r9, r10)
            r10 = 2
            r0[r10] = r9
            java.lang.String r9 = "image_quality_enhance_key_digital_zoom_ratio"
            java.lang.Float r10 = java.lang.Float.valueOf(r11)
            kotlin.Pair r9 = kotlin.TuplesKt.to(r9, r10)
            r10 = 3
            r0[r10] = r9
            java.lang.String r9 = "image_quality_enhance_key_id"
            kotlin.Pair r9 = kotlin.TuplesKt.to(r9, r12)
            r10 = 4
            r0[r10] = r9
            boolean r9 = com.oplus.aiunit.vision.bi8.f2380a
            if (r9 == 0) goto L_0x005f
            kotlin.Lazy r9 = com.oplus.aiunit.vision.ci8.B0
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r4 = r9.booleanValue()
        L_0x005f:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r4)
            java.lang.String r10 = "image_quality_enhance_debug"
            kotlin.Pair r9 = kotlin.TuplesKt.to(r10, r9)
            r10 = 5
            r0[r10] = r9
            long r9 = java.lang.System.currentTimeMillis()
            java.lang.String r9 = java.lang.String.valueOf(r9)
            java.lang.String r10 = "image_quality_enhance_timestamp"
            kotlin.Pair r9 = kotlin.TuplesKt.to(r10, r9)
            r10 = 6
            r0[r10] = r9
            androidx.collection.ArrayMap r4 = androidx.collection.ArrayMapKt.arrayMapOf(r0)
            r5 = 0
            r6 = 0
            r7 = 12
            r2 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r1)
            r8.i = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.eva.<init>(float, float, float, java.lang.String):void");
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean i() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.yde
    public final void l(yde yde) {
        boolean z;
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        if (yde instanceof eva) {
            if (((eva) yde).i || this.i) {
                z = true;
            } else {
                z = false;
            }
            this.i = z;
        }
        this.g.addAll(0, yde.m());
    }
}
