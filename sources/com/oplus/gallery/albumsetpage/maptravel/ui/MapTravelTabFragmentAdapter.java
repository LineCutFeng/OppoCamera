package com.oplus.gallery.albumsetpage.maptravel.ui;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.t6j;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.v6j;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MapTravelTabFragmentAdapter.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/albumsetpage/maptravel/ui/MapTravelTabFragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMapTravelTabFragmentAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapTravelTabFragmentAdapter.kt\ncom/oplus/gallery/albumsetpage/maptravel/ui/MapTravelTabFragmentAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,137:1\n1#2:138\n*E\n"})
/* loaded from: classes8.dex */
public final class MapTravelTabFragmentAdapter extends FragmentStateAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final FragmentManager f13360a;
    public final int b;
    public Bundle c;
    public final ArrayList<String> d;
    public final TemplateFragment[] e;

    /* compiled from: MapTravelTabFragmentAdapter.kt */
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

    /* compiled from: MapTravelTabFragmentAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<TemplateFragment> {
        final /* synthetic */ int $position;
        final /* synthetic */ MapTravelTabFragmentAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MapTravelTabFragmentAdapter mapTravelTabFragmentAdapter, int i) {
            super(0);
            this.this$0 = mapTravelTabFragmentAdapter;
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TemplateFragment invoke() {
            Class<?> a2;
            Constructor<?> declaredConstructor;
            t6j t6j = u6j.f10683a;
            String str = this.this$0.d.get(this.$position);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            v6j b = t6j.b(new pkh(str));
            Object newInstance = (b == null || (a2 = b.a()) == null || (declaredConstructor = a2.getDeclaredConstructor(new Class[0])) == null) ? null : declaredConstructor.newInstance(new Object[0]);
            if (newInstance instanceof TemplateFragment) {
                return (TemplateFragment) newInstance;
            }
            return null;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MapTravelTabFragmentAdapter(FragmentManager fragmentManager, Lifecycle lifecycle, int i) {
        super(fragmentManager, lifecycle);
        ArrayList<String> arrayList;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.f13360a = fragmentManager;
        this.b = i;
        if (i == 0) {
            arrayList = CollectionsKt.arrayListOf("router://map/mapview_fragment", "router://main/travel_album_set_tab_fragment");
        } else if (i == 1) {
            arrayList = CollectionsKt.arrayListOf("router://map/mapview_fragment");
        } else {
            arrayList = CollectionsKt.arrayListOf("router://main/travel_album_set_tab_fragment");
        }
        this.d = arrayList;
        this.e = new TemplateFragment[arrayList.size()];
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final Fragment createFragment(int i) {
        kg8.e("MapTravelTabFragmentAdapter", "createFragment " + i, null);
        FragmentManager fragmentManager = this.f13360a;
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag("f" + i);
        if (findFragmentByTag != null) {
            fragmentManager.beginTransaction().remove(findFragmentByTag).commitNowAllowingStateLoss();
        }
        TemplateFragment z = z(i);
        if (z != null) {
            int i2 = this.b;
            if (i2 == 0) {
                if (i == 0) {
                    Bundle bundle = this.c;
                    if (bundle == null) {
                        bundle = BundleKt.bundleOf();
                    }
                    z.setArguments(bundle);
                    return z;
                } else if (i != 1) {
                    return z;
                } else {
                    z.setArguments(BundleKt.bundleOf());
                    return z;
                }
            } else if (i2 == 1) {
                Bundle bundle2 = this.c;
                if (bundle2 == null) {
                    bundle2 = BundleKt.bundleOf();
                }
                z.setArguments(bundle2);
                return z;
            } else {
                z.setArguments(BundleKt.bundleOf());
                return z;
            }
        } else {
            Fragment fragment = new Fragment();
            kg8.s("MapTravelTabFragmentAdapter", 3, null, new a(i), 4);
            return fragment;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    public final TemplateFragment z(int i) {
        boolean z;
        TemplateFragment templateFragment;
        b bVar = new b(this, i);
        TemplateFragment[] templateFragmentArr = this.e;
        if (i < 0 || i >= templateFragmentArr.length) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            templateFragment = templateFragmentArr[i];
            if (templateFragment == null) {
                templateFragment = bVar.invoke();
                templateFragmentArr[i] = templateFragment;
            }
        } else {
            templateFragment = null;
        }
        return templateFragment;
    }
}
