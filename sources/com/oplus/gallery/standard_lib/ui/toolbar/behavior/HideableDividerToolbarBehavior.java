package com.oplus.gallery.standard_lib.ui.toolbar.behavior;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.aiunit.vision.uy9;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.R$id;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HideableDividerToolbarBehavior.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/standard_lib/ui/toolbar/behavior/HideableDividerToolbarBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "Lcom/google/android/material/appbar/AppBarLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nHideableDividerToolbarBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HideableDividerToolbarBehavior.kt\ncom/oplus/gallery/standard_lib/ui/toolbar/behavior/HideableDividerToolbarBehavior\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,137:1\n55#2,2:138\n58#2:141\n260#3:140\n329#3,4:142\n*S KotlinDebug\n*F\n+ 1 HideableDividerToolbarBehavior.kt\ncom/oplus/gallery/standard_lib/ui/toolbar/behavior/HideableDividerToolbarBehavior\n*L\n96#1:138,2\n96#1:141\n97#1:140\n122#1:142,4\n*E\n"})
/* loaded from: classes10.dex */
public final class HideableDividerToolbarBehavior extends CoordinatorLayout.Behavior<AppBarLayout> {

    /* renamed from: a  reason: collision with root package name */
    public final Resources f15572a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public View f;
    public View g;
    public int h;
    public final int[] i = new int[2];
    public final Lazy j = LazyKt.lazy(new a(this));

    /* compiled from: HideableDividerToolbarBehavior.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ HideableDividerToolbarBehavior this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(HideableDividerToolbarBehavior hideableDividerToolbarBehavior) {
            super(0);
            this.this$0 = hideableDividerToolbarBehavior;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.f15572a.getDimensionPixelSize(R$dimen.common_toolbar_category_top_padding));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public HideableDividerToolbarBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.f15572a = resources;
        this.b = resources.getDimensionPixelOffset(R$dimen.common_toolbar_divider_margin_horizontal);
        this.c = resources.getDimensionPixelOffset(R$dimen.common_toolbar_divider_alpha_change_distance);
        this.d = resources.getDimensionPixelOffset(R$dimen.common_toolbar_divider_width_change_distance);
        this.e = resources.getDimensionPixelOffset(R$dimen.common_toolbar_divider_width_change_start_offset);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, android.view.View, int, int] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
        boolean z;
        AppBarLayout appBarLayout2 = appBarLayout;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(appBarLayout2, "appBarLayout");
        Intrinsics.checkNotNullParameter(view, "directTargetChild");
        Intrinsics.checkNotNullParameter(view2, TypedValues.AttributesType.S_TARGET);
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.h <= 0) {
                this.g = view2;
                this.f = appBarLayout2.findViewById(R$id.divider);
            }
            int[] iArr = new int[2];
            appBarLayout2.getLocationOnScreen(iArr);
            this.h = ((Number) this.j.getValue()).intValue() + appBarLayout2.getMeasuredHeight() + iArr[1];
            view2.setOnScrollChangeListener(new uy9(this));
        }
        return false;
    }
}
