package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class yvf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $onlyUseCache;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yvf(boolean z) {
        super(0);
        this.$onlyUseCache = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadPreviewShotThumbnail] previewShot load start, onlyUseCache=" + this.$onlyUseCache;
    }
}
