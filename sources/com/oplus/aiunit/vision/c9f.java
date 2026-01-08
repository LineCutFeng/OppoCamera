package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class c9f extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

    /* compiled from: PhotoBrightenSectionCompatLHDR.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
        final /* synthetic */ Boolean $forceUpdate;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Boolean bool) {
            super(1);
            this.$forceUpdate = bool;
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
            oha oha = zv5 instanceof oha ? (oha) zv5 : null;
            if (oha != null) {
                Boolean bool = this.$forceUpdate;
                Intrinsics.checkNotNullExpressionValue(bool, "$forceUpdate");
                oha.c(bool.booleanValue());
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c9f(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
        super(1);
        this.this$0 = photoBrightenSectionCompatLHDR;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.this$0;
        COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
        PhotoPagerSection i0 = photoBrightenSectionCompatLHDR.i0();
        if (i0 != null) {
            i0.g0(new a(bool));
        }
    }
}
