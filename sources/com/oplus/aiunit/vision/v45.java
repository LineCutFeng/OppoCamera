package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DataOperationProcessor.kt */
/* loaded from: classes9.dex */
public final class v45 extends Lambda implements Function0<String> {
    final /* synthetic */ s45 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v45(s45 s45) {
        super(0);
        this.this$0 = s45;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("processBatchDiff:start batch cost=");
        long j = this.this$0.c;
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - j);
        sb.append(' ');
        sb.append(this.this$0.c);
        return sb.toString();
    }
}
