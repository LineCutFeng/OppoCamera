package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicSection.kt */
/* loaded from: classes10.dex */
public final class h5d extends Lambda implements Function0<String> {
    final /* synthetic */ MosaicSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h5d(MosaicSection mosaicSection) {
        super(0);
        this.this$0 = mosaicSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[checkScanStatus] timeout, sensitiveDetection=");
        MosaicSection mosaicSection = this.this$0;
        COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
        sb.append(mosaicSection.G0());
        return sb.toString();
    }
}
