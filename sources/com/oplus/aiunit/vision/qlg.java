package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PhotoPageTransitionAdapter.kt */
/* loaded from: classes9.dex */
public final class qlg extends Lambda implements Function0<String> {
    final /* synthetic */ wy4 $previewCropRect;
    final /* synthetic */ Ref.IntRef $rotation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qlg(wy4 wy4, Ref.IntRef intRef) {
        super(0);
        this.$previewCropRect = wy4;
        this.$rotation = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "createTransitionThumbnailAdapter. previewCropRect=" + this.$previewCropRect + ", rotation=" + this.$rotation.element;
    }
}
