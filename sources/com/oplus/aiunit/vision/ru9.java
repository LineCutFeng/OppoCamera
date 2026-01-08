package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.standard_lib.ui.toolbar.behavior.HeaderTipScrollBehavior;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ru9 implements View.OnScrollChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HeaderTipScrollBehavior f9630a;

    public /* synthetic */ ru9(HeaderTipScrollBehavior headerTipScrollBehavior) {
        this.f9630a = headerTipScrollBehavior;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Lazy<LinearInterpolator> lazy = HeaderTipScrollBehavior.t;
        HeaderTipScrollBehavior headerTipScrollBehavior = this.f9630a;
        Intrinsics.checkNotNullParameter(headerTipScrollBehavior, "this$0");
        headerTipScrollBehavior.l = i4;
        int i5 = i2 - i4;
        ViewGroup viewGroup = headerTipScrollBehavior.d;
        if (viewGroup != null) {
            RecyclerView recyclerView = headerTipScrollBehavior.b;
            if (recyclerView == null || recyclerView.getScrollState() != 2) {
                z = false;
            } else {
                z = true;
            }
            RecyclerView recyclerView2 = headerTipScrollBehavior.b;
            if (recyclerView2 == null || recyclerView2.getScrollState() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 || z || headerTipScrollBehavior.e()) {
                z3 = false;
            } else {
                z3 = true;
            }
            int height = viewGroup.getHeight();
            if (i5 >= 0 ? height <= 0 || height > headerTipScrollBehavior.e : height > headerTipScrollBehavior.e || headerTipScrollBehavior.l > 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            kg8.c("HeaderTipScrollBehavior", 5, new uu9(z3, i5, headerTipScrollBehavior, z4, height, viewGroup));
            if (viewGroup.getVisibility() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5 || !z3 || headerTipScrollBehavior.e <= 0 || Math.abs(i5) < 1 || !z4) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (z6) {
                int intValue = ((Number) tgc.f(Integer.valueOf(viewGroup.getHeight() - (i5 * 4)), 0, Integer.valueOf(headerTipScrollBehavior.e))).intValue();
                float coerceAtLeast = ((float) RangesKt.coerceAtLeast(headerTipScrollBehavior.e / 2, 1)) * 1.0f;
                float f = (float) intValue;
                float abs = Math.abs(f - coerceAtLeast) / coerceAtLeast;
                int i6 = (f > coerceAtLeast ? 1 : (f == coerceAtLeast ? 0 : -1));
                float f2 = 0.0f;
                if (i6 > 0) {
                    f2 = ((Number) tgc.f(Float.valueOf(abs), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
                }
                viewGroup.setAlpha(f2);
                kg8.c("HeaderTipScrollBehavior", 5, new xu9(intValue, viewGroup, i5, headerTipScrollBehavior));
                headerTipScrollBehavior.j = false;
                headerTipScrollBehavior.f(intValue, true);
            }
        }
    }
}
