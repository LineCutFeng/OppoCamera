package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.Toast;
import androidx.lifecycle.ComputableLiveData;
import com.coui.appcompat.reddot.COUIRedDotFrameLayout;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairIntroductionPagerAdapter;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import com.oplus.gallery.videoeditorpage.video.business.track.view.c;
import com.oplus.gallery.videoeditorpage.video.business.trim.a;
import com.oplus.supertext.ostatic.R$string;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class to4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10441a;
    public final /* synthetic */ Object b;

    public /* synthetic */ to4(Object obj, int i) {
        this.f10441a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList<nc3> arrayList;
        int i = this.f10441a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ComputableLiveData.a((ComputableLiveData) obj);
                return;
            case 1:
                COUIRedDotFrameLayout.b((COUIRedDotFrameLayout) obj);
                return;
            case 2:
                ((had) obj).W(null);
                return;
            case 3:
                e eVar = (e) obj;
                Intrinsics.checkNotNullParameter(eVar, "this$0");
                oam oam = eVar.h;
                if (oam != null && oam.o) {
                    oam.o = false;
                    oam.c(0);
                    return;
                }
                return;
            case 4:
                int i2 = AIRepairIntroductionPagerAdapter.ViewHolder.d;
                ((EffectiveAnimationView) obj).playAnimation();
                return;
            case 5:
                s2d s2d = (s2d) obj;
                Intrinsics.checkNotNullParameter(s2d, "this$0");
                s2d.c(new c5i(ProcessResultCode.FAIL));
                return;
            case 6:
                CpuFrequencyManager.Action action = muc.k;
                ((muc) obj).k();
                return;
            case 7:
                int i3 = a.z;
                igm b1 = ((a) obj).b1();
                if (b1 != null && (arrayList = b1.c.clone().get(0)) != null) {
                    Iterator<nc3> it = arrayList.iterator();
                    while (it.hasNext()) {
                        ClipViewWrapper p = b1.p(it.next());
                        if (p != null && (p.getClipViewDraw() instanceof c)) {
                            ((c) p.getClipViewDraw()).i(true);
                        }
                    }
                    return;
                }
                return;
            default:
                Context context = (Context) obj;
                Intrinsics.checkNotNullParameter(context, "$context");
                Toast.makeText(context, R$string.send_failed, 0).show();
                return;
        }
    }
}
