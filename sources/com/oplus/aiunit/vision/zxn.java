package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkPersonalizedEditVM.kt */
/* loaded from: classes10.dex */
public final class zxn extends Lambda implements Function2<WatermarkMasterStyle, iqa, Unit> {
    final /* synthetic */ String $styleId;
    final /* synthetic */ vxn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zxn(vxn vxn, String str) {
        super(2);
        this.this$0 = vxn;
        this.$styleId = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(WatermarkMasterStyle watermarkMasterStyle, iqa iqa) {
        invoke(watermarkMasterStyle, iqa);
        return Unit.INSTANCE;
    }

    public final void invoke(WatermarkMasterStyle watermarkMasterStyle, iqa iqa) {
        vxn vxn = this.this$0;
        vxn.r = iqa;
        vxn.A(watermarkMasterStyle, this.$styleId);
    }
}
