package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import com.coui.appcompat.panel.COUIPanelMultiWindowUtils;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.widget.RoundLinearLayout;
import com.support.panel.R$dimen;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShareActivitySystemBarStyle.kt */
@SourceDebugExtension({"SMAP\nShareActivitySystemBarStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareActivitySystemBarStyle.kt\ncom/oplus/gallery/sharepage/view/ShareActivitySystemBarStyle\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,122:1\n329#2,4:123\n329#2,2:127\n331#2,2:134\n329#2,2:136\n331#2,2:143\n170#3,5:129\n170#3,5:138\n*S KotlinDebug\n*F\n+ 1 ShareActivitySystemBarStyle.kt\ncom/oplus/gallery/sharepage/view/ShareActivitySystemBarStyle\n*L\n75#1:123,4\n83#1:127,2\n83#1:134,2\n102#1:136,2\n102#1:143,2\n85#1:129,5\n115#1:138,5\n*E\n"})
/* loaded from: classes10.dex */
public final class c6k extends hma {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f2661a;
    public final ShareViewBinding b;
    public final Lazy c = LazyKt.lazy(a.INSTANCE);

    /* compiled from: ShareActivitySystemBarStyle.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = false;
            if (csd.b(37) && !bq4.e("is_region_cn", false, 6)) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    public c6k(Activity activity, ShareViewBinding shareViewBinding) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f2661a = activity;
        this.b = shareViewBinding;
    }

    @Override // com.oplus.aiunit.vision.hma
    public final void n() {
        Activity activity = this.f2661a;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.foundation.ui.systembar.IActivitySystemBarController");
        com.oplus.gallery.foundation.ui.systembar.a aVar = (com.oplus.gallery.foundation.ui.systembar.a) activity;
        aVar.N0();
        aVar.q(false);
    }

    @Override // com.oplus.aiunit.vision.hma
    public final void o(WindowInsetsCompat windowInsetsCompat) {
        RoundLinearLayout roundLinearLayout;
        int i;
        View view;
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Activity activity = this.f2661a;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.foundation.ui.systembar.IActivitySystemBarController");
        com.oplus.gallery.foundation.ui.systembar.a aVar = (com.oplus.gallery.foundation.ui.systembar.a) activity;
        if (csd.b(34)) {
            aVar.y(-1);
        } else {
            aVar.y(0);
        }
        Insets d = qol.d(windowInsetsCompat, true);
        int dimensionPixelSize = activity.getResources().getDimensionPixelSize(R$dimen.coui_bottom_sheet_margin_top_default);
        Configuration configuration = activity.getResources().getConfiguration();
        int panelMarginBottom = COUIPanelMultiWindowUtils.getPanelMarginBottom(activity, configuration, windowInsetsCompat.toWindowInsets(), false);
        boolean isSmallScreen = COUIPanelMultiWindowUtils.isSmallScreen(activity, configuration);
        int i2 = d.bottom;
        Lazy lazy = this.c;
        if (((Boolean) lazy.getValue()).booleanValue() && isSmallScreen) {
            dimensionPixelSize = activity.getResources().getDimensionPixelSize(com.oplus.gallery.sharepage.R$dimen.share_page_margin_top);
        }
        StringBuilder a2 = be8.a("onUpdate: layoutMinInsetsTop:", dimensionPixelSize, ",showDirectShare:");
        a2.append(((Boolean) lazy.getValue()).booleanValue());
        kg8.b("ShareActivitySystemBarStyle", 3, a2.toString());
        ShareViewBinding shareViewBinding = this.b;
        if (!(shareViewBinding == null || (view = shareViewBinding.f15482a) == null)) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.setMargins(0, dimensionPixelSize, 0, 0);
                view.setLayoutParams(layoutParams2);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
        }
        if (shareViewBinding != null && (roundLinearLayout = shareViewBinding.f) != null) {
            if (isSmallScreen) {
                ViewGroup.LayoutParams layoutParams3 = roundLinearLayout.getLayoutParams();
                if (layoutParams3 != null) {
                    CoordinatorLayout.LayoutParams layoutParams4 = (CoordinatorLayout.LayoutParams) layoutParams3;
                    roundLinearLayout.getLayoutParams().height = -1;
                    layoutParams4.setMarginStart(0);
                    ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = 0;
                    layoutParams4.setMarginEnd(0);
                    ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = panelMarginBottom;
                    roundLinearLayout.setLayoutParams(layoutParams4);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            }
            ViewGroup.LayoutParams layoutParams5 = roundLinearLayout.getLayoutParams();
            if (layoutParams5 != null) {
                CoordinatorLayout.LayoutParams layoutParams6 = (CoordinatorLayout.LayoutParams) layoutParams5;
                int i3 = ogj.f(activity).y;
                int dimensionPixelSize2 = activity.getResources().getDimensionPixelSize(R$dimen.coui_panel_max_height);
                int i4 = i3 - (dimensionPixelSize * 2);
                if (i4 >= dimensionPixelSize2) {
                    roundLinearLayout.getLayoutParams().height = dimensionPixelSize2;
                    i = (i3 - dimensionPixelSize2) / 2;
                } else {
                    roundLinearLayout.getLayoutParams().height = i4;
                    i = panelMarginBottom + i2;
                }
                StringBuilder a3 = bl2.a("setMiddleAndLargeScreenLayout: maxHeight:", dimensionPixelSize2, "-----landHeight:", i4, "-----bottomMargin:");
                a3.append(i);
                kg8.b("ShareActivitySystemBarStyle", 3, a3.toString());
                layoutParams6.setMarginStart(0);
                ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin = 0;
                layoutParams6.setMarginEnd(0);
                ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin = i;
                roundLinearLayout.setLayoutParams(layoutParams6);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        }
    }
}
