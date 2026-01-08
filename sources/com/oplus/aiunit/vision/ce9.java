package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class ce9 extends Lambda implements Function0<String> {
    final /* synthetic */ nc9 $exceptState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ce9(nc9 nc9) {
        super(0);
        this.$exceptState = nc9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<closeExpressionOptimized> optimized image has already cached. update texture directly. exceptState=" + this.$exceptState + FilenameUtils.EXTENSION_SEPARATOR;
    }
}
