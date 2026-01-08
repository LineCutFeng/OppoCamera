package com.oplus.gallery.albumsetpage.allalbum.ui;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.t6j;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.v6j;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MyAlbumSetTabAdapter.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/ui/MyAlbumSetTabAdapter;", "Lcom/coui/appcompat/viewpager/adapter/COUIFragmentStateAdapter;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMyAlbumSetTabAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyAlbumSetTabAdapter.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/MyAlbumSetTabAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
/* loaded from: classes8.dex */
public final class MyAlbumSetTabAdapter extends COUIFragmentStateAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final FragmentManager f13323a;
    public final ArrayList<String> b;
    public final BaseFragment[] c;

    /* compiled from: MyAlbumSetTabAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "createFragment getFragment(position) is null";
        }
    }

    /* compiled from: MyAlbumSetTabAdapter.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<BaseFragment> {
        final /* synthetic */ int $position;
        final /* synthetic */ MyAlbumSetTabAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MyAlbumSetTabAdapter myAlbumSetTabAdapter, int i) {
            super(0);
            this.this$0 = myAlbumSetTabAdapter;
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final BaseFragment invoke() {
            Class<?> a2;
            Constructor<?> declaredConstructor;
            t6j t6j = u6j.f10683a;
            String str = this.this$0.b.get(this.$position);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            v6j b = t6j.b(new pkh(str));
            Object newInstance = (b == null || (a2 = b.a()) == null || (declaredConstructor = a2.getDeclaredConstructor(new Class[0])) == null) ? null : declaredConstructor.newInstance(new Object[0]);
            if (newInstance instanceof BaseFragment) {
                return (BaseFragment) newInstance;
            }
            return null;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MyAlbumSetTabAdapter(FragmentManager fragmentManager, Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.f13323a = fragmentManager;
        ArrayList<String> arrayListOf = CollectionsKt.arrayListOf("router://main/my_album_set_fragment", "router://main/share_album_set_fragment");
        this.b = arrayListOf;
        this.c = new BaseFragment[arrayListOf.size()];
    }

    @Override // com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter
    public final Fragment createFragment(int i) {
        String a2 = bic.a("f", i);
        FragmentManager fragmentManager = this.f13323a;
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag(a2);
        if (findFragmentByTag != null) {
            fragmentManager.beginTransaction().remove(findFragmentByTag).commitNowAllowingStateLoss();
        }
        BaseFragment z = z(i);
        if (z != null) {
            return z;
        }
        Fragment fragment = new Fragment();
        kg8.s("MyAlbumSetTabAdapter", 3, null, a.INSTANCE, 4);
        return fragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public final BaseFragment z(int i) {
        boolean z;
        BaseFragment baseFragment;
        b bVar = new b(this, i);
        BaseFragment[] baseFragmentArr = this.c;
        if (i < 0 || i >= baseFragmentArr.length) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            baseFragment = baseFragmentArr[i];
            if (baseFragment == null) {
                baseFragment = bVar.invoke();
                baseFragmentArr[i] = baseFragment;
            }
        } else {
            baseFragment = null;
        }
        return baseFragment;
    }
}
