package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.codec.player.adapter.SessionPlayerWrapper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SessionPlayerWrapper.kt */
/* loaded from: classes10.dex */
public final class zzj extends Lambda implements Function0<String> {
    final /* synthetic */ SessionPlayerWrapper this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zzj(SessionPlayerWrapper sessionPlayerWrapper) {
        super(0);
        this.this$0 = sessionPlayerWrapper;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[releaseInternal] controllerFuture:" + this.this$0.h + " player=" + this.this$0.m;
    }
}
