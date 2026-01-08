package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceVM.kt */
/* loaded from: classes10.dex */
public final class xwa extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $imageEdited;
    final /* synthetic */ Size $imageOriginSize;
    final /* synthetic */ Size $imageSizeInEditFramework;
    final /* synthetic */ boolean $isImageRecommend;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xwa(Size size, boolean z, Size size2, boolean z2) {
        super(0);
        this.$imageOriginSize = size;
        this.$imageEdited = z;
        this.$imageSizeInEditFramework = size2;
        this.$isImageRecommend = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<isCurImageMayDeterioration> imageOriginSize=" + this.$imageOriginSize + " imageEdited=" + this.$imageEdited + " imageSizeInEditFramework=" + this.$imageSizeInEditFramework + " isImageRecommend=" + this.$isImageRecommend;
    }
}
