package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mcf;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCloudSyncViewModel.kt */
/* loaded from: classes7.dex */
public final class ncf extends Lambda implements Function0<mcf.a> {
    final /* synthetic */ Function1<Integer, qlc> $mediaItemGetter;
    final /* synthetic */ mcf this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends com.oplus.aiunit.vision.qlc> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ncf(mcf mcf, Function1<? super Integer, ? extends qlc> function1) {
        super(0);
        this.this$0 = mcf;
        this.$mediaItemGetter = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final mcf.a invoke() {
        mcf mcf = this.this$0;
        return new mcf.a(mcf.c, mcf.d, this.$mediaItemGetter);
    }
}
