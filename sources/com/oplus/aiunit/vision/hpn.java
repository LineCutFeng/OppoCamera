package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.iqa;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkCameraSettingOperator.kt */
/* loaded from: classes10.dex */
public final class hpn extends Lambda implements Function1<File, Unit> {
    final /* synthetic */ zon this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hpn(zon zon) {
        super(1);
        this.this$0 = zon;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(File file) {
        invoke(file);
        return Unit.INSTANCE;
    }

    public final void invoke(File file) {
        Intrinsics.checkNotNullParameter(file, "targetFile");
        iqa.a aVar = this.this$0.c;
        if (aVar != null) {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            aVar.d(MasterWatermarkJsonReader.Background.BACKGROUND_PATH, name);
        }
    }
}
