package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.gallery.basebiz.transition.PhotoBackgroundDrawable;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class bjf extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bjf(PhotoContainerSection photoContainerSection) {
        super(1);
        this.this$0 = photoContainerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f);
        return Unit.INSTANCE;
    }

    public final void invoke(Float f) {
        View view = this.this$0.e;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
            view = null;
        }
        Drawable background = view.getBackground();
        if (background instanceof PhotoBackgroundDrawable) {
            PhotoBackgroundDrawable photoBackgroundDrawable = (PhotoBackgroundDrawable) background;
            photoBackgroundDrawable.setColor(0);
            Intrinsics.checkNotNull(f);
            photoBackgroundDrawable.setForegroundAlpha(f.floatValue());
            return;
        }
        View view3 = this.this$0.e;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
        } else {
            view2 = view3;
        }
        Drawable background2 = view2.getBackground();
        if (background2 != null) {
            background2.setAlpha(MathKt.roundToInt(f.floatValue() * ((float) 255)));
        }
    }
}
