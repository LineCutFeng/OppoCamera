package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.gallery.standard_lib.ui.toolbar.behavior.HideableDividerToolbarBehavior;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HideableDividerToolbarBehavior.kt */
/* loaded from: classes10.dex */
public final class uy9 implements View.OnScrollChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HideableDividerToolbarBehavior f11029a;

    public uy9(HideableDividerToolbarBehavior hideableDividerToolbarBehavior) {
        this.f11029a = hideableDividerToolbarBehavior;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        ViewGroup viewGroup;
        boolean z;
        Intrinsics.checkNotNullParameter(view, "v");
        HideableDividerToolbarBehavior hideableDividerToolbarBehavior = this.f11029a;
        if (i2 == 0 && i4 == 0) {
            hideableDividerToolbarBehavior.h = 0;
        }
        if (hideableDividerToolbarBehavior.f != null) {
            View view2 = hideableDividerToolbarBehavior.g;
            Unit unit = null;
            if (view2 instanceof ViewGroup) {
                viewGroup = (ViewGroup) view2;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i5 = 0;
                while (true) {
                    if (i5 >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i5);
                    if (childAt.getVisibility() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        view2 = childAt;
                        break;
                    }
                    i5++;
                }
            }
            int[] iArr = hideableDividerToolbarBehavior.i;
            if (view2 != null) {
                view2.getLocationOnScreen(iArr);
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                int i6 = hideableDividerToolbarBehavior.h - iArr[1];
                View view3 = hideableDividerToolbarBehavior.f;
                if (view3 != null) {
                    view3.setAlpha(k12.a(i6, 0, hideableDividerToolbarBehavior.c));
                    float a2 = k12.a(i6, hideableDividerToolbarBehavior.e, hideableDividerToolbarBehavior.d);
                    ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                    if (layoutParams != null) {
                        AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
                        int i7 = (int) ((((float) 1) - a2) * ((float) hideableDividerToolbarBehavior.b));
                        layoutParams2.setMargins(i7, ((LinearLayout.LayoutParams) layoutParams2).topMargin, i7, ((LinearLayout.LayoutParams) layoutParams2).bottomMargin);
                        view3.setLayoutParams(layoutParams2);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
                }
            }
        }
    }
}
