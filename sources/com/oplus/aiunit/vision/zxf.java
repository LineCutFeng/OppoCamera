package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class zxf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $show;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zxf(boolean z) {
        super(0);
        this.$show = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lg2.c(new StringBuilder("[onContentLoadingShowStateChanged]  show="), this.$show, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
