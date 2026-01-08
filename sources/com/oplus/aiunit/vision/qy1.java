package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.file.WatermarkCode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseWatermarkVM.kt */
/* loaded from: classes10.dex */
public final class qy1 extends Lambda implements Function1<mp6, Unit> {
    final /* synthetic */ py1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qy1(py1 py1) {
        super(1);
        this.this$0 = py1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
        invoke(mp6);
        return Unit.INSTANCE;
    }

    public final void invoke(mp6 mp6) {
        Intrinsics.checkNotNullParameter(mp6, "it");
        this.this$0.q(mp6, WatermarkCode.ADD_WATERMARK);
    }
}
