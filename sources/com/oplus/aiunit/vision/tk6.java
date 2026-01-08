package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: EditorImageTransitionManager.kt */
/* loaded from: classes10.dex */
public final class tk6 extends Lambda implements Function0<String> {
    final /* synthetic */ float $limitScale;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tk6(float f) {
        super(0);
        this.$limitScale = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tue.b(new StringBuilder("[getFinalDisplayRect] Wrong limitScale! limitScale="), this.$limitScale, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
