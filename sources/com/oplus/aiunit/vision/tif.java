package com.oplus.aiunit.vision;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.oplus.gallery.basebiz.transition.PhotoBackgroundDrawable;
import com.oplus.gallery.basebiz.transition.TransitionAnimStrategy;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class tif extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tif(PhotoContainerSection photoContainerSection) {
        super(1);
        this.this$0 = photoContainerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        PhotoContainerSection photoContainerSection = this.this$0;
        Intrinsics.checkNotNull(bool);
        boolean booleanValue = bool.booleanValue();
        photoContainerSection.getClass();
        View view = null;
        kg8.z("PhotoContainerSection", null, new yff(booleanValue));
        xx0<Color> value = photoContainerSection.D().S().r.getValue();
        if (value != null) {
            Color color = (Color) ArraysKt.last(value.c);
            View view2 = photoContainerSection.e;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
                view2 = null;
            }
            if (!(view2.getBackground() instanceof PhotoBackgroundDrawable)) {
                int color2 = ContextCompat.getColor(photoContainerSection.D().getContext(), photoContainerSection.D().S().f.b.getValue().b);
                View view3 = photoContainerSection.e;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
                    view3 = null;
                }
                view3.setBackground(new PhotoBackgroundDrawable(color2, 0.0f, 2, null));
            }
            View view4 = photoContainerSection.e;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageContainer");
            } else {
                view = view4;
            }
            Drawable background = view.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type com.oplus.gallery.basebiz.transition.PhotoBackgroundDrawable");
            PhotoBackgroundDrawable photoBackgroundDrawable = (PhotoBackgroundDrawable) background;
            photoBackgroundDrawable.setForegroundAlpha(color.alpha());
            photoBackgroundDrawable.setAnimStrategy(TransitionAnimStrategy.RENDER);
        }
    }
}
