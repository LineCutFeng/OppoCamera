package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class n7 extends Lambda implements Function0<String> {
    final /* synthetic */ Map.Entry<String, List<String>> $it;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map$Entry<java.lang.String, ? extends java.util.List<java.lang.String>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n7(Map.Entry<String, ? extends List<String>> entry) {
        super(0);
        this.$it = entry;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$it.getValue(), new StringBuilder("executeVerifying: before verifying, each face ref size = "));
    }
}
