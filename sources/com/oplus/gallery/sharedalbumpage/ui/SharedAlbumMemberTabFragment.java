package com.oplus.gallery.sharedalbumpage.ui;

import android.content.Intent;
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
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.vck;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wae;
import com.oplus.aiunit.vision.xek;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$menu;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.push.SharedAlbumMessage;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMemberTabFragment;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumInviteMsgViewModel;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMemberViewModel;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumMemberTabFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedAlbumMemberTabFragment;", "Lcom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumTabFragment;", "Lcom/oplus/aiunit/vision/wae;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumMemberTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumMemberTabFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumMemberTabFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,227:1\n78#2,5:228\n56#2,3:233\n56#2,3:236\n*S KotlinDebug\n*F\n+ 1 SharedAlbumMemberTabFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumMemberTabFragment\n*L\n50#1:228,5\n51#1:233,3\n52#1:236,3\n*E\n"})
/* loaded from: classes10.dex */
public final class SharedAlbumMemberTabFragment extends BaseSharedAlbumTabFragment implements wae {
    public static final /* synthetic */ int n0 = 0;
    public String k0;
    public boolean l0;
    public final Lazy h0 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumMainViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMemberTabFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMemberTabFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });
    public final Lazy i0 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumMemberViewModel.class), new Function0<ViewModelStore>(new Function0<Fragment>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMemberTabFragment$special$$inlined$viewModels$default$1
        final /* synthetic */ Fragment $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMemberTabFragment$special$$inlined$viewModels$default$2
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
    public final Lazy j0 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumInviteMsgViewModel.class), new Function0<ViewModelStore>(new Function0<Fragment>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMemberTabFragment$special$$inlined$viewModels$default$3
        final /* synthetic */ Fragment $this_viewModels;

        {
            this.$this_viewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMemberTabFragment$special$$inlined$viewModels$default$4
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
    public final Lazy m0 = LazyKt.lazy(new a(this));

    /* compiled from: SharedAlbumMemberTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<com.oplus.gallery.sharedalbumpage.view.a> {
        final /* synthetic */ SharedAlbumMemberTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumMemberTabFragment sharedAlbumMemberTabFragment) {
            super(0);
            this.this$0 = sharedAlbumMemberTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final com.oplus.gallery.sharedalbumpage.view.a invoke() {
            SharedAlbumMemberTabFragment sharedAlbumMemberTabFragment = this.this$0;
            int i = SharedAlbumMemberTabFragment.n0;
            return new com.oplus.gallery.sharedalbumpage.view.a(sharedAlbumMemberTabFragment, ((SharedAlbumMemberViewModel) sharedAlbumMemberTabFragment.i0.getValue()).i, true, "member_page");
        }
    }

    /* compiled from: SharedAlbumMemberTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ SharedAlbumMemberTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SharedAlbumMemberTabFragment sharedAlbumMemberTabFragment) {
            super(1);
            this.this$0 = sharedAlbumMemberTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            if (!bool.booleanValue()) {
                kg8.K("SharedAlbumMemberTabFragment", "onCreate is not login", null);
                vck.a(this.this$0);
            }
        }
    }

    /* compiled from: SharedAlbumMemberTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ SharedAlbumMemberTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SharedAlbumMemberTabFragment sharedAlbumMemberTabFragment) {
            super(1);
            this.this$0 = sharedAlbumMemberTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            if (!bool.booleanValue()) {
                kim.c(R$string.shared_album_state_enable);
                vck.a(this.this$0);
            }
        }
    }

    /* compiled from: SharedAlbumMemberTabFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMemberTabFragment$onPushProcessor$1", f = "SharedAlbumMemberTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SharedAlbumMessage $sharedAlbumMessage;
        int label;
        final /* synthetic */ SharedAlbumMemberTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SharedAlbumMessage sharedAlbumMessage, SharedAlbumMemberTabFragment sharedAlbumMemberTabFragment, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$sharedAlbumMessage = sharedAlbumMessage;
            this.this$0 = sharedAlbumMemberTabFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.$sharedAlbumMessage, this.this$0, continuation);
        }

        /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0059, code lost:
            if (r0.equals("0015") == false) goto L_0x0116;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0063, code lost:
            if (r0.equals("0014") == false) goto L_0x0116;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x006d, code lost:
            if (r0.equals("0013") == false) goto L_0x0116;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0077, code lost:
            if (r0.equals("0012") == false) goto L_0x0116;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0081, code lost:
            if (r0.equals("0011") == false) goto L_0x0116;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x00cd, code lost:
            if (r0.equals("0022") == false) goto L_0x0116;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x00d0, code lost:
            r6 = r5.this$0.getActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
            r5 = r5.this$0.getClass().getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "getName(...)");
            r0 = ((com.oplus.gallery.basebiz.uikit.activity.BaseActivity) r6).u(1, r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x00f6, code lost:
            if (r0.equals(com.oplus.gallery.sharedalbumpage.push.SharedAlbumMessage.TYPE_CANCEL_INVITE) == false) goto L_0x0116;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:0x00f9, code lost:
            r5 = r5.this$0;
            ((com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMemberViewModel) r5.i0.getValue()).I();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x0108, code lost:
            if (r5.l0 == false) goto L_0x011b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x010a, code lost:
            ((com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumInviteMsgViewModel) r5.j0.getValue()).I();
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
            // Method dump skipped, instructions count: 316
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMemberTabFragment.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumMemberTabFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15430a;

        public e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15430a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15430a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15430a;
        }

        public final int hashCode() {
            return this.f15430a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15430a.invoke(obj);
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabFragment
    public final ArrayList<String> B3() {
        if (this.l0) {
            return CollectionsKt.arrayListOf("router://shared_album/member_list_fragment", "router://shared_album/invite_list_fragment");
        }
        return CollectionsKt.arrayListOf("router://shared_album/member_list_fragment");
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabFragment
    public final ArrayList<Integer> C3() {
        if (this.l0) {
            return CollectionsKt.arrayListOf(Integer.valueOf(R$string.shared_album_member), Integer.valueOf(R$string.shared_album_invitation_management));
        }
        return CollectionsKt.arrayListOf(Integer.valueOf(R$string.shared_album_member));
    }

    @Override // com.oplus.aiunit.vision.wae
    public final void D1(SharedAlbumMessage sharedAlbumMessage) {
        Intrinsics.checkNotNullParameter(sharedAlbumMessage, "sharedAlbumMessage");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new d(sharedAlbumMessage, this, null), 2, null);
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabFragment
    public final int D3() {
        return R$string.shared_members;
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Serializable serializable;
        SharedAlbumResponse sharedAlbumResponse;
        String str;
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("bundle_current_album");
        } else {
            serializable = null;
        }
        if (serializable instanceof SharedAlbumResponse) {
            sharedAlbumResponse = (SharedAlbumResponse) serializable;
        } else {
            sharedAlbumResponse = null;
        }
        if (sharedAlbumResponse != null) {
            str = sharedAlbumResponse.getAlbumId();
        } else {
            str = null;
        }
        if (str == null) {
            kg8.o("SharedAlbumMemberTabFragment", "doViewCreated fail: album is null", null);
            FragmentActivity requireActivity = requireActivity();
            Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
            String name = SharedAlbumMemberTabFragment.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            boolean unused = ((BaseActivity) requireActivity).u(1, name);
            return;
        }
        int i2 = 0;
        if (sharedAlbumResponse.getMaster() || sharedAlbumResponse.getInviteOther() == 0) {
            z = true;
        } else {
            z = false;
        }
        this.l0 = z;
        this.k0 = sharedAlbumResponse.getAlbumId();
        ((SharedAlbumMemberViewModel) this.i0.getValue()).i = sharedAlbumResponse;
        if (this.l0) {
            ((SharedAlbumInviteMsgViewModel) this.j0.getValue()).i = sharedAlbumResponse;
        }
        super.W1(view, bundle);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i = arguments2.getInt("bundle_member_tab", 0);
        } else {
            i = 0;
        }
        COUIViewPager2 cOUIViewPager2 = this.f0;
        if (cOUIViewPager2 != null) {
            cOUIViewPager2.setUserInputEnabled(this.l0);
            cOUIViewPager2.post(new Runnable(i) { // from class: com.oplus.aiunit.vision.lek
                public final /* synthetic */ int b;

                {
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i3 = SharedAlbumMemberTabFragment.n0;
                    COUIViewPager2 cOUIViewPager22 = COUIViewPager2.this;
                    Intrinsics.checkNotNullParameter(cOUIViewPager22, "$it");
                    cOUIViewPager22.setCurrentItem(this.b, false);
                }
            });
        }
        COUITabLayout cOUITabLayout = this.e0;
        if (cOUITabLayout != null) {
            if (!this.l0) {
                i2 = 8;
            }
            cOUITabLayout.setVisibility(i2);
        }
        xek xek = xek.f12082a;
        xek.b(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i == 1001) {
            ((SharedAlbumMemberViewModel) this.i0.getValue()).I();
            if (this.l0) {
                ((SharedAlbumInviteMsgViewModel) this.j0.getValue()).I();
            }
            int i3 = 1;
            if (intent != null) {
                i3 = intent.getIntExtra("bundle_member_tab", 1);
            }
            COUIViewPager2 cOUIViewPager2 = this.f0;
            if (cOUIViewPager2 != null && cOUIViewPager2.getCurrentItem() != i3) {
                cOUIViewPager2.setCurrentItem(i3, false);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Lazy lazy = this.h0;
        ((SharedAlbumMainViewModel) lazy.getValue()).d.observe(this, new e(new b(this)));
        ((SharedAlbumMainViewModel) lazy.getValue()).D().observe(this, new e(new c(this)));
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        menu.clear();
        if (this.l0) {
            menuInflater.inflate(R$menu.shared_album_member_menu, menu);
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
        if (menuItem.getItemId() != R$id.action_invite_shared_member) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (((SharedAlbumMemberViewModel) this.i0.getValue()).K()) {
            kim.g(R$string.shared_album_full_no_invite);
            return true;
        } else if (!NetworkMonitor.d) {
            kim.g(R$string.shared_album_no_network_connection_no_invitation);
            return true;
        } else {
            ((com.oplus.gallery.sharedalbumpage.view.a) this.m0.getValue()).a();
            return true;
        }
    }
}
