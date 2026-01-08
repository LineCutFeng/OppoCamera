package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class xq2 extends Lambda implements Function1<ListViewModel<qlc, vbb>.a, Unit> {
    final /* synthetic */ d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xq2(d dVar) {
        super(1);
        this.this$0 = dVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ListViewModel<qlc, vbb>.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x008b A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0008 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.vbb>.a r9) {
        /*
            r8 = this;
            com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d r8 = r8.this$0
            java.util.ArrayList r9 = r8.c
            java.util.Iterator r9 = r9.iterator()
        L_0x0008:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L_0x0090
            java.lang.Object r0 = r9.next()
            com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d$a r0 = (com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d.a) r0
            com.oplus.gallery.cshot_page.viewmodel.CShotViewModel r1 = r8.f13914a
            com.oplus.aiunit.vision.uvd r1 = r1.A
            int r2 = r0.f13915a
            java.lang.Object r1 = r1.b(r2)
            com.oplus.aiunit.vision.vbb r1 = (com.oplus.aiunit.vision.vbb) r1
            java.lang.String r2 = "bindDataRequest"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            com.oplus.aiunit.vision.t7l r2 = r0.b
            boolean r3 = r2.c()
            r4 = 0
            int r5 = r0.f13915a
            java.lang.String r6 = "CShotPhotoSlotLoadingProxy"
            if (r3 != 0) goto L_0x0083
            boolean r3 = r2.d()
            if (r3 == 0) goto L_0x0039
            goto L_0x0083
        L_0x0039:
            if (r1 != 0) goto L_0x0042
            java.lang.String r0 = "[handleBindDataRequest] data is null, slot="
            com.oplus.aiunit.vision.sum.a(r0, r5, r6, r4)
            r0 = 0
            goto L_0x0089
        L_0x0042:
            int r3 = r1.getPosition()
            if (r3 == r5) goto L_0x0065
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[handleBindDataRequest] reply index changed, slot="
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            com.oplus.aiunit.vision.kg8.e(r6, r0, r4)
            java.lang.String r0 = "failedAction"
            java.lang.String r1 = "reply.failure.invalid_data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.b(r1)
            goto L_0x0088
        L_0x0065:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r7 = "[handleBindDataRequest] bind data, slot="
            r3.<init>(r7)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            com.oplus.aiunit.vision.kg8.e(r6, r3, r4)
            com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d$d r3 = new com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d$d
            r3.<init>(r5, r1)
            com.oplus.gallery.photopager.d r0 = r0.c
            r0.g = r3
            r2.e()
            goto L_0x0088
        L_0x0083:
            java.lang.String r0 = "[handleBindDataRequest] reply is invalid, slot="
            com.oplus.aiunit.vision.sum.a(r0, r5, r6, r4)
        L_0x0088:
            r0 = 1
        L_0x0089:
            if (r0 == 0) goto L_0x0008
            r9.remove()
            goto L_0x0008
        L_0x0090:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xq2.invoke(com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$a):void");
    }
}
