package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class t8f extends Lambda implements Function1<qch, Unit> {
    final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t8f(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
        super(1);
        this.this$0 = photoBrightenSectionCompatLHDR;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(qch qch) {
        invoke(qch);
        return Unit.INSTANCE;
    }

    public final void invoke(qch qch) {
        boolean z = true;
        if (qch != null && qch.l) {
            PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.this$0;
            qch qch2 = photoBrightenSectionCompatLHDR.p;
            if (qch2 == null || qch2.e != qch.e) {
                z = false;
            }
            if (!z) {
                photoBrightenSectionCompatLHDR.p = qch;
                PhotoBrightenSectionCompatLHDR.a0(photoBrightenSectionCompatLHDR);
            }
        }
    }
}
