package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationBottomMenu.kt */
/* loaded from: classes9.dex */
public final class vwf extends Lambda implements Function0<String> {
    final /* synthetic */ zwf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vwf(zwf zwf) {
        super(0);
        this.this$0 = zwf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[ensureMenuView] ensure menu , id : " + this.this$0.e;
    }
}
