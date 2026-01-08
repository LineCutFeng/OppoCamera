package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.ManualMosaicRecord;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicEffector.kt */
/* loaded from: classes10.dex */
public final class v4d extends Lambda implements Function1<mp6, Unit> {
    final /* synthetic */ ManualMosaicRecord $record;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v4d(a aVar, ManualMosaicRecord manualMosaicRecord) {
        super(1);
        this.this$0 = aVar;
        this.$record = manualMosaicRecord;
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
        this.this$0.h.put(this.$record, Boolean.FALSE);
        a.a(this.this$0);
    }
}
