package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapAdapterImpl.kt */
/* loaded from: classes9.dex */
public final class c6c extends Lambda implements Function0<String> {
    final /* synthetic */ e6c this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c6c(e6c e6c) {
        super(0);
        this.this$0 = e6c;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "captureMapRegion: map is null, do nothing return: " + this.this$0.l;
    }
}
