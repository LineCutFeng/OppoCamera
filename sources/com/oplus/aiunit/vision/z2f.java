package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.business_lib.timeline.viewmodel.f;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonSlotSlidingWindow.kt */
@SourceDebugExtension({"SMAP\nPersonSlotSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonSlotSlidingWindow.kt\ncom/oplus/gallery/explorepage/person/PersonSlotSlidingWindow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,70:1\n1#2:71\n*E\n"})
/* loaded from: classes8.dex */
public final class z2f extends f {
    public final String E;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z2f(x8j x8j, uxe uxe, boolean z) {
        super(x8j, uxe, z);
        Intrinsics.checkNotNullParameter(x8j, "swConfig");
        Intrinsics.checkNotNullParameter(uxe, "onModelGetter");
        this.E = "TIMELINE.PersonSlotSlidingWindow#" + x8j.f12011a;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final vam B(int i, qlc qlc) {
        fue fue;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        vam B = super.B(i, qlc);
        qwb l0 = ((co7) qlc).l0();
        if (l0 != null) {
            fue = l0.b;
        } else {
            fue = null;
        }
        B.setId(String.valueOf(fue));
        return B;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void E(a<qlc> aVar) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        aVar.setPositiveOrder(w());
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final void F(boolean z) {
        super.F(z);
        p().setPositiveOrder(z);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006a  */
    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void N(com.oplus.gallery.foundation.util.collections.ExtraMap r6, com.oplus.aiunit.vision.qlc r7) {
        /*
            r5 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            if (r7 != 0) goto L_0x0008
            return
        L_0x0008:
            super.N(r6, r7)
            r0 = r7
            com.oplus.aiunit.vision.co7 r0 = (com.oplus.aiunit.vision.co7) r0
            com.oplus.aiunit.vision.qwb r1 = r0.l0()
            r2 = 0
            if (r1 == 0) goto L_0x0029
            com.oplus.aiunit.vision.fue r1 = r1.b
            if (r1 == 0) goto L_0x0029
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.oplus.aiunit.vision.sla<com.oplus.aiunit.vision.fue> r5 = r5.i
            if (r5 == 0) goto L_0x0029
            boolean r5 = r5.i(r1)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            goto L_0x002a
        L_0x0029:
            r5 = r2
        L_0x002a:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            java.lang.String r1 = "isSelected"
            r6.put(r1, r5)
            com.oplus.aiunit.vision.fue r5 = r0.b
            java.lang.String r5 = r5.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            java.lang.String r0 = "refPath"
            r6.put(r0, r5)
            long r0 = com.oplus.aiunit.vision.exk.a(r7)
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            long r0 = r5.longValue()
            r3 = 1
            int r7 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r7 == 0) goto L_0x005f
            r7 = 1
            goto L_0x0060
        L_0x005f:
            r7 = 0
        L_0x0060:
            if (r7 == 0) goto L_0x0063
            r2 = r5
        L_0x0063:
            if (r2 == 0) goto L_0x006a
            long r0 = r2.longValue()
            goto L_0x006c
        L_0x006a:
            r0 = 0
        L_0x006c:
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            java.lang.String r7 = "mediaIconType"
            r6.put(r7, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z2f.N(com.oplus.gallery.foundation.util.collections.ExtraMap, com.oplus.aiunit.vision.qlc):void");
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.f, com.oplus.gallery.business_lib.timeline.viewmodel.a
    public final String s() {
        return this.E;
    }
}
