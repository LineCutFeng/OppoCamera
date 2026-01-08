package com.oplus.gallery.photo_page.ui.section.photopagersection;

import com.oplus.aiunit.vision.bd2;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class u extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u(PhotoPagerSection photoPagerSection) {
        super(1);
        this.this$0 = photoPagerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        bd2.f(((PhotoViewModel) this.this$0.f13946a.B0()).S().B, Float.valueOf(f));
    }
}
