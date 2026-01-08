package com.oplus.gallery.sharepage;

import android.content.Context;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.aak;
import com.oplus.aiunit.vision.c6k;
import com.oplus.aiunit.vision.fh2;
import com.oplus.aiunit.vision.fre;
import com.oplus.aiunit.vision.ft8;
import com.oplus.aiunit.vision.gt8;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.jce;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.n6k;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.y6k;
import com.oplus.aiunit.vision.z9k;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.sharepage.view.BaseBindingActivity;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GalleryShareInnerActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/sharepage/GalleryShareInnerActivity;", "Lcom/oplus/gallery/sharepage/view/BaseBindingActivity;", "Lcom/oplus/gallery/sharepage/view/ShareViewBinding;", "", "<init>", "()V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGalleryShareInnerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryShareInnerActivity.kt\ncom/oplus/gallery/sharepage/GalleryShareInnerActivity\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,162:1\n50#2:163\n29#2:164\n81#3:165\n*S KotlinDebug\n*F\n+ 1 GalleryShareInnerActivity.kt\ncom/oplus/gallery/sharepage/GalleryShareInnerActivity\n*L\n61#1:163\n61#1:164\n61#1:165\n*E\n"})
/* loaded from: classes10.dex */
public class GalleryShareInnerActivity extends BaseBindingActivity<ShareViewBinding> {
    public final Lazy B = LazyKt.lazy(new a(this));
    public String C;

    /* compiled from: GalleryShareInnerActivity.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<ShareInnerViewModel> {
        final /* synthetic */ GalleryShareInnerActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(GalleryShareInnerActivity galleryShareInnerActivity) {
            super(0);
            this.this$0 = galleryShareInnerActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ShareInnerViewModel invoke() {
            return (ShareInnerViewModel) new ViewModelProvider(this.this$0).get(ShareInnerViewModel.class);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        boolean z;
        ShareInnerViewModel shareInnerViewModel = (ShareInnerViewModel) this.B.getValue();
        ShareViewBinding shareViewBinding = (ShareViewBinding) this.A;
        if (shareViewBinding != null) {
            z = shareViewBinding.a0;
        } else {
            z = true;
        }
        shareInnerViewModel.getClass();
        fh2 fh2 = fh2.b;
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        fh2.a(new y6k(i));
        super.finish();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new c6k(this, (ShareViewBinding) this.A);
    }

    @Override // com.oplus.gallery.sharepage.view.BaseBindingActivity
    public final ShareViewBinding i0(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        View inflate = layoutInflater.inflate(R$layout.main_resolver_dialog_share_activity, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ShareViewBinding(inflate, lifecycleScope);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.oplus.gallery.framework.abilities.hardware.IScreen$IBrightenUniformityOperator] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final IScreen.IBrightenUniformityOperator j0() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        IScreen.IBrightenUniformityOperator iBrightenUniformityOperator;
        f v5;
        Context applicationContext = getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            autoCloseable = galleryApplication.a(pba.class);
        } else {
            autoCloseable = th;
        }
        try {
            pba pba = (pba) autoCloseable;
            if (pba == null || (v5 = pba.v5()) == null) {
                iBrightenUniformityOperator = th;
            } else {
                iBrightenUniformityOperator = v5.i();
            }
            return iBrightenUniformityOperator;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @Override // com.oplus.gallery.sharepage.view.BaseBindingActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        CpuFrequencyManager.a(CpuFrequencyManager.Action.GAME_BOOST_L3, 1000);
        super.onCreate(bundle);
        ShareViewBinding shareViewBinding = (ShareViewBinding) this.A;
        Lazy lazy = this.B;
        if (shareViewBinding != null) {
            shareViewBinding.T = (ShareInnerViewModel) lazy.getValue();
        }
        ((ShareInnerViewModel) lazy.getValue()).c0(this);
        this.C = p7b.g(getIntent(), "chain_from");
        ShareViewBinding shareViewBinding2 = (ShareViewBinding) this.A;
        if (shareViewBinding2 != null) {
            shareViewBinding2.h(this);
        }
        ShareViewBinding shareViewBinding3 = (ShareViewBinding) this.A;
        if (shareViewBinding3 != null) {
            shareViewBinding3.q(this, k(), (ViewGroup) findViewById(16908290));
        }
        StyleData styleData = new StyleData();
        styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.b()));
        styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(R$dimen.common_round_drawable_frame_stroke_width)));
        TransitionSet transitionSet = null;
        styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(R$color.common_round_drawable_frame_stroke_color, null)));
        styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(lm5.a(getResources().getColor(R$color.standard_default_bg_color_for_transparent, null), this)));
        styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
        styleData.put(StyleData.KEY_THUMB_NEED_GAINMAP, Boolean.FALSE);
        ((ShareInnerViewModel) lazy.getValue()).addStyle(StyleType.TYPE_RECT_THUMB_STYLE, styleData);
        Window window = getWindow();
        ShareViewBinding shareViewBinding4 = (ShareViewBinding) this.A;
        if (shareViewBinding4 != null) {
            Intrinsics.checkNotNullParameter(this, "context");
            fre fre = new fre(this);
            n6k n6k = new n6k(this);
            transitionSet = new TransitionSet();
            transitionSet.addTransition(fre);
            transitionSet.addTransition(n6k);
            transitionSet.addListener((Transition.TransitionListener) new aak(this));
            transitionSet.addListener((Transition.TransitionListener) new z9k(shareViewBinding4, this));
        }
        window.setEnterTransition(transitionSet);
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        IScreen.IBrightenUniformityOperator j0 = j0();
        if (j0 != null) {
            j0.c(IScreen.IBrightenUniformityOperator.DetachOperate.RESET);
        }
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "savedInstanceState");
        super.onRestoreInstanceState(bundle);
        finish();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (getWindow() == null) {
            kg8.H("BaseActivity", 3, ft8.INSTANCE);
            return;
        }
        kg8.c("BaseActivity", 3, new gt8(this));
        IScreen.IBrightenUniformityOperator j0 = j0();
        if (j0 != null) {
            Window window = getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            j0.b(window, Intrinsics.areEqual(this.C, "camera"));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        ShareViewBinding shareViewBinding = (ShareViewBinding) this.A;
        if (shareViewBinding != null) {
            shareViewBinding.e(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        ShareInnerViewModel shareInnerViewModel;
        jce jce;
        super.onStop();
        ShareViewBinding shareViewBinding = (ShareViewBinding) this.A;
        if (shareViewBinding != null && (shareInnerViewModel = shareViewBinding.T) != null && (jce = shareInnerViewModel.T) != null) {
            OneTouchShareController oneTouchShareController = jce.c;
            if (oneTouchShareController != null) {
                oneTouchShareController.b();
            }
            jce.c = null;
        }
    }
}
