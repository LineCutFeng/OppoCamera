package com.oplus.gallery.sharedalbumpage.ui.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter;
import com.oplus.aiunit.vision.pfk;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumTabFragmentAdapter.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/adapter/SharedAlbumTabFragmentAdapter;", "Lcom/coui/appcompat/viewpager/adapter/COUIFragmentStateAdapter;", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumTabFragmentAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumTabFragmentAdapter.kt\ncom/oplus/gallery/sharedalbumpage/ui/adapter/SharedAlbumTabFragmentAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
/* loaded from: classes10.dex */
public final class SharedAlbumTabFragmentAdapter extends COUIFragmentStateAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final FragmentManager f15438a;
    public final ArrayList<Integer> b;
    public final ArrayList<String> c;
    public final Fragment[] d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumTabFragmentAdapter(FragmentManager fragmentManager, Lifecycle lifecycle, ArrayList<Integer> arrayList, ArrayList<String> arrayList2) {
        super(fragmentManager, lifecycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(arrayList, "fragmentTitles");
        Intrinsics.checkNotNullParameter(arrayList2, "fragmentRouterList");
        this.f15438a = fragmentManager;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = new Fragment[arrayList2.size()];
    }

    @Override // com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter
    public final Fragment createFragment(int i) {
        boolean z;
        Fragment fragment;
        FragmentManager fragmentManager = this.f15438a;
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag("f" + i);
        if (findFragmentByTag != null) {
            fragmentManager.beginTransaction().remove(findFragmentByTag).commitNow();
        }
        pfk pfk = new pfk(this, i);
        Fragment[] fragmentArr = this.d;
        if (i < 0 || i >= fragmentArr.length) {
            z = false;
        } else {
            z = true;
        }
        Fragment fragment2 = null;
        if (z) {
            fragment = fragmentArr[i];
            if (fragment == null) {
                fragment = pfk.invoke();
                fragmentArr[i] = fragment;
            }
        } else {
            fragment = null;
        }
        Fragment fragment3 = fragment;
        if (fragment3 != null) {
            fragment2 = fragment3;
        }
        if (fragment2 == null) {
            return new Fragment();
        }
        return fragment2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }
}
