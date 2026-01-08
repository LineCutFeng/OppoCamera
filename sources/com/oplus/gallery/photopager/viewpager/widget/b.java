package com.oplus.gallery.photopager.viewpager.widget;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Px;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;

/* compiled from: MarginPageTransformer.java */
/* loaded from: classes10.dex */
public class b implements ViewPager.i {

    /* renamed from: a  reason: collision with root package name */
    public final int f15223a;

    public b(@Px int i) {
        if (i >= 0) {
            this.f15223a = i;
            return;
        }
        throw new IllegalArgumentException("Margin must be non-negative");
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.i
    public void transformPage(@NonNull View view, float f) {
        ViewParent parent = view.getParent();
        ViewParent parent2 = parent.getParent();
        if (!(parent instanceof RecyclerView) || !(parent2 instanceof ViewPager)) {
            throw new IllegalStateException("Expected the page view to be managed by a ViewPager2 instance.");
        }
        ViewPager viewPager = (ViewPager) parent2;
        float f2 = ((float) this.f15223a) * f;
        if (viewPager.getOrientation() == 0) {
            if (viewPager.b()) {
                f2 = -f2;
            }
            view.setTranslationX(f2);
            return;
        }
        view.setTranslationY(f2);
    }
}
