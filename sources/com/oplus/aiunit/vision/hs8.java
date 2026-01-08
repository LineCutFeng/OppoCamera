package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: GalleryScanPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class hs8 extends Lambda implements Function0<String> {
    final /* synthetic */ int $fromIndex;
    final /* synthetic */ Ref.IntRef $index;
    final /* synthetic */ int $size;
    final /* synthetic */ int $toIndex;
    final /* synthetic */ boolean $withMediaId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hs8(boolean z, int i, Ref.IntRef intRef, int i2, int i3) {
        super(0);
        this.$withMediaId = z;
        this.$size = i;
        this.$index = intRef;
        this.$fromIndex = i2;
        this.$toIndex = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateImagesInvalid[" + this.$withMediaId + "],  size=" + this.$size + ", index=" + this.$index.element + ", fromIndex=" + this.$fromIndex + ", toIndex=" + this.$toIndex;
    }
}
