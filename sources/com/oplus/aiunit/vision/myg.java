package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSuperTextSection.kt */
/* loaded from: classes9.dex */
public final class myg extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoPagerSection $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public myg(PhotoPagerSection photoPagerSection) {
        super(1);
        this.$this_apply = photoPagerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        this.$this_apply.B0("super text set", !z);
    }
}
