package com.oplus.aiunit.vision;

import com.oplus.gallery.business.renderer.olive.OLiveState;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSection.kt */
/* loaded from: classes9.dex */
public final class c8f extends Lambda implements Function1<OLiveState, Unit> {
    final /* synthetic */ PhotoBrightenSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c8f(PhotoBrightenSection photoBrightenSection) {
        super(1);
        this.this$0 = photoBrightenSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(OLiveState oLiveState) {
        invoke(oLiveState);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001c, code lost:
        if (com.oplus.aiunit.vision.vlc.n(r0.f14564a) == true) goto L_0x0020;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.gallery.business.renderer.olive.OLiveState r4) {
        /*
            r3 = this;
            com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection r0 = r3.this$0
            int r1 = com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection.r
            java.lang.Object r0 = r0.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r0
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r0 = r0.H()
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r0 = com.oplus.aiunit.vision.e7j.f(r0)
            r1 = 0
            if (r0 == 0) goto L_0x001f
            com.oplus.aiunit.vision.qlc r0 = r0.f14564a
            boolean r0 = com.oplus.aiunit.vision.vlc.n(r0)
            r2 = 1
            if (r0 != r2) goto L_0x001f
            goto L_0x0020
        L_0x001f:
            r2 = r1
        L_0x0020:
            if (r2 == 0) goto L_0x0023
            return
        L_0x0023:
            com.oplus.gallery.business.renderer.olive.OLiveState r0 = com.oplus.gallery.business.renderer.olive.OLiveState.VIDEO
            if (r4 != r0) goto L_0x002d
            com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection r3 = r3.this$0
            r3.j0(r1)
            goto L_0x003e
        L_0x002d:
            com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection r4 = r3.this$0
            boolean r4 = r4.i0()
            if (r4 == 0) goto L_0x003e
            com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection r3 = r3.this$0
            boolean r4 = r3.f0()
            r3.j0(r4)
        L_0x003e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c8f.invoke(com.oplus.gallery.business.renderer.olive.OLiveState):void");
    }
}
