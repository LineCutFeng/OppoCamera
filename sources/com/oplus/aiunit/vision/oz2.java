package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CapsuleTextView.kt */
/* loaded from: classes9.dex */
public final class oz2 extends Lambda implements Function0<String> {
    final /* synthetic */ String $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oz2(String str) {
        super(0);
        this.$it = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[adjustTitle] OnlySubLeft adjustedTitle:" + this.$it;
    }
}
