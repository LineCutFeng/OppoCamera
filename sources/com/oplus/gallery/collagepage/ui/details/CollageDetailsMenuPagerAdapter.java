package com.oplus.gallery.collagepage.ui.details;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.d84;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.foundation.ui.BaseUiFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollageDetailsMenuPagerAdapter.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/collagepage/ui/details/CollageDetailsMenuPagerAdapter;", "Lcom/coui/appcompat/viewpager/adapter/COUIFragmentStateAdapter;", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCollageDetailsMenuPagerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageDetailsMenuPagerAdapter.kt\ncom/oplus/gallery/collagepage/ui/details/CollageDetailsMenuPagerAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,69:1\n1#2:70\n*E\n"})
/* loaded from: classes8.dex */
public final class CollageDetailsMenuPagerAdapter extends COUIFragmentStateAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final FragmentManager f13837a;
    public final List<String> b;
    public final BaseUiFragment[] c;

    /* compiled from: CollageDetailsMenuPagerAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createFragment] getFragment(position) is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CollageDetailsMenuPagerAdapter(FragmentManager fragmentManager, Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.f13837a = fragmentManager;
        List<String> listOf = CollectionsKt.listOf("router://collage/details_menu_bounds_fragment");
        this.b = listOf;
        this.c = new BaseUiFragment[listOf.size()];
    }

    @Override // com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter
    public final Fragment createFragment(int i) {
        boolean z;
        BaseUiFragment baseUiFragment;
        String a2 = bic.a("f", i);
        FragmentManager fragmentManager = this.f13837a;
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag(a2);
        if (findFragmentByTag != null) {
            fragmentManager.beginTransaction().remove(findFragmentByTag).commitNowAllowingStateLoss();
        }
        d84 d84 = new d84(this, i);
        BaseUiFragment[] baseUiFragmentArr = this.c;
        if (i < 0 || i >= baseUiFragmentArr.length) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            baseUiFragment = baseUiFragmentArr[i];
            if (baseUiFragment == null) {
                baseUiFragment = d84.invoke();
                baseUiFragmentArr[i] = baseUiFragment;
            }
        } else {
            baseUiFragment = null;
        }
        BaseUiFragment baseUiFragment2 = baseUiFragment;
        if (baseUiFragment2 != null) {
            return baseUiFragment2;
        }
        Fragment fragment = new Fragment();
        kg8.s("CollageDetailsMenuPagerAdapter", 3, null, a.INSTANCE, 4);
        return fragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }
}
