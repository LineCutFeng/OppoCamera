package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: YuvBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class m9o extends Lambda implements Function0<String> {
    final /* synthetic */ o9o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m9o(o9o o9o) {
        super(0);
        this.this$0 = o9o;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getBitmapFromCache] error! mediaId=$" + this.this$0.b.d();
    }
}
