package com.oplus.gallery.albumsetpage.travel;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.ewm;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TravelAlbumSetTabAdapter.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/albumsetpage/travel/TravelAlbumSetTabAdapter;", "Lcom/coui/appcompat/viewpager/adapter/COUIFragmentStateAdapter;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTravelAlbumSetTabAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelAlbumSetTabAdapter.kt\ncom/oplus/gallery/albumsetpage/travel/TravelAlbumSetTabAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
/* loaded from: classes8.dex */
public final class TravelAlbumSetTabAdapter extends COUIFragmentStateAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final FragmentManager f13443a;
    public final LinkedHashMap b = new LinkedHashMap();

    /* compiled from: TravelAlbumSetTabAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("createFragment getFragment("), this.$position, ") is null");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TravelAlbumSetTabAdapter(FragmentManager fragmentManager, Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.f13443a = fragmentManager;
    }

    @Override // com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter
    public final Fragment createFragment(int i) {
        boolean z;
        BaseFragment baseFragment;
        String a2 = bic.a("f", i);
        FragmentManager fragmentManager = this.f13443a;
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag(a2);
        if (findFragmentByTag != null) {
            fragmentManager.beginTransaction().remove(findFragmentByTag).commitNowAllowingStateLoss();
        }
        LinkedHashMap linkedHashMap = this.b;
        int size = linkedHashMap.size();
        BaseFragment[] baseFragmentArr = new BaseFragment[size];
        ewm ewm = new ewm(this, i);
        if (i < 0 || i >= size) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            baseFragment = baseFragmentArr[i];
            if (baseFragment == null) {
                baseFragment = ewm.invoke();
                baseFragmentArr[i] = baseFragment;
            }
        } else {
            baseFragment = null;
        }
        BaseFragment baseFragment2 = baseFragment;
        if (baseFragment2 != null) {
            Bundle arguments = baseFragment2.getArguments();
            if (arguments == null) {
                arguments = BundleKt.bundleOf();
            }
            Intrinsics.checkNotNull(arguments);
            arguments.putBoolean("hide_internal_toolbar", true);
            arguments.putInt("year", ((Number) CollectionsKt.elementAt(linkedHashMap.keySet(), i)).intValue());
            baseFragment2.setArguments(arguments);
            return baseFragment2;
        }
        Fragment fragment = new Fragment();
        kg8.s("TravelAlbumSetTabAdapter", 3, null, new a(i), 4);
        return fragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }
}
