package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateSection.kt */
/* loaded from: classes10.dex */
public final class l27 extends Lambda implements Function0<String> {
    final /* synthetic */ cue $passerbyStatus;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l27(cue cue) {
        super(0);
        this.$passerbyStatus = cue;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onLoadingStart status:" + this.$passerbyStatus;
    }
}
