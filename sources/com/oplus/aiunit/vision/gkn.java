package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTypeUtils.kt */
/* loaded from: classes11.dex */
public final class gkn extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $ex;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gkn(Throwable th) {
        super(0);
        this.$ex = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[parseCodecType] exception: " + this.$ex;
    }
}
