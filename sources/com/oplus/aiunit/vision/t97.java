package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceStatus;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EnhancerEnhanceBusiness.kt */
/* loaded from: classes10.dex */
public final class t97 extends Lambda implements Function0<String> {
    final /* synthetic */ ImageQualityEnhanceStatus $curStatus;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t97(ImageQualityEnhanceStatus imageQualityEnhanceStatus) {
        super(0);
        this.$curStatus = imageQualityEnhanceStatus;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "isIdle. curStatus: " + this.$curStatus;
    }
}
