package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vvg;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class zwg extends Lambda implements Function1<vvg.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ vvg this$0;

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t7l t7l) {
            super(0);
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("shouldReleaseContent slot = "), this.$reply.f10242a.b, ", release = false");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zwg(vvg vvg, t7l t7l) {
        super(1);
        this.this$0 = vvg;
        this.$reply = t7l;
    }

    public static final void invoke$lambda$0(vvg vvg, t7l t7l, vvg.c cVar) {
        Intrinsics.checkNotNullParameter(vvg, "this$0");
        Intrinsics.checkNotNullParameter(t7l, "$reply");
        Intrinsics.checkNotNullParameter(cVar, "$this_watchReplyMethod");
        if (vvg.b(vvg, t7l)) {
            t7l.b("reply.failure.load_failed");
        } else {
            t7l.e();
        }
        cVar.a();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(vvg.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00b7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.aiunit.vision.vvg.c r8) {
        /*
            r7 = this;
            java.lang.String r0 = "$this$watchReplyMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.oplus.aiunit.vision.vvg r0 = r7.this$0
            com.oplus.aiunit.vision.t7l r1 = r7.$reply
            com.oplus.aiunit.vision.etk$a r2 = new com.oplus.aiunit.vision.etk$a
            r2.<init>()
            boolean r0 = com.oplus.aiunit.vision.vvg.j(r0, r1, r2)
            java.lang.String r1 = "PhotoSlotLoadingProxy"
            if (r0 != 0) goto L_0x002f
            com.oplus.aiunit.vision.vvg r0 = r7.this$0
            r0.getClass()
            com.oplus.aiunit.vision.zwg$a r0 = new com.oplus.aiunit.vision.zwg$a
            com.oplus.aiunit.vision.t7l r2 = r7.$reply
            r0.<init>(r2)
            r2 = 2
            com.oplus.aiunit.vision.kg8.i(r1, r0, r2)
            com.oplus.aiunit.vision.t7l r7 = r7.$reply
            r7.e()
            r8.a()
            return
        L_0x002f:
            com.oplus.aiunit.vision.vvg r0 = r7.this$0
            com.oplus.aiunit.vision.t7l r7 = r7.$reply
            com.oplus.aiunit.vision.ywg r2 = new com.oplus.aiunit.vision.ywg
            r3 = 0
            r2.<init>(r3, r0, r7, r8)
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r8 = r0.b
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r4 = r8.H()
            int r4 = com.oplus.aiunit.vision.e7j.g(r4)
            com.oplus.gallery.photopager.d r5 = r7.f10242a
            int r5 = r5.b
            com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel r8 = r8.S()
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r8 = r8.v
            java.lang.Object r8 = r8.getValue()
            java.lang.Integer r8 = (java.lang.Integer) r8
            if (r8 != 0) goto L_0x0056
            goto L_0x005e
        L_0x0056:
            int r8 = r8.intValue()
            if (r8 != 0) goto L_0x005e
            goto L_0x00b8
        L_0x005e:
            int r4 = r4 - r5
            int r8 = java.lang.Math.abs(r4)
            r4 = 1
            if (r8 <= r4) goto L_0x0067
            goto L_0x00b8
        L_0x0067:
            java.lang.String r8 = "feature_is_support_olive"
            r5 = 6
            boolean r8 = com.oplus.aiunit.vision.bq4.e(r8, r3, r5)
            if (r8 == 0) goto L_0x00b8
            com.oplus.aiunit.vision.vvg$h r8 = com.oplus.aiunit.vision.vvg.s(r7)
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r8 = r8.b
            if (r8 == 0) goto L_0x00b4
            boolean r5 = r8.l()
            if (r5 != 0) goto L_0x007f
            goto L_0x00ad
        L_0x007f:
            com.oplus.aiunit.vision.qlc$c r8 = r8.m
            if (r8 != 0) goto L_0x0084
            goto L_0x00ad
        L_0x0084:
            com.oplus.aiunit.vision.qlc$b r8 = (com.oplus.aiunit.vision.qlc.b) r8
            java.lang.String r5 = "4"
            java.lang.Integer r5 = r8.c(r5)
            if (r5 != 0) goto L_0x008f
            goto L_0x00ad
        L_0x008f:
            int r5 = r5.intValue()
            java.lang.String r6 = "5"
            java.lang.Integer r8 = r8.c(r6)
            if (r8 != 0) goto L_0x009c
            goto L_0x00ad
        L_0x009c:
            int r8 = r8.intValue()
            int r8 = java.lang.Math.max(r5, r8)
            r5 = 3840(0xf00, float:5.381E-42)
            if (r8 < r5) goto L_0x00aa
            r8 = r4
            goto L_0x00ab
        L_0x00aa:
            r8 = r3
        L_0x00ab:
            if (r8 != 0) goto L_0x00af
        L_0x00ad:
            r8 = r3
            goto L_0x00b0
        L_0x00af:
            r8 = r4
        L_0x00b0:
            if (r8 != r4) goto L_0x00b4
            r8 = r4
            goto L_0x00b5
        L_0x00b4:
            r8 = r3
        L_0x00b5:
            if (r8 == 0) goto L_0x00b8
            r3 = r4
        L_0x00b8:
            if (r3 == 0) goto L_0x00d0
            com.oplus.aiunit.vision.gxg r8 = new com.oplus.aiunit.vision.gxg
            r8.<init>(r7)
            r3 = 3
            com.oplus.aiunit.vision.kg8.c(r1, r3, r8)
            com.oplus.aiunit.vision.vvg$g r8 = new com.oplus.aiunit.vision.vvg$g
            com.oplus.gallery.photopager.d r7 = r7.f10242a
            int r7 = r7.b
            r8.<init>(r7, r2)
            r0.A(r8)
            goto L_0x00d3
        L_0x00d0:
            r2.run()
        L_0x00d3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zwg.invoke(com.oplus.aiunit.vision.vvg$c):void");
    }
}
