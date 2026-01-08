package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifImageDecoder.kt */
/* loaded from: classes10.dex */
public final class w19 extends Lambda implements Function0<String> {
    final /* synthetic */ v19 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w19(v19 v19) {
        super(0);
        this.this$0 = v19;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "Invalid targetSize: " + this.this$0.f11065a;
    }
}
