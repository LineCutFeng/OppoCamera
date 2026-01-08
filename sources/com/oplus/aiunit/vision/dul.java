package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TechnologyRenderer.kt */
/* loaded from: classes8.dex */
public final class dul extends Lambda implements Function0<String> {
    final /* synthetic */ pri.d $colorBlend;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dul(pri.d dVar) {
        super(0);
        this.$colorBlend = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        pri.d dVar = this.$colorBlend;
        return "[applyColorBlend] colorBlend=" + dVar;
    }
}
