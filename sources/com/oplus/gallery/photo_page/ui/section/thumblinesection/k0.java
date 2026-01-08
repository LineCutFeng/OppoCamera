package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: ThumbLineWindowLoadingStrategy.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class k0 extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
    public k0(Object obj) {
        super(1, obj, j0.d.class, "isSlotVisibleToUser", "isSlotVisibleToUser(I)Z", 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0025, code lost:
        if (java.lang.Math.abs(r3 - com.oplus.aiunit.vision.e7j.g(r2.b.H())) <= (r2.f14550a >> 1)) goto L_0x0029;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Boolean invoke(int r3) {
        /*
            r2 = this;
            java.lang.Object r2 = r2.receiver
            com.oplus.gallery.photo_page.ui.section.thumblinesection.j0$d r2 = (com.oplus.gallery.photo_page.ui.section.thumblinesection.j0.d) r2
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = r2.b
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r0 = r0.H()
            int r0 = com.oplus.aiunit.vision.e7j.g(r0)
            r1 = -1
            if (r0 != r1) goto L_0x0012
            goto L_0x0028
        L_0x0012:
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = r2.b
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r0 = r0.H()
            int r0 = com.oplus.aiunit.vision.e7j.g(r0)
            int r3 = r3 - r0
            int r3 = java.lang.Math.abs(r3)
            int r2 = r2.f14550a
            r0 = 1
            int r2 = r2 >> r0
            if (r3 > r2) goto L_0x0028
            goto L_0x0029
        L_0x0028:
            r0 = 0
        L_0x0029:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.thumblinesection.k0.invoke(int):java.lang.Boolean");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }
}
