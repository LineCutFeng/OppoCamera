package com.oplus.gallery.cshot_page.ui.section.cshotpagersection;

import android.view.View;
import com.oplus.aiunit.vision.iq2;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.vbb;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPagerSection.kt */
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function1<ListViewModel<qlc, vbb>.a, Unit> {
    final /* synthetic */ CShotPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(CShotPagerSection cShotPagerSection) {
        super(1);
        this.this$0 = cShotPagerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ListViewModel<qlc, vbb>.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(ListViewModel<qlc, vbb>.a aVar) {
        if (aVar != null) {
            CShotPagerSection cShotPagerSection = this.this$0;
            boolean z = cShotPagerSection.g != cShotPagerSection.D().getTotalSize();
            SectionDiffer<qlc> sectionDiffer = aVar.b;
            if (sectionDiffer != null) {
                sectionDiffer.b(this.this$0.i);
            }
            this.this$0.b0();
            CShotPagerSection.W(this.this$0);
            if (z) {
                CShotPagerSection cShotPagerSection2 = this.this$0;
                int i = cShotPagerSection2.g;
                iq2 iq2 = cShotPagerSection2.u;
                if (i != 0) {
                    View view = cShotPagerSection2.d;
                    if (view != null) {
                        view.removeCallbacks(iq2);
                    }
                    CShotPagerSection cShotPagerSection3 = this.this$0;
                    View view2 = cShotPagerSection3.d;
                    if (view2 != null) {
                        view2.postDelayed(cShotPagerSection3.u, 500);
                    }
                } else {
                    iq2.run();
                }
                CShotPagerSection cShotPagerSection4 = this.this$0;
                cShotPagerSection4.g = cShotPagerSection4.D().getTotalSize();
            }
        }
    }
}
