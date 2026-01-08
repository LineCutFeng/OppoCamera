package com.oplus.gallery.photopager.viewpager.widget;

import com.oplus.gallery.photopager.viewpager.widget.ViewPager;

/* compiled from: ViewPager.java */
/* loaded from: classes10.dex */
public final class e extends ViewPager.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewPager.h f15227a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(ViewPager.h hVar) {
        super(0);
        this.f15227a = hVar;
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.e, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onChanged() {
        this.f15227a.b();
    }
}
