package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Size;
import android.view.View;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.CapsuleStatus;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.ICapsuleViewController;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.view.CapsuleView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CapsuleViewControllerImpl.kt */
/* loaded from: classes10.dex */
public final class c03 extends ICapsuleViewController {

    /* renamed from: a  reason: collision with root package name */
    public final ala<EditingFragment, EditingVM> f2605a;
    public final boolean b;
    public final a03 c;
    public final g03 d;
    public CapsuleView e;
    public boolean i;
    public boolean j;
    public boolean k;
    public final Lazy f = LazyKt.lazy(new e(this));
    public final c41 g = new c41(this, 4);
    public final d41 h = new d41(this, 9);
    public ICapsuleViewController.EnhanceEvent l = ICapsuleViewController.EnhanceEvent.ENHANCE_IDLE;

    /* compiled from: CapsuleViewControllerImpl.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2606a;

        static {
            int[] iArr = new int[ICapsuleViewController.EnhanceEvent.values().length];
            try {
                iArr[ICapsuleViewController.EnhanceEvent.ENHANCE_IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ICapsuleViewController.EnhanceEvent.ENHANCE_RESTORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ICapsuleViewController.EnhanceEvent.ENHANCE_PROGRESS_ENHANCING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ICapsuleViewController.EnhanceEvent.ENHANCE_PROGRESS_BUILDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ICapsuleViewController.EnhanceEvent.ENHANCE_HIDE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f2606a = iArr;
        }
    }

    /* compiled from: CapsuleViewControllerImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ry4 $cropAction;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ry4 ry4) {
            super(0);
            this.$cropAction = ry4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCropped -> " + this.$cropAction;
        }
    }

    /* compiled from: CapsuleViewControllerImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCreate.";
        }
    }

    /* compiled from: CapsuleViewControllerImpl.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDestroy.";
        }
    }

    /* compiled from: CapsuleViewControllerImpl.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        final /* synthetic */ c03 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(c03 c03) {
            super(0);
            this.this$0 = c03;
        }

