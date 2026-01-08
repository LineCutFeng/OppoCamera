package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EffectFactory.kt */
/* loaded from: classes8.dex */
public final class j07 extends Lambda implements Function0<String> {
    final /* synthetic */ List<Integer> $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j07(List<Integer> list) {
        super(0);
        this.$it = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$it, new StringBuilder("[createCoordinator] skip create , video size : "));
    }
}
