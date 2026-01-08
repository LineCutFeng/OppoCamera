package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkSection.kt */
/* loaded from: classes10.dex */
public final class yyn extends Lambda implements Function0<Boolean> {
    final /* synthetic */ WatermarkSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yyn(WatermarkSection watermarkSection) {
        super(0);
        this.this$0 = watermarkSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        WatermarkSection watermarkSection = this.this$0;
        doj doj = WatermarkSection.X;
        return Boolean.valueOf(watermarkSection.i0().f.a());
    }
}
