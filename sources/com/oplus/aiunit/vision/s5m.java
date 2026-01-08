package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailLoader.kt */
/* loaded from: classes8.dex */
public final class s5m extends Lambda implements Function0<String> {
    final /* synthetic */ r5m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s5m(r5m r5m) {
        super(0);
        this.this$0 = r5m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "ThumbnailLoader.mediaId=" + this.this$0.f10488a.F() + ".thumbType=" + this.this$0.i + ".stp=" + this.this$0.k;
    }
}
