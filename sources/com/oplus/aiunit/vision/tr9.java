package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageRendererCompatLHDR.kt */
/* loaded from: classes8.dex */
public final class tr9 extends Lambda implements Function0<Unit> {
    final /* synthetic */ or9<Object, Object> this$0;

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSuccess;
        final /* synthetic */ or9<Object, Object> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(or9<Object, Object> or9, boolean z) {
            super(0);
            this.this$0 = or9;
            this.$isSuccess = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<notifyEdrParametersUpdate> Renderer index :" + this.this$0.j + ", Set image posture result " + this.$isSuccess;
        }
    }

    /* compiled from: HdrImageRendererCompatLHDR.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ or9<Object, Object> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(or9<Object, Object> or9) {
            super(0);
            this.this$0 = or9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("<notifyEdrParametersUpdate> Renderer index :"), this.this$0.j, ", Session is null when notify display state change event.");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tr9(or9<Object, Object> or9) {
        super(0);
        this.this$0 = or9;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke() {
        /*
            r9 = this;
            com.oplus.aiunit.vision.or9<java.lang.Object, java.lang.Object> r9 = r9.this$0
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession r0 = r9.l
            r1 = 0
            r2 = 3
            java.lang.String r3 = "HdrImageRendererCompatLHDR"
            if (r0 == 0) goto L_0x00a0
            boolean r4 = r9.C
            r5 = 0
            if (r4 == 0) goto L_0x0010
            goto L_0x0035
        L_0x0010:
            android.view.View r4 = r9.R()
            if (r4 == 0) goto L_0x002e
            float r6 = r4.getAlpha()
            r7 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 < 0) goto L_0x002e
            float r6 = r4.getTransitionAlpha()
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 >= 0) goto L_0x0029
            goto L_0x002e
        L_0x0029:
            boolean r4 = com.oplus.aiunit.vision.dnn.a(r4)
            goto L_0x002f
        L_0x002e:
            r4 = r5
        L_0x002f:
            if (r4 != 0) goto L_0x0037
            boolean r4 = r9.D
            if (r4 != 0) goto L_0x0037
        L_0x0035:
            r4 = 1
            goto L_0x0038
        L_0x0037:
            r4 = r5
        L_0x0038:
            com.oplus.aiunit.vision.ux6 r6 = r9.v
            if (r4 == 0) goto L_0x0042
            r6.b()
            r9.F = r5
            goto L_0x007b
        L_0x0042:
            kotlin.Lazy r4 = r9.o
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x005a
            boolean r4 = r9.F
            if (r4 == 0) goto L_0x0055
            goto L_0x005a
        L_0x0055:
            com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags r4 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags.ENABLE_HDR_IMAGE_ANIMATED
            r9.T(r4)
        L_0x005a:
            android.view.View r4 = r9.u
            if (r4 == 0) goto L_0x007b
            int[] r7 = r6.c
            r4.getLocationInWindow(r7)
            android.graphics.Rect r7 = r6.d
            r4.getLocalVisibleRect(r7)
            android.graphics.Rect r4 = r9.P
            if (r4 == 0) goto L_0x007b
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            android.graphics.Rect r8 = r6.d
            r7.setIntersect(r8, r4)
            android.graphics.Rect r4 = r6.d
            r4.set(r7)
        L_0x007b:
            r4 = 6
            boolean r0 = com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession.a.a(r0, r6, r1, r4)
            if (r0 == 0) goto L_0x0085
            r9.P()
        L_0x0085:
            boolean r1 = com.oplus.aiunit.vision.bi8.f2380a
            if (r1 == 0) goto L_0x0095
            kotlin.Lazy r1 = com.oplus.aiunit.vision.ci8.c
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r5 = r1.booleanValue()
        L_0x0095:
            if (r5 == 0) goto L_0x00a9
            com.oplus.aiunit.vision.tr9$a r1 = new com.oplus.aiunit.vision.tr9$a
            r1.<init>(r9, r0)
            com.oplus.aiunit.vision.kg8.c(r3, r2, r1)
            goto L_0x00a9
        L_0x00a0:
            com.oplus.aiunit.vision.tr9$b r0 = new com.oplus.aiunit.vision.tr9$b
            r0.<init>(r9)
            r9 = 4
            com.oplus.aiunit.vision.kg8.s(r3, r2, r1, r0, r9)
        L_0x00a9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tr9.invoke():void");
    }
}
