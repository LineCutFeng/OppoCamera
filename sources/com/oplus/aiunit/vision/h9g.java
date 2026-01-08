package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuExecutor.kt */
/* loaded from: classes8.dex */
public final class h9g extends Lambda implements Function0<String> {
    final /* synthetic */ int $action;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h9g(int i) {
        super(0);
        this.$action = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doAction] action: " + this.$action;
    }
}
