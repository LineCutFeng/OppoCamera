package com.oplus.gallery.photopager.viewpager.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Px;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: CompositeOnPageChangeCallback.java */
/* loaded from: classes10.dex */
public final class a extends ViewPager.g {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArrayList f15222a = new CopyOnWriteArrayList(new ArrayList(3));

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void a(int i) {
        Iterator it = this.f15222a.iterator();
        while (it.hasNext()) {
            ((ViewPager.g) it.next()).a(i);
        }
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void b(int i, float f, @Px int i2) {
        Iterator it = this.f15222a.iterator();
        while (it.hasNext()) {
            ((ViewPager.g) it.next()).b(i, f, i2);
        }
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void c(int i) {
        Iterator it = this.f15222a.iterator();
        while (it.hasNext()) {
            ((ViewPager.g) it.next()).c(i);
        }
    }
}
