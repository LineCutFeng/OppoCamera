package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: AIGCFuncGuard.kt */
/* loaded from: classes8.dex */
public final class kc extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isSellMode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kc(boolean z) {
        super(0);
        this.$isSellMode = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lg2.c(new StringBuilder("[notNeedCheckLogin] no check login. sellMode="), this.$isSellMode, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
