package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditSection.kt */
/* loaded from: classes10.dex */
public final class axn extends Lambda implements Function0<String> {
    final /* synthetic */ Rect $rect;
    final /* synthetic */ int $x;
    final /* synthetic */ int $y;
    final /* synthetic */ WatermarkPersonalizedEditSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public axn(int i, int i2, Rect rect, WatermarkPersonalizedEditSection watermarkPersonalizedEditSection) {
        super(0);
        this.$x = i;
        this.$y = i2;
        this.$rect = rect;
        this.this$0 = watermarkPersonalizedEditSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[clickInTextEditImageBtn] click position and btn rect: x: " + this.$x + ", y: " + this.$y + ", rect: " + this.$rect + ", offsetX: " + this.this$0.O0 + ", offsetY: " + this.this$0.P0;
    }
}
