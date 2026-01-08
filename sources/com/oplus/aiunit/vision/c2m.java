package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final class c2m extends Lambda implements Function0<String> {
    final /* synthetic */ int $anchorPosition;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c2m(int i) {
        super(0);
        this.$anchorPosition = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[animExpandCenter] viewData not found, anchorPosition=" + this.$anchorPosition;
    }
}
