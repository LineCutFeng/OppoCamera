package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class n8f extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
    final /* synthetic */ boolean $valid;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n8f(boolean z) {
        super(1);
        this.$valid = z;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(zv5<View, Drawable> zv5) {
        invoke(zv5);
        return Unit.INSTANCE;
    }

    public final void invoke(zv5<View, Drawable> zv5) {
        Intrinsics.checkNotNullParameter(zv5, "it");
        boolean z = this.$valid;
        COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
        pha pha = zv5 instanceof pha ? (pha) zv5 : null;
        if (pha != null) {
            pha.x(z);
        }
    }
}
