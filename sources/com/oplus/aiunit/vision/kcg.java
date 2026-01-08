package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import androidx.annotation.VisibleForTesting;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.h;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuRecycleActionRule.kt */
/* loaded from: classes8.dex */
public final class kcg extends j3g {
    public final int k;
    public final BaseActivity l;
    public final BaseFragment m;
    public final BottomMenuHelper n;
    public final oxc o;
    public final a p;
    public BottomMenuHelper.g q;

    /* compiled from: PhotoMenuRecycleActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends BottomMenuHelper.i {
        @Override // com.oplus.gallery.business_lib.helper.BottomMenuHelper.h
        public final void a(List list) {
            kg8.e("PhotoMenuRecycleActionRule", "[onProgressComplete], result = 1, pathList = " + list, null);
        }
    }

    /* compiled from: PhotoMenuRecycleActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ kcg this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(kcg kcg) {
            super(1);
            this.this$0 = kcg;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.this$0.n.k0();
        }
    }

    /* compiled from: PhotoMenuRecycleActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onFocusViewDataChanged], now focusviewdata is changed, should dismiss dialog";
        }
    }

    public /* synthetic */ kcg(int i, PhotoViewModel photoViewModel, BaseActivity baseActivity, BaseFragment baseFragment, BottomMenuHelper bottomMenuHelper) {
        this(i, photoViewModel, baseActivity, baseFragment, bottomMenuHelper, null);
    }

    @VisibleForTesting(otherwise = 2)
    public static int r(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        if (!m65.I(qlc.n()) || qlc.n() == hoi.c) {
            return 0;
        }
        return wn2.f(qlc.n(), qlc.X());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0100, code lost:
        if (r6 != false) goto L_0x0104;
     */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0122  */
    @Override // com.oplus.aiunit.vision.j3g
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.oplus.aiunit.vision.qlc r25, com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r26, kotlin.jvm.functions.Function0 r27) {
        /*
        // Method dump skipped, instructions count: 509
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kcg.b(com.oplus.aiunit.vision.qlc, com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData, kotlin.jvm.functions.Function0):void");
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void k(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        com.oplus.gallery.foundation.uikit.responsiveui.b.a(bVar, new b(this));
        if (bVar.k.b()) {
            BottomMenuHelper bottomMenuHelper = this.n;
            er4 er4 = bottomMenuHelper.h;
            vnb vnb = null;
            if (er4 != null) {
                if (!er4.f()) {
                    er4 = null;
                }
                if (er4 != null) {
                    er4.b();
                }
            }
            vnb vnb2 = bottomMenuHelper.g;
            if (vnb2 != null) {
                if (vnb2.f()) {
                    vnb = vnb2;
                }
                if (vnb != null) {
                    vnb.b();
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void l() {
        super.l();
        BottomMenuHelper.g gVar = this.q;
        if (gVar != null) {
            gVar.cancel();
        }
        this.q = null;
        this.n.T();
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.j3g
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m(com.oplus.aiunit.vision.jj5 r5) {
        /*
            r4 = this;
            java.lang.String r0 = "diffedFocusViewData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r0 = r5.f5920a
            r1 = 0
            if (r0 == 0) goto L_0x000d
            java.lang.String r0 = r0.c
            goto L_0x000e
        L_0x000d:
            r0 = r1
        L_0x000e:
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r2 = r5.b
            if (r2 == 0) goto L_0x0015
            java.lang.String r3 = r2.c
            goto L_0x0016
        L_0x0015:
            r3 = r1
        L_0x0016:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L_0x0053
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r5 = r5.f5920a
            if (r5 == 0) goto L_0x0023
            java.lang.String r0 = r5.f
            goto L_0x0024
        L_0x0023:
            r0 = r1
        L_0x0024:
            if (r2 == 0) goto L_0x0029
            java.lang.String r3 = r2.f
            goto L_0x002a
        L_0x0029:
            r3 = r1
        L_0x002a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L_0x0053
            java.lang.String r0 = "thumbRotation"
            if (r5 == 0) goto L_0x003e
            com.oplus.gallery.foundation.util.collections.ExtraMap r5 = r5.k
            if (r5 == 0) goto L_0x003e
            java.lang.Object r5 = r5.get(r0)
            goto L_0x003f
        L_0x003e:
            r5 = r1
        L_0x003f:
            if (r2 == 0) goto L_0x004a
            com.oplus.gallery.foundation.util.collections.ExtraMap r2 = r2.k
            if (r2 == 0) goto L_0x004a
            java.lang.Object r0 = r2.get(r0)
            goto L_0x004b
        L_0x004a:
            r0 = r1
        L_0x004b:
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r5 != 0) goto L_0x0053
            r5 = 1
            goto L_0x0054
        L_0x0053:
            r5 = 0
        L_0x0054:
            if (r5 == 0) goto L_0x0067
            com.oplus.aiunit.vision.kcg$c r5 = com.oplus.aiunit.vision.kcg.c.INSTANCE
            r0 = 2
            java.lang.String r2 = "PhotoMenuRecycleActionRule"
            com.oplus.aiunit.vision.kg8.i(r2, r5, r0)
            com.oplus.gallery.business_lib.helper.BottomMenuHelper$g r5 = r4.q
            if (r5 == 0) goto L_0x0065
            r5.cancel()
        L_0x0065:
            r4.q = r1
        L_0x0067:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kcg.m(com.oplus.aiunit.vision.jj5):void");
    }

    public final boolean s() {
        h hVar;
        PhotoInputArgumentsViewModel.d value = this.c.J().i.getValue();
        if (value == null || (hVar = value.f14607a) == null || Intrinsics.areEqual(hVar, h.c.f) || Intrinsics.areEqual(hVar, h.f.f)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kcg(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity, BaseFragment baseFragment, BottomMenuHelper bottomMenuHelper, oxc oxc) {
        super("PhotoMenuRecycleActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        Intrinsics.checkNotNullParameter(bottomMenuHelper, "bottomMenuHelper");
        this.k = i;
        this.l = baseActivity;
        this.m = baseFragment;
        this.n = bottomMenuHelper;
        this.o = oxc;
        this.p = new a();
    }
}
