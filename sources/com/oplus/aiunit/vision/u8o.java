package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: YUVDrawableLoader.kt */
/* loaded from: classes8.dex */
public final class u8o extends Lambda implements Function0<String> {
    final /* synthetic */ x8o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u8o(x8o x8o) {
        super(0);
        this.this$0 = x8o;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "requestContentBitmap. failed to create resourceKey, path=" + this.this$0.f10488a.b;
    }
}
