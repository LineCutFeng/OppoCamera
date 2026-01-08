package com.oplus.gallery.photoeditor.editingvvm;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditingVM.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $topic;
    final /* synthetic */ int $usageCount;
    final /* synthetic */ EditingVM this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i, EditingVM editingVM, String str) {
        super(0);
        this.$usageCount = i;
        this.this$0 = editingVM;
        this.$topic = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0036, code lost:
        if (r1.a(com.oplus.aiunit.vision.han.f(r3)) == true) goto L_0x003a;
     */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke() {
        /*
            r3 = this;
            int r0 = r3.$usageCount
            if (r0 <= 0) goto L_0x0025
            com.oplus.gallery.photoeditor.editingvvm.EditingVM r0 = r3.this$0
            java.lang.String r3 = r3.$topic
            java.util.Map<java.lang.String, java.lang.Class<? extends com.oplus.aiunit.vision.s96>> r1 = r0.u
            java.lang.String r3 = com.oplus.aiunit.vision.han.f(r3)
            java.lang.Object r3 = r1.get(r3)
            java.lang.Class r3 = (java.lang.Class) r3
            if (r3 == 0) goto L_0x0058
            kotlin.Lazy r0 = r0.r
            java.lang.Object r0 = r0.getValue()
            com.oplus.aiunit.vision.lna r0 = (com.oplus.aiunit.vision.lna) r0
            com.oplus.aiunit.vision.kna r3 = r0.a(r3)
            com.oplus.aiunit.vision.s96 r3 = (com.oplus.aiunit.vision.s96) r3
            goto L_0x0058
        L_0x0025:
            com.oplus.gallery.photoeditor.editingvvm.EditingVM r0 = r3.this$0
            java.lang.String r3 = r3.$topic
            com.oplus.aiunit.vision.xpa r1 = r0.x
            if (r1 == 0) goto L_0x0039
            java.lang.String r2 = com.oplus.aiunit.vision.han.f(r3)
            boolean r1 = r1.a(r2)
            r2 = 1
            if (r1 != r2) goto L_0x0039
            goto L_0x003a
        L_0x0039:
            r2 = 0
        L_0x003a:
            if (r2 != 0) goto L_0x0058
            java.util.Map<java.lang.String, java.lang.Class<? extends com.oplus.aiunit.vision.s96>> r1 = r0.u
            java.lang.String r3 = com.oplus.aiunit.vision.han.f(r3)
            java.lang.Object r3 = r1.get(r3)
            java.lang.Class r3 = (java.lang.Class) r3
            if (r3 == 0) goto L_0x0058
            kotlin.Lazy r0 = r0.r
            java.lang.Object r0 = r0.getValue()
            com.oplus.aiunit.vision.lna r0 = (com.oplus.aiunit.vision.lna) r0
            com.oplus.aiunit.vision.kna r3 = r0.n(r3)
            com.oplus.aiunit.vision.s96 r3 = (com.oplus.aiunit.vision.s96) r3
        L_0x0058:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.a.invoke():void");
    }
}
