package com.oplus.gallery.sharedalbumpage.ui;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.ibe;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.sck;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.vd0;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.whk;
import com.oplus.aiunit.vision.yhk;
import com.oplus.aiunit.vision.yim;
import com.oplus.aiunit.vision.zbk;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$drawable;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.sharedalbumpage.ui.widget.SharedAlbumLoadingView;
import com.oplus.gallery.sharedalbumpage.ui.widget.SharedGridLayoutManager;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumListViewModel;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel;
import com.oplus.gallery.standard_lib.baselist.view.GridItemGapDecoration;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumChooseFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedAlbumChooseFragment;", "Lcom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumTabListFragment;", "Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse;", "Lcom/oplus/aiunit/vision/whk;", "Lcom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumListViewModel;", "Lcom/oplus/aiunit/vision/ibe;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumChooseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumChooseFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumChooseFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,200:1\n78#2,5:201\n*S KotlinDebug\n*F\n+ 1 SharedAlbumChooseFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumChooseFragment\n*L\n58#1:201,5\n*E\n"})
/* loaded from: classes10.dex */
public final class SharedAlbumChooseFragment extends BaseSharedAlbumTabListFragment<SharedAlbumResponse, whk, SharedAlbumListViewModel> implements ibe {
    public static final /* synthetic */ int X = 0;
    public View U;
    public COUIToolbar V;
    public final Lazy W = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumMainViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumChooseFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumChooseFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });

    /* compiled from: SharedAlbumChooseFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ AppUiResponder.b $uiConfig;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AppUiResponder.b bVar) {
            super(0);
            this.$uiConfig = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAppUiStateChanged,windowWidth:" + this.$uiConfig.f14055a + " windowHeight:" + this.$uiConfig.b;
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final void H2() {
        jlb jlb = this.E;
        Intrinsics.checkNotNull(jlb, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.baselist.bean.GridLayoutDetail");
        GridItemGapDecoration gridItemGapDecoration = new GridItemGapDecoration((l99) jlb);
        RecyclerView recyclerView = this.P;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(gridItemGapDecoration);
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
    public final LinearLayoutManager L2(RecyclerView recyclerView, Context context, jlb jlb) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jlb, "layoutDetail");
        if (jlb instanceof l99) {
            return new SharedGridLayoutManager(recyclerView, (l99) jlb);
        }
        return new COUILinearLayoutManager(context);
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
        SharedAlbumListViewModel sharedAlbumListViewModel = (SharedAlbumListViewModel) new ViewModelProvider(this).get(SharedAlbumListViewModel.class);
        sharedAlbumListViewModel.h = true;
        return sharedAlbumListViewModel;
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final void T2() {
        M2();
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        View findViewById = view.findViewById(R$id.divider);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.U = findViewById;
        View findViewById2 = view.findViewById(com.oplus.gallery.cloudsyncpage.sharedalbum.R$id.toolbar);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.V = (COUIToolbar) findViewById2;
        yim.b(this, true, 2, null, null, 28);
        COUIToolbar cOUIToolbar = this.V;
        View view2 = null;
        if (cOUIToolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            cOUIToolbar = null;
        }
        cOUIToolbar.setNavigationIcon(R$drawable.ic_shared_album_home_close);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ActionBar supportActionBar = ((AppCompatActivity) activity).getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setTitle(R$string.base_title_select_album);
        }
        View view3 = this.U;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("divider");
        } else {
            view2 = view3;
        }
        view2.setVisibility(8);
        super.W1(view, bundle);
        ((SharedAlbumMainViewModel) this.W.getValue()).C(this);
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.fragment_shared_album_choose;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        int i;
        LiveData liveData;
        List list;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        kg8.c("SharedAlbumChooseFragment", 3, new a(bVar));
        if (bVar.f14055a.b() || bVar.g.b()) {
            V2();
            RecyclerView.Adapter adapter = this.D;
            if (adapter != null) {
                SharedAlbumListViewModel sharedAlbumListViewModel = (SharedAlbumListViewModel) this.Q;
                if (sharedAlbumListViewModel == null || (liveData = sharedAlbumListViewModel.d) == null || (list = (List) liveData.getValue()) == null) {
                    i = 0;
                } else {
                    i = list.size();
                }
                adapter.notifyItemRangeChanged(0, i);
            }
        }
    }

    public final void a3(SharedAlbumResponse sharedAlbumResponse) {
        FragmentManager childFragmentManager;
        FragmentTransaction beginTransaction;
        FragmentTransaction remove;
        Fragment parentFragment = getParentFragment();
        if (!(parentFragment == null || (childFragmentManager = parentFragment.getChildFragmentManager()) == null || (beginTransaction = childFragmentManager.beginTransaction()) == null || (remove = beginTransaction.remove(this)) == null)) {
            remove.commitAllowingStateLoss();
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putSerializable("bundle_current_album", sharedAlbumResponse);
        FragmentKt.setFragmentResult(this, "jump_to_choose", arguments);
    }

    @Override // com.oplus.aiunit.vision.ibe
    public final void f0(String str) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        SharedAlbumListViewModel sharedAlbumListViewModel = (SharedAlbumListViewModel) this.Q;
        if (sharedAlbumListViewModel != null) {
            sharedAlbumListViewModel.L(str);
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment, com.oplus.aiunit.vision.cbb
    public final void o(int i, int i2, View view, uln uln) {
        SharedAlbumResponse sharedAlbumResponse;
        whk whk = (whk) uln;
        if (i == 0) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            sck.a(requireContext, null, "albums_choosing_page", new zbk(this));
            return;
        }
        if (whk != null) {
            sharedAlbumResponse = whk.f11700a;
        } else {
            sharedAlbumResponse = null;
        }
        if (sharedAlbumResponse == null) {
            kg8.o("SharedAlbumChooseFragment", "onItemClick album is null", null);
        } else {
            a3(sharedAlbumResponse);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ((SharedAlbumMainViewModel) this.W.getValue()).F(this);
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
