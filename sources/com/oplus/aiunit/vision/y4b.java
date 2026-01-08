package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.lpf;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.ui.section.details.PanelStructure;
import com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.PhotoIntelliFuncComponent;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IntelliFuncContract.kt */
/* loaded from: classes9.dex */
public final class y4b implements tga {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<PhotoIntelliFuncComponent> f12400a;
    public float b;
    public final boolean c = bq4.e("feature_is_support_local_hdr_only", false, 6);

    public y4b(lpf.j.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "intelliFuncComponentGetter");
        this.f12400a = hVar;
    }

    @Override // com.oplus.aiunit.vision.yga
    public final void a(AppUiResponder.b bVar) {
        PhotoIntelliFuncComponent invoke;
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (!this.c && (invoke = this.f12400a.invoke()) != null) {
            invoke.f();
        }
    }

    @Override // com.oplus.aiunit.vision.uga
    public final void b(DetailsTransitionController.DisplayState displayState) {
        Intrinsics.checkNotNullParameter(displayState, "state");
        Intrinsics.checkNotNullParameter(displayState, "state");
    }

    @Override // com.oplus.aiunit.vision.zga
    public final void c(float f, float f2) {
        boolean z;
        if (this.b == f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.b = f;
            PhotoIntelliFuncComponent invoke = this.f12400a.invoke();
            if (invoke != null) {
                AppUiResponder.b k = invoke.f14393a.w1().k();
                PanelStructure b = zf5.b(k);
                Pair<Integer, Integer> a2 = zf5.a(k, b);
                int intValue = a2.component1().intValue();
                int intValue2 = a2.component2().intValue();
                int i = PhotoIntelliFuncComponent.a.f14394a[b.ordinal()];
                if (i == 1 || i == 2) {
                    invoke.g(0.0f, (((float) 1) - f) * ((float) intValue2));
                } else if (i == 3) {
                    invoke.g((((float) 1) - f) * ((float) intValue), 0.0f);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yga
    public final void d() {
        RecyclerView recyclerView;
        PhotoIntelliFuncComponent invoke = this.f12400a.invoke();
        if (invoke != null && (recyclerView = invoke.b) != null) {
            recyclerView.post(new vs4(invoke, 3));
        }
    }

    @Override // com.oplus.aiunit.vision.xga
    public final void f() {
        PhotoIntelliFuncComponent invoke = this.f12400a.invoke();
        if (invoke != null) {
            invoke.f();
        }
    }

    @Override // com.oplus.aiunit.vision.wga
    public final void k() {
        RecyclerView recyclerView;
        PhotoIntelliFuncComponent invoke = this.f12400a.invoke();
        if (invoke != null && (recyclerView = invoke.b) != null) {
            recyclerView.post(new vs4(invoke, 3));
        }
    }

    public final String toString() {
        return "IntelliFuncContract@" + hashCode();
    }

    @Override // com.oplus.aiunit.vision.xga
    public final void g() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void h() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void i() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void j() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void l() {
    }

    @Override // com.oplus.aiunit.vision.zga
    public final void e(int i, int i2) {
    }
}
