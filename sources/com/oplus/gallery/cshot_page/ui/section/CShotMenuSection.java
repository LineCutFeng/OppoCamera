package com.oplus.gallery.cshot_page.ui.section;

import android.content.Intent;
import android.view.View;
import android.view.Window;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.axf;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.jp2;
import com.oplus.aiunit.vision.np2;
import com.oplus.aiunit.vision.op2;
import com.oplus.aiunit.vision.or2;
import com.oplus.aiunit.vision.pp2;
import com.oplus.aiunit.vision.pxc;
import com.oplus.aiunit.vision.qol;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.cshot_page.ui.CShotFragment;
import com.oplus.gallery.cshot_page.viewmodel.CShotViewModel;
import com.oplus.gallery.foundation.arch.sectionpage.AbsSection;
import com.oplus.gallery.foundation.ui.UILog;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CShotMenuSection.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/cshot_page/ui/section/CShotMenuSection;", "Lcom/oplus/gallery/foundation/arch/sectionpage/AbsSection;", "Lcom/oplus/gallery/cshot_page/ui/CShotFragment;", "Lcom/oplus/gallery/cshot_page/viewmodel/CShotViewModel;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@ExperimentalUnsignedTypes
/* loaded from: classes8.dex */
public final class CShotMenuSection extends AbsSection<CShotFragment, CShotViewModel> {
    public final CShotFragment c;
    public final or2 d;

    /* compiled from: CShotMenuSection.kt */
    /* loaded from: classes8.dex */
    public static final class a implements pxc {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CShotMenuSection f13906a;

        public a(CShotMenuSection cShotMenuSection) {
            this.f13906a = cShotMenuSection;
        }

        @Override // com.oplus.aiunit.vision.pxc
        public final void a() {
            CShotMenuSection cShotMenuSection = this.f13906a;
            ((CShotViewModel) cShotMenuSection.f13946a.B0()).Y().f();
            FragmentActivity activity = ((CShotFragment) cShotMenuSection.f13946a.w1()).getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
        }

        @Override // com.oplus.aiunit.vision.pxc
        public final void b(int i, Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "resultData");
            CShotFragment cShotFragment = (CShotFragment) this.f13906a.f13946a.w1();
            Fragment targetFragment = cShotFragment.getTargetFragment();
            if (targetFragment != null) {
                targetFragment.onActivityResult(cShotFragment.getTargetRequestCode(), i, intent);
                return;
            }
            FragmentActivity activity = cShotFragment.getActivity();
            if (activity != null) {
                activity.setResult(i, intent);
            }
        }
    }

    /* compiled from: CShotMenuSection.kt */
    /* loaded from: classes8.dex */
    public static final class b implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13907a;

        public b(op2 op2) {
            Intrinsics.checkNotNullParameter(op2, "function");
            this.f13907a = op2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13907a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13907a;
        }

        public final int hashCode() {
            return this.f13907a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13907a.invoke(obj);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CShotMenuSection(cla cla, axf axf) {
        super(cla);
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        Intrinsics.checkNotNullParameter(axf, "photoTopMenu");
        CShotFragment cShotFragment = (CShotFragment) cla.w1();
        cShotFragment.getClass();
        this.c = cShotFragment;
        this.d = new or2(cla, axf, new pp2(this));
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void E(AppUiResponder.b bVar) {
        WindowInsetsControllerCompat insetsController;
        Intrinsics.checkNotNullParameter(bVar, "config");
        Intrinsics.checkNotNullParameter(bVar, "config");
        cla<PageArch, PageViewModel> cla = this.f13946a;
        FragmentActivity activity = ((CShotFragment) cla.w1()).getActivity();
        if (activity != null) {
            activity.getWindow().getDecorView().setSystemUiVisibility(1024);
            activity.getWindow().setUiOptions(1);
            CShotFragment cShotFragment = this.c;
            SystemBarController.Impl impl = cShotFragment.d.f14017a.b;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(impl, systemBarController.f14020a, "setStatusBarColor");
            Window window = systemBarController.f14020a;
            if (window != null) {
                window.setStatusBarColor(0);
                window.setStatusBarContrastEnforced(false);
            }
            cShotFragment.q(false);
            cShotFragment.y(0);
            SystemBarController.Impl impl2 = cShotFragment.d.f14017a.b;
            SystemBarController systemBarController2 = SystemBarController.this;
            qol.a(impl2, systemBarController2.f14020a, "setNaviBarAppearance");
            Window window2 = systemBarController2.f14020a;
            if (!(window2 == null || (insetsController = WindowCompat.getInsetsController(window2, window2.getDecorView())) == null || !insetsController.isAppearanceLightNavigationBars())) {
                UILog.b(systemBarController2.c, "setNaviBarAppearance: isLight=false");
                insetsController.setAppearanceLightNavigationBars(false);
            }
            if (((CShotFragment) cla.w1()).B3()) {
                cShotFragment.R1();
                cShotFragment.Q1();
            } else {
                cShotFragment.t();
                cShotFragment.Q1();
            }
            cShotFragment.P1(2);
        }
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final boolean F(boolean z) {
        D().Y().f();
        return false;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void H() {
        jp2 X = D().X();
        np2 np2 = new np2((BaseFragment) this.f13946a.w1(), D(), new a(this));
        X.getClass();
        Intrinsics.checkNotNullParameter(np2, "executor");
        X.f = np2;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        D().X().d.observe(this, new b(new op2(this)));
    }
}
