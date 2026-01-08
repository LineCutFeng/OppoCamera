package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterSection.kt */
/* loaded from: classes10.dex */
public final class qtn extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isFromWatermarkDownloadLoader;
    final /* synthetic */ WatermarkMasterSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qtn(boolean z, WatermarkMasterSection watermarkMasterSection) {
        super(0);
        this.$isFromWatermarkDownloadLoader = z;
        this.this$0 = watermarkMasterSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[downloadRestrictWatermark] refreshWatermarkTypeState, isFromWatermarkDownloadLoader:" + this.$isFromWatermarkDownloadLoader + ", isUiConfigChange" + this.this$0.d0;
    }
}
