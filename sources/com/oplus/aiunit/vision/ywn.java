package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.SelectedType;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* loaded from: classes10.dex */
public final class ywn extends Lambda implements Function0<String> {
    final /* synthetic */ SelectedType $newSelectedType;
    final /* synthetic */ WatermarkPersonalizedEditSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ywn(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection, SelectedType selectedType) {
        super(0);
        this.this$0 = watermarkPersonalizedEditSection;
        this.$newSelectedType = selectedType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[bottomToolFrameEditLayoutItemClick] return，isPreviewAnimationRunning: ");
        WatermarkPersonalizedEditSection watermarkPersonalizedEditSection = this.this$0;
        int i = WatermarkPersonalizedEditSection.i1;
        sb.append(watermarkPersonalizedEditSection.Q0());
        sb.append("， selectedType: ");
        sb.append(this.this$0.C0);
        sb.append("， newSelectedType: ");
        sb.append(this.$newSelectedType);
        return sb.toString();
    }
}
