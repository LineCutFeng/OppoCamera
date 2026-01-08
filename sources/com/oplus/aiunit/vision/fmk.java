package com.oplus.aiunit.vision;

import com.coloros.gallery3d.app.sidepane.ui.SidePaneLayout;
import com.oplus.aiunit.core.protocol.AIObserver;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.fs5;
import com.oplus.gallery.basebiz.transition.o;
import com.oplus.gallery.business_lib.timeline.diff.ElementAdapter;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import com.oplus.supertext.ostatic.SuperTextStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class fmk implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4209a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fmk(Object obj, int i) {
        this.f4209a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4209a;
        Object obj = this.b;
        switch (i) {
            case 0:
                SidePaneLayout sidePaneLayout = (SidePaneLayout) obj;
                Intrinsics.checkNotNullParameter(sidePaneLayout, "this$0");
                sidePaneLayout.r();
                return;
            case 1:
                AIProtocol.subscribe$lambda$5((AIObserver) obj);
                return;
            case 2:
                o.a((Function0) obj);
                return;
            case 3:
                ElementAdapter elementAdapter = (ElementAdapter) obj;
                Intrinsics.checkNotNullParameter(elementAdapter, "this$0");
                if (elementAdapter.n.e()) {
                    elementAdapter.x();
                    return;
                }
                return;
            case 4:
                fs5.a.a((r52) obj);
                return;
            case 5:
                r17 r17 = (r17) obj;
                Intrinsics.checkNotNullParameter(r17, "this$0");
                ProcessResultCode.FAIL.ordinal();
                r17.b();
                return;
            case 6:
                ((TrackLayout) obj).l.setVisibility(0);
                return;
            default:
                SuperTextStatic.a aVar = (SuperTextStatic.a) obj;
                Intrinsics.checkNotNullParameter(aVar, "$callback");
                aVar.onError(1008);
                return;
        }
    }
}
