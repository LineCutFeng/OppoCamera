package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.iqa;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkElement;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkCameraSettingOperator.kt */
/* loaded from: classes10.dex */
public final class ipn extends Lambda implements Function1<File, Unit> {
    final /* synthetic */ int $i;
    final /* synthetic */ List<WatermarkElement> $textElements;
    final /* synthetic */ zon this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ipn(zon zon, List<WatermarkElement> list, int i) {
        super(1);
        this.this$0 = zon;
        this.$textElements = list;
        this.$i = i;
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
        String name = file.getName();
        zon zon = this.this$0;
        List<WatermarkElement> list = this.$textElements;
        int i = this.$i;
        iqa.a aVar = zon.c;
        if (aVar != null) {
            int id = list.get(i).getId();
            Intrinsics.checkNotNull(name);
            aVar.f(id, MasterWatermarkJsonReader.ElementPaintChild.FONT, name);
        }
        iqa.a aVar2 = zon.c;
        if (aVar2 != null) {
            aVar2.a(list.get(i).getId(), 1, MasterWatermarkJsonReader.ElementPaintChild.FONT_TYPE);
        }
    }
}
