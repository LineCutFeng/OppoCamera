package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.view.View;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.ui.section.googlelens.PhotoGoogleLensSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoGoogleLensSection.kt */
/* loaded from: classes9.dex */
public final class uuf extends Lambda implements Function0<Integer> {
    final /* synthetic */ PhotoGoogleLensSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uuf(PhotoGoogleLensSection photoGoogleLensSection) {
        super(0);
        this.this$0 = photoGoogleLensSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        Resources resources;
        View view = this.this$0.d;
        if (view == null || (resources = view.getResources()) == null) {
            return null;
        }
        return Integer.valueOf(resources.getDimensionPixelSize(R$dimen.photopage_lens_height));
    }
}
