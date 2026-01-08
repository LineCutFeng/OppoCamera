package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.qph;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class uph extends Lambda implements Function1<qph.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ qph this$0;

    /* compiled from: PresentationPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Drawable $drawable;
        final /* synthetic */ t7l $reply;
        final /* synthetic */ qph.c $this_watchReplyMethod;
        final /* synthetic */ qph this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t7l t7l, Drawable drawable, qph qph, qph.c cVar) {
            super(1);
            this.$reply = t7l;
            this.$drawable = drawable;
            this.this$0 = qph;
            this.$this_watchReplyMethod = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            if (z) {
                this.$reply.e();
                Drawable drawable = this.$drawable;
                if (drawable instanceof e9m) {
                    d9m d9m = this.this$0.f9098a.V().j;
                    c7m c7m = ((e9m) this.$drawable).w;
                    Intrinsics.checkNotNull(c7m, "null cannot be cast to non-null type com.oplus.gallery.business.contentloading.loader.tile.PhotoTileAdapter");
                    d9m.a((t0h) c7m);
                } else {
                    boolean z2 = drawable instanceof oj;
                }
            } else {
                this.$reply.b("reply.failure.load_failed");
            }
            this.$this_watchReplyMethod.a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uph(t7l t7l, qph qph) {
        super(1);
        this.$reply = t7l;
        this.this$0 = qph;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$2$lambda$1$lambda$0(qph qph, t7l t7l, zv5 zv5, qph.c cVar, Drawable drawable) {
        Intrinsics.checkNotNullParameter(qph, "this$0");
        Intrinsics.checkNotNullParameter(t7l, "$reply");
        Intrinsics.checkNotNullParameter(zv5, "$renderer");
        Intrinsics.checkNotNullParameter(cVar, "$this_watchReplyMethod");
        qph.getClass();
        qph.p(t7l).d = drawable;
        zv5.t(drawable);
        zv5.H(new a(t7l, drawable, qph, cVar));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(qph.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0033  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.aiunit.vision.qph.c r8) {
        /*
            r7 = this;
            java.lang.String r0 = "$this$watchReplyMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.oplus.aiunit.vision.t7l r0 = r7.$reply
            com.oplus.gallery.photopager.d r1 = r0.f10242a
            com.oplus.aiunit.vision.zv5<android.view.View, android.graphics.drawable.Drawable> r1 = r1.k
            if (r1 == 0) goto L_0x0030
            com.oplus.aiunit.vision.qph r2 = r7.this$0
            r2.getClass()
            com.oplus.aiunit.vision.qph$d r3 = com.oplus.aiunit.vision.qph.p(r0)
            com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$h r3 = r3.b
            if (r3 == 0) goto L_0x0030
            com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel r4 = r2.f9098a
            com.oplus.aiunit.vision.snh r4 = r4.V()
            com.oplus.aiunit.vision.etk$a r5 = new com.oplus.aiunit.vision.etk$a
            r5.<init>()
            com.oplus.aiunit.vision.tph r6 = new com.oplus.aiunit.vision.tph
            r6.<init>(r0, r8, r2, r1)
            r4.g(r3, r5, r6)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x0031
        L_0x0030:
            r0 = 0
        L_0x0031:
            if (r0 != 0) goto L_0x003e
            com.oplus.aiunit.vision.t7l r7 = r7.$reply
            java.lang.String r0 = "reply.failure.load_failed"
            r7.b(r0)
            r8.a()
        L_0x003e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uph.invoke(com.oplus.aiunit.vision.qph$c):void");
    }
}
