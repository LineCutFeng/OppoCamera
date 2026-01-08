package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AVPlayerLoader.kt */
/* loaded from: classes8.dex */
public final class zj extends Lambda implements Function0<String> {
    final /* synthetic */ sxi $resourceKey;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zj(sxi sxi) {
        super(0);
        this.$resourceKey = sxi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onCreateLoadJob] failed to request AVPlayer, resourceKey=" + this.$resourceKey + ';';
    }
}
