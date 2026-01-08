package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyleKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditVM.kt */
/* loaded from: classes10.dex */
public final class wxn extends Lambda implements Function0<String> {
    final /* synthetic */ WatermarkMasterStyle $style;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wxn(WatermarkMasterStyle watermarkMasterStyle) {
        super(0);
        this.$style = watermarkMasterStyle;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "MasterStyleDebug:[changeStyleJson] newStyle = " + WatermarkMasterStyleKt.toJsonString(this.$style);
    }
}
