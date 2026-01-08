package com.oplus.gallery.photo_page.ui.section.castingsection;

import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCastingSection.kt */
/* loaded from: classes9.dex */
public final class e extends Lambda implements Function1<z, Boolean> {
    final /* synthetic */ PhotoCastingSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(PhotoCastingSection photoCastingSection) {
        super(1);
        this.this$0 = photoCastingSection;
    }

    public final Boolean invoke(z zVar) {
        Intrinsics.checkNotNullParameter(zVar, "slideDownEvent");
        if (Intrinsics.areEqual(zVar, z.a.f14450a)) {
            this.this$0.g = PhotoCastingSection.a.SLIDING_DOWN;
        } else if (Intrinsics.areEqual(zVar, z.b.f14451a)) {
            this.this$0.g = PhotoCastingSection.a.SNAPBACK;
        }
        return Boolean.FALSE;
    }
}
