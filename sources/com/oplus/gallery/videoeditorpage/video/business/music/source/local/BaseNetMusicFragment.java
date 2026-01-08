package com.oplus.gallery.videoeditorpage.video.business.music.source.local;

import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.textview.COUITextView;
import com.google.android.material.tabs.TabLayout;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.rgj;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.video.business.music.BaseMusicFragment;
import com.oplus.gallery.videoeditorpage.video.business.music.source.SongLibraryDialog;
import com.oplus.gallery.videoeditorpage.video.business.music.source.local.BaseNetMusicFragment;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class BaseNetMusicFragment extends BaseMusicFragment implements SongLibraryDialog.b {
    public static final /* synthetic */ int o = 0;
    public final ArrayList k = new ArrayList();
    public TabLayout l;
    public ViewPager m;
    public int n;

    /* loaded from: classes11.dex */
    public class a extends FragmentPagerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final FragmentManager f15762a;

        public a(@NonNull FragmentManager fragmentManager) {
            super(fragmentManager, 1);
            this.f15762a = fragmentManager;
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
        public final void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
            this.f15762a.beginTransaction().hide((Fragment) BaseNetMusicFragment.this.k.get(i)).commitNowAllowingStateLoss();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public final int getCount() {
            return BaseNetMusicFragment.this.k.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        @NonNull
        public final Fragment getItem(int i) {
            return (Fragment) BaseNetMusicFragment.this.k.get(i);
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
        @NonNull
        public final Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
            Fragment fragment = (Fragment) super.instantiateItem(viewGroup, i);
            this.f15762a.beginTransaction().show(fragment).commitNowAllowingStateLoss();
            return fragment;
        }
    }

    public final void S1(int i, String str, String str2) {
        int i2;
        COUITextView cOUITextView = (COUITextView) LayoutInflater.from(getContext()).inflate(R$layout.music_base_tab_custom_view, (ViewGroup) null);
        cOUITextView.setText(str2);
        TabLayout.Tab newTab = this.l.newTab();
        Context context = getContext();
        Lazy lazy = rgj.f9475a;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i3 = displayMetrics.widthPixels;
        int i4 = displayMetrics.heightPixels;
        if (i3 < i4) {
            i2 = i3;
        } else {
            i2 = i4;
        }
        if (i3 < i4) {
            i3 = i4;
        }
        cOUITextView.setMaxWidth((int) (((float) ((Integer) new Pair(Integer.valueOf(i2), Integer.valueOf(i3)).getFirst()).intValue()) * 0.3f));
        this.l.addTab(newTab.setCustomView(cOUITextView));
        LocalAudioFragment localAudioFragment = new LocalAudioFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("category", i);
        bundle.putString("categoryKey", str);
        localAudioFragment.setArguments(bundle);
        ch6 ch6 = this.f;
        localAudioFragment.f = ch6;
        if (ch6 != null) {
            ch6.c(localAudioFragment);
        }
        localAudioFragment.g = this.g;
        String str3 = this.h;
        localAudioFragment.h = str3;
        if (str3 == null) {
            localAudioFragment.h = "";
        }
        String str4 = this.i;
        localAudioFragment.i = str4;
        if (str4 == null) {
            localAudioFragment.i = "";
        }
        this.k.add(localAudioFragment);
    }

    public void T1() {
        this.l.removeAllTabs();
        this.m.setVisibility(0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x001f  */
    @Override // com.oplus.gallery.videoeditorpage.video.business.music.source.SongLibraryDialog.b
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onChange() {
        /*
            r3 = this;
            java.lang.String r0 = "onPageChange"
            java.lang.String r1 = "BaseNetMusicFragment"
            r2 = 3
            com.oplus.aiunit.vision.kg8.b(r1, r2, r0)
            int r0 = r3.n
            if (r0 < 0) goto L_0x001c
            java.util.ArrayList r3 = r3.k
            int r1 = r3.size()
            if (r0 < r1) goto L_0x0015
            goto L_0x001c
        L_0x0015:
            java.lang.Object r3 = r3.get(r0)
            com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment r3 = (com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment) r3
            goto L_0x001d
        L_0x001c:
            r3 = 0
        L_0x001d:
            if (r3 == 0) goto L_0x0022
            r3.onChange()
        L_0x0022:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.music.source.local.BaseNetMusicFragment.onChange():void");
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R$layout.videoeditor_fragment_recommend_music, viewGroup, false);
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.post(new Runnable(this, view) { // from class: com.oplus.aiunit.vision.ov3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Object f8235a;
            public final /* synthetic */ Object b;

            {
                this.f8235a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                BaseNetMusicFragment baseNetMusicFragment = (BaseNetMusicFragment) this.f8235a;
                View view2 = (View) this.b;
                int i = BaseNetMusicFragment.o;
                baseNetMusicFragment.getClass();
                baseNetMusicFragment.l = (TabLayout) view2.findViewById(R$id.recommend_music_tab);
                baseNetMusicFragment.m = (ViewPager) view2.findViewById(R$id.recommend_music_pager);
                baseNetMusicFragment.T1();
                if (baseNetMusicFragment.j != null) {
                    baseNetMusicFragment.m.setAdapter(new BaseNetMusicFragment.a(baseNetMusicFragment.getChildFragmentManager()));
                    baseNetMusicFragment.m.addOnPageChangeListener(new fs1(baseNetMusicFragment, baseNetMusicFragment.l));
                }
                baseNetMusicFragment.l.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new gs1(baseNetMusicFragment));
            }
        });
    }
}
