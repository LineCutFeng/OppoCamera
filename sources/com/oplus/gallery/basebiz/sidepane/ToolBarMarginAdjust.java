package com.oplus.gallery.basebiz.sidepane;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.zln;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ISidePaneWithViewStateAdjust.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/basebiz/sidepane/ToolBarMarginAdjust;", "Lcom/oplus/gallery/basebiz/sidepane/ISidePaneWithViewStateAdjust;", "Lcom/oplus/gallery/basebiz/sidepane/a;", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nISidePaneWithViewStateAdjust.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ISidePaneWithViewStateAdjust.kt\ncom/oplus/gallery/basebiz/sidepane/ToolBarMarginAdjust\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,359:1\n379#2,2:360\n*S KotlinDebug\n*F\n+ 1 ISidePaneWithViewStateAdjust.kt\ncom/oplus/gallery/basebiz/sidepane/ToolBarMarginAdjust\n*L\n106#1:360,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ToolBarMarginAdjust implements ISidePaneWithViewStateAdjust, a {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f13474a;
    public final LifecycleOwner b;
    public final fma c;
    public final String d;
    public View e;

    public ToolBarMarginAdjust(FragmentActivity fragmentActivity, BaseFragment baseFragment, fma fma) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(baseFragment, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(fma, "sidePaneAccessor");
        this.f13474a = fragmentActivity;
        this.b = baseFragment;
        this.c = fma;
        this.d = "ToolBarMarginAdjust#".concat(baseFragment.getClass().getSimpleName());
        baseFragment.getLifecycle().addObserver(this);
        fma.b(this);
        fma.i(this);
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        b();
    }

    public final void b() {
        int i;
        Integer num;
        View view = this.e;
        String str = this.d;
        if (view == null) {
            kg8.K(str, "refresh: No bind View,refresh fail!", null);
            return;
        }
        fma fma = this.c;
        int i2 = 0;
        if (hma.g(fma)) {
            Resources resources = this.f13474a.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            i = resources.getDimensionPixelOffset(R$dimen.common_side_pane_close_layout_toolbar_margin_start);
        } else {
            i = 0;
        }
        Boolean valueOf = Boolean.valueOf(zln.r(view, i, 0, 0, 0, 14));
        StringBuilder sb = new StringBuilder("refresh:l=");
        View view2 = this.e;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                i2 = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams);
            }
            num = Integer.valueOf(i2);
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(",isClose=");
        sb.append(hma.g(fma));
        sb.append(",isActive=");
        sb.append(this.b.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED));
        sb.append(",update=");
        sb.append(valueOf);
        sb.append(' ');
        sb.append(this.e);
        kg8.e(str, sb.toString(), null);
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState2, "oldState");
        b();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        this.b.getLifecycle().removeObserver(this);
        fma fma = this.c;
        fma.j(this);
        fma.g(this);
        this.e = null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        b();
    }

    @Override // com.oplus.gallery.basebiz.sidepane.ISidePaneWithViewStateAdjust
    public final void v(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = view;
        b();
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f) {
        View view;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        if (this.e != null && this.b.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED) && (view = this.e) != null) {
            Resources resources = this.f13474a.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            zln.r(view, (int) ((1.0f - f) * ((float) resources.getDimensionPixelOffset(R$dimen.common_side_pane_close_layout_toolbar_margin_start))), 0, 0, 0, 14);
        }
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void g0(int i) {
    }
}
