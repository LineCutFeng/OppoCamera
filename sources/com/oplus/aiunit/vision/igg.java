package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.Observer;
import com.oplus.gallery.photo_page.ui.section.olive.PhotoOliveSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.olive.PhotoOliveViewModel;
import com.oplus.gallery.photopager.d;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOliveSection.kt */
/* loaded from: classes9.dex */
public final class igg extends ViewPager.g {

    /* renamed from: a  reason: collision with root package name */
    public int f5486a;
    public final /* synthetic */ PhotoOliveSection b;

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;
        final /* synthetic */ igg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, igg igg) {
            super(0);
            this.$position = i;
            this.this$0 = igg;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<onPageChangeCallback> position=" + this.$position + " pageScrollState=" + this.this$0.f5486a;
        }
    }

    /* compiled from: PhotoOliveSection.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<zv5<View, Drawable>, Unit> {
        public static final b INSTANCE = new b();

        public b() {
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
                rha.l();
            }
        }
    }

    public igg(PhotoOliveSection photoOliveSection) {
        this.b = photoOliveSection;
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void a(int i) {
        this.f5486a = i;
        PhotoOliveSection photoOliveSection = this.b;
        if (i == 0) {
            PhotoOliveSection.c0(photoOliveSection, photoOliveSection.D().M().h.getValue(), "onPageScrollStateChanged");
        } else if (i == 1) {
            if (photoOliveSection.D().M().o) {
                photoOliveSection.D().M().o = false;
                photoOliveSection.D().M().n.removeObserver((Observer) photoOliveSection.q.getValue());
                int g = e7j.g(photoOliveSection.D().H());
                PhotoOliveSection.d0(photoOliveSection, g + 1, true);
                PhotoOliveSection.d0(photoOliveSection, g - 1, true);
            }
            photoOliveSection.f0(false);
            photoOliveSection.g0("SCROLL_STATE_DRAGGING", false);
        }
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void c(int i) {
        d e0;
        zv5<View, Drawable> zv5;
        boolean z = true;
        if (bi8.I() == 1) {
            kg8.i("PhotoOliveSection", new a(i, this), 2);
        }
        if (this.f5486a == 0) {
            z = false;
        }
        PhotoOliveSection photoOliveSection = this.b;
        if (!z) {
            b bVar = b.INSTANCE;
            PhotoPagerSection e02 = photoOliveSection.e0();
            if (!(e02 == null || (e0 = e02.e0(i)) == null || (zv5 = e0.k) == null)) {
                bVar.invoke((b) zv5);
            }
        }
        PhotoOliveViewModel M = photoOliveSection.D().M();
        M.getClass();
        M.v = TuplesKt.to(Integer.valueOf(i), Boolean.valueOf(z));
    }
}
