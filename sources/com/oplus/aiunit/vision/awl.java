package com.oplus.aiunit.vision;

import android.content.Context;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.google.android.material.textfield.TextInputLayout;
import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection;
import com.oplus.gallery.photoeditor.widget.DownloadState;
import com.oplus.stdmpp.pixelatesdk.cmm.CmmHelper;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class awl implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2124a;
    public final /* synthetic */ Object b;

    public /* synthetic */ awl(Object obj, int i) {
        this.f2124a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = null;
        switch (this.f2124a) {
            case 0:
                ((TextInputLayout) this.b).lambda$onGlobalLayout$1();
                return;
            case 1:
                vli vli = (vli) this.b;
                Intrinsics.checkNotNullParameter(vli, "this$0");
                int i = vli.j;
                if (i == 1) {
                    gxc.m(vli, "result_success", MapsKt.mapOf(new Pair("result", Integer.valueOf(i))), new gxc.c("success", null), false, 8);
                } else {
                    gxc.m(vli, "result_error_no_data", MapsKt.mapOf(new Pair("result", Integer.valueOf(i))), new gxc.c("failed_unknown", null), false, 8);
                }
                if (vli.i.size() != 1 && vli.j == 1) {
                    Context context2 = zt4.f13129a;
                    if (context2 != null) {
                        context = context2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    VibratorUtils.b(context);
                    j79.b();
                    return;
                }
                return;
            case 2:
                r1m r1m = (r1m) this.b;
                COUISpringInterpolator cOUISpringInterpolator = r1m.u;
                Intrinsics.checkNotNullParameter(r1m, "this$0");
                r1m.I(r1m, r1m.c.c.c, null, false, false, 14);
                return;
            case 3:
                EliminateSection eliminateSection = (EliminateSection) this.b;
                doj doj = EliminateSection.g0;
                Intrinsics.checkNotNullParameter(eliminateSection, "this$0");
                eliminateSection.M0();
                return;
            case 4:
                fm6 fm6 = fm6.this;
                fm6.F.setText(fm6.q.getString(R$string.common_installing));
                fm6.F.setCompoundDrawables(null, null, null, null);
                fm6.F.setState(DownloadState.STATE_DOWNLOAD_FINISH);
                return;
            case 5:
                svk svk = (svk) this.b;
                Intrinsics.checkNotNullParameter(svk, "this$0");
                List<Integer> l = svk.f10104a.n.d.i().l(svk.g, svk.h);
                ArrayList arrayList = svk.t;
                if (!Intrinsics.areEqual(arrayList, l)) {
                    arrayList.clear();
                    arrayList.addAll(l);
                    svk.c(l);
                    return;
                }
                return;
            case 6:
                CmmHelper.b bVar = (CmmHelper.b) this.b;
                synchronized (CmmHelper.this.lock) {
                    CmmHelper.this.mRemoteService = null;
                }
                return;
            default:
                Toolkit.onAttachedToWindow$lambda$29((Toolkit) this.b);
                return;
        }
    }
}
