package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class o8f extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o8f(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
        super(0);
        this.this$0 = photoBrightenSectionCompatLHDR;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<notifyStartPresentEventIfNecessary> Send SessionEvent.START_PRESENTEDin " + this.this$0.j + " because current item is not local hdr resource.";
    }
}
