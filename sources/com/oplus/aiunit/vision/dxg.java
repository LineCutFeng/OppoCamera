package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlay;
import com.oplus.gallery.photopager.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class dxg extends Lambda implements Function1<vvg.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ vvg this$0;

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<vvg.b, Boolean> {
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t7l t7l) {
            super(1);
            this.$reply = t7l;
        }

        public final Boolean invoke(vvg.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "it");
            return Boolean.valueOf(bVar.a() == this.$reply.f10242a.b);
        }
    }

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ t7l $reply;
        final /* synthetic */ vvg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(vvg vvg, t7l t7l) {
            super(0);
            this.this$0 = vvg;
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[shouldUnbindData] viewData = ");
            vvg vvg = this.this$0;
            t7l t7l = this.$reply;
            vvg.getClass();
            sb.append(vvg.s(t7l));
            sb.append(", position = ");
            sb.append(this.$reply.f10242a.b);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dxg(vvg vvg, t7l t7l) {
        super(1);
        this.this$0 = vvg;
        this.$reply = t7l;
    }

    /* access modifiers changed from: private */
    public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(vvg.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(vvg.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "$this$watchReplyMethod");
        this.this$0.d.removeIf(new mw7(new a(this.$reply), 1));
        vvg vvg = this.this$0;
        d dVar = this.$reply.f10242a;
        vvg.C(dVar, "tearDownOverlays");
        vvg.h t = vvg.t(dVar);
        com.oplus.gallery.photo_page.ui.b bVar = vvg.c;
        if (t != null) {
            kbf kbf = t.f;
            t.f = null;
            if (kbf != null) {
                dVar.d(kbf);
                if (bVar != null) {
                    bVar.b(kbf.class, t.f11436a, kbf);
                }
            }
        }
        vvg.h t2 = vvg.t(dVar);
        if (t2 != null) {
            PhotoPlaybackOverlay photoPlaybackOverlay = t2.h;
            t2.h = null;
            if (photoPlaybackOverlay != null) {
                kg8.i("PhotoSlotLoadingProxy", new fxg(dVar, t2), 2);
                photoPlaybackOverlay.f();
                dVar.d(photoPlaybackOverlay);
                if (bVar != null) {
                    bVar.b(PhotoPlaybackOverlay.class, t2.f11436a, photoPlaybackOverlay);
                }
            }
        }
        vvg.h t3 = vvg.t(dVar);
        if (t3 != null) {
            lpf lpf = t3.i;
            t3.i = null;
            if (lpf != null) {
                kg8.i("PhotoSlotLoadingProxy", new exg(dVar, t3), 2);
                dVar.d(lpf);
                lpf.d = null;
                if (bVar != null) {
                    bVar.b(lpf.class, t3.f11436a, lpf);
                }
                lpf.e = null;
            }
        }
        kg8.i("PhotoSlotLoadingProxy", new b(this.this$0, this.$reply), 2);
        t7l t7l = this.$reply;
        t7l.f10242a.g = null;
        t7l.e();
        cVar.a();
    }
}
