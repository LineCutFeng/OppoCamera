package com.oplus.gallery.sharepage.sendbyapp;

import androidx.viewpager2.widget.ViewPager2;
import com.coui.appcompat.indicator.COUIPageIndicator;
import kotlin.Metadata;

/* compiled from: PagerSendByAppsFragment.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/sharepage/sendbyapp/PagerSendByAppsFragment$onPageChangeListener$1", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PagerSendByAppsFragment$onPageChangeListener$1 extends ViewPager2.OnPageChangeCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PagerSendByAppsFragment f15477a;

    public PagerSendByAppsFragment$onPageChangeListener$1(PagerSendByAppsFragment pagerSendByAppsFragment) {
        this.f15477a = pagerSendByAppsFragment;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrollStateChanged(int i) {
        COUIPageIndicator cOUIPageIndicator = this.f15477a.S;
        if (cOUIPageIndicator != null) {
            cOUIPageIndicator.onPageScrollStateChanged(i);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageScrolled(int i, float f, int i2) {
        COUIPageIndicator cOUIPageIndicator = this.f15477a.S;
        if (cOUIPageIndicator != null) {
            cOUIPageIndicator.onPageScrolled(i, f, i2);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        COUIPageIndicator cOUIPageIndicator = this.f15477a.S;
        if (cOUIPageIndicator != null) {
            cOUIPageIndicator.onPageSelected(i);
        }
    }
}
