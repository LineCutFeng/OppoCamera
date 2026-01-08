package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.lpf;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.details.DetailsPanelTransitionStatus;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DetailsModeLifecycleContract.kt */
@SourceDebugExtension({"SMAP\nDetailsModeLifecycleContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailsModeLifecycleContract.kt\ncom/oplus/gallery/photo_page/ui/section/details/collaborator/contract/DetailsModeLifecycleContract\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n*L\n1#1,187:1\n127#2:188\n*S KotlinDebug\n*F\n+ 1 DetailsModeLifecycleContract.kt\ncom/oplus/gallery/photo_page/ui/section/details/collaborator/contract/DetailsModeLifecycleContract\n*L\n49#1:188\n*E\n"})
/* loaded from: classes9.dex */
public final class vf5 implements tga {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Boolean> f11231a;
    public final Function0<Boolean> b;
    public final Function0<cla<PhotoFragment, PhotoViewModel>> c;
    public int e;
    public int f;
    public float g;
    public float h;
    public float i;
    public DetailsTransitionController.DisplayState d = DetailsTransitionController.DisplayState.COLLAPSE;
    public final uf5 j = new uf5(this);

    public vf5(lpf.j.a aVar, lpf.j.b bVar, lpf.j.c cVar) {
        Intrinsics.checkNotNullParameter(aVar, "isInDetailsModeGetter");
        Intrinsics.checkNotNullParameter(bVar, "hasFocusGetter");
        Intrinsics.checkNotNullParameter(cVar, "sectionPageGetter");
        this.f11231a = aVar;
        this.b = bVar;
        this.c = cVar;
    }

    @Override // com.oplus.aiunit.vision.yga
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
    }

    @Override // com.oplus.aiunit.vision.uga
    public final void b(DetailsTransitionController.DisplayState displayState) {
        Intrinsics.checkNotNullParameter(displayState, "state");
        this.d = displayState;
        if (m()) {
            brf I = o().I();
            DetailsTransitionController.DisplayState displayState2 = this.d;
            I.getClass();
            Intrinsics.checkNotNullParameter(displayState2, "state");
            bd2.f(I.p, displayState2);
        }
    }

    @Override // com.oplus.aiunit.vision.zga
    public final void c(float f, float f2) {
        boolean z;
        boolean z2;
        DetailsPanelTransitionStatus detailsPanelTransitionStatus;
        DetailsPanelTransitionStatus detailsPanelTransitionStatus2;
        boolean z3 = true;
        if (this.g == f2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.g = f2;
            if (!m() || this.f != 1) {
                this.h = f2;
                return;
            }
            if (0.0f > f || f > 1.0f) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                if (f2 <= this.i) {
                    z3 = false;
                }
                uf5 uf5 = this.j;
                if (z3 && o().I().n.getValue() != (detailsPanelTransitionStatus2 = DetailsPanelTransitionStatus.EnterStart)) {
                    uf5.invoke((uf5) detailsPanelTransitionStatus2);
                } else if (!z3 && o().I().n.getValue() != (detailsPanelTransitionStatus = DetailsPanelTransitionStatus.ExitStart)) {
                    uf5.invoke((uf5) detailsPanelTransitionStatus);
                }
                this.h = f2;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zga
    public final void e(int i, int i2) {
        boolean z;
        boolean z2;
        this.e = i2;
        if (m()) {
            bd2.g(o().I().o, Integer.valueOf(i2));
            this.f = i2;
            boolean z3 = true;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z || i2 != 2) {
                z3 = false;
            }
            if (z) {
                this.i = this.h;
            }
            boolean n = n();
            uf5 uf5 = this.j;
            if (n && z3) {
                uf5.invoke((uf5) DetailsPanelTransitionStatus.EnterStart);
            } else if (n() && z2) {
                uf5.invoke((uf5) DetailsPanelTransitionStatus.EnterEnd);
            } else if (!n() && z3) {
                uf5.invoke((uf5) DetailsPanelTransitionStatus.ExitStart);
            } else if (!n() && z2) {
                uf5.invoke((uf5) DetailsPanelTransitionStatus.ExitEnd);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void h() {
        if (m()) {
            bd2.g(o().I().o, Integer.valueOf(this.e));
            brf I = o().I();
            DetailsTransitionController.DisplayState displayState = this.d;
            I.getClass();
            Intrinsics.checkNotNullParameter(displayState, "state");
            bd2.f(I.p, displayState);
        }
    }

    public final boolean m() {
        return this.b.invoke().booleanValue();
    }

    public final boolean n() {
        return this.f11231a.invoke().booleanValue();
    }

    public final PhotoViewModel o() {
        return this.c.invoke().B0();
    }

    public final String toString() {
        return "DetailsModeLifecycleContract@" + hashCode();
    }

    @Override // com.oplus.aiunit.vision.yga
    public final void d() {
    }

    @Override // com.oplus.aiunit.vision.xga
    public final void f() {
    }

    @Override // com.oplus.aiunit.vision.xga
    public final void g() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void i() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void j() {
    }

    @Override // com.oplus.aiunit.vision.wga
    public final void k() {
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void l() {
    }
}
