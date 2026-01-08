package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoParser.kt */
/* loaded from: classes11.dex */
public final class jhn extends Lambda implements Function0<String> {
    final /* synthetic */ egn $info;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jhn(egn egn) {
        super(0);
        this.$info = egn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[parseByFilePath] info: " + this.$info;
    }
}
