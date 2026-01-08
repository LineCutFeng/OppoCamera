package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.technologies.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class nen extends Lambda implements Function0<Unit> {
    final /* synthetic */ jen this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nen(jen jen) {
        super(0);
        this.this$0 = jen;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        gs7 gs7 = this.this$0.m;
        if (gs7 != null) {
            gs7.close();
        }
        ((i) this.this$0.n.getValue()).close();
        this.this$0.m = null;
    }
}
