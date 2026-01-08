package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DirectionAnimationElement.kt */
/* loaded from: classes9.dex */
public final class ck5 extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;
    final /* synthetic */ dk5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ck5(dk5 dk5, Throwable th) {
        super(0);
        this.this$0 = dk5;
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("observer in:");
        sb.append(this.this$0);
        sb.append(" error:");
        return hb5.b(this.$it, sb);
    }
}
