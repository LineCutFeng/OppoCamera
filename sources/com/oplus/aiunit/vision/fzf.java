package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class fzf extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoLnSSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fzf(PhotoLnSSection photoLnSSection) {
        super(0);
        this.this$0 = photoLnSSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Resources resources;
        String string;
        PhotoLnSSection photoLnSSection = this.this$0;
        int i = PhotoLnSSection.F;
        Context B = photoLnSSection.B();
        return (B == null || (resources = B.getResources()) == null || (string = resources.getString(R$string.basebiz_LnS_toast_save_success)) == null) ? "" : string;
    }
}
