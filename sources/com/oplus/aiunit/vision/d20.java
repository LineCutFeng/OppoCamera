package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class d20 extends Lambda implements Function0<String> {
    final /* synthetic */ List<z1b> $innerStyleConfigs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d20(List<z1b> list) {
        super(0);
        this.$innerStyleConfigs = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$innerStyleConfigs, new StringBuilder("upgradeInnerStyle: delete style by user; inner configSize->"));
    }
}
