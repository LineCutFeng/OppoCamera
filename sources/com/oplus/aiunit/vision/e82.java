package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlurThumbnailLoader.kt */
/* loaded from: classes8.dex */
public final class e82 extends Lambda implements Function0<String> {
    final /* synthetic */ g82 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e82(g82 g82) {
        super(0);
        this.this$0 = g82;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onCreateLoadJob] failed to create resourceKey, path=" + this.this$0.f10488a.b;
    }
}
