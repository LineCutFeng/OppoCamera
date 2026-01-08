package com.oplus.aiunit.vision;

import android.graphics.drawable.ColorDrawable;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.gallery.photo_page.ui.b;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPageAdapter.kt */
/* loaded from: classes9.dex */
public final class qig extends zmg {
    public final PhotoViewModel b;
    public final /* synthetic */ vvg c;
    public Function2<? super Integer, ? super Boolean, Unit> d;

    static {
        new ColorDrawable();
    }

    public qig(LifecycleOwner lifecycleOwner, PhotoViewModel photoViewModel, b bVar) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bVar, "slotOverlayScratch");
        this.b = photoViewModel;
        this.c = new vvg(lifecycleOwner, photoViewModel, bVar);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void a(u22 u22) {
        Intrinsics.checkNotNullParameter(u22, "reply");
        this.c.a(u22);
    }

    @Override // com.oplus.aiunit.vision.zmg
    public final int b() {
        return e7j.j(this.b.H());
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void c(bpi bpi) {
        Intrinsics.checkNotNullParameter(bpi, "reply");
        this.c.c(bpi);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void d(zmh zmh) {
        Intrinsics.checkNotNullParameter(zmh, "reply");
        this.c.d(zmh);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void f(z6l z6l) {
        Intrinsics.checkNotNullParameter(z6l, "reply");
        this.c.f(z6l);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void g(gpi gpi) {
        Intrinsics.checkNotNullParameter(gpi, "reply");
        this.c.g(gpi);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void h(jcl jcl) {
        Intrinsics.checkNotNullParameter(jcl, "reply");
        this.c.h(jcl);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void i(oki oki) {
        Intrinsics.checkNotNullParameter(oki, "reply");
        this.c.i(oki);
    }

    @Override // com.oplus.aiunit.vision.zmg
    public final void j(int i, boolean z) {
        Function2<? super Integer, ? super Boolean, Unit> function2 = this.d;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i), Boolean.valueOf(z));
        }
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void k(int i, int i2) {
        this.c.k(i, i2);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void l(fnh fnh) {
        Intrinsics.checkNotNullParameter(fnh, "reply");
        this.c.l(fnh);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void m(c4n c4n) {
        Intrinsics.checkNotNullParameter(c4n, "reply");
        this.c.m(c4n);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void n(bnh bnh) {
        Intrinsics.checkNotNullParameter(bnh, "reply");
        this.c.n(bnh);
    }
}
