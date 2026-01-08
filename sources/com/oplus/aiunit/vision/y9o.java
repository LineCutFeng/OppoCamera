package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: YuvDrawableRequester.kt */
/* loaded from: classes9.dex */
public final class y9o extends Lambda implements Function0<String> {
    final /* synthetic */ z9o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y9o(z9o z9o) {
        super(0);
        this.this$0 = z9o;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[request] YuvImage decode failed. mediaId=");
        sb.append(this.this$0.f12899a.f10713a);
        sb.append(", filePath=");
        return q62.a(que.b, this.this$0.f12899a.b, sb);
    }
}
