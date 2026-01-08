package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class yxf extends Lambda implements Function0<Float> {
    final /* synthetic */ PhotoLnSSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yxf(PhotoLnSSection photoLnSSection) {
        super(0);
        this.this$0 = photoLnSSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        float f;
        Resources resources;
        PhotoLnSSection photoLnSSection = this.this$0;
        int i = PhotoLnSSection.F;
        Context B = photoLnSSection.B();
        if (B == null || (resources = B.getResources()) == null) {
            f = (float) ogj.a(200);
        } else {
            f = resources.getDimension(R$dimen.photopage_lns_select_subject_max_length);
        }
        return Float.valueOf(f);
    }
}
