package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class vff extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vff(PhotoContainerSection photoContainerSection) {
        super(0);
        this.this$0 = photoContainerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoContainerSection photoContainerSection = this.this$0;
        photoContainerSection.getClass();
        View view = this.this$0.h;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDecorationView");
            view = null;
        }
        PhotoContainerSection.g0(photoContainerSection, view);
    }
}
