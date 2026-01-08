package com.oplus.gallery.sharedalbumpage.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.stepper.ObservableStep;
import com.coui.appcompat.tablayout.COUITab;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.aiunit.vision.bc3;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.rdk;
import com.oplus.aiunit.vision.sck;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wae;
import com.oplus.aiunit.vision.xek;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$menu;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainTabFragment;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainTabViewModel;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.sharealbum.bean.NewMsgResponse;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumMainTabFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedAlbumMainTabFragment;", "Lcom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumTabFragment;", "Lcom/oplus/aiunit/vision/wae;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumMainTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumMainTabFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumMainTabFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,244:1\n78#2,5:245\n56#2,3:250\n1855#3,2:253\n*S KotlinDebug\n*F\n+ 1 SharedAlbumMainTabFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumMainTabFragment\n*L\n54#1:245,5\n55#1:250,3\n225#1:253,2\n*E\n"})
/* loaded from: classes10.dex */
public final class SharedAlbumMainTabFragment extends BaseSharedAlbumTabFragment implements wae {
    public static final /* synthetic */ int l0 = 0;
    public boolean h0 = true;
    public final Lazy i0 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumMainViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainTabFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainTabFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });
    public final Lazy j0 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumMainTabViewModel.class), new Function0<ViewModelStore>(new Function0<Fragment>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainTabFragment$special$$inlined$viewModels$default$1
        final /* synthetic */ Fragment $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainTabFragment$special$$inlined$viewModels$default$2
        final /* synthetic */ Function0 $ownerProducer;

        {
            this.$ownerProducer = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = ((ViewModelStoreOwner) this.$ownerProducer.invoke()).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }, null);
    public int k0 = -1;

    /* compiled from: SharedAlbumMainTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ SharedAlbumMainTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumMainTabFragment sharedAlbumMainTabFragment) {
            super(1);
            this.this$0 = sharedAlbumMainTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            COUIViewPager2 cOUIViewPager2 = this.this$0.f0;
            if (cOUIViewPager2 != null) {
                cOUIViewPager2.setCurrentItem(i, false);
            }
        }
    }

    /* compiled from: SharedAlbumMainTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<NewMsgResponse, Unit> {
        final /* synthetic */ SharedAlbumMainTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SharedAlbumMainTabFragment sharedAlbumMainTabFragment) {
            super(1);
            this.this$0 = sharedAlbumMainTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(NewMsgResponse newMsgResponse) {
            invoke(newMsgResponse);
            return Unit.INSTANCE;
        }

        public final void invoke(NewMsgResponse newMsgResponse) {
            COUITab tabAt;
            SharedAlbumMainTabFragment sharedAlbumMainTabFragment = this.this$0;
            int inviteMsgCount = newMsgResponse.getInviteMsgCount();
            boolean hasNew = newMsgResponse.getHasNew();
            int i = SharedAlbumMainTabFragment.l0;
            COUITabLayout cOUITabLayout = sharedAlbumMainTabFragment.e0;
            if (cOUITabLayout != null && (tabAt = cOUITabLayout.getTabAt(1)) != null) {
                if (inviteMsgCount > 0) {
                    tabAt.setPointMode(2);
                    if (inviteMsgCount > 99) {
                        inviteMsgCount = ObservableStep.MAX_VALUE;
                    }
                    tabAt.setPointNumber(inviteMsgCount);
                } else if (hasNew) {
                    tabAt.setPointMode(1);
                } else {
                    tabAt.setPointMode(0);
                }
            }
        }
    }

    /* compiled from: SharedAlbumMainTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ SharedAlbumMainTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SharedAlbumMainTabFragment sharedAlbumMainTabFragment) {
            super(1);
            this.this$0 = sharedAlbumMainTabFragment;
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
                SharedAlbumMainTabFragment sharedAlbumMainTabFragment = this.this$0;
                int i = SharedAlbumMainTabFragment.l0;
                Context requireContext = sharedAlbumMainTabFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                sck.a(requireContext, null, "albums_page", new rdk(sharedAlbumMainTabFragment));
            }
        }
    }

    /* compiled from: SharedAlbumMainTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15428a;

        public e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15428a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15428a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15428a;
        }

        public final int hashCode() {
            return this.f15428a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15428a.invoke(obj);
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabFragment
    public final ArrayList<String> B3() {
        return CollectionsKt.arrayListOf("router://shared_album/tab_home", "router://shared_album/tab_dynamic");
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabFragment
    public final ArrayList<Integer> C3() {
        return CollectionsKt.arrayListOf(Integer.valueOf(R$string.shared_album_title), Integer.valueOf(R$string.shared_album_news_title));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003d, code lost:
        if (r0.equals("0023") == false) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0046, code lost:
        if (r0.equals("0022") == false) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004f, code lost:
        if (r0.equals("0015") == false) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0058, code lost:
        if (r0.equals("0013") == false) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0061, code lost:
        if (r0.equals("0012") == false) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0064, code lost:
        F3().C();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002b, code lost:
        if (r0.equals("0033") == false) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0034, code lost:
        if (r0.equals("0032") != false) goto L_0x0064;
     */
    @Override // com.oplus.aiunit.vision.wae
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void D1(com.oplus.gallery.sharedalbumpage.push.SharedAlbumMessage r3) {
        /*
            r2 = this;
            java.lang.String r0 = "sharedAlbumMessage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainTabViewModel r0 = r2.F3()
            r0.D()
            com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainTabViewModel r0 = r2.F3()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.c
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.postValue(r1)
            java.lang.String r0 = r3.getType()
            if (r0 == 0) goto L_0x006c
            int r1 = r0.hashCode()
            switch(r1) {
                case 1477665: goto L_0x005b;
                case 1477666: goto L_0x0052;
                case 1477668: goto L_0x0049;
                case 1477696: goto L_0x0040;
                case 1477697: goto L_0x0037;
                case 1477727: goto L_0x002e;
                case 1477728: goto L_0x0025;
                default: goto L_0x0024;
            }
        L_0x0024:
            goto L_0x006c
        L_0x0025:
            java.lang.String r1 = "0033"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0064
            goto L_0x006c
        L_0x002e:
            java.lang.String r1 = "0032"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x006c
            goto L_0x0064
        L_0x0037:
            java.lang.String r1 = "0023"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0064
            goto L_0x006c
        L_0x0040:
            java.lang.String r1 = "0022"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0064
            goto L_0x006c
        L_0x0049:
            java.lang.String r1 = "0015"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0064
            goto L_0x006c
        L_0x0052:
            java.lang.String r1 = "0013"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0064
            goto L_0x006c
        L_0x005b:
            java.lang.String r1 = "0012"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0064
            goto L_0x006c
        L_0x0064:
            com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainTabViewModel r2 = r2.F3()
            r2.C()
            goto L_0x0084
        L_0x006c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "onPushProcess,type = "
            r2.<init>(r0)
            java.lang.String r3 = r3.getType()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r3 = 0
            java.lang.String r0 = "SharedAlbumMainTabFragment"
            com.oplus.aiunit.vision.kg8.e(r0, r2, r3)
        L_0x0084:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainTabFragment.D1(com.oplus.gallery.sharedalbumpage.push.SharedAlbumMessage):void");
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabFragment
    public final int D3() {
        return R$string.shared_album_share_title;
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabFragment
    public final void E3(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.E3(view);
        COUITabLayout cOUITabLayout = this.e0;
        if (cOUITabLayout != null) {
            cOUITabLayout.addOnTabSelectedListener(new d(this));
        }
        Bundle arguments = getArguments();
        int i = 0;
        if (arguments != null) {
            i = arguments.getInt("bundle_main_tab", 0);
        }
        COUIViewPager2 cOUIViewPager2 = this.f0;
        if (cOUIViewPager2 != null) {
            cOUIViewPager2.post(new Runnable(i) { // from class: com.oplus.aiunit.vision.qdk
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = SharedAlbumMainTabFragment.l0;
                    COUIViewPager2 cOUIViewPager22 = COUIViewPager2.this;
                    Intrinsics.checkNotNullParameter(cOUIViewPager22, "$it");
                    cOUIViewPager22.setCurrentItem(this.b, false);
                }
            });
        }
    }

    public final SharedAlbumMainTabViewModel F3() {
        return (SharedAlbumMainTabViewModel) this.j0.getValue();
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        xek xek = xek.f12082a;
        xek.b(this);
        ((SharedAlbumMainViewModel) this.i0.getValue()).b.observe(this, new e(new a(this)));
        F3().h.observe(this, new e(new b(this)));
        F3().i.observe(this, new e(new c(this)));
        if (4 != this.k0 || !hma.k(Z2())) {
            z = true;
        } else {
            z = false;
        }
        TemplateFragment.t3(this, z);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        if (4 != this.k0 || !hma.k(Z2())) {
            z = true;
        } else {
            z = false;
        }
        TemplateFragment.t3(this, z);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.aiunit.vision.c6a
    public final void m0() {
        SharedAlbumListFragment sharedAlbumListFragment;
        if (isAdded()) {
            List<Fragment> fragments = getChildFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            for (Fragment fragment : fragments) {
                if (fragment.isVisible()) {
                    SharedAlbumDynamicFragment sharedAlbumDynamicFragment = null;
                    if (fragment instanceof SharedAlbumListFragment) {
                        sharedAlbumListFragment = (SharedAlbumListFragment) fragment;
                    } else {
                        sharedAlbumListFragment = null;
                    }
                    if (sharedAlbumListFragment != null) {
                        sharedAlbumListFragment.m0();
                    }
                    if (fragment instanceof SharedAlbumDynamicFragment) {
                        sharedAlbumDynamicFragment = (SharedAlbumDynamicFragment) fragment;
                    }
                    if (sharedAlbumDynamicFragment != null) {
                        sharedAlbumDynamicFragment.m0();
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        int i = -1;
        if (arguments != null) {
            i = arguments.getInt("from_page", -1);
        }
        this.k0 = i;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        menu.clear();
        if (this.h0) {
            menuInflater.inflate(R$menu.share_album_menu, menu);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        xek xek = xek.f12082a;
        xek.c(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (menuItem.getItemId() != R$id.action_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (!bc3.a()) {
            return true;
        }
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        sck.a(requireContext, null, "albums_page", new rdk(this));
        return true;
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (vid.d() && NetworkMonitor.d) {
            F3().c.postValue(Boolean.TRUE);
            F3().D();
        }
    }

    /* compiled from: SharedAlbumMainTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d implements COUITabLayout.OnTabSelectedListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SharedAlbumMainTabFragment f15427a;

        public d(SharedAlbumMainTabFragment sharedAlbumMainTabFragment) {
            this.f15427a = sharedAlbumMainTabFragment;
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.OnTabSelectedListener
        public final void onTabSelected(COUITab cOUITab) {
            boolean z;
            Intrinsics.checkNotNullParameter(cOUITab, "tab");
            if (cOUITab.getPosition() == 0) {
                z = true;
            } else {
                z = false;
            }
            SharedAlbumMainTabFragment sharedAlbumMainTabFragment = this.f15427a;
            sharedAlbumMainTabFragment.h0 = z;
            FragmentActivity activity = sharedAlbumMainTabFragment.getActivity();
            if (activity != null) {
                activity.invalidateOptionsMenu();
            }
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.OnTabSelectedListener
        public final void onTabReselected(COUITab cOUITab) {
        }

        @Override // com.coui.appcompat.tablayout.COUITabLayout.OnTabSelectedListener
        public final void onTabUnselected(COUITab cOUITab) {
        }
    }
}
