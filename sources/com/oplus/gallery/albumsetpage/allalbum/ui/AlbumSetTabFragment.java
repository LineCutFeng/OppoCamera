package com.oplus.gallery.albumsetpage.allalbum.ui;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.dae;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.gnb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.km0;
import com.oplus.aiunit.vision.nda;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.uhm;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wj5;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.xna;
import com.oplus.aiunit.vision.yhm;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.AlbumSetTabViewModel;
import com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumSetTabFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/ui/AlbumSetTabFragment;", "Lcom/oplus/gallery/albumsetpage/base/BaseAlbumSetTabFragment;", "Lcom/oplus/aiunit/vision/dae;", "Lcom/oplus/aiunit/vision/xna;", "Lcom/oplus/aiunit/vision/nda;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAlbumSetTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/AlbumSetTabFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n1#2:228\n*E\n"})
/* loaded from: classes8.dex */
public final class AlbumSetTabFragment extends BaseAlbumSetTabFragment implements dae, xna, nda {
    public static final /* synthetic */ int W0 = 0;

    /* compiled from: AlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ AlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AlbumSetTabFragment albumSetTabFragment) {
            super(1);
            this.this$0 = albumSetTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            AlbumSetTabFragment albumSetTabFragment = this.this$0;
            int i2 = AlbumSetTabFragment.W0;
            albumSetTabFragment.v4(i);
        }
    }

    /* compiled from: AlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ AlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AlbumSetTabFragment albumSetTabFragment) {
            super(0);
            this.this$0 = albumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                activity.invalidateOptionsMenu();
            }
        }
    }

    /* compiled from: AlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c implements AlbumRecycleView.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AlbumSetTabFragment f13313a;

        public c(AlbumSetTabFragment albumSetTabFragment) {
            this.f13313a = albumSetTabFragment;
        }

        @Override // com.oplus.gallery.basebiz.widget.AlbumRecycleView.a
        public final void a(int i) {
            TemplateFragment.a aVar;
            int i2 = AlbumSetTabFragment.W0;
            AlbumSetTabFragment albumSetTabFragment = this.f13313a;
            if (albumSetTabFragment.U0 <= 0 && (aVar = albumSetTabFragment.T) != null) {
                aVar.V(i);
            }
        }
    }

    /* compiled from: AlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onMenuClick] Album Sort";
        }
    }

    @Override // com.oplus.aiunit.vision.xna
    public final ViewGroup F1() {
        return (ConstraintLayout) this.N0.getValue();
    }

    @Override // com.oplus.aiunit.vision.taa
    public final boolean I1() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.nda
    public final void L1(int i) {
        String str;
        if (i == R$id.album_sort_wrapper_view) {
            kg8.c("AlbumSetTabFragment", 3, d.INSTANCE);
            new a7l.b(getParentFragmentManager(), new Bundle(), new pkh("router://main/album_group_sort_dialog"), 8).a();
        } else if (i == R$id.album_add_wrapper_view) {
            kg8.c("AlbumSetTabFragment", 3, km0.INSTANCE);
            if (!e8k.h(500)) {
                String str2 = this.H0;
                ListViewModel<Data, TViewData> listViewModel = this.k0;
                if (listViewModel != 0) {
                    str = listViewModel.getTrackPath();
                } else {
                    str = null;
                }
                TrackCallerEntry trackCallerEntry = new TrackCallerEntry(str2, str, null, null, null, 28, null);
                BottomMenuHelper bottomMenuHelper = this.D0;
                if (bottomMenuHelper != null) {
                    bottomMenuHelper.p(this, trackCallerEntry);
                }
            }
        }
    }

    public final void T4() {
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            zln.p(recyclerView, 0, 0, 0, M1(true) + getResources().getDimensionPixelSize(R$dimen.common_bottom_navigation_menu_height), 7);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0033, code lost:
        if (r3 == null) goto L_0x0035;
     */
    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void W1(android.view.View r22, android.os.Bundle r23) {
        /*
            r21 = this;
            r0 = r21
            java.lang.String r1 = "view"
            r2 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            super.W1(r22, r23)
            android.content.Context r1 = r21.getContext()
            r2 = 0
            if (r1 == 0) goto L_0x0035
            com.oplus.aiunit.vision.uo0 r3 = r0.S0
            if (r3 != 0) goto L_0x0033
            com.oplus.aiunit.vision.uo0 r3 = new com.oplus.aiunit.vision.uo0
            androidx.lifecycle.LifecycleCoroutineScope r4 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r21)
            r3.<init>(r1, r4)
            com.oplus.aiunit.vision.rm1 r1 = new com.oplus.aiunit.vision.rm1
            r1.<init>(r0)
            r3.h = r1
            com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter r1 = r21.O3()
            r1.z(r3)
            r0.S0 = r3
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
        L_0x0033:
            if (r3 != 0) goto L_0x003f
        L_0x0035:
            java.lang.String r1 = "BaseAlbumSetTabFragment"
            java.lang.String r3 = "onFooterViewCreated, context is null "
            com.oplus.aiunit.vision.kg8.K(r1, r3, r2)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x003f:
            com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln> r1 = r0.k0
            if (r1 == 0) goto L_0x006b
            com.oplus.gallery.basebiz.uikit.AlbumViewData r15 = new com.oplus.gallery.basebiz.uikit.AlbumViewData
            r3 = r15
            java.lang.String r4 = ""
            r5 = 0
            java.lang.String r6 = ""
            r7 = 1
            r8 = 0
            r10 = 0
            java.lang.String r11 = ""
            r12 = 0
            r13 = 0
            r14 = 0
            r17 = 0
            r16 = r17
            r20 = r15
            r15 = r17
            r17 = 0
            r18 = 8064(0x1f80, float:1.13E-41)
            r19 = 0
            r3.<init>(r4, r5, r6, r7, r8, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r3 = 2
            r4 = r20
            com.oplus.gallery.business_lib.viewmodel.base.ListViewModel.setViewData$default(r1, r4, r2, r3, r2)
        L_0x006b:
            com.oplus.gallery.business_lib.viewmodel.base.ListViewModel<Data extends com.oplus.gallery.business_lib.model.data.base.MediaObject, TViewData extends com.oplus.aiunit.vision.uln> r1 = r0.k0
            boolean r3 = r1 instanceof com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel
            if (r3 == 0) goto L_0x0074
            com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel r1 = (com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel) r1
            goto L_0x0075
        L_0x0074:
            r1 = r2
        L_0x0075:
            if (r1 == 0) goto L_0x0085
            com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetTabFragment$a r3 = new com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetTabFragment$a
            r3.<init>(r0)
            r1.g = r3
            com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetTabFragment$b r3 = new com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetTabFragment$b
            r3.<init>(r0)
            r1.h = r3
        L_0x0085:
            r1 = 0
            r0.u4(r1)
            androidx.recyclerview.widget.RecyclerView r3 = r0.j0
            if (r3 == 0) goto L_0x0095
            com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetTabFragment$doViewCreated$2 r4 = new com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetTabFragment$doViewCreated$2
            r4.<init>(r0)
            r3.addOnScrollListener(r4)
        L_0x0095:
            androidx.recyclerview.widget.RecyclerView r3 = r0.j0
            boolean r4 = r3 instanceof com.oplus.gallery.basebiz.widget.AlbumRecycleView
            if (r4 == 0) goto L_0x009e
            r2 = r3
            com.oplus.gallery.basebiz.widget.AlbumRecycleView r2 = (com.oplus.gallery.basebiz.widget.AlbumRecycleView) r2
        L_0x009e:
            if (r2 == 0) goto L_0x00a8
            com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetTabFragment$c r3 = new com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetTabFragment$c
            r3.<init>(r0)
            r2.setOnOverScrollListener(r3)
        L_0x00a8:
            androidx.recyclerview.widget.RecyclerView r2 = r0.j0
            r3 = 15
            if (r2 == 0) goto L_0x00b7
            androidx.recyclerview.widget.RecyclerView$RecycledViewPool r2 = r2.getRecycledViewPool()
            if (r2 == 0) goto L_0x00b7
            r2.setMaxRecycledViews(r1, r3)
        L_0x00b7:
            androidx.recyclerview.widget.RecyclerView r1 = r0.j0
            if (r1 == 0) goto L_0x00be
            r1.setItemViewCacheSize(r3)
        L_0x00be:
            r21.T4()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.allalbum.ui.AlbumSetTabFragment.W1(android.view.View, android.os.Bundle):void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int Y2() {
        return R$string.base_no_album_tips;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.lma
    public final void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        Integer num;
        Resources resources;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState2, "oldState");
        if (sidePaneState.isVisible() != sidePaneState2.isVisible()) {
            BottomNavigationView Q2 = Q2();
            if (Q2 != null) {
                num = Integer.valueOf(Q2.getHeight());
            } else {
                Context context = getContext();
                if (context == null || (resources = context.getResources()) == null) {
                    num = null;
                } else {
                    num = Integer.valueOf(resources.getDimensionPixelSize(R$dimen.common_bottom_navigation_menu_height));
                }
            }
            if (sidePaneState.isVisible()) {
                k3(0);
            } else if (num != null) {
                k3(num.intValue());
            }
        }
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<wmc, AlbumViewData> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(AlbumSetTabViewModel.class);
    }

    @Override // com.oplus.aiunit.vision.dae
    public final void j0(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.oplus.aiunit.vision.xna
    public final boolean j1() {
        return false;
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void k3(int i) {
        super.k3(i);
        T4();
    }

    @Override // com.oplus.aiunit.vision.xna
    public final String l0(String str) {
        String str2;
        Context context = getContext();
        if (context != null) {
            str2 = context.getString(R$string.main_fragment_title_all_album);
        } else {
            str2 = null;
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.aiunit.vision.c6a
    public final void m0() {
        onStatusBarClicked();
    }

    @Override // com.oplus.aiunit.vision.xna
    public final int m1(String str) {
        return 0;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void m3(gnb gnb, wj5 wj5, ArrayList arrayList) {
        COUIToolbar cOUIToolbar;
        Intrinsics.checkNotNullParameter(gnb, "lightNightDriver");
        Intrinsics.checkNotNullParameter(wj5, "directionAnimDriver");
        Intrinsics.checkNotNullParameter(arrayList, "elementList");
        super.m3(gnb, wj5, arrayList);
        Context context = getContext();
        if (context != null && (cOUIToolbar = this.F) != null && this.n0) {
            yhm yhm = new yhm(cOUIToolbar, gnb, false);
            yhm.f();
            arrayList.add(yhm);
            uhm uhm = new uhm(context, cOUIToolbar, gnb, false);
            uhm.f();
            arrayList.add(uhm);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        List<String> list = zu5.f13140a;
        return true;
    }

    @Override // com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            TemplateFragment.I2(this, recyclerView.getScrollY(), true, false, 8);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.aiunit.vision.taa
    public final boolean u() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.xna
    @ColorRes
    public final int v() {
        return R$color.base_blur_button_color_bottom_tab;
    }

    @Override // com.oplus.aiunit.vision.xna
    public final String x0(String str) {
        return "";
    }

    @Override // com.oplus.aiunit.vision.xna
    public final void D() {
    }

    @Override // com.oplus.aiunit.vision.xna
    public final void J() {
    }

    @Override // com.oplus.aiunit.vision.xna
    public final void n() {
    }
}
