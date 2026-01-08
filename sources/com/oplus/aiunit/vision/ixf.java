package com.oplus.aiunit.vision;

import android.view.ViewConfiguration;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSInterceptTouchEventListener.kt */
/* loaded from: classes9.dex */
public final class ixf extends Lambda implements Function0<ViewConfiguration> {
    final /* synthetic */ jxf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ixf(jxf jxf) {
        super(0);
        this.this$0 = jxf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ViewConfiguration invoke() {
        return ViewConfiguration.get(this.this$0.f6084a);
    }
}
