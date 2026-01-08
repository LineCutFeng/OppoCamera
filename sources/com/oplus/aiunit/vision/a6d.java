package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicSensitiveDetector.kt */
/* loaded from: classes10.dex */
public final class a6d extends Lambda implements Function0<String> {
    final /* synthetic */ MosaicStatus.b $region;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a6d(MosaicStatus.b bVar) {
        super(0);
        this.$region = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[generateHighlightBitmap] invalid regionData(" + this.$region + ')';
    }
}
