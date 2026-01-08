package com.oplus.aiunit.vision;

import com.oplus.gallery.sharepage.GalleryShareInnerActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryShareInnerActivity.kt */
/* loaded from: classes10.dex */
public final class gt8 extends Lambda implements Function0<String> {
    final /* synthetic */ GalleryShareInnerActivity this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gt8(GalleryShareInnerActivity galleryShareInnerActivity) {
        super(0);
        this.this$0 = galleryShareInnerActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "enableBrightenUniformity shouldEnable=chainFrom=" + this.this$0.C;
    }
}
