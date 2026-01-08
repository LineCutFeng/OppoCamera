package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.business.renderer.olive.OLiveRenderer;
import com.oplus.gallery.business.renderer.olive.b;
import com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class cxg extends Lambda implements Function1<vvg.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ vvg this$0;

    /* compiled from: PhotoSlotLoadingProxy.kt */
    @SourceDebugExtension({"SMAP\nPhotoSlotLoadingProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSlotLoadingProxy.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoSlotLoadingProxy$shouldStopPresentation$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1556:1\n1#2:1557\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ zv5<View, Drawable> $renderer;
        final /* synthetic */ t7l $reply;
        final /* synthetic */ vvg.c $this_watchReplyMethod;
        final /* synthetic */ vvg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vvg vvg, t7l t7l, zv5<View, Drawable> zv5, vvg.c cVar) {
            super(1);
            this.this$0 = vvg;
            this.$reply = t7l;
            this.$renderer = zv5;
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
            b P;
            if (z) {
                vvg vvg = this.this$0;
                t7l t7l = this.$reply;
                vvg.getClass();
                Drawable drawable = vvg.s(t7l).d;
                if (drawable instanceof oj) {
                    int g = e7j.g(this.this$0.b.H());
                    t7l t7l2 = this.$reply;
                    if (g != t7l2.f10242a.b || this.this$0.x(t7l2)) {
                        this.this$0.b.U().z(null);
                    } else {
                        this.this$0.b.U().z(Long.valueOf(this.this$0.b.U().D.e.getCurrentPosition()));
                    }
                    this.this$0.b.U().h(((oj) drawable).b);
                } else if (drawable instanceof e9m) {
                    c7m c7m = ((e9m) drawable).w;
                    d9m o = this.this$0.b.E().o();
                    Intrinsics.checkNotNull(c7m, "null cannot be cast to non-null type com.oplus.gallery.business.contentloading.loader.tile.PhotoTileAdapter");
                    o.a((t0h) c7m);
                } else if (drawable instanceof yod) {
                    Drawable drawable2 = ((yod) drawable).f12644a;
                    if (drawable2 instanceof e9m) {
                        c7m c7m2 = ((e9m) drawable2).w;
                        d9m o2 = this.this$0.b.E().o();
                        Intrinsics.checkNotNull(c7m2, "null cannot be cast to non-null type com.oplus.gallery.business.contentloading.loader.tile.PhotoTileAdapter");
                        o2.a((t0h) c7m2);
                    }
                }
                zv5<View, Drawable> zv5 = this.$renderer;
                OLiveRenderer oLiveRenderer = zv5 instanceof OLiveRenderer ? (OLiveRenderer) zv5 : null;
                if (!(oLiveRenderer == null || (P = oLiveRenderer.P()) == null)) {
                    PhotoOliveViewModel M = this.this$0.b.M();
                    M.getClass();
                    Intrinsics.checkNotNullParameter(P, "oliveOperator");
                    kg8.i("PhotoOliveViewModel", new shg(P), 2);
                    if (Intrinsics.areEqual(P, M.w)) {
                        M.w = null;
                    }
                }
                this.$reply.e();
            } else {
                this.$reply.b("reply.failure.load_failed");
            }
            this.$this_watchReplyMethod.a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cxg(t7l t7l, vvg vvg) {
        super(1);
        this.$reply = t7l;
        this.this$0 = vvg;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(vvg.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(vvg.c cVar) {
        Unit unit;
        Intrinsics.checkNotNullParameter(cVar, "$this$watchReplyMethod");
        t7l t7l = this.$reply;
        zv5<View, Drawable> zv5 = t7l.f10242a.k;
        if (zv5 != null) {
            zv5.N(new a(this.this$0, t7l, zv5, cVar));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.$reply.b("reply.failure.load_failed");
            cVar.a();
        }
    }
}
