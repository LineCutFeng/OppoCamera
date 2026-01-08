package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class bhf extends Lambda implements Function0<Rect> {
    final /* synthetic */ Size $displaySize;
    final /* synthetic */ fvm $transitionPreviewData;
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bhf(PhotoContainerSection photoContainerSection, fvm fvm, Size size) {
        super(0);
        this.this$0 = photoContainerSection;
        this.$transitionPreviewData = fvm;
        this.$displaySize = size;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Rect invoke() {
        float f;
        PhotoContainerSection photoContainerSection = this.this$0;
        fvm fvm = this.$transitionPreviewData;
        Size size = this.$displaySize;
        photoContainerSection.getClass();
        cy0 a2 = dy0.a(fvm.f4302a, size);
        new nxg().d(fvm, a2);
        View view = photoContainerSection.e;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
            view = null;
        }
        int width = view.getWidth() / 2;
        View view3 = photoContainerSection.e;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
            view3 = null;
        }
        int height = view3.getHeight() / 2;
        Function0<Float> function0 = a2.g;
        Size size2 = fvm.f4302a;
        if (function0 != null) {
            f = function0.invoke().floatValue();
        } else {
            float width2 = (float) size2.getWidth();
            float height2 = (float) size2.getHeight();
            View view4 = photoContainerSection.e;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
                view4 = null;
            }
            float width3 = (float) view4.getWidth();
            View view5 = photoContainerSection.e;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
            } else {
                view2 = view5;
            }
            f = oya.j(width2, height2, width3, (float) view2.getHeight(), 2);
        }
        float f2 = (float) 2;
        int width4 = (int) ((((float) size2.getWidth()) * f) / f2);
        int height3 = (int) ((((float) size2.getHeight()) * f) / f2);
        return new Rect(width - width4, height - height3, width + width4, height + height3);
    }
}
