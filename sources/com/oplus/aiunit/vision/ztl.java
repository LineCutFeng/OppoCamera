package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TechnologyRenderer.kt */
/* loaded from: classes8.dex */
public final class ztl extends Lambda implements Function0<String> {
    final /* synthetic */ pri.b $clearBuffer;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ztl(pri.b bVar) {
        super(0);
        this.$clearBuffer = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        pri.b bVar = this.$clearBuffer;
        return "[applyClearBuffer] clearBuffer=" + bVar;
    }
}
