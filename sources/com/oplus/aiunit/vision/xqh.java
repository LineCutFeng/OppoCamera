package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.presentation.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationSwitchProcessor.kt */
/* loaded from: classes8.dex */
public final class xqh extends Lambda implements Function0<String> {
    final /* synthetic */ int $fromIndex;
    final /* synthetic */ int $toIndex;
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xqh(int i, int i2, b bVar) {
        super(0);
        this.$fromIndex = i;
        this.$toIndex = i2;
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "prepareSwitchAnimation fromIndex:" + this.$fromIndex + " toIndex:" + this.$toIndex + " lastPresentation:" + this.this$0.b.e + " curPresentation:" + this.this$0.b.d;
    }
}
