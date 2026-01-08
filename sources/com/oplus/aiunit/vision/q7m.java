package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDecoder.kt */
/* loaded from: classes8.dex */
public final class q7m extends Lambda implements Function0<String> {
    final /* synthetic */ n7m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q7m(n7m n7m) {
        super(0);
        this.this$0 = n7m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getImageFromDiskCache] Hdr photo(" + que.b.a(this.this$0.f7480a.f8553a.toString()) + ") has no gainmap. Need re-decode.";
    }
}
