package com.oplus.gallery.sharepage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import com.coui.appcompat.panel.COUIPanelMultiWindowUtils;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.c6k;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.et8;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jbk;
import com.oplus.aiunit.vision.jce;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.lxb;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.owe;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.qci;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tt;
import com.oplus.aiunit.vision.uvb;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.zya;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.sharepage.view.BasePermissionBindingActivity;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import com.oplus.gallery.sharepage.widget.RoundLinearLayout;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.support.appcompat.R$anim;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GalleryShareActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/sharepage/GalleryShareActivity;", "Lcom/oplus/gallery/sharepage/view/BasePermissionBindingActivity;", "Lcom/oplus/gallery/sharepage/view/ShareViewBinding;", "", "<init>", "()V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGalleryShareActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryShareActivity.kt\ncom/oplus/gallery/sharepage/GalleryShareActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,496:1\n1#2:497\n*E\n"})
/* loaded from: classes10.dex */
public class GalleryShareActivity extends BasePermissionBindingActivity<ShareViewBinding> {
    public String E;
    public int F;
    public String G;
    public String H;
    public String O;
    public boolean P;
    public ViewGroup T;
    public final String D = "gallery_share_activity";
    public boolean Q = true;
    public final Lazy R = LazyKt.lazy(new d(this));
    public final Lazy S = LazyKt.lazy(c.INSTANCE);

    /* compiled from: GalleryShareActivity.kt */
    /* loaded from: classes10.dex */
    public static final class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f15462a;

