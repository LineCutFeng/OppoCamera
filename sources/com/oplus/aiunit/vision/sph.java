package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.qph;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class sph extends Lambda implements Function1<qph.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ qph this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sph(t7l t7l, qph qph) {
        super(1);
        this.$reply = t7l;
        this.this$0 = qph;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(qph.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0020  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.aiunit.vision.qph.c r5) {
        /*
            r4 = this;
            java.lang.String r0 = "$this$watchReplyMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.oplus.aiunit.vision.t7l r0 = r4.$reply
            com.oplus.gallery.photopager.d r0 = r0.f10242a
            int r0 = r0.b
            if (r0 < 0) goto L_0x001d
            int r1 = com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel.X
            com.oplus.aiunit.vision.qph r1 = r4.this$0
            com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel r1 = r1.f9098a
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$d> r1 = r1.u
            int r1 = com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel.Companion.c(r1)
            if (r0 >= r1) goto L_0x001d
            r0 = 1
            goto L_0x001e
        L_0x001d:
            r0 = 0
        L_0x001e:
            if (r0 != 0) goto L_0x002c
            com.oplus.aiunit.vision.t7l r4 = r4.$reply
            java.lang.String r0 = "reply.failure.invalid_data"
            r4.b(r0)
            r5.a()
            return
        L_0x002c:
            int r0 = com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel.X
            com.oplus.aiunit.vision.qph r0 = r4.this$0
            com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel r0 = r0.f9098a
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$d> r0 = r0.u
            com.oplus.aiunit.vision.t7l r1 = r4.$reply
            com.oplus.gallery.photopager.d r1 = r1.f10242a
            int r1 = r1.b
            com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$h r0 = com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel.Companion.b(r1, r0)
            if (r0 == 0) goto L_0x004b
            com.oplus.aiunit.vision.qph r1 = r4.this$0
            com.oplus.aiunit.vision.t7l r4 = r4.$reply
            r1.getClass()
            com.oplus.aiunit.vision.qph.o(r4, r0, r5)
            goto L_0x007d
        L_0x004b:
            com.oplus.aiunit.vision.qph r0 = r4.this$0
            com.oplus.aiunit.vision.t7l r4 = r4.$reply
            r0.getClass()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "[shouldBindData] view data is null for slot["
            r1.<init>(r2)
            com.oplus.gallery.photopager.d r2 = r4.f10242a
            int r2 = r2.b
            r1.append(r2)
            java.lang.String r2 = "], add to requests"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.String r3 = "PresentationPhotoSlotLoadingProxy"
            com.oplus.aiunit.vision.kg8.e(r3, r1, r2)
            java.util.ArrayList r0 = r0.b
            com.oplus.aiunit.vision.qph$b r1 = new com.oplus.aiunit.vision.qph$b
            com.oplus.gallery.photopager.d r2 = r4.f10242a
            int r2 = r2.b
            r1.<init>(r2, r4, r5)
            r0.add(r1)
        L_0x007d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sph.invoke(com.oplus.aiunit.vision.qph$c):void");
    }
}
