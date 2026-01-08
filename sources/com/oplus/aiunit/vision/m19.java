package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifForOliveThumbnailLoader.kt */
/* loaded from: classes10.dex */
public final class m19 extends Lambda implements Function0<String> {
    final /* synthetic */ n19 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m19(n19 n19) {
        super(0);
        this.this$0 = n19;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onCreateLoadJob] error to request bitmap, timeMs=" + this.this$0.h.b;
    }
}
