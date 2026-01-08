package com.oplus.aiunit.vision;

import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.oplus.gallery.videoeditorpage.video.business.caption.CaptionInputDialogFragment;

/* compiled from: CaptionInputDialogFragment.kt */
/* loaded from: classes11.dex */
public final class k13 implements TabLayout.OnTabSelectedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CaptionInputDialogFragment f6119a;
    public final /* synthetic */ ViewPager2 b;

    public k13(CaptionInputDialogFragment captionInputDialogFragment, ViewPager2 viewPager2) {
        this.f6119a = captionInputDialogFragment;
        this.b = viewPager2;
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(TabLayout.Tab tab) {
        if (tab != null) {
            this.b.setCurrentItem(tab.getPosition(), false);
        }
        int i = CaptionInputDialogFragment.B;
        this.f6119a.N1();
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab tab) {
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab tab) {
    }
}
