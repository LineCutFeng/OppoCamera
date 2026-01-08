package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: YuvDrawableRequester.kt */
/* loaded from: classes9.dex */
public final class x9o extends Lambda implements Function0<String> {
    final /* synthetic */ z9o $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x9o(z9o z9o) {
        super(0);
        this.$this_runCatching = z9o;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[request] open stream failed. mediaId=" + this.$this_runCatching.f12899a.f10713a + ", filePath=" + que.b.a(this.$this_runCatching.f12899a.b) + ']';
    }
}
