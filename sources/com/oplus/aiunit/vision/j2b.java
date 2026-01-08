package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: InputArgumentsVM.kt */
/* loaded from: classes10.dex */
public final class j2b extends Lambda implements Function0<String> {
    final /* synthetic */ qlc $mediaItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j2b(qlc qlc) {
        super(0);
        this.$mediaItem = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collectForExit] item[path=" + que.b.a(this.$mediaItem.J()) + ",tagFlags=" + rr4.a(Long.valueOf(this.$mediaItem.Q())) + ']';
    }
}
