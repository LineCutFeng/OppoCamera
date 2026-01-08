package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import androidx.appcompat.widget.Toolbar;
import androidx.window.area.WindowAreaControllerImpl;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.gallery.albumsetpage.selection.albums.ui.LinearTopSmoothScroller;
import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection;
import com.oplus.gallery.photoeditor.widget.layout.TransformCapsuleStateView;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizePanelFragment;
import com.oplus.gallery.searchpage.SearchResultFragment;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class rim implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9498a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rim(Object obj, int i) {
        this.f9498a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.e eVar;
        boolean z;
        int i = this.f9498a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((Toolbar) obj).collapseActionView();
                return;
            case 1:
                WindowAreaControllerImpl.RearDisplaySessionConsumer.b((WindowAreaControllerImpl.RearDisplaySessionConsumer) obj);
                return;
            case 2:
                LinearTopSmoothScroller linearTopSmoothScroller = (LinearTopSmoothScroller) obj;
                PathInterpolator pathInterpolator = LinearTopSmoothScroller.f13384a;
                Intrinsics.checkNotNullParameter(linearTopSmoothScroller, "this$0");
                linearTopSmoothScroller.getClass();
                return;
            case 3:
                EliminateSection eliminateSection = (EliminateSection) obj;
                doj doj = EliminateSection.g0;
                Intrinsics.checkNotNullParameter(eliminateSection, "this$0");
                COUIToolTips cOUIToolTips = eliminateSection.H;
                if (cOUIToolTips != null) {
                    cOUIToolTips.show(eliminateSection.O);
                    return;
                }
                return;
            case 4:
                TransformCapsuleStateView.a((TransformCapsuleStateView) obj);
                return;
            case 5:
                DiySizePanelFragment diySizePanelFragment = (DiySizePanelFragment) obj;
                int i2 = DiySizePanelFragment.o;
                Intrinsics.checkNotNullParameter(diySizePanelFragment, "this$0");
                diySizePanelFragment.N1().X1();
                return;
            case 6:
                oh6 oh6 = (oh6) obj;
                if (oh6.d.r0() != null) {
                    com.oplus.gallery.business_lib.supertext.a aVar = oh6.B;
                    ((r97) oh6.g).r = aVar;
                    aVar.m(dhl.INSTANCE);
                    aVar.k(ehl.INSTANCE);
                    return;
                }
                return;
            case 7:
                SearchResultFragment searchResultFragment = (SearchResultFragment) obj;
                searchResultFragment.B0.x();
                searchResultFragment.h0 = null;
                return;
            default:
                g72 g72 = (g72) obj;
                int i3 = g72.H;
                Intrinsics.checkNotNullParameter(g72, "this$0");
                if (g72.x) {
                    Iterator<Integer> it = g72.v.f1913a.iterator();
                    while (it.hasNext()) {
                        vam u = g72.u(((IntIterator) it).nextInt());
                        if (!(u == null || (eVar = u.e) == null)) {
                            if (eVar.f9270a == 3) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                synchronized (eVar) {
                                    if (eVar.f9270a == 3) {
                                        eVar.f9270a = 0;
                                    }
                                }
                                g72.s.a(eVar.d, eVar);
                            } else {
                                continue;
                            }
                        }
                        g72.x = false;
                    }
                    return;
                }
                return;
        }
    }
}
