package com.oplus.gallery.photopager.viewpager.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import java.util.Locale;

/* compiled from: PageTransformerAdapter.java */
/* loaded from: classes10.dex */
public final class c extends ViewPager.g {

    /* renamed from: a  reason: collision with root package name */
    public final LinearLayoutManager f15224a;
    public ViewPager.i b;

    public c(LinearLayoutManager linearLayoutManager) {
        this.f15224a = linearLayoutManager;
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void b(int i, float f, int i2) {
        if (this.b != null) {
            float f2 = -f;
            int i3 = 0;
            while (true) {
                LinearLayoutManager linearLayoutManager = this.f15224a;
                if (i3 < linearLayoutManager.getChildCount()) {
                    View childAt = linearLayoutManager.getChildAt(i3);
                    if (childAt != null) {
                        this.b.transformPage(childAt, ((float) (linearLayoutManager.getPosition(childAt) - i)) + f2);
                        i3++;
                    } else {
                        throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i3), Integer.valueOf(linearLayoutManager.getChildCount())));
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void a(int i) {
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void c(int i) {
    }
}
