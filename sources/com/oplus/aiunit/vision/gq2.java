package com.oplus.aiunit.vision;

import android.graphics.drawable.ColorDrawable;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.d;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CShotPagerAdapter.kt */
/* loaded from: classes8.dex */
public final class gq2 extends zmg {
    public final CShotViewModel b;
    public final Function1<Integer, Unit> c;
    public final /* synthetic */ d d;

    static {
        new ColorDrawable();
    }

    public gq2(LifecycleOwner lifecycleOwner, CShotViewModel cShotViewModel, mq2 mq2, nq2 nq2) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cShotViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(mq2, "onFocusChanged");
        Intrinsics.checkNotNullParameter(nq2, "overlayScratch");
        this.b = cShotViewModel;
        this.c = mq2;
        this.d = new d(lifecycleOwner, cShotViewModel, nq2);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void a(u22 u22) {
        Intrinsics.checkNotNullParameter(u22, "reply");
        this.d.a(u22);
    }

    @Override // com.oplus.aiunit.vision.zmg
    public final int b() {
        CShotViewModel cShotViewModel = this.b;
        if (cShotViewModel.getTotalSize() < 0) {
            return 0;
        }
        return cShotViewModel.getTotalSize();
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void c(bpi bpi) {
        Intrinsics.checkNotNullParameter(bpi, "reply");
        this.d.c(bpi);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void d(zmh zmh) {
        Intrinsics.checkNotNullParameter(zmh, "reply");
        this.d.d(zmh);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void f(z6l z6l) {
        Intrinsics.checkNotNullParameter(z6l, "reply");
        this.d.f(z6l);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void g(gpi gpi) {
        Intrinsics.checkNotNullParameter(gpi, "reply");
        this.d.g(gpi);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void h(jcl jcl) {
        Intrinsics.checkNotNullParameter(jcl, "reply");
        this.d.h(jcl);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void i(oki oki) {
        Intrinsics.checkNotNullParameter(oki, "reply");
        this.d.i(oki);
    }

    @Override // com.oplus.aiunit.vision.zmg
    public final void j(int i, boolean z) {
        this.c.invoke(Integer.valueOf(i));
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void k(int i, int i2) {
        this.d.k(i, i2);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void l(fnh fnh) {
        Intrinsics.checkNotNullParameter(fnh, "reply");
        this.d.l(fnh);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void m(c4n c4n) {
        Intrinsics.checkNotNullParameter(c4n, "reply");
        this.d.m(c4n);
    }

    @Override // com.oplus.aiunit.vision.bxk
    public final void n(bnh bnh) {
        Intrinsics.checkNotNullParameter(bnh, "reply");
        this.d.n(bnh);
    }
}
