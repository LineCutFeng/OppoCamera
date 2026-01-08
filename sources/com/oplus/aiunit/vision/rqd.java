package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveThumbnailSeekBar.kt */
/* loaded from: classes10.dex */
public final class rqd extends Lambda implements Function0<String> {
    final /* synthetic */ double $count;
    final /* synthetic */ int $countCeil;
    final /* synthetic */ int $thumbnailWidth;
    final /* synthetic */ int $viewWidth;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rqd(int i, int i2, double d, int i3) {
        super(0);
        this.$viewWidth = i;
        this.$thumbnailWidth = i2;
        this.$count = d;
        this.$countCeil = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculationThumbnailCount] thumbnailViewWidth: " + this.$viewWidth + ", thumbnailWidth: " + this.$thumbnailWidth + ", count: " + this.$count + ", countCeil: " + this.$countCeil;
    }
}
