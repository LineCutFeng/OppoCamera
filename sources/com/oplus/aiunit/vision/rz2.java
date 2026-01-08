package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CapsuleTitleView.kt */
/* loaded from: classes10.dex */
public final class rz2 extends Lambda implements Function0<String> {
    final /* synthetic */ String $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rz2(String str) {
        super(0);
        this.$it = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[adjustTitle] SubFullText adjustedTitle:" + this.$it;
    }
}
