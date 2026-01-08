package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.View;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photopager.PhotoPager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class rhf extends Lambda implements Function0<Rect> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rhf(PhotoContainerSection photoContainerSection) {
        super(0);
        this.this$0 = photoContainerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Rect invoke() {
        if (this.this$0.e == null) {
            return new Rect();
        }
        Rect rect = new Rect();
        PhotoContainerSection photoContainerSection = this.this$0;
        PhotoPager photoPager = photoContainerSection.f;
        View view = null;
        if (photoPager != null) {
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            rect.set(photoPager.getCurrentSlotVisibleRect());
        } else {
            View view2 = photoContainerSection.e;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
            } else {
                view = view2;
            }
            view.getGlobalVisibleRect(rect);
        }
        return rect;
    }
}
