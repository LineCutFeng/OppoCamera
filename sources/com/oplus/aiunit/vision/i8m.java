package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class i8m extends Lambda implements Function0<String> {
    final /* synthetic */ z7m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i8m(z7m z7m) {
        super(0);
        this.this$0 = z7m;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onCreateLoadJob] ignore, originalMediaItem not found, path=" + this.this$0.f10488a.b;
    }
}
