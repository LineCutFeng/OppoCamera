package com.oplus.gallery.cshot_page.ui.section.cshotpagersection;

import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.c7m;
import com.oplus.aiunit.vision.d9m;
import com.oplus.aiunit.vision.e9m;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.t0h;
import com.oplus.aiunit.vision.t7l;
import com.oplus.aiunit.vision.zv5;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPhotoSlotLoadingProxy.kt */
/* loaded from: classes8.dex */
public final class h extends Lambda implements Function1<d.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ d this$0;

    /* compiled from: CShotPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shouldPrepareContent] replay is isCancelled";
        }
    }

    /* compiled from: CShotPhotoSlotLoadingProxy.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Drawable $drawable;
        final /* synthetic */ t7l $reply;
        final /* synthetic */ d.c $this_watchReplyMethod;
        final /* synthetic */ d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(t7l t7l, Drawable drawable, d.c cVar, d dVar) {
            super(1);
            this.$reply = t7l;
            this.$drawable = drawable;
            this.$this_watchReplyMethod = cVar;
            this.this$0 = dVar;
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
                    c7m c7m = ((e9m) drawable).w;
                    t0h t0h = c7m instanceof t0h ? (t0h) c7m : null;
                    if (t0h != null) {
                        ((d9m) this.this$0.f13914a.V().f.getValue()).a(t0h);
                    }
                }
            } else {
                this.$reply.b("reply.failure.load_failed");
            }
            this.$this_watchReplyMethod.a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(t7l t7l, d dVar) {
        super(1);
        this.$reply = t7l;
        this.this$0 = dVar;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$2$lambda$1$lambda$0(t7l t7l, d.c cVar, d dVar, zv5 zv5, Drawable drawable) {
        Intrinsics.checkNotNullParameter(t7l, "$reply");
        Intrinsics.checkNotNullParameter(cVar, "$this_watchReplyMethod");
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNullParameter(zv5, "$renderer");
        if (t7l.c()) {
            kg8.i("CShotPhotoSlotLoadingProxy", a.INSTANCE, 2);
            t7l.b("reply.failure.fault");
            cVar.a();
            return;
        }
        d.b bVar = d.e;
        dVar.getClass();
        d.o(t7l).e = drawable;
        zv5.t(drawable);
        zv5.H(new b(t7l, drawable, cVar, dVar));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(d.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0039  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d.c r8) {
        /*
            r7 = this;
            java.lang.String r0 = "$this$watchReplyMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.oplus.aiunit.vision.t7l r0 = r7.$reply
            com.oplus.gallery.photopager.d r1 = r0.f10242a
            com.oplus.aiunit.vision.zv5<android.view.View, android.graphics.drawable.Drawable> r1 = r1.k
            if (r1 == 0) goto L_0x0036
            com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d r2 = r7.this$0
            com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d$b r3 = com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d.e
            r2.getClass()
            com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d$d r3 = com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d.o(r0)
            com.oplus.aiunit.vision.vbb r3 = r3.b
            if (r3 == 0) goto L_0x0036
            int r4 = com.oplus.aiunit.vision.m6m.b()
            com.oplus.gallery.cshot_page.viewmodel.CShotViewModel r5 = r2.f13914a
            com.oplus.aiunit.vision.mn2 r5 = r5.V()
            com.oplus.aiunit.vision.etk$a r6 = new com.oplus.aiunit.vision.etk$a
            r6.<init>(r4)
            com.oplus.aiunit.vision.er2 r4 = new com.oplus.aiunit.vision.er2
            r4.<init>(r8, r2, r1)
            com.oplus.aiunit.vision.mn2.i(r5, r3, r6, r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x0037
        L_0x0036:
            r0 = 0
        L_0x0037:
            if (r0 != 0) goto L_0x0044
            com.oplus.aiunit.vision.t7l r7 = r7.$reply
            java.lang.String r0 = "reply.failure.load_failed"
            r7.b(r0)
            r8.a()
        L_0x0044:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cshot_page.ui.section.cshotpagersection.h.invoke(com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d$c):void");
    }
}
