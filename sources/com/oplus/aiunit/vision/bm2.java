package com.oplus.aiunit.vision;

import com.coui.appcompat.stepper.COUIStepperView;
import com.oplus.cardwidget.serviceLayer.AppCardWidgetProvider;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.photoeditor.editingvvm.repair.RepairSection;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class bm2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2426a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bm2(Object obj, int i) {
        this.f2426a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBrightenSession iBrightenSession;
        int i = this.f2426a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((COUIStepperView) obj).lambda$new$1();
                return;
            case 1:
                AppCardWidgetProvider.d((AppCardWidgetProvider) obj);
                return;
            case 2:
                hf2 hf2 = (hf2) obj;
                Intrinsics.checkNotNullParameter(hf2, "this$0");
                EdrFlags S = hf2.S(false, true);
                if (S != null && (iBrightenSession = hf2.r) != null) {
                    iBrightenSession.K2(S);
                    return;
                }
                return;
            case 3:
                RepairSection repairSection = (RepairSection) obj;
                doj doj = RepairSection.F;
                Intrinsics.checkNotNullParameter(repairSection, "this$0");
                repairSection.C0();
                return;
            default:
                mt5 mt5 = (mt5) obj;
                Intrinsics.checkNotNullParameter(mt5, "$listener");
                mt5.b(new c5i(ProcessResultCode.FAIL_DOWNLOAD_MISSING_INFO));
                return;
        }
    }
}
