package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TechnologyRenderer.kt */
/* loaded from: classes8.dex */
public final class cul extends Lambda implements Function0<String> {
    final /* synthetic */ pri.c $clipBound;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cul(pri.c cVar) {
        super(0);
        this.$clipBound = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        pri.c cVar = this.$clipBound;
        return "[applyClipBound] empty clip bound, no content! clipBound=" + cVar;
    }
}
