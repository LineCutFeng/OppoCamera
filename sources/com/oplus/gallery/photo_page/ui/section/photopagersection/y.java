package com.oplus.gallery.photo_page.ui.section.photopagersection;

import android.graphics.drawable.Drawable;
import android.view.SurfaceView;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.aiunit.vision.sha;
import com.oplus.aiunit.vision.zv5;
import com.oplus.gallery.olivesdk.view.OliveView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class y extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoPagerSection this$0;

    /* compiled from: PhotoPagerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
        final /* synthetic */ PhotoPagerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoPagerSection photoPagerSection) {
            super(1);
            this.this$0 = photoPagerSection;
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
            if ((zv5.v() instanceof SurfaceView) || (zv5.v() instanceof OliveView)) {
                PhotoPagerSection photoPagerSection = this.this$0;
                PathInterpolator pathInterpolator = PhotoPagerSection.X;
                if (Intrinsics.areEqual(photoPagerSection.D().I().l.getValue(), Boolean.TRUE)) {
                    return;
                }
            }
            sha sha = zv5 instanceof sha ? (sha) zv5 : null;
            if (sha != null) {
                sha.i(0);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y(PhotoPagerSection photoPagerSection) {
        super(0);
        this.this$0 = photoPagerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoPagerSection photoPagerSection = this.this$0;
        photoPagerSection.g0(new a(photoPagerSection));
    }
}