        public a(b bVar) {
            this.f15462a = bVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            this.f15462a.invoke();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            this.f15462a.invoke();
        }
    }

    /* compiled from: GalleryShareActivity.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ GalleryShareActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(GalleryShareActivity galleryShareActivity) {
            super(0);
            this.this$0 = galleryShareActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            GalleryShareActivity.super.finish();
        }
    }

    /* compiled from: GalleryShareActivity.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_container_user", false, 6));
        }
    }

    /* compiled from: GalleryShareActivity.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<ShareInnerViewModel> {
        final /* synthetic */ GalleryShareActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(GalleryShareActivity galleryShareActivity) {
            super(0);
            this.this$0 = galleryShareActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ShareInnerViewModel invoke() {
            return (ShareInnerViewModel) new ViewModelProvider(this.this$0).get(ShareInnerViewModel.class);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        List list;
        kg8.F("GalleryShareActivity", "finish");
        y(0);
        if (v0()) {
            super.finish();
            overridePendingTransition(R$anim.coui_zoom_fade_enter, R$anim.coui_push_down_exit);
            return;
        }
        b bVar = new b(this);
        ShareViewBinding shareViewBinding = (ShareViewBinding) this.C;
        if (shareViewBinding != null) {
            a aVar = new a(bVar);
            Intrinsics.checkNotNullParameter(aVar, "listener");
            RoundLinearLayout roundLinearLayout = shareViewBinding.f;
            View view = shareViewBinding.e;
            if (roundLinearLayout == null || view == null) {
                aVar.onAnimationEnd(new ValueAnimator());
                return;
            }
            Unit unit = null;
            boolean isSmallScreen = COUIPanelMultiWindowUtils.isSmallScreen(roundLinearLayout.getContext(), null);
            jbk jbk = shareViewBinding.b0;
            if (jbk != null) {
                Intrinsics.checkNotNullParameter(roundLinearLayout, "view");
                Intrinsics.checkNotNullParameter(view, "backgroundView");
                Intrinsics.checkNotNullParameter(aVar, "listener");
                AnimatorSet animatorSet = jbk.f5828a;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                }
                AnimatorSet animatorSet2 = jbk.f5828a;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                jbk.f5828a = null;
                jbk.f5828a = new AnimatorSet();
                if (isSmallScreen) {
                    list = CollectionsKt.listOf((Object[]) new ValueAnimator[]{jbk.c((int) roundLinearLayout.getTranslationY(), roundLinearLayout.getHeight(), roundLinearLayout), jbk.a(false, 400, view)});
                } else {
                    list = CollectionsKt.listOf((Object[]) new ValueAnimator[]{jbk.b(false, roundLinearLayout), jbk.a(false, 167, view)});
                }
                AnimatorSet animatorSet3 = jbk.f5828a;
                if (animatorSet3 != null) {
                    animatorSet3.playTogether(list);
                }
                AnimatorSet animatorSet4 = jbk.f5828a;
                if (animatorSet4 != null) {
                    animatorSet4.addListener(aVar);
                }
                AnimatorSet animatorSet5 = jbk.f5828a;
                if (animatorSet5 != null) {
                    animatorSet5.start();
                }
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                aVar.onAnimationEnd(new ValueAnimator());
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        if (v0()) {
            return new zya(this);
        }
        return new c6k(this, (ShareViewBinding) this.C);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity
    public final void o0(boolean z) {
        t0();
    }

    @Override // com.oplus.gallery.sharepage.view.BasePermissionBindingActivity, com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        kg8.e("GalleryShareActivity", "[onCreate] this = " + this, null);
        super.onCreate(bundle);
        ShareViewBinding shareViewBinding = (ShareViewBinding) this.C;
        Lazy lazy = this.R;
        if (shareViewBinding != null) {
            shareViewBinding.T = (ShareInnerViewModel) lazy.getValue();
            ViewGroup viewGroup = (ViewGroup) findViewById(16908290);
            this.T = viewGroup;
            if (viewGroup != null) {
                viewGroup.setVisibility(4);
            }
            shareViewBinding.q(this, k(), this.T);
        }
        StyleData styleData = new StyleData();
        styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.b()));
        styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(R$dimen.common_round_drawable_frame_stroke_width)));
        styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(R$color.common_round_drawable_frame_stroke_color, null)));
        styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(lm5.a(getResources().getColor(R$color.standard_default_bg_color_for_transparent, null), this)));
        styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
        styleData.put(StyleData.KEY_THUMB_NEED_GAINMAP, Boolean.FALSE);
        ((ShareInnerViewModel) lazy.getValue()).addStyle(StyleType.TYPE_RECT_THUMB_STYLE, styleData);
        rkb rkb = rkb.f9520a;
        WeakReference<Activity> weakReference = this.l;
        rkb.getClass();
        rkb.c("gallery_share_page", weakReference);
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        kg8.F("GalleryShareActivity", "onResume");
        super.onResume();
        if (owe.d(this)) {
            y(getColor(com.support.panel.R$color.coui_panel_navigation_bar_color));
        } else {
            y(0);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        ShareViewBinding shareViewBinding = (ShareViewBinding) this.C;
        if (shareViewBinding != null) {
            shareViewBinding.e(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        ShareInnerViewModel shareInnerViewModel;
        jce jce;
        super.onStop();
        ShareViewBinding shareViewBinding = (ShareViewBinding) this.C;
        if (shareViewBinding != null && (shareInnerViewModel = shareViewBinding.T) != null && (jce = shareInnerViewModel.T) != null) {
            OneTouchShareController oneTouchShareController = jce.c;
            if (oneTouchShareController != null) {
                oneTouchShareController.b();
            }
            jce.c = null;
        }
    }

    @Override // com.oplus.gallery.sharepage.view.BasePermissionBindingActivity
    public final ShareViewBinding r0(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        if (v0()) {
            return null;
        }
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        View inflate = layoutInflater.inflate(R$layout.main_resolver_dialog_share_activity, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ShareViewBinding(inflate, lifecycleScope);
    }

    public void t0() {
        if (CTAHelper.j()) {
            kg8.e("GalleryShareActivity", "initializeByIntent, cta dialog showing", null);
        } else if (this.P) {
            kg8.e("GalleryShareActivity", "initializeByIntent, has call initializeByIntent, return", null);
        } else {
            this.P = true;
            kg8.e("GalleryShareActivity", "initializeByIntent", null);
            if (TextUtils.equals((String) y11.a.y.getValue(), getIntent().getAction())) {
                if (!getPackageName().equals(tt.b(this))) {
                    tt.e(this);
                }
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.f(Dispatchers.INSTANCE), null, new et8(this, null), 2, null);
            }
        }
    }

    public final boolean u0() {
        if (TextUtils.equals(this.E, "camera") || TextUtils.equals(this.E, "edit_camera")) {
            return true;
        }
        return false;
    }

    public final boolean v0() {
        return ((Boolean) this.S.getValue()).booleanValue();
    }

    public final boolean w0() {
        boolean b2 = p7b.b("ExtraStartFromScreenshot", false, getIntent());
        if (TextUtils.isEmpty(this.O)) {
            String callingPackage = getCallingPackage();
            this.O = callingPackage;
            if (TextUtils.isEmpty(callingPackage)) {
                this.O = tt.d(this);
            }
            kg8.e("GalleryShareActivity", "isScreenShortcutShare callPackageName = " + this.O + " , isFromScreenShot = " + b2, null);
        }
        if (Intrinsics.areEqual("com.oplus.screenshot", this.O) || b2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable, com.oplus.aiunit.vision.qlc] */
    public final qlc x0(long j, Uri uri) {
        fue fue;
        qlc qlc;
        th = 0;
        kg8.e("GalleryShareActivity", "queryByMediaId, mediaID=" + j + "; uri=" + uri, th);
        String[] h0 = qwb.h0();
        Intrinsics.checkNotNullExpressionValue(h0, "getProjection(...)");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = h0;
        aVar.g = "media_id = ?";
        aVar.h = new String[]{String.valueOf(j)};
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                if (cursor.moveToFirst()) {
                    int i = cursor.getInt(0);
                    this.F = cursor.getInt(14);
                    this.G = cursor.getString(2);
                    if (this.F == 1) {
                        fue = uvb.q0.c(i);
                    } else {
                        fue = lxb.n0.c(i);
                    }
                    MediaObject g = j45.g(fue);
                    if (g instanceof qlc) {
                        qlc = (qlc) g;
                    } else {
                        qlc = th;
                    }
                    if (qlc == null || qlc.w() == null) {
                        return qwb.j0(fue, cursor);
                    }
                    return qlc;
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return th;
    }
}
