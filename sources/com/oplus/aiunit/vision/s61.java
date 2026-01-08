package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ArraysExt.kt */
/* loaded from: classes9.dex */
public final class s61 extends Lambda implements Function0<String> {
    final /* synthetic */ int $height;
    final /* synthetic */ int $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s61(int i, int i2) {
        super(0);
        this.$width = i;
        this.$height = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<rotateTable> resolution is wrong:[");
        sb.append(this.$width);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        return cic.a(sb, this.$height, "], wont rotate.");
    }
}
