package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.gallery.business.renderer.olive.OLiveRenderer;
import com.oplus.gallery.business.renderer.olive.OLiveState;
import com.oplus.gallery.business.renderer.olive.b;
import com.oplus.gallery.business.renderer.olive.g;
import com.oplus.gallery.olivesdk.view.OliveState;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class upd implements xma {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OLiveRenderer f10929a;

    public /* synthetic */ upd(OLiveRenderer oLiveRenderer) {
        this.f10929a = oLiveRenderer;
    }

    @Override // com.oplus.aiunit.vision.xma
    public final void a(OliveState oliveState) {
        boolean z;
        long j;
        OLiveRenderer oLiveRenderer = this.f10929a;
        Intrinsics.checkNotNullParameter(oLiveRenderer, "this$0");
        Intrinsics.checkNotNullParameter(oliveState, "it");
        oLiveRenderer.u = oliveState;
        if (oLiveRenderer.t == oliveState) {
            b P = oLiveRenderer.P();
            OLiveState O = oLiveRenderer.O();
            P.getClass();
            Intrinsics.checkNotNullParameter(O, "state");
            kg8.i("OLiveStateOperator", new g(O, P), 2);
            OLiveState oLiveState = OLiveState.COVER;
            hf2 hf2 = null;
            if (O == oLiveState && Intrinsics.areEqual(P.c, Boolean.TRUE)) {
                P.c = null;
            } else if (O == OLiveState.VIDEO && P.c == null) {
                P.c = Boolean.FALSE;
            }
            if (P.c() == b.f.OPERATION) {
                if (O == oLiveState) {
                    yod yod = P.b().f13545a.q;
                    if (yod != null) {
                        j = yod.u();
                    } else {
                        j = 0;
                    }
                    P.a().a(j / 1000);
                }
                b.e eVar = P.f13542a;
                if (eVar != null) {
                    eVar.a(O, P);
                }
            }
            zv5<View, Drawable> zv5 = oLiveRenderer.i;
            if (zv5 instanceof hf2) {
                hf2 = (hf2) zv5;
            }
            if (hf2 != null) {
                z = hf2.l;
            } else {
                z = false;
            }
            if (!z) {
                oLiveRenderer.b();
            } else if (oLiveRenderer.t == OliveState.COVER) {
                oLiveRenderer.b();
            }
        }
    }
}
