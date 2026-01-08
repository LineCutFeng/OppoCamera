package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RenderPass.kt */
/* loaded from: classes8.dex */
public final class qri extends Lambda implements Function0<String> {
    final /* synthetic */ String $log;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qri(String str) {
        super(0);
        this.$log = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lda.b("[getProgram] failed to compile shaders,  log=", this.$log);
    }
}
