package com.oplus.aiunit.vision;

import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlockingConfigWriter.kt */
/* loaded from: classes9.dex */
public final class k72 extends Lambda implements Function1<String, yp4<?>> {
    final /* synthetic */ j72 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k72(j72 j72) {
        super(1);
        this.this$0 = j72;
    }

    public final yp4<?> invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return (yp4) ((HashMap) this.this$0.e.getValue()).get(str);
    }
}
