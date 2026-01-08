package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class wxf extends Lambda implements Function0<Integer> {
    final /* synthetic */ PhotoLnSSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wxf(PhotoLnSSection photoLnSSection) {
        super(0);
        this.this$0 = photoLnSSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        int i;
        Resources resources;
        PhotoLnSSection photoLnSSection = this.this$0;
        int i2 = PhotoLnSSection.F;
        Context B = photoLnSSection.B();
        if (B == null || (resources = B.getResources()) == null) {
            i = ogj.a(88);
        } else {
            i = (int) resources.getDimension(R$dimen.photopage_lns_save_snackbar_margin_bottom);
        }
        return Integer.valueOf(i);
    }
}
