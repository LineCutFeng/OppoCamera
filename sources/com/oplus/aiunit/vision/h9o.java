package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: YuvBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class h9o extends Lambda implements Function0<String> {
    final /* synthetic */ o9o $this_run;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h9o(o9o o9o) {
        super(0);
        this.$this_run = o9o;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "decodeLocalFile. decodeOriginal failed bimap is null. mediaId=" + this.$this_run.b.d();
    }
}
