package com.oplus.aiunit.vision;

import com.oplus.gallery.cshot_page.ui.section.cshotindicatorsection.CShotIndicatorSection;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.view.AIEliminateEffectView;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorMusicTrackMenuBeatLayoutBinding;
import com.oplus.gallery.videoeditorpage.video.business.music.beat.EditorMusicTrackBeatUIController;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class k8d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6218a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k8d(int i, Object obj, Object obj2) {
        this.f6218a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        switch (this.f6218a) {
            case 0:
                n8d n8d = (n8d) this.b;
                HashMap hashMap = (HashMap) this.c;
                Intrinsics.checkNotNullParameter(n8d, "this$0");
                Intrinsics.checkNotNullParameter(hashMap, "$resultMap");
                gxc.m(n8d, "result_success", hashMap, null, false, 12);
                return;
            case 1:
                qo2.a((CShotIndicatorSection) this.b, (Integer) this.c);
                return;
            case 2:
                ktb ktb = (ktb) this.b;
                zsb zsb = (zsb) this.c;
                Intrinsics.checkNotNullParameter(ktb, "this$0");
                Intrinsics.checkNotNullParameter(zsb, "$loadRequest");
                try {
                    Result.Companion companion = Result.Companion;
                    ktb.getClass();
                    ktb.a("performLoadRequest." + zsb.b(), new itb(ktb, zsb));
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r8 = Result.m102exceptionOrNullimpl(obj);
                if (r8 != null) {
                    kg8.l("Paging.LoaderRequestHandler", 3, "[trySubmitTask] perform load request failed, error:", r8);
                }
                ktb.d = false;
                ktb.b();
                return;
            case 3:
                y27 y27 = (y27) this.b;
                yyl yyl = (yyl) this.c;
                Intrinsics.checkNotNullParameter(y27, "this$0");
                Intrinsics.checkNotNullParameter(yyl, "$texture");
                zd6 zd6 = y27.e;
                Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.eliminate.EditorEliminateState");
                Pair<Integer, Integer> a2 = z07.a(yyl.f(), yyl.d());
                int intValue = a2.component1().intValue();
                int intValue2 = a2.component2().intValue();
                pe6 pe6 = ((ug6) zd6).h;
                Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.eliminate.EditorEliminateUIController");
                zg6 zg6 = (zg6) pe6;
                AIEliminateEffectView aIEliminateEffectView = zg6.G;
                if (aIEliminateEffectView != null) {
                    aIEliminateEffectView.p(intValue, intValue2);
                    zg6.G.M();
                }
                y27.Q();
                return;
            default:
                pm6.a((EditorMusicTrackBeatUIController) this.b, (VideoeditorMusicTrackMenuBeatLayoutBinding) this.c);
                return;
        }
    }
}
