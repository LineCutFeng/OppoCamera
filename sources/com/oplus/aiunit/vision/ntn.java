package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterSection.kt */
/* loaded from: classes10.dex */
public final class ntn extends Lambda implements Function0<Boolean> {
    final /* synthetic */ WatermarkMasterSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ntn(WatermarkMasterSection watermarkMasterSection) {
        super(0);
        this.this$0 = watermarkMasterSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        WatermarkMasterSection watermarkMasterSection = this.this$0;
        int i = WatermarkMasterSection.F0;
        return (Boolean) han.d(watermarkMasterSection.j, "WatermarkMasterVM/QueryIsDrawingWatermark", new Object[0]);
    }
}
