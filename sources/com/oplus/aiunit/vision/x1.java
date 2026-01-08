package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeOptimizer.kt */
/* loaded from: classes10.dex */
public final class x1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ y15 $keyInfo;
    final /* synthetic */ List<y15> $list;
    final /* synthetic */ m2 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.y15> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x1(m2 m2Var, y15 y15, List<? extends y15> list) {
        super(0);
        this.this$0 = m2Var;
        this.$keyInfo = y15;
        this.$list = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.e.put(this.$keyInfo, this.$list);
    }
}
