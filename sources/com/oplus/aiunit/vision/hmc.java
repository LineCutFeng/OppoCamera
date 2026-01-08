package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaPlayerFactory.kt */
/* loaded from: classes8.dex */
public final class hmc extends Lambda implements Function0<String> {
    final /* synthetic */ qwb $mediaItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hmc(qwb qwb) {
        super(0);
        this.$mediaItem = qwb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[selectPlayer] id = " + this.$mediaItem.z() + ", it's not OLivePhoto or LocalVideo";
    }
}
