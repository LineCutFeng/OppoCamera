package com.coloros.gallery3d.app.tab;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.t6j;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.v6j;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TabFragmentAdapter.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/coloros/gallery3d/app/tab/TabFragmentAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTabFragmentAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabFragmentAdapter.kt\ncom/coloros/gallery3d/app/tab/TabFragmentAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,96:1\n1#2:97\n13374#3,3:98\n*S KotlinDebug\n*F\n+ 1 TabFragmentAdapter.kt\ncom/coloros/gallery3d/app/tab/TabFragmentAdapter\n*L\n86#1:98,3\n*E\n"})
/* loaded from: classes5.dex */
public final class TabFragmentAdapter extends FragmentStateAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final FragmentManager f1302a;
    public final ArrayList<Integer> b = CollectionsKt.arrayListOf(Integer.valueOf((int) R$string.main_fragment_title_timeline), Integer.valueOf((int) R$string.main_fragment_title_all_album));
    public final ArrayList<String> c;
    public final TemplateFragment[] d;

    /* compiled from: TabFragmentAdapter.kt */
    /* loaded from: classes5.dex */
    public static final class a extends Lambda implements Function0<TemplateFragment> {
        final /* synthetic */ int $position;
        final /* synthetic */ TabFragmentAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TabFragmentAdapter tabFragmentAdapter, int i) {
            super(0);
            this.this$0 = tabFragmentAdapter;
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TemplateFragment invoke() {
            t6j t6j = u6j.f10683a;
            String str = this.this$0.c.get(this.$position);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            v6j b = t6j.b(new pkh(str));
            Class<?> a2 = b != null ? b.a() : null;
            Intrinsics.checkNotNull(a2);
            Object newInstance = a2.newInstance();
            if (newInstance instanceof TemplateFragment) {
                return (TemplateFragment) newInstance;
            }
            return null;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TabFragmentAdapter(FragmentManager fragmentManager, Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.f1302a = fragmentManager;
        ArrayList<String> arrayListOf = CollectionsKt.arrayListOf("router://main/timeline_tab_fragment", "router://main/main_tab_album_set_fragment");
        this.c = arrayListOf;
        this.d = new TemplateFragment[arrayListOf.size()];
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final Fragment createFragment(int i) {
        FragmentManager fragmentManager = this.f1302a;
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag("f" + i);
        if (findFragmentByTag != null) {
            fragmentManager.beginTransaction().remove(findFragmentByTag).commitNowAllowingStateLoss();
        }
        TemplateFragment z = z(i);
        Intrinsics.checkNotNull(z);
        return z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public final TemplateFragment z(int i) {
        boolean z;
        TemplateFragment templateFragment;
        a aVar = new a(this, i);
        TemplateFragment[] templateFragmentArr = this.d;
        if (i < 0 || i >= templateFragmentArr.length) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            templateFragment = templateFragmentArr[i];
            if (templateFragment == null) {
                templateFragment = aVar.invoke();
                templateFragmentArr[i] = templateFragment;
            }
        } else {
            templateFragment = null;
        }
        return templateFragment;
    }
}
