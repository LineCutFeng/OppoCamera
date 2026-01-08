package com.oplus.aiunit.vision;

import android.graphics.Typeface;
import android.widget.TextView;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.google.android.material.tabs.TabLayout;
import com.oplus.gallery.videoeditorpage.video.business.music.source.local.BaseNetMusicFragment;

/* compiled from: BaseNetMusicFragment.java */
/* loaded from: classes11.dex */
public final class gs1 implements TabLayout.OnTabSelectedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseNetMusicFragment f4722a;

    public gs1(BaseNetMusicFragment baseNetMusicFragment) {
        this.f4722a = baseNetMusicFragment;
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(TabLayout.Tab tab) {
        if (!(tab.getCustomView() instanceof TextView)) {
            kg8.j(3, "BaseNetMusicFragment", "onTabSelected, tab data error.");
            return;
        }
        BaseNetMusicFragment baseNetMusicFragment = this.f4722a;
        baseNetMusicFragment.m.setCurrentItem(tab.getPosition(), false);
        int position = tab.getPosition();
        for (int i = 0; i < baseNetMusicFragment.l.getTabCount(); i++) {
            TabLayout.Tab tabAt = baseNetMusicFragment.l.getTabAt(i);
            if (tabAt != null && (tabAt.getCustomView() instanceof TextView)) {
                if (position == i) {
                    ((TextView) tabAt.getCustomView()).setTypeface(Typeface.create(COUIChangeTextUtil.MEDIUM_FONT, 0));
                } else {
                    ((TextView) tabAt.getCustomView()).setTypeface(Typeface.create("sans-serif-regular", 0));
                }
            }
        }
        ch6 ch6 = baseNetMusicFragment.f;
        if (ch6 != null && ch6.J()) {
            baseNetMusicFragment.f.n0();
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab tab) {
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab tab) {
    }
}
