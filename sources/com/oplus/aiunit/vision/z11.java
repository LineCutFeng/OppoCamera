package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.cardwidget.serviceLayer.AppCardWidgetProvider;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class z11 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12800a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z11(Object obj, int i) {
        this.f12800a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12800a;
        Object obj = this.b;
        switch (i) {
            case 0:
                AppCardWidgetProvider.m62attachInfo$lambda1((Context) obj);
                return;
            case 1:
                hf2 hf2 = (hf2) obj;
                Intrinsics.checkNotNullParameter(hf2, "this$0");
                IBrightenSession iBrightenSession = hf2.r;
                if (iBrightenSession != null) {
                    iBrightenSession.x8(IBrightenSession.BacklightMode.CLOSE_CAMERA_DOLBY);
                    return;
                }
                return;
            case 2:
                skk skk = (skk) obj;
                Intrinsics.checkNotNullParameter(skk, "this$0");
                gxc.m(skk, null, null, null, false, 15);
                return;
            case 3:
                o60 o60 = (o60) obj;
                Intrinsics.checkNotNullParameter(o60, "this$0");
                r52 r52 = o60.h;
                if (r52 != null) {
                    r52.a();
                }
                r52 r522 = o60.i;
                if (r522 != null) {
                    r522.a();
                    return;
                }
                return;
            default:
                Toolkit.reLayoutToolkit$lambda$18((Toolkit) obj);
                return;
        }
    }
}