        /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r6 = this;
                com.oplus.aiunit.vision.c03 r6 = r6.this$0
                com.oplus.aiunit.vision.ala<com.oplus.gallery.photoeditor.EditingFragment, com.oplus.gallery.photoeditor.editingvvm.EditingVM> r6 = r6.f2605a
                com.oplus.aiunit.vision.ian r6 = r6.K()
                java.lang.String r0 = "InputArgumentsVM/MediaItem"
                java.lang.Object r6 = com.oplus.aiunit.vision.han.b(r6, r0)
                com.oplus.aiunit.vision.qlc r6 = (com.oplus.aiunit.vision.qlc) r6
                java.lang.String r0 = "intelligent_editing_recommendation"
                r1 = 0
                r2 = 4
                boolean r0 = com.oplus.aiunit.vision.bq4.e(r0, r1, r2)
                if (r0 == 0) goto L_0x0036
                r0 = 1
                if (r6 == 0) goto L_0x0032
                java.lang.String r2 = "<this>"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
                long r2 = r6.u()
                r6 = 38
                long r2 = r2 >> r6
                r4 = 3
                long r2 = r2 & r4
                int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r6 != 0) goto L_0x0032
                r6 = r0
                goto L_0x0033
            L_0x0032:
                r6 = r1
            L_0x0033:
                if (r6 == 0) goto L_0x0036
                r1 = r0
            L_0x0036:
                java.lang.Boolean r6 = java.lang.Boolean.valueOf(r1)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c03.e.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: CapsuleViewControllerImpl.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ c03 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(c03 c03) {
            super(0);
            this.this$0 = c03;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateViewFromCroppedCallbackRunnable. " + this.this$0.i;
        }
    }

    public c03(ala<EditingFragment, EditingVM> ala, boolean z, a03 a03, g03 g03) {
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        Intrinsics.checkNotNullParameter(a03, "addOrRemoveExecutor");
        Intrinsics.checkNotNullParameter(g03, "capsuleViewListener");
        this.f2605a = ala;
        this.b = z;
        this.c = a03;
        this.d = g03;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.ICapsuleViewController
    public final void a() {
        CapsuleView capsuleView = this.e;
        if (capsuleView != null) {
            capsuleView.post(new ll5(5, this, capsuleView));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.ICapsuleViewController
    public final boolean b(ry4 ry4) {
        boolean z;
        Intrinsics.checkNotNullParameter(ry4, "cropAction");
        kg8.c("CapsuleViewController", 3, new b(ry4));
        this.k = ry4.f9689a;
        boolean z2 = ry4.b;
        if (z2) {
            Size size = ry4.c;
            int width = size.getWidth();
            int height = size.getHeight();
            if (Math.min(width, height) < 100 || Math.max(width, height) > 10800) {
                z = false;
            } else {
                z = true;
            }
            z2 = z;
        }
        this.i = z2;
        ala<EditingFragment, EditingVM> ala = this.f2605a;
        View e2 = ala.e();
        c41 c41 = this.g;
        e2.removeCallbacks(c41);
        ala.e().postDelayed(c41, 100);
        return this.i;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.ICapsuleViewController
    public final void c(ICapsuleViewController.EnhanceEvent enhanceEvent) {
        Intrinsics.checkNotNullParameter(enhanceEvent, "enhanceEvent");
        this.l = enhanceEvent;
        j();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.ICapsuleViewController
    public final void d(boolean z) {
        this.k = z;
        this.f2605a.e().post(this.h);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.ICapsuleViewController
    public final void e() {
        kg8.i("CapsuleViewController", c.INSTANCE, 2);
        Context context = this.f2605a.Y().getContext();
        if (context != null) {
            new AsyncLayoutInflater(context).inflate(R$layout.image_quality_enhance_capsule_view, null, new b03(this));
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.ICapsuleViewController
    public final void f() {
        kg8.i("CapsuleViewController", d.INSTANCE, 2);
        ala<EditingFragment, EditingVM> ala = this.f2605a;
        ala.e().removeCallbacks(this.g);
        ala.e().removeCallbacks(this.h);
        CapsuleView capsuleView = this.e;
        if (capsuleView != null) {
            this.c.b(capsuleView);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.ICapsuleViewController
    public final void g() {
        j();
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0060  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int h() {
        /*
            r3 = this;
            com.oplus.aiunit.vision.ala<com.oplus.gallery.photoeditor.EditingFragment, com.oplus.gallery.photoeditor.editingvvm.EditingVM> r3 = r3.f2605a
            com.oplus.gallery.photoeditor.EditingFragment r3 = r3.Y()
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$b r3 = r3.k()
            boolean r0 = com.oplus.aiunit.vision.kw6.t(r3)
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$c<com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$ScreenMode> r1 = r3.g
            T r1 = r1.f14056a
            com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder$ScreenMode r2 = com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder.ScreenMode.LARGE
            if (r1 == r2) goto L_0x0026
            com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm$a r1 = com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.Companion
            r1.getClass()
            com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm r3 = com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.a.a(r3)
            com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm r1 = com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm.STANDARD_PORTRAIT_MIDDLE
            if (r3 != r1) goto L_0x0024
            goto L_0x0026
        L_0x0024:
            r3 = 0
            goto L_0x0027
        L_0x0026:
            r3 = 1
        L_0x0027:
            r1 = 0
            java.lang.String r2 = "context"
            if (r0 != 0) goto L_0x005a
            if (r3 == 0) goto L_0x002f
            goto L_0x005a
        L_0x002f:
            android.content.Context r3 = com.oplus.aiunit.vision.zt4.f13129a
            if (r3 == 0) goto L_0x0034
            goto L_0x0038
        L_0x0034:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r3 = r1
        L_0x0038:
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r3 = r3.widthPixels
            android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
            if (r0 == 0) goto L_0x0048
            r1 = r0
            goto L_0x004b
        L_0x0048:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L_0x004b:
            android.content.res.Resources r0 = r1.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.heightPixels
            int r3 = java.lang.Math.min(r3, r0)
            return r3
        L_0x005a:
            android.content.Context r3 = com.oplus.aiunit.vision.zt4.f13129a
            if (r3 == 0) goto L_0x0060
            r1 = r3
            goto L_0x0063
        L_0x0060:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L_0x0063:
            android.content.res.Resources r3 = r1.getResources()
            int r0 = com.oplus.gallery.photoeditor.R$dimen.picture3d_editor_image_quality_enhance_progress_bar_max_width
            int r3 = r3.getDimensionPixelSize(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c03.h():int");
    }

    public final void i() {
        boolean z = false;
        if (!bq4.e("is_realme_brand", false, 6)) {
            if (!this.b) {
                CapsuleView capsuleView = this.e;
                if (capsuleView != null) {
                    capsuleView.a(CapsuleStatus.STATUS_GONE);
                    return;
                }
                return;
            }
            if (!bq4.e("feature_is_support_image_quality_enhance", false, 6)) {
                kg8.c("CapsuleViewController", 3, d03.INSTANCE);
            } else if (this.i || (((Boolean) this.f.getValue()).booleanValue() && bq4.e("feature_is_support_image_quality_enhance_recommend", false, 6) && !this.j)) {
                z = true;
            }
            if (!z || this.k) {
                CapsuleView capsuleView2 = this.e;
                if (capsuleView2 != null) {
                    capsuleView2.a(CapsuleStatus.STATUS_GONE);
                    return;
                }
                return;
            }
            CapsuleView capsuleView3 = this.e;
            if (capsuleView3 != null) {
                capsuleView3.a(CapsuleStatus.STATUS_INIT_BTN);
            }
        }
    }

    public final void j() {
        CapsuleStatus capsuleStatus;
        CapsuleStatus capsuleStatus2;
        int i = a.f2606a[this.l.ordinal()];
        if (i == 1) {
            i();
        } else if (i != 2) {
            boolean z = this.b;
            if (i == 3) {
                CapsuleView capsuleView = this.e;
                if (capsuleView != null) {
                    if (z) {
                        capsuleStatus = CapsuleStatus.STATUS_ENHANCING_WITH_CANCEL_BTN;
                    } else {
                        capsuleStatus = CapsuleStatus.STATUS_ENHANCING;
                    }
                    capsuleView.a(capsuleStatus);
                }
            } else if (i == 4) {
                CapsuleView capsuleView2 = this.e;
                if (capsuleView2 != null) {
                    if (z) {
                        capsuleStatus2 = CapsuleStatus.STATUS_GENERATING_WITH_CANCEL_BTN;
                    } else {
                        capsuleStatus2 = CapsuleStatus.STATUS_GENERATING;
                    }
                    capsuleView2.a(capsuleStatus2);
                }
            } else if (i == 5) {
                this.j = true;
                CapsuleView capsuleView3 = this.e;
                if (capsuleView3 != null) {
                    capsuleView3.a(CapsuleStatus.STATUS_GONE);
                }
            }
        } else {
            this.j = false;
            this.i = false;
            this.k = false;
            i();
        }
    }
}
