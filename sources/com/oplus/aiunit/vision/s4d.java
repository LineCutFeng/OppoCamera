package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicEffector.kt */
/* loaded from: classes10.dex */
public final class s4d extends Lambda implements Function0<String> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s4d(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onManualMosaicEffectRendered] waitingPositions=");
        u4c.b(this.this$0.e, sb, ",isManualBrushFinished=");
        a aVar = this.this$0;
        sb.append(aVar.g.get(aVar.f));
        return sb.toString();
    }
}
