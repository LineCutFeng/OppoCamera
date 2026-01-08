package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryScanPersonPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class rq8 extends Lambda implements Function0<String> {
    final /* synthetic */ int $size;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rq8(int i) {
        super(0);
        this.$size = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateImageInvalidWithMediaId, imageList.size: " + this.$size;
    }
}
