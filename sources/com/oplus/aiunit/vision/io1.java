package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseConditionManager.kt */
/* loaded from: classes9.dex */
public final class io1 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $disallowSync;
    final /* synthetic */ String $tag;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public io1(boolean z, String str) {
        super(0);
        this.$disallowSync = z;
        this.$tag = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "requestDisallowSync disallowSync=" + this.$disallowSync + " tag=" + this.$tag;
    }
}
