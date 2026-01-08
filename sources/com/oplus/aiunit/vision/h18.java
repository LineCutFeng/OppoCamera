package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilterVM.kt */
/* loaded from: classes10.dex */
public final class h18 extends Lambda implements Function0<String> {
    final /* synthetic */ int $argSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h18(int i) {
        super(0);
        this.$argSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "createThumbnailsSink: argSize = " + this.$argSize;
    }
}
