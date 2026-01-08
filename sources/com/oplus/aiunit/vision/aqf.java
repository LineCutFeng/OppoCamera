package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsOverlayTouchEventHandler.kt */
/* loaded from: classes9.dex */
public final class aqf extends Lambda implements Function0<String> {
    final /* synthetic */ gqf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aqf(gqf gqf) {
        super(0);
        this.this$0 = gqf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<processOverlayTouchEvent> isHorizontalScroll=" + this.this$0.o + " isVerticalUpScroll=" + this.this$0.p + " isVerticalDownScroll=" + this.this$0.q + " canInterceptDetailsSlideDown=" + this.this$0.u;
    }
}
