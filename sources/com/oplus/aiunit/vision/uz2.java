package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CapsuleTitleView.kt */
/* loaded from: classes10.dex */
public final class uz2 extends Lambda implements Function0<String> {
    final /* synthetic */ String $title;
    final /* synthetic */ int $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uz2(int i, String str) {
        super(0);
        this.$width = i;
        this.$title = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[showLoadingButton] width:" + this.$width + " title:" + this.$title;
    }
}
