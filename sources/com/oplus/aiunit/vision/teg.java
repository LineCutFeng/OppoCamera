package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuTextTips.kt */
/* loaded from: classes9.dex */
public final class teg extends Lambda implements Function0<String> {
    final /* synthetic */ int $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public teg(int i) {
        super(0);
        this.$this_apply = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("[computeHorizontalOffset] textTip horizontal offset = "), this.$this_apply, " px");
    }
}
