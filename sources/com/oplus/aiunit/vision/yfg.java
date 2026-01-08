package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.gallery.business.renderer.olive.OLiveRenderer;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photopager.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class yfg extends Lambda implements Function0<d.a> {
    final /* synthetic */ PhotoOliveSection this$0;

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
        final /* synthetic */ boolean $isValidBefore;
        final /* synthetic */ boolean $isValidNow;
        final /* synthetic */ PhotoOliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoOliveSection photoOliveSection, boolean z, boolean z2) {
            super(1);
            this.this$0 = photoOliveSection;
            this.$isValidBefore = z;
            this.$isValidNow = z2;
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
            PhotoItemViewData f = e7j.f(this.this$0.D().H());
            oia oia = null;
            if (f != null) {
                OLiveRenderer oLiveRenderer = zv5 instanceof OLiveRenderer ? (OLiveRenderer) zv5 : null;
                if (oLiveRenderer != null) {
                    oLiveRenderer.g(vlc.n(f.f14564a));
                }
            }
            if (zv5 instanceof oia) {
                oia = (oia) zv5;
            }
            if (oia != null) {
                boolean z = this.$isValidBefore;
                boolean z2 = this.$isValidNow;
                PhotoOliveSection photoOliveSection = this.this$0;
                boolean z3 = true;
                boolean z4 = !z && z2;
                boolean r = photoOliveSection.D().M().r();
                if (!z4 || !r) {
                    z3 = false;
                }
                oia.n(z3);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yfg(PhotoOliveSection photoOliveSection) {
        super(0);
        this.this$0 = photoOliveSection;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(PhotoOliveSection photoOliveSection, int i, Object obj, boolean z, boolean z2) {
        PhotoPagerSection e0;
        Intrinsics.checkNotNullParameter(photoOliveSection, "this$0");
        if (i == photoOliveSection.W() && (e0 = photoOliveSection.e0()) != null) {
            e0.j0(i, new a(photoOliveSection, z, z2));
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final d.a invoke() {
        return new d.a() { // from class: com.oplus.aiunit.vision.xfg
            @Override // com.oplus.gallery.photopager.d.a
            public final void a(int i, Object obj, boolean z, boolean z2) {
                yfg.invoke$lambda$0(PhotoOliveSection.this, i, obj, z, z2);
            }
        };
    }
}
