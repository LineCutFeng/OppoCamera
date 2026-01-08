package com.oplus.aiunit.vision;

import com.google.android.material.tabs.TabLayout;
import com.oplus.gallery.videoeditorpage.video.business.music.source.local.BaseNetMusicFragment;

/* compiled from: BaseNetMusicFragment.java */
/* loaded from: classes11.dex */
public final class fs1 extends TabLayout.TabLayoutOnPageChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseNetMusicFragment f4259a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fs1(BaseNetMusicFragment baseNetMusicFragment, TabLayout tabLayout) {
        super(tabLayout);
        this.f4259a = baseNetMusicFragment;
    }

    @Override // com.google.android.material.tabs.TabLayout.TabLayoutOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        BaseNetMusicFragment baseNetMusicFragment = this.f4259a;
        if (baseNetMusicFragment.n != i) {
            baseNetMusicFragment.onChange();
        }
        baseNetMusicFragment.n = i;
        super.onPageSelected(i);
    }
}
