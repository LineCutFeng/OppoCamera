package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: EditorImageTransitionManager.kt */
/* loaded from: classes10.dex */
public final class pk6 extends Lambda implements Function0<String> {
    final /* synthetic */ int $imageHeight;
    final /* synthetic */ int $imageWidth;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pk6(int i, int i2) {
        super(0);
        this.$imageWidth = i;
        this.$imageHeight = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getFinalDisplayRect] invalid size! imageWidth=");
        sb.append(this.$imageWidth);
        sb.append(", imageHeight=");
        return kj1.a(sb, this.$imageHeight, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
