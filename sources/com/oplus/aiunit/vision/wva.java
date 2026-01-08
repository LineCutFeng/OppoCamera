package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceSection.kt */
/* loaded from: classes10.dex */
public final class wva extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isEnhancing;
    final /* synthetic */ ImageQualityEnhanceSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wva(boolean z, ImageQualityEnhanceSection imageQualityEnhanceSection) {
        super(0);
        this.$isEnhancing = z;
        this.this$0 = imageQualityEnhanceSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onThumbnailChanged] isEnhancing=");
        sb.append(this.$isEnhancing);
        sb.append(" hasEffectView=");
        ImageQualityEnhanceSection imageQualityEnhanceSection = this.this$0;
        doj doj = ImageQualityEnhanceSection.C;
        sb.append(imageQualityEnhanceSection.x0().d != null);
        return sb.toString();
    }
}
