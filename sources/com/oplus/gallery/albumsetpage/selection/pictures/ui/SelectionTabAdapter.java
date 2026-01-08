package com.oplus.gallery.albumsetpage.selection.pictures.ui;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.quj;
import com.oplus.aiunit.vision.t6j;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.v6j;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionTabAdapter.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTabAdapter;", "Lcom/coui/appcompat/viewpager/adapter/COUIFragmentStateAdapter;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionTabAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionTabAdapter.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionTabAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionTabAdapter extends COUIFragmentStateAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final FragmentManager f13416a;
    public final Function1<BaseFragment, Unit> b;
    public final ArrayList<Pair<Integer, v6j>> c;
    public final TemplateFragment[] d;

    /* compiled from: SelectionTabAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<TemplateFragment> {
        final /* synthetic */ int $position;
        final /* synthetic */ SelectionTabAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SelectionTabAdapter selectionTabAdapter, int i) {
            super(0);
            this.this$0 = selectionTabAdapter;
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TemplateFragment invoke() {
            Class<?> a2;
            v6j second = this.this$0.c.get(this.$position).getSecond();
            Object newInstance = (second == null || (a2 = second.a()) == null) ? null : a2.newInstance();
            Intrinsics.checkNotNull(newInstance, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment");
            return (TemplateFragment) newInstance;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionTabAdapter(FragmentManager fragmentManager, Lifecycle lifecycle, boolean z, quj quj) {
        super(fragmentManager, lifecycle);
        ArrayList<Pair<Integer, v6j>> arrayList;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.f13416a = fragmentManager;
        this.b = quj;
        if (z) {
            Integer valueOf = Integer.valueOf(R$string.main_fragment_title_timeline);
            t6j t6j = u6j.f10683a;
            arrayList = CollectionsKt.arrayListOf(new Pair(valueOf, t6j.b(new pkh("router://base/selection_timeline_for_video_editor_fragment"))), new Pair(Integer.valueOf(R$string.main_fragment_title_all_album), t6j.b(new pkh("router://base/selection_main_album_set_tab_for_video_editor_fragment"))));
        } else {
            Integer valueOf2 = Integer.valueOf(R$string.main_fragment_title_timeline);
            t6j t6j2 = u6j.f10683a;
            arrayList = CollectionsKt.arrayListOf(new Pair(valueOf2, t6j2.b(new pkh("router://base/selection_timeline_fragment"))), new Pair(Integer.valueOf(R$string.main_fragment_title_all_album), t6j2.b(new pkh("router://base/selection_main_album_set_tab_fragment"))));
        }
        this.c = arrayList;
        this.d = new TemplateFragment[arrayList.size()];
    }

    @Override // com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter
    public final Fragment createFragment(int i) {
        TemplateFragment z = z(i);
        Function1<BaseFragment, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(z);
        }
        return z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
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
            TemplateFragment templateFragment2 = templateFragmentArr[i];
            if (templateFragment2 != null) {
                return templateFragment2;
            }
            String a2 = bic.a("f", i);
            FragmentManager fragmentManager = this.f13416a;
            Fragment findFragmentByTag = fragmentManager.findFragmentByTag(a2);
            if (findFragmentByTag instanceof TemplateFragment) {
                templateFragment = (TemplateFragment) findFragmentByTag;
            } else {
                templateFragment = null;
            }
            if (templateFragment != null) {
                fragmentManager.beginTransaction().remove(templateFragment).commitNow();
            }
            TemplateFragment invoke = aVar.invoke();
            templateFragmentArr[i] = invoke;
            return invoke;
        }
        StringBuilder a3 = be8.a("position ", i, " not in fragment size ");
        a3.append(ArraysKt.getIndices(templateFragmentArr));
        throw new IllegalArgumentException(a3.toString());
    }
}
