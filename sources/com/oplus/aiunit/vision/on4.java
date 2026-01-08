package com.oplus.aiunit.vision;

import androidx.activity.ComponentActivity;
import com.google.android.material.search.SearchView;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.foundation.ui.widget.pullrefresh.DefaultHeader;
import com.oplus.gallery.photoeditor.editingvvm.component.ModelBackgroundDownloadInterceptor;
import com.oplus.gallery.videoeditorpage.widget.RuleScrollerView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class on4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8121a;
    public final /* synthetic */ Object b;

    public /* synthetic */ on4(Object obj, int i) {
        this.f8121a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f8121a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ComponentActivity) obj).invalidateMenu();
                return;
            case 1:
                ((SearchView) obj).requestFocusAndShowKeyboardIfNeeded();
                return;
            case 2:
                Object obj2 = ec3.l;
                ((ec3) obj).a();
                return;
            case 3:
                DefaultHeader defaultHeader = (DefaultHeader) obj;
                int i2 = DefaultHeader.i;
                Intrinsics.checkNotNullParameter(defaultHeader, "this$0");
                defaultHeader.h.resumeAnimation();
                return;
            case 4:
                ModelBackgroundDownloadInterceptor modelBackgroundDownloadInterceptor = (ModelBackgroundDownloadInterceptor) obj;
                Intrinsics.checkNotNullParameter(modelBackgroundDownloadInterceptor, "this$0");
                cmd.a(modelBackgroundDownloadInterceptor.f14785a, 125, modelBackgroundDownloadInterceptor.b);
                return;
            case 5:
                zg6 zg6 = (zg6) obj;
                zg6.X.show(zg6.Y);
                return;
            case 6:
                RuleScrollerView ruleScrollerView = (RuleScrollerView) obj;
                int i3 = RuleScrollerView.u0;
                ruleScrollerView.getClass();
                VibratorUtils.e(zt4.f13129a, VibratorUtils.EffectType.VIBRATE_TYPE_WEAKEST, true);
                int round = Math.round(ruleScrollerView.g0);
                ruleScrollerView.F = round;
                ruleScrollerView.m(round, true);
                ruleScrollerView.invalidate();
                return;
            default:
                xil xil = (xil) obj;
                Intrinsics.checkNotNullParameter(xil, "this$0");
                for (cil cil : xil.f12140a.getSuperTextEventListeners()) {
                    cil.i();
                    cil.h(xil.t);
                }
                uhl uhl = xil.f12140a;
                if (uhl.g() && !xil.s) {
                    uhl.c();
                    return;
                }
                return;
        }
    }
}
