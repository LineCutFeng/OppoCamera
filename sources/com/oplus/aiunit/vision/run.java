package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class run extends Lambda implements Function2<WatermarkMasterStyle, iqa, Unit> {
    final /* synthetic */ boolean $isDownloadUpdate;
    final /* synthetic */ String $styleId;
    final /* synthetic */ g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public run(g gVar, String str, boolean z) {
        super(2);
        this.this$0 = gVar;
        this.$styleId = str;
        this.$isDownloadUpdate = z;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(WatermarkMasterStyle watermarkMasterStyle, iqa iqa) {
        invoke(watermarkMasterStyle, iqa);
        return Unit.INSTANCE;
    }

    public final void invoke(WatermarkMasterStyle watermarkMasterStyle, iqa iqa) {
        g gVar = this.this$0;
        String str = this.$styleId;
        boolean z = this.$isDownloadUpdate;
        int i = g.v0;
        gVar.t0(str, z, watermarkMasterStyle, iqa);
        this.this$0.P = iqa;
    }
}
