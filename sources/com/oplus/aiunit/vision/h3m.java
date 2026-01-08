package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final class h3m extends Lambda implements Function0<String> {
    final /* synthetic */ int $newState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h3m(int i) {
        super(0);
        this.$newState = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onThumbLineScrollStateChanged] newState=" + this.$newState;
    }
}
