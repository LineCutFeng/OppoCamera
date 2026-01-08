package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AVPlayer.kt */
/* loaded from: classes10.dex */
public final class kj extends Lambda implements Function0<String> {
    final /* synthetic */ String $functionTag;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kj(String str) {
        super(0);
        this.$functionTag = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "AVPlayer_" + this.$functionTag;
    }
}
