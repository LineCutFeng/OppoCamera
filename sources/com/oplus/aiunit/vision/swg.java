package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.aiunit.vision.o6m;
import com.oplus.aiunit.vision.vvg;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class swg extends Lambda implements Function1<vvg.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ vvg this$0;

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Float> {
        final /* synthetic */ vvg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vvg vvg) {
            super(0);
            this.this$0 = vvg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            Float value = this.this$0.b.C().F.getValue();
            return Float.valueOf(value == null ? 1.0f : value.floatValue());
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shouldPrepareContent] replay is isCancelled";
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ Drawable $drawable;
        final /* synthetic */ zv5<View, Drawable> $renderer;
        final /* synthetic */ t7l $reply;
        final /* synthetic */ vvg.c $this_watchReplyMethod;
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
                return cic.a(new StringBuilder("[shouldPrepareContent] slot="), this.$reply.f10242a.b, ", thumbnailTransitionAnimOver performAttachContentToRenderer");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(vvg vvg, t7l t7l, Drawable drawable, vvg.c cVar, zv5<View, Drawable> zv5) {
            super(0);
            this.this$0 = vvg;
            this.$reply = t7l;
            this.$drawable = drawable;
            this.$this_watchReplyMethod = cVar;
            this.$renderer = zv5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            vvg vvg = this.this$0;
            t7l t7l = this.$reply;
            vvg.getClass();
            vvg.s(t7l).d = this.$drawable;
            this.this$0.getClass();
            kg8.i("PhotoSlotLoadingProxy", new a(this.$reply), 2);
            this.this$0.y(this.$this_watchReplyMethod, this.$reply, this.$renderer, this.$drawable);
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[shouldPrepareContent] thumbnailDrawable is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public swg(t7l t7l, vvg vvg) {
        super(1);
        this.$reply = t7l;
        this.this$0 = vvg;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$3$lambda$2$lambda$1(t7l t7l, vvg vvg, vvg.c cVar, zv5 zv5, Drawable drawable) {
        Unit unit;
        boolean z;
        Intrinsics.checkNotNullParameter(t7l, "$reply");
        Intrinsics.checkNotNullParameter(vvg, "this$0");
        Intrinsics.checkNotNullParameter(cVar, "$this_watchReplyMethod");
        Intrinsics.checkNotNullParameter(zv5, "$renderer");
        if (t7l.c()) {
            vvg.getClass();
            kg8.i("PhotoSlotLoadingProxy", b.INSTANCE, 2);
            t7l.b("reply.failure.fault");
            cVar.a();
            return;
        }
        vvg.getClass();
        o6m o6m = vvg.s(t7l).c;
        if (o6m != null) {
            c cVar2 = new c(vvg, t7l, drawable, cVar, zv5);
            if (o6m.l.compareTo(o6m.c.TRANSITION_WAIT) < 0 || o6m.l.compareTo(o6m.c.TRANSITION_END) >= 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                o6m.m = cVar2;
            } else {
                cVar2.invoke();
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.P("PhotoSlotLoadingProxy", null, d.INSTANCE, 2);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(vvg.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.aiunit.vision.vvg.c r11) {
        /*
            r10 = this;
            java.lang.String r0 = "$this$watchReplyMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.oplus.aiunit.vision.t7l r0 = r10.$reply
            com.oplus.gallery.photopager.d r1 = r0.f10242a
            com.oplus.aiunit.vision.zv5<android.view.View, android.graphics.drawable.Drawable> r1 = r1.k
            if (r1 == 0) goto L_0x004e
            com.oplus.aiunit.vision.vvg r2 = r10.this$0
            r2.getClass()
            com.oplus.aiunit.vision.vvg$h r3 = com.oplus.aiunit.vision.vvg.s(r0)
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r5 = r3.b
            if (r5 == 0) goto L_0x004e
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r3 = r2.b
            com.oplus.aiunit.vision.tjf r4 = r3.E()
            int r6 = r5.d
            int r4 = r4.n(r6)
            com.oplus.aiunit.vision.tjf r3 = r3.E()
            com.oplus.aiunit.vision.etk$a r6 = new com.oplus.aiunit.vision.etk$a
            r6.<init>(r4)
            com.oplus.aiunit.vision.etb r7 = new com.oplus.aiunit.vision.etb
            com.oplus.aiunit.vision.tpm r4 = new com.oplus.aiunit.vision.tpm
            com.oplus.aiunit.vision.swg$a r8 = new com.oplus.aiunit.vision.swg$a
            r8.<init>(r2)
            r4.<init>(r8)
            r8 = 0
            r9 = 5
            r7.<init>(r4, r8, r9)
            com.oplus.aiunit.vision.rwg r8 = new com.oplus.aiunit.vision.rwg
            r8.<init>(r2, r0, r1, r11)
            r9 = 20
            r4 = r3
            com.oplus.aiunit.vision.tjf.t(r4, r5, r6, r7, r8, r9)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x004f
        L_0x004e:
            r0 = 0
        L_0x004f:
            if (r0 != 0) goto L_0x005c
            com.oplus.aiunit.vision.t7l r10 = r10.$reply
            java.lang.String r0 = "reply.failure.load_failed"
            r10.b(r0)
            r11.a()
        L_0x005c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.swg.invoke(com.oplus.aiunit.vision.vvg$c):void");
    }
}
