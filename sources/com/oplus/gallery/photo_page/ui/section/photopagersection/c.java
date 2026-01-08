package com.oplus.gallery.photo_page.ui.section.photopagersection;

import com.oplus.aiunit.vision.tx0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ tx0 $animControl;
    final /* synthetic */ float $currentScale;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(float f, tx0 tx0) {
        super(0);
        this.$currentScale = f;
        this.$animControl = tx0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onScaleRotateEnd] correct scale " + this.$currentScale + ", minScale = " + this.$animControl.g().invoke().floatValue() + ", maxScale = " + this.$animControl.k().invoke().floatValue();
    }
}
