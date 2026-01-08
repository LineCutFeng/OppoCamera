package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.vision.gf1;
import com.oplus.gallery.foundation.ui.widget.pullrefresh.DefaultFooter;
import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection;
import com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.ui.AiCompositionRatioView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class b9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2264a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b9(Object obj, int i) {
        this.f2264a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2264a;
        Object obj = this.b;
        switch (i) {
            case 0:
                AIConnector.stopAsync$lambda$5((AIConnector) obj);
                return;
            case 1:
                mm9 mm9 = (mm9) obj;
                Intrinsics.checkNotNullParameter(mm9, "this$0");
                mm9.e.removeCallbacks(mm9.n);
                h6i h6i = mm9.l;
                if (h6i != null) {
                    h6i.b();
                    return;
                }
                return;
            case 2:
                DefaultFooter defaultFooter = (DefaultFooter) obj;
                int i2 = DefaultFooter.i;
                Intrinsics.checkNotNullParameter(defaultFooter, "this$0");
                defaultFooter.h.resumeAnimation();
                return;
            case 3:
                PhotoDetailsInfoSection photoDetailsInfoSection = (PhotoDetailsInfoSection) obj;
                Intrinsics.checkNotNullParameter(photoDetailsInfoSection, "this$0");
                photoDetailsInfoSection.g0(true, true);
                return;
            case 4:
                TextOcrComponent textOcrComponent = (TextOcrComponent) obj;
                Intrinsics.checkNotNullParameter(textOcrComponent, "this$0");
                View view = textOcrComponent.b;
                if (view != null) {
                    textOcrComponent.a(view);
                    return;
                }
                return;
            case 5:
                AiCompositionRatioView.setRatioText$lambda$2((AiCompositionRatioView) obj);
                return;
            case 6:
                gf1 gf1 = (gf1) obj;
                Intrinsics.checkNotNullParameter(gf1, "this$0");
                kg8.c("AutoCorrectionProxy", 3, new gf1.i(gf1));
                if (gf1.k) {
                    gf1.c();
                    gf1.l = true;
                    fw4.a(gf1.b, new if1(null, gf1));
                    return;
                }
                return;
            default:
                ej6.a((bj6) obj);
                return;
        }
    }
}
