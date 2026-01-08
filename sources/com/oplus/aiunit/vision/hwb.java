package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalMediaDataHelper.kt */
/* loaded from: classes8.dex */
public final class hwb extends Lambda implements Function0<String> {
    final /* synthetic */ qwb $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hwb(qwb qwb) {
        super(0);
        this.$it = qwb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "preLoadMediaItem, mediaItem=" + this.$it;
    }
}
