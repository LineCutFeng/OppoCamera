package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import com.oplus.tblplayer.monitor.ErrorCode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class z8f extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z8f(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
        super(1);
        this.this$0 = photoBrightenSectionCompatLHDR;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(a aVar) {
        pba pba;
        f v5;
        pba pba2;
        f v52;
        boolean z = aVar.a(a.e.b) || Intrinsics.areEqual(PhotoBrightenSectionCompatLHDR.c0(this.this$0).K().q.getValue(), Boolean.TRUE);
        PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.this$0;
        COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
        if (photoBrightenSectionCompatLHDR.l0()) {
            PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR2 = this.this$0;
            if (!(!photoBrightenSectionCompatLHDR2.n0() || (pba2 = photoBrightenSectionCompatLHDR2.e) == null || (v52 = pba2.v5()) == null)) {
                v52.c(IScreen.EdrScene.IMAGE_EDR_ENTER, ((Number) photoBrightenSectionCompatLHDR2.x.getValue()).intValue(), 300);
            }
            PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR3 = this.this$0;
            if (!(!photoBrightenSectionCompatLHDR3.n0() || (pba = photoBrightenSectionCompatLHDR3.e) == null || (v5 = pba.v5()) == null)) {
                v5.c(IScreen.EdrScene.IMAGE_EDR_EXIT, ErrorCode.REASON_TEE, 300);
            }
        }
        this.this$0.o0(!z, true);
    }
}
