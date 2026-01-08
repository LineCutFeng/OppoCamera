package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisSpecificationChecker.kt */
/* loaded from: classes8.dex */
public final class u49 extends Lambda implements Function0<String> {
    final /* synthetic */ String $videoInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u49(String str) {
        super(0);
        this.$videoInfo = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkVideoInfo] get video info failed: " + this.$videoInfo;
    }
}
