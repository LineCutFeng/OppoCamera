package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetails.kt */
/* loaded from: classes7.dex */
public final class umf extends Lambda implements Function0<String> {
    final /* synthetic */ String $focalLengthStr;
    final /* synthetic */ xmf $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public umf(xmf xmf, String str) {
        super(0);
        this.$this_runCatching = xmf;
        this.$focalLengthStr = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getItemActualFocalLength   path: " + this.$this_runCatching.e.b + ", denominator == 0: " + this.$focalLengthStr;
    }
}
