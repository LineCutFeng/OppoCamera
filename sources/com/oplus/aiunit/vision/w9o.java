package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: YuvDrawableRequester.kt */
/* loaded from: classes9.dex */
public final class w9o extends Lambda implements Function0<String> {
    final /* synthetic */ long $start;
    final /* synthetic */ z9o $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w9o(z9o z9o, long j) {
        super(0);
        this.$this_runCatching = z9o;
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[request] decodeYuvImage: mediaId=");
        sb.append(this.$this_runCatching.f12899a.f10713a);
        sb.append(" consume=");
        return gg8.a(System.currentTimeMillis(), this.$start, sb);
    }
}
