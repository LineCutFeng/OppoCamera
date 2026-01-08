package com.oplus.gallery.photo_page.ui.section.photopagersection;

import com.oplus.aiunit.vision.tx0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class d extends Lambda implements Function0<String> {
    final /* synthetic */ tx0 $animControl;
    final /* synthetic */ float $currentScale;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(tx0 tx0, float f) {
        super(0);
        this.$animControl = tx0;
        this.$currentScale = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onScaleRotateEnd: angle: " + this.$animControl.c().e + ", currentScale: " + this.$currentScale;
    }
}
