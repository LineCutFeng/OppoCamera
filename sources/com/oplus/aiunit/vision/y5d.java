package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicSensitiveDetector.kt */
/* loaded from: classes10.dex */
public final class y5d extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ w5d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y5d(w5d w5d) {
        super(1);
        this.this$0 = w5d;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        if (z) {
            this.this$0.e(MosaicStatus.SensitiveDetection.f.f14835a);
        } else {
            this.this$0.e(MosaicStatus.SensitiveDetection.g.f14836a);
        }
    }
}
