package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vvg;
import com.oplus.gallery.photopager.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class lwg extends Lambda implements Function0<String> {
    final /* synthetic */ vvg.h $slotViewData;
    final /* synthetic */ d $this_setupPhotoTipsOverlay;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lwg(d dVar, vvg.h hVar) {
        super(0);
        this.$this_setupPhotoTipsOverlay = dVar;
        this.$slotViewData = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setupPhotoTipsOverlay] ignore update, no tips, slot=" + this.$this_setupPhotoTipsOverlay.b + ", viewData=" + this.$slotViewData;
    }
}
