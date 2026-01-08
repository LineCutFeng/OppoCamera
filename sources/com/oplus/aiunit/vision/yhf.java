package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class yhf extends Lambda implements Function0<String> {
    final /* synthetic */ klg $pageTheme;
    final /* synthetic */ boolean $shouldShowLightBg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yhf(klg klg, boolean z) {
        super(0);
        this.$pageTheme = klg;
        this.$shouldShowLightBg = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setPhotoPageForegroundColor] pageTheme:" + this.$pageTheme + ",shouldShowLightBg:" + this.$shouldShowLightBg;
    }
}
