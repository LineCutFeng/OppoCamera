package com.oplus.gallery.sharedalbumpage.ui;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.c6a;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.ibe;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.khk;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.vd0;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.whk;
import com.oplus.aiunit.vision.yck;
import com.oplus.aiunit.vision.yhk;
import com.oplus.aiunit.vision.ynm;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.sharedalbumpage.ui.widget.SharedAlbumLoadingView;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumListViewModel;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainTabViewModel;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumListFragment.kt */
@w6j
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00052\u00020\u0006B\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedAlbumListFragment;", "Lcom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumTabListFragment;", "Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse;", "Lcom/oplus/aiunit/vision/whk;", "Lcom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumListViewModel;", "Lcom/oplus/aiunit/vision/ibe;", "Lcom/oplus/aiunit/vision/c6a;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumListFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumListFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,155:1\n78#2,5:156\n*S KotlinDebug\n*F\n+ 1 SharedAlbumListFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumListFragment\n*L\n48#1:156,5\n*E\n"})
/* loaded from: classes10.dex */
public class SharedAlbumListFragment extends BaseSharedAlbumTabListFragment<SharedAlbumResponse, whk, SharedAlbumListViewModel> implements ibe, c6a {
    public long U;
    public final Lazy V = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumMainViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumListFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumListFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });
    public final Lazy W = LazyKt.lazy(new b(this));

    /* compiled from: SharedAlbumListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ SharedAlbumListFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumListFragment sharedAlbumListFragment) {
            super(1);
            this.this$0 = sharedAlbumListFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                kg8.e("SharedAlbumListFragment", "afterViewCreated, refreshAlbumInfo", null);
                this.this$0.U2();
            }
        }
    }

    /* compiled from: SharedAlbumListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<SharedAlbumMainTabViewModel> {
        final /* synthetic */ SharedAlbumListFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SharedAlbumListFragment sharedAlbumListFragment) {
            super(0);
            this.this$0 = sharedAlbumListFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SharedAlbumMainTabViewModel invoke() {
            Fragment parentFragment = this.this$0.getParentFragment();
            if (parentFragment != null) {
                return (SharedAlbumMainTabViewModel) new ViewModelProvider(parentFragment).get(SharedAlbumMainTabViewModel.class);
            }
            return null;
        }
    }

    /* compiled from: SharedAlbumListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15425a;

        public c(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "function");
            this.f15425a = aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15425a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15425a;
        }

        public final int hashCode() {
            return this.f15425a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15425a.invoke(obj);
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final void I2() {
        SharedAlbumLoadingView sharedAlbumLoadingView = this.G;
        if (sharedAlbumLoadingView != null) {
            sharedAlbumLoadingView.setVisibility(0);
            sharedAlbumLoadingView.bringToFront();
        }
        SharedAlbumListViewModel sharedAlbumListViewModel = (SharedAlbumListViewModel) this.Q;
        if (sharedAlbumListViewModel != null) {
            sharedAlbumListViewModel.I();
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final List<dbb<whk>> J2() {
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            arrayList.add(new dbb(whk.class, new yhk(context, this)));
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final jlb O2() {
        l99.a aVar = new l99.a();
        aVar.f(k().f14055a.f14056a.intValue());
        aVar.d = getResources().getDimensionPixelOffset(R$dimen.card_album_recyclerView_edge);
        aVar.e(getResources().getDimensionPixelOffset(com.oplus.gallery.cloudsyncpage.sharedalbum.R$dimen.shared_album_tab_gap_in_my_album_fragment));
        aVar.g(vd0.b(aVar.c(), getContext()));
        l99 a2 = aVar.a();
        RectF rectF = a2.g;
        rectF.top = getResources().getDimension(com.oplus.gallery.cloudsyncpage.sharedalbum.R$dimen.shared_album_item_gap_top_in_my_album);
        rectF.bottom = getResources().getDimension(com.oplus.gallery.cloudsyncpage.sharedalbum.R$dimen.shared_album_item_gap_bottom_in_my_album);
        return a2;
    }

    @Override // com.oplus.aiunit.vision.ibe
    public final void P0(SharedAlbumResponse sharedAlbumResponse) {
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        SharedAlbumListViewModel sharedAlbumListViewModel = (SharedAlbumListViewModel) this.Q;
        if (sharedAlbumListViewModel != null) {
            sharedAlbumListViewModel.K(sharedAlbumResponse);
        }
    }

    /* Return type fixed from 'com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel' to match base method */
    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final SharedAlbumListViewModel Q2() {
        return (SharedAlbumListViewModel) new ViewModelProvider(this).get(SharedAlbumListViewModel.class);
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final void R2() {
        SharedAlbumMainTabViewModel sharedAlbumMainTabViewModel = (SharedAlbumMainTabViewModel) this.W.getValue();
        if (sharedAlbumMainTabViewModel != null) {
            sharedAlbumMainTabViewModel.e.postValue(Boolean.TRUE);
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final void T2() {
        M2();
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        ((SharedAlbumMainViewModel) this.V.getValue()).C(this);
        SharedAlbumMainTabViewModel sharedAlbumMainTabViewModel = (SharedAlbumMainTabViewModel) this.W.getValue();
        if (sharedAlbumMainTabViewModel != null && (mutableLiveData = sharedAlbumMainTabViewModel.f) != null) {
            mutableLiveData.observe(this, new c(new a(this)));
        }
    }

    @Override // com.oplus.aiunit.vision.ibe
    public final void f0(String str) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        SharedAlbumListViewModel sharedAlbumListViewModel = (SharedAlbumListViewModel) this.Q;
        if (sharedAlbumListViewModel != null) {
            sharedAlbumListViewModel.L(str);
        }
    }

    @Override // com.oplus.aiunit.vision.c6a
    public final void m0() {
        RecyclerView recyclerView = this.P;
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(0);
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment, com.oplus.aiunit.vision.cbb
    public final void o(int i, int i2, View view, uln uln) {
        SharedAlbumResponse sharedAlbumResponse;
        whk whk = (whk) uln;
        if (whk != null) {
            sharedAlbumResponse = whk.f11700a;
        } else {
            sharedAlbumResponse = null;
        }
        if (sharedAlbumResponse == null) {
            kg8.o("SharedAlbumListFragment", "onItemClick album is null", null);
        } else {
            yck.a(this, sharedAlbumResponse, new ArrayList());
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ((SharedAlbumMainViewModel) this.V.getValue()).F(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        boolean z;
        super.onPause();
        long currentTimeMillis = System.currentTimeMillis() - this.U;
        if (this.R == 101) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter("album_tab_shared_album", "enterId");
        ynm.c(kom.b, "2006021001", "2006021", null, false, new khk("album_tab_shared_album", z, currentTimeMillis), 12);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.U = System.currentTimeMillis();
    }

    @Override // com.oplus.aiunit.vision.ibe
    public final void q1(SharedAlbumResponse sharedAlbumResponse) {
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        SharedAlbumListViewModel sharedAlbumListViewModel = (SharedAlbumListViewModel) this.Q;
        if (sharedAlbumListViewModel != null) {
            sharedAlbumListViewModel.M(sharedAlbumResponse);
        }
    }
}
