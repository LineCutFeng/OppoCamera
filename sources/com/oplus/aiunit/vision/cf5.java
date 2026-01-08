package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.scrollview.COUIScrollView;
import com.oplus.aiunit.vision.lpf;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.details.PanelStructure;
import com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DetailPanelContract.kt */
@SourceDebugExtension({"SMAP\nDetailPanelContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailPanelContract.kt\ncom/oplus/gallery/photo_page/ui/section/details/collaborator/contract/DetailPanelContract\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,187:1\n1#2:188\n168#3,2:189\n*S KotlinDebug\n*F\n+ 1 DetailPanelContract.kt\ncom/oplus/gallery/photo_page/ui/section/details/collaborator/contract/DetailPanelContract\n*L\n153#1:189,2\n*E\n"})
/* loaded from: classes9.dex */
public final class cf5 implements tga {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<? extends COUIScrollView> f2767a;
    public final Function0<Boolean> b;
    public final Function0<cla<PhotoFragment, PhotoViewModel>> c;
    public final boolean d = bq4.e("feature_is_support_local_hdr_only", false, 6);

    /* compiled from: DetailPanelContract.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2768a;

        static {
            int[] iArr = new int[PanelStructure.values().length];
            try {
                iArr[PanelStructure.VERTICAL_SLIDE_UP_SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PanelStructure.VERTICAL_SLIDE_UP_DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PanelStructure.HORIZONTAL_SLIDE_SINGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2768a = iArr;
        }
    }

    public cf5(lpf.j.i iVar, lpf.j.C0314j jVar, lpf.j.k kVar) {
        Intrinsics.checkNotNullParameter(iVar, "panelRootViewGetter");
        Intrinsics.checkNotNullParameter(jVar, "hasFocusGetter");
        Intrinsics.checkNotNullParameter(kVar, "sectionPageGetter");
        this.f2767a = iVar;
        this.b = jVar;
        this.c = kVar;
    }

    @Override // com.oplus.aiunit.vision.yga
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (!this.d) {
            p();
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
        if (f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            COUIScrollView n = n();
            if (n != null) {
                n.scrollTo(0, 0);
            }
            COUIScrollView n2 = n();
            if (n2 != null) {
                n2.setAlpha(0.0f);
                return;
            }
            return;
        }
        COUIScrollView n3 = n();
        if (n3 != null) {
            n3.setAlpha(1.0f);
        }
    }

    @Override // com.oplus.aiunit.vision.yga
    public final void d() {
        m();
    }

    @Override // com.oplus.aiunit.vision.xga
    public final void f() {
        p();
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void j() {
        m();
    }

    @Override // com.oplus.aiunit.vision.wga
    public final void k() {
        if (!Intrinsics.areEqual((Object) null, n())) {
            p();
        }
        m();
        COUIScrollView n = n();
        if (n != null) {
            n.scrollTo(0, 0);
        }
    }

    @Override // com.oplus.aiunit.vision.vga
    public final void l() {
        m();
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0178  */
    /* JADX WARNING: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m() {
        /*
        // Method dump skipped, instructions count: 380
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cf5.m():void");
    }

    public final COUIScrollView n() {
        return (COUIScrollView) this.f2767a.invoke();
    }

    public final cla<PhotoFragment, PhotoViewModel> o() {
        return this.c.invoke();
    }

    public final void p() {
        COUIScrollView n;
        Context P = o().P();
        if (P != null && (n = n()) != null) {
            o().w1().k().k.f14056a.intValue();
            zpa zpa = null;
            if (this.d || COUIDarkModeUtil.isNightMode(P)) {
                n.setBackground(ContextCompat.getDrawable(P, R$drawable.photopage_details_bg_night));
                if (n instanceof zpa) {
                    zpa = (zpa) n;
                }
                if (zpa != null) {
                    zpa.a(true);
                    return;
                }
                return;
            }
            n.setBackground(ContextCompat.getDrawable(P, R$drawable.photopage_details_bg));
            if (n instanceof zpa) {
                zpa = (zpa) n;
            }
            if (zpa != null) {
                zpa.a(false);
            }
        }
    }

    public final String toString() {
        return "DetailPanelContract@" + hashCode();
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

    @Override // com.oplus.aiunit.vision.zga
    public final void e(int i, int i2) {
    }
}
