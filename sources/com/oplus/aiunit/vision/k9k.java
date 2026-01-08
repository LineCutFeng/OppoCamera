package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareUtils.kt */
/* loaded from: classes8.dex */
public final class k9k extends Lambda implements Function0<String> {
    final /* synthetic */ Set<fue> $shareItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k9k(Set<fue> set) {
        super(0);
        this.$shareItem = set;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "setShareDeleteItems: size: " + this.$shareItem.size();
    }
}
