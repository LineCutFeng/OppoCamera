package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.supertext.PhotoSuperTextSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSuperTextSection.kt */
/* loaded from: classes9.dex */
public final class qyg extends Lambda implements Function1<PhotoPagerSection.f, Unit> {
    final /* synthetic */ PhotoSuperTextSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qyg(PhotoSuperTextSection photoSuperTextSection) {
        super(1);
        this.this$0 = photoSuperTextSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPagerSection.f fVar) {
        invoke(fVar);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPagerSection.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "pose");
        PhotoSuperTextSection photoSuperTextSection = this.this$0;
        photoSuperTextSection.getClass();
        if (!Float.isNaN(fVar.c)) {
            float f = fVar.d;
            if (!Float.isNaN(f)) {
                float f2 = fVar.g;
                if (Float.isNaN(f2)) {
                    kg8.K("PhotoSuperTextSection", "updateSelectionMatrix, angle is NaN", null);
                    return;
                }
                float f3 = fVar.e;
                if (!Float.isNaN(f3)) {
                    float f4 = fVar.f;
                    if (!Float.isNaN(f4)) {
                        float f5 = fVar.f14441a;
                        if (!Float.isNaN(f5)) {
                            float f6 = fVar.b;
                            if (!Float.isNaN(f6)) {
                                Matrix matrix = photoSuperTextSection.g;
                                matrix.reset();
                                matrix.postScale(fVar.c, f, f5, f6);
                                matrix.postRotate(f2, f5, f6);
                                matrix.postTranslate(f3, f4);
                                SuperTextSelectionLayout superTextSelectionLayout = photoSuperTextSection.d;
                                if (superTextSelectionLayout != null) {
                                    superTextSelectionLayout.setImageMatrix(matrix);
                                    return;
                                }
                                return;
                            }
                        }
                        kg8.K("PhotoSuperTextSection", "updateSelectionMatrix, pivot have NaN", null);
                        return;
                    }
                }
                kg8.K("PhotoSuperTextSection", "updateSelectionMatrix, positions have NaN", null);
                return;
            }
        }
        kg8.K("PhotoSuperTextSection", "updateSelectionMatrix, scales have NaN", null);
    }
}
