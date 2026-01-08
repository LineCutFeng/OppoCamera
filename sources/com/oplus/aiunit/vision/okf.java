package com.oplus.aiunit.vision;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContentLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class okf extends Lambda implements Function0<Unit> {
    final /* synthetic */ Drawable $drawable;
    final /* synthetic */ PhotoItemViewData $focusViewData;
    final /* synthetic */ tjf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public okf(tjf tjf, PhotoItemViewData photoItemViewData, Drawable drawable) {
        super(0);
        this.this$0 = tjf;
        this.$focusViewData = photoItemViewData;
        this.$drawable = drawable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        tjf tjf = this.this$0;
        PhotoItemViewData photoItemViewData = this.$focusViewData;
        Drawable drawable = this.$drawable;
        ColorDrawable colorDrawable = tjf.u;
        tjf.u(photoItemViewData, drawable);
    }
}
