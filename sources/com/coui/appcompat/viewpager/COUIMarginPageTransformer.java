package com.coui.appcompat.viewpager;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Px;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes5.dex */
public class COUIMarginPageTransformer implements ViewPager2.PageTransformer {
    private final int mMarginPx;

    public COUIMarginPageTransformer(@Px int i) {
        if (i >= 0) {
            this.mMarginPx = i;
            return;
        }
        throw new IllegalArgumentException("Margin must be non-negative");
    }

    private COUIViewPager2 requireViewPager(@NonNull View view) {
        ViewParent parent = view.getParent();
        ViewParent parent2 = parent.getParent();
        if ((parent instanceof RecyclerView) && (parent2 instanceof COUIViewPager2)) {
            return (COUIViewPager2) parent2;
        }
        throw new IllegalStateException("Expected the page view to be managed by a ViewPager2 instance.");
    }

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(@NonNull View view, float f) {
        COUIViewPager2 requireViewPager = requireViewPager(view);
        float f2 = ((float) this.mMarginPx) * f;
        if (requireViewPager.getOrientation() == 0) {
            if (requireViewPager.isRtl()) {
                f2 = -f2;
            }
            view.setTranslationX(f2);
            return;
        }
        view.setTranslationY(f2);
    }
}
