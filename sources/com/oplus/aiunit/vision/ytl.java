package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TechnologyRenderer.kt */
/* loaded from: classes8.dex */
public final class ytl extends Lambda implements Function0<String> {
    final /* synthetic */ pri.a $bufferMask;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ytl(pri.a aVar) {
        super(0);
        this.$bufferMask = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        pri.a aVar = this.$bufferMask;
        return "[applyBufferMask] bufferMask=" + aVar;
    }
}
