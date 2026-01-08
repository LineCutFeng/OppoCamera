package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class xgg extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ PhotoOliveSection this$0;

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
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
            rha rha = zv5 instanceof rha ? (rha) zv5 : null;
            if (rha != null) {
                rha.f();
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xgg(PhotoOliveSection photoOliveSection) {
        super(1);
        this.this$0 = photoOliveSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003d, code lost:
        if (com.oplus.aiunit.vision.vlc.n(r0.f14564a) == true) goto L_0x0041;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(java.lang.Integer r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L_0x0003
            goto L_0x000a
        L_0x0003:
            int r0 = r3.intValue()
            if (r0 != 0) goto L_0x000a
            return
        L_0x000a:
            com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection r0 = r2.this$0
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection.a0(r0)
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r0 = r0.H()
            int r0 = com.oplus.aiunit.vision.e7j.g(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            int r3 = r3.intValue()
            int r3 = r3 + r0
            com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection r0 = r2.this$0
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection.a0(r0)
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r0 = r0.H()
            com.oplus.aiunit.vision.v2h r0 = com.oplus.aiunit.vision.e7j.i(r0)
            if (r0 == 0) goto L_0x0040
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r0 = r0.a(r3)
            if (r0 == 0) goto L_0x0040
            com.oplus.aiunit.vision.qlc r0 = r0.f14564a
            boolean r0 = com.oplus.aiunit.vision.vlc.n(r0)
            r1 = 1
            if (r0 != r1) goto L_0x0040
            goto L_0x0041
        L_0x0040:
            r1 = 0
        L_0x0041:
            if (r1 != 0) goto L_0x0044
            return
        L_0x0044:
            com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection r0 = r2.this$0
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection.a0(r0)
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r0 = r0.H()
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r0 = com.oplus.aiunit.vision.e7j.f(r0)
            if (r0 != 0) goto L_0x0055
            return
        L_0x0055:
            boolean r1 = r0.i()
            if (r1 != 0) goto L_0x006f
            boolean r0 = r0.j()
            if (r0 == 0) goto L_0x0062
            goto L_0x006f
        L_0x0062:
            com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection r2 = r2.this$0
            com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection r2 = r2.e0()
            if (r2 == 0) goto L_0x006f
            com.oplus.aiunit.vision.xgg$a r0 = com.oplus.aiunit.vision.xgg.a.INSTANCE
            r2.j0(r3, r0)
        L_0x006f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xgg.invoke(java.lang.Integer):void");
    }
}
