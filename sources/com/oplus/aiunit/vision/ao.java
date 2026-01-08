package com.oplus.aiunit.vision;

import com.oplus.cloudkitlib.metadata.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsMetadataFlow.kt */
/* loaded from: classes7.dex */
public final class ao extends Lambda implements Function0<Boolean> {
    final /* synthetic */ int $source;
    final /* synthetic */ a<wn<?>> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ao(a<wn<?>> aVar, int i) {
        super(0);
        this.this$0 = aVar;
        this.$source = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(this.this$0.b.a(this.$source).b);
    }
}
