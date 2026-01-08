package com.oplus.gallery.photoeditor.editingvvm.watermarkCamera;

import com.oplus.aiunit.vision.c21;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkCameraSection.kt */
/* loaded from: classes10.dex */
public final class e extends Lambda implements Function0<String> {
    final /* synthetic */ WatermarkCameraSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(WatermarkCameraSection watermarkCameraSection) {
        super(0);
        this.this$0 = watermarkCameraSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return c21.b(new StringBuilder("onItemMaskClick isClosing "), this.this$0.R0, "，return");
    }
}
