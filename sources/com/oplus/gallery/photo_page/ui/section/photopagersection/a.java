package com.oplus.gallery.photo_page.ui.section.photopagersection;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ float $currentScale;
    final /* synthetic */ int $slot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i, float f) {
        super(0);
        this.$slot = i;
        this.$currentScale = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<adjustDoubleTapZoomAfterPinch> slot=" + this.$slot + ", currentScale=" + this.$currentScale;
    }
}
