package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import com.oplus.gallery.photo_page.ui.section.photopagersection.z;
import com.oplus.gallery.photo_page.ui.section.supertext.PhotoSuperTextSection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSuperTextSection.kt */
/* loaded from: classes9.dex */
public final class uyg extends Lambda implements Function1<z, Boolean> {
    final /* synthetic */ PhotoSuperTextSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uyg(PhotoSuperTextSection photoSuperTextSection) {
        super(1);
        this.this$0 = photoSuperTextSection;
    }

    public final Boolean invoke(z zVar) {
        SuperTextSelectionLayout superTextSelectionLayout;
        Intrinsics.checkNotNullParameter(zVar, "slideDownEvent");
        if (Intrinsics.areEqual(zVar, z.a.f14450a) && (superTextSelectionLayout = this.this$0.d) != null) {
            superTextSelectionLayout.a();
        }
        return Boolean.FALSE;
    }
}
