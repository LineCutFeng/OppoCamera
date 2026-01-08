package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class nwg extends Lambda implements Function0<String> {
    final /* synthetic */ vvg.h $slotViewData;
    final /* synthetic */ d $this_setupPhotoTipsOverlay;
    final /* synthetic */ vvg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nwg(d dVar, vvg.h hVar, vvg vvg) {
        super(0);
        this.$this_setupPhotoTipsOverlay = dVar;
        this.$slotViewData = hVar;
        this.this$0 = vvg;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[setupPhotoTipsOverlay] ignore setup, slotViewData has changed, slot=");
        sb.append(this.$this_setupPhotoTipsOverlay.b);
        sb.append(", oldViewData=");
        sb.append(this.$slotViewData);
        sb.append(", newViewData=");
        vvg vvg = this.this$0;
        d dVar = this.$this_setupPhotoTipsOverlay;
        vvg.getClass();
        sb.append(vvg.t(dVar));
        return sb.toString();
    }
}
