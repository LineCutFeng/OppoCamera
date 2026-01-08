package com.oplus.aiunit.vision;

import androidx.graphics.surface.SurfaceControlCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxPresentationManager.kt */
/* loaded from: classes8.dex */
public final class q34 extends Lambda implements Function5<xj9, oi9, si9, SurfaceControlCompat.Transaction, SurfaceControlCompat, Unit> {
    final /* synthetic */ zri $contentTarget;
    final /* synthetic */ j34 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q34(j34 j34, zri zri) {
        super(5);
        this.this$0 = j34;
        this.$contentTarget = zri;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Unit invoke(xj9 xj9, oi9 oi9, si9 si9, SurfaceControlCompat.Transaction transaction, SurfaceControlCompat surfaceControlCompat) {
        invoke(xj9, oi9, si9, transaction, surfaceControlCompat);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.aiunit.vision.xj9 r17, com.oplus.aiunit.vision.oi9 r18, com.oplus.aiunit.vision.si9 r19, androidx.graphics.surface.SurfaceControlCompat.Transaction r20, androidx.graphics.surface.SurfaceControlCompat r21) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            r2 = r20
            r3 = r21
            java.lang.String r4 = "gxRuntime"
            r5 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            java.lang.String r4 = "frameBuffer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            java.lang.String r4 = "bufferDesc"
            r5 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            java.lang.String r4 = "surfaceTransaction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r4)
            java.lang.String r4 = "surfaceCtrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r4)
            com.oplus.aiunit.vision.j34 r4 = r0.this$0
            com.oplus.aiunit.vision.zri r0 = r0.$contentTarget
            kotlin.reflect.KProperty<java.lang.Object>[] r5 = com.oplus.aiunit.vision.j34.B
            r4.getClass()
            com.oplus.aiunit.vision.oi9$a r5 = r1.c
            com.oplus.aiunit.vision.vyl r5 = r5.c
            int r14 = r5.d()
            boolean r5 = com.oplus.aiunit.vision.zri.a.a(r0)
            com.oplus.gallery.cobox.systemdependencies.playback.FrameType r6 = com.oplus.aiunit.vision.zri.a.b(r0)
            boolean r7 = com.oplus.aiunit.vision.g06.c(r14)
            r8 = 1
            r7 = r7 ^ r8
            if (r7 == 0) goto L_0x0049
            goto L_0x0063
        L_0x0049:
            if (r5 == 0) goto L_0x004c
            goto L_0x0063
        L_0x004c:
            com.oplus.gallery.cobox.systemdependencies.playback.FrameType$a r5 = com.oplus.gallery.cobox.systemdependencies.playback.FrameType.Companion
            r5.getClass()
            boolean r5 = com.oplus.gallery.cobox.systemdependencies.playback.FrameType.a.a(r6)
            if (r5 == 0) goto L_0x005a
            boolean r0 = r0.k
            goto L_0x0064
        L_0x005a:
            boolean r5 = com.oplus.gallery.cobox.systemdependencies.playback.FrameType.a.b(r6)
            if (r5 == 0) goto L_0x0063
            boolean r0 = r0.l
            goto L_0x0064
        L_0x0063:
            r0 = 0
        L_0x0064:
            com.oplus.aiunit.vision.oi9$a r1 = r1.c
            com.oplus.aiunit.vision.vyl r1 = r1.c
            float r1 = r1.s()
            if (r0 == 0) goto L_0x0072
            r5 = 1084072622(0x409da2ae, float:4.9261084)
            goto L_0x0074
        L_0x0072:
            r5 = 1065353216(0x3f800000, float:1.0)
        L_0x0074:
            r15 = r5
            int[] r5 = com.oplus.aiunit.vision.j34.d.f5732a
            int r7 = r6.ordinal()
            r5 = r5[r7]
            if (r5 == r8) goto L_0x0092
            r7 = 2
            if (r5 != r7) goto L_0x008c
            if (r0 == 0) goto L_0x0088
            r5 = 1048833(0x100101, float:1.469728E-39)
            goto L_0x009b
        L_0x0088:
            r5 = 1048577(0x100001, float:1.46937E-39)
            goto L_0x009b
        L_0x008c:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L_0x0092:
            if (r0 == 0) goto L_0x0098
            r5 = 4194561(0x400101, float:5.877832E-39)
            goto L_0x009b
        L_0x0098:
            r5 = 4194305(0x400001, float:5.877473E-39)
        L_0x009b:
            r13 = r5
            boolean r11 = com.oplus.aiunit.vision.il4.e()
            com.oplus.aiunit.vision.k34 r12 = new com.oplus.aiunit.vision.k34
            r5 = r12
            r7 = r14
            r8 = r0
            r9 = r4
            r10 = r13
            r0 = r12
            r12 = r1
            r16 = r1
            r1 = r13
            r13 = r15
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r5 = "CoBoxPresentationManager"
            com.oplus.aiunit.vision.cj.f(r5, r0)
            r4.Y0(r3, r2, r1)
            r2.setDataSpace(r3, r14)
            boolean r0 = com.oplus.aiunit.vision.il4.e()
            if (r0 == 0) goto L_0x00c6
            r0 = r16
            r2.setExtendedRangeBrightness(r3, r0, r15)
        L_0x00c6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q34.invoke(com.oplus.aiunit.vision.xj9, com.oplus.aiunit.vision.oi9, com.oplus.aiunit.vision.si9, androidx.graphics.surface.SurfaceControlCompat$Transaction, androidx.graphics.surface.SurfaceControlCompat):void");
    }
}
