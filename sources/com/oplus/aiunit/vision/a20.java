package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class a20 extends Lambda implements Function0<String> {
    final /* synthetic */ String $existedJsonConfig;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a20(String str) {
        super(0);
        this.$existedJsonConfig = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("upgradeInnerStyle: existed empty->");
        String str = this.$existedJsonConfig;
        sb.append(str == null || str.length() == 0);
        return sb.toString();
    }
}
