package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareUtils.kt */
/* loaded from: classes8.dex */
public final class o9k extends Lambda implements Function0<String> {
    final /* synthetic */ fue $path;
    final /* synthetic */ qlc $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o9k(fue fue, qlc qlc) {
        super(0);
        this.$path = fue;
        this.$this_apply = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateShareIntentContents: path=" + this.$path + ", mediaId=" + this.$this_apply.F();
    }
}
