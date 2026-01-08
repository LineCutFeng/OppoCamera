package com.oplus.aiunit.vision;

import android.media.Image;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class mfn extends Lambda implements Function0<String> {
    final /* synthetic */ Image $image;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mfn(Image image) {
        super(0);
        this.$image = image;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return aw.a("[handleImageAvailable], first image acquired, pts:", this.$image.getTimestamp());
    }
}
