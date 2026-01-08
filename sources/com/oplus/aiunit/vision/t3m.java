package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineLayoutManager.kt */
/* loaded from: classes9.dex */
public final class t3m extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t3m(int i, Throwable th) {
        super(0);
        this.$position = i;
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[layoutByAnchorPos] Failed to get view from RecyclerView position : " + this.$position + " , cause " + this.$it;
    }
}
