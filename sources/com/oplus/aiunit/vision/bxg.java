package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.business.renderer.olive.OLiveRenderer;
import com.oplus.gallery.business.renderer.olive.b;
import com.oplus.gallery.business.renderer.olive.c;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.olive.OliveScrollPlayableState;
import com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel;
import com.oplus.gallery.photo_page.viewmodel.olive.a;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PlaybackControlType;
import com.oplus.gallery.photopager.d;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class bxg extends Lambda implements Function1<vvg.c, Unit> {
    final /* synthetic */ t7l $reply;
    final /* synthetic */ vvg this$0;

    /* compiled from: PhotoSlotLoadingProxy.kt */
    @SourceDebugExtension({"SMAP\nPhotoSlotLoadingProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSlotLoadingProxy.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoSlotLoadingProxy$shouldStartPresentation$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1556:1\n1#2:1557\n*E\n"})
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
            kbf kbf;
            b P;
            OliveScrollPlayableState oliveScrollPlayableState;
            if (z) {
                vvg vvg = this.this$0;
                t7l t7l = this.$reply;
                vvg.getClass();
                Drawable drawable = vvg.s(t7l).d;
                LongRange longRange = null;
                boolean z2 = true;
                boolean z3 = false;
                if (drawable instanceof oj) {
                    PhotoPlaybackViewModel U = this.this$0.b.U();
                    AVPlayer aVPlayer = ((oj) drawable).b;
                    U.getClass();
                    Intrinsics.checkNotNullParameter(aVPlayer, "avController");
                    npg npg = U.D;
                    PlaybackControlType playbackControlType = PlaybackControlType.LOCAL_PLAYBACK;
                    npg.getClass();
                    Intrinsics.checkNotNullParameter(playbackControlType, "playbackControlType");
                    Intrinsics.checkNotNullParameter(aVPlayer, "avController");
                    npg.a(playbackControlType).i(aVPlayer);
                    U.q = false;
                    U.v = null;
                    U.i.postValue(Boolean.TRUE);
                    U.u();
                    long duration = U.D.e.getDuration();
                    if (duration <= 0 || duration >= 1000) {
                        U.D.e.setLooping(true);
                    } else {
                        U.D.e.setLooping(false);
                    }
                    U.c.a0().d.c.d = Integer.valueOf(aVPlayer.hashCode());
                } else if (drawable instanceof e9m) {
                    c7m c7m = ((e9m) drawable).w;
                    d9m o = this.this$0.b.E().o();
                    Intrinsics.checkNotNull(c7m, "null cannot be cast to non-null type com.oplus.gallery.business.contentloading.loader.tile.PhotoTileAdapter");
                    o.b((t0h) c7m);
                } else if (drawable instanceof yod) {
                    Drawable drawable2 = ((yod) drawable).f12644a;
                    if (drawable2 instanceof e9m) {
                        c7m c7m2 = ((e9m) drawable2).w;
                        d9m o2 = this.this$0.b.E().o();
                        Intrinsics.checkNotNull(c7m2, "null cannot be cast to non-null type com.oplus.gallery.business.contentloading.loader.tile.PhotoTileAdapter");
                        o2.b((t0h) c7m2);
                    }
                }
                zv5<View, Drawable> zv5 = this.$renderer;
                OLiveRenderer oLiveRenderer = zv5 instanceof OLiveRenderer ? (OLiveRenderer) zv5 : null;
                if (!(oLiveRenderer == null || (P = oLiveRenderer.P()) == null)) {
                    PhotoOliveViewModel M = this.this$0.b.M();
                    M.getClass();
                    Intrinsics.checkNotNullParameter(P, "oliveOperator");
                    kg8.i("PhotoOliveViewModel", new ihg(P), 2);
                    boolean r = M.r();
                    M.u = false;
                    MutableLiveData<OliveScrollPlayableState> mutableLiveData = M.p;
                    PhotoViewModel photoViewModel = M.c;
                    if (!r || Intrinsics.areEqual(photoViewModel.I().l.getValue(), Boolean.TRUE) || !P.d()) {
                        oliveScrollPlayableState = OliveScrollPlayableState.CANNOT_PLAY;
                    } else {
                        oliveScrollPlayableState = OliveScrollPlayableState.CAN_PLAY;
                    }
                    bd2.g(mutableLiveData, oliveScrollPlayableState);
                    M.v(false);
                    bd2.g(M.h, null);
                    a.C0894a aVar = (a.C0894a) M.x.getValue();
                    P.f13542a = aVar;
                    if (aVar != null) {
                        aVar.a(P.b().f13545a.O(), P);
                    }
                    M.w = P;
                    bd2.f(M.j, Boolean.valueOf(M.m()));
                    b bVar = M.w;
                    if (bVar == null || !bVar.d()) {
                        z2 = false;
                    }
                    if (!z2 || Intrinsics.areEqual(photoViewModel.I().l.getValue(), Boolean.TRUE) || !r) {
                        bd2.g(mutableLiveData, OliveScrollPlayableState.PLAYED);
                        b bVar2 = M.w;
                        if (bVar2 != null) {
                            Lazy<Long> lazy = b.k;
                            bVar2.f(false);
                        }
                        kg8.i("PhotoOliveViewModel", new rhg(r), 2);
                    } else {
                        b bVar3 = M.w;
                        if (bVar3 != null) {
                            yod yod = bVar3.b().f13545a.q;
                            if (yod == null) {
                                kg8.s("OLiveStateOperator", 3, null, c.INSTANCE, 4);
                            } else {
                                z3 = yod.a();
                            }
                        }
                        List<String> list = z3 ? PhotoOliveViewModel.B : PhotoOliveViewModel.A;
                        b bVar4 = M.w;
                        if (bVar4 != null) {
                            longRange = bVar4.b().b();
                        }
                        PhotoOliveViewModel.w(M, longRange, true, list, AVPlayer.VideoPlayType.SUB, 12);
                    }
                }
                vvg vvg2 = this.this$0;
                d dVar = this.$reply.f10242a;
                vvg2.getClass();
                vvg.h t = vvg.t(dVar);
                if (t != null && (kbf = t.f) != null && kbf.j && kbf.d) {
                    ((COUIEmptyStateView) kbf.g.getValue()).playAnimation();
                }
                this.$reply.e();
            } else {
                this.$reply.b("reply.failure.load_failed");
            }
            this.$this_watchReplyMethod.a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bxg(t7l t7l, vvg vvg) {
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
            zv5.M(new a(this.this$0, t7l, zv5, cVar));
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
