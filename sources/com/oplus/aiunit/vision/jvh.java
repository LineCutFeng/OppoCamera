package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewVM.kt */
/* loaded from: classes10.dex */
public final class jvh extends Lambda implements Function1<z86, Unit> {
    final /* synthetic */ gvh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jvh(gvh gvh) {
        super(1);
        this.this$0 = gvh;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000c, code lost:
        if (r3.i() == true) goto L_0x0010;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.aiunit.vision.z86 r3) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L_0x000f
            com.oplus.aiunit.vision.jsn r3 = r3.b
            if (r3 == 0) goto L_0x000f
            boolean r3 = r3.i()
            r1 = 1
            if (r3 != r1) goto L_0x000f
            goto L_0x0010
        L_0x000f:
            r1 = r0
        L_0x0010:
            if (r1 == 0) goto L_0x0021
            com.oplus.aiunit.vision.gvh r3 = r2.this$0
            kotlin.Lazy<java.lang.Boolean> r1 = com.oplus.aiunit.vision.gvh.W0
            com.oplus.aiunit.vision.xpa r3 = r3.c
            if (r3 == 0) goto L_0x0021
            java.lang.String r1 = "WatermarkEditingVM/RemoveWatermarkIfNeed"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            com.oplus.aiunit.vision.han.e(r3, r1, r0)
        L_0x0021:
            com.oplus.aiunit.vision.gvh r2 = r2.this$0
            kotlin.Lazy<java.lang.Boolean> r3 = com.oplus.aiunit.vision.gvh.W0
            r2.getClass()
            com.oplus.aiunit.vision.lvh r3 = new com.oplus.aiunit.vision.lvh
            r3.<init>(r2)
            r2.j(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jvh.invoke(com.oplus.aiunit.vision.z86):void");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(z86 z86) {
        invoke(z86);
        return Unit.INSTANCE;
    }
}
