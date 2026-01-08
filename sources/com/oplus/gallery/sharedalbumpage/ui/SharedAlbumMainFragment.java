package com.oplus.gallery.sharedalbumpage.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.au3;
import com.oplus.aiunit.vision.bja;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.mwe;
import com.oplus.aiunit.vision.nld;
import com.oplus.aiunit.vision.odk;
import com.oplus.aiunit.vision.old;
import com.oplus.aiunit.vision.pdk;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qb6;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.udk;
import com.oplus.aiunit.vision.vck;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.vj8;
import com.oplus.aiunit.vision.vve;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.sidepane.a;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumMainFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedAlbumMainFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "Lcom/oplus/gallery/basebiz/sidepane/a;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumMainFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumMainFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumMainFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,227:1\n78#2,5:228\n1855#3,2:233\n48#4,11:235\n*S KotlinDebug\n*F\n+ 1 SharedAlbumMainFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumMainFragment\n*L\n54#1:228,5\n134#1:233,2\n214#1:235,11\n*E\n"})
/* loaded from: classes10.dex */
public final class SharedAlbumMainFragment extends TemplateFragment implements com.oplus.gallery.basebiz.sidepane.a {
    public static final /* synthetic */ int e0 = 0;
    public final Lazy d0 = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumMainViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });

    /* compiled from: SharedAlbumMainFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ SharedAlbumMainFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumMainFragment sharedAlbumMainFragment) {
            super(1);
            this.this$0 = sharedAlbumMainFragment;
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
                kg8.K("SharedAlbumMainFragment", "onCreate is not login", null);
                vck.a(this.this$0);
            }
        }
    }

    /* compiled from: SharedAlbumMainFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ SharedAlbumMainFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SharedAlbumMainFragment sharedAlbumMainFragment) {
            super(1);
            this.this$0 = sharedAlbumMainFragment;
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

    /* compiled from: SharedAlbumMainFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ SharedAlbumMainFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SharedAlbumMainFragment sharedAlbumMainFragment) {
            super(0);
            this.this$0 = sharedAlbumMainFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            if (au3.d().o(true)) {
                SharedAlbumMainFragment sharedAlbumMainFragment = this.this$0;
                int i = SharedAlbumMainFragment.e0;
                sharedAlbumMainFragment.B3();
                return;
            }
            SharedAlbumMainFragment sharedAlbumMainFragment2 = this.this$0;
            int i2 = SharedAlbumMainFragment.e0;
            Context requireContext = sharedAlbumMainFragment2.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            er4.a aVar = new er4.a(requireContext);
            int i3 = com.oplus.gallery.framework.abilities.ocloudsync.R$string.cloudsync_sync_open;
            vj8 vj8 = new vj8(sharedAlbumMainFragment2, 2);
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
            cOUIAlertDialogBuilder.setPositiveButton(i3, (DialogInterface.OnClickListener) vj8);
            cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.basebiz.R$string.base_cancel, (DialogInterface.OnClickListener) new vve(sharedAlbumMainFragment2, 2));
            aVar.e(false);
            aVar.i(R$string.shared_album_switch_close_dialog_message);
            aVar.a().k();
        }
    }

    /* compiled from: SharedAlbumMainFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15426a;

        public d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15426a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15426a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15426a;
        }

        public final int hashCode() {
            return this.f15426a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15426a.invoke(obj);
        }
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    public final void B3() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        if (!isDetached()) {
            FragmentActivity activity = getActivity();
            int i = 0;
            if (activity == null || activity.isDestroyed()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                FragmentActivity activity2 = getActivity();
                if (activity2 == null || activity2.isFinishing()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    Lazy lazy = this.d0;
                    SharedAlbumMainViewModel sharedAlbumMainViewModel = (SharedAlbumMainViewModel) lazy.getValue();
                    sharedAlbumMainViewModel.getClass();
                    Job unused = BuildersKt__Builders_commonKt.launch$default(sharedAlbumMainViewModel, Dispatchers.getIO(), null, new udk(null), 2, null);
                    Bundle arguments = getArguments();
                    if (arguments != null) {
                        z3 = arguments.getBoolean("bundle_is_choose", false);
                    } else {
                        z3 = false;
                    }
                    if (arguments != null) {
                        z4 = arguments.containsKey("bundle_current_album");
                    } else {
                        z4 = false;
                    }
                    if (arguments != null) {
                        i = arguments.getInt("bundle_main_tab", 0);
                    }
                    if (z3) {
                        getChildFragmentManager().setFragmentResultListener("jump_to_choose", this, new qb6(this, 1));
                    }
                    if (!z3 && !z4) {
                        ((SharedAlbumMainViewModel) lazy.getValue()).b.postValue(Integer.valueOf(i));
                    }
                    if (z3) {
                        str = "router://shared_album/choose_fragment";
                    } else if (z4) {
                        str = "router://shared_album/timeline_fragment";
                    } else {
                        str = "router://shared_album/tab_fragment";
                    }
                    Fragment a2 = i58.a(new pkh(str));
                    if (a2 != null) {
                        a2.setArguments(arguments);
                        FragmentManager childFragmentManager = getChildFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                        FragmentTransaction beginTransaction = childFragmentManager.beginTransaction();
                        Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction()");
                        beginTransaction.replace(R$id.fragment_container, a2);
                        beginTransaction.commitNow();
                    }
                    ((SharedAlbumMainViewModel) lazy.getValue()).d.observe(this, new d(new a(this)));
                    ((SharedAlbumMainViewModel) lazy.getValue()).D().observe(this, new d(new b(this)));
                    return;
                }
            }
        }
        kg8.K("SharedAlbumMainFragment", "init, activity is destroyed or fragment is detached", null);
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.fragment_shared_album_main;
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        a.C0639a.a(sidePaneState, sidePaneState2);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.aiunit.vision.c6a
    public final void m0() {
        SharedAlbumMainTabFragment sharedAlbumMainTabFragment;
        if (isAdded()) {
            List<Fragment> fragments = getChildFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            for (Fragment fragment : fragments) {
                if (fragment.isVisible()) {
                    if (fragment instanceof SharedAlbumMainTabFragment) {
                        sharedAlbumMainTabFragment = (SharedAlbumMainTabFragment) fragment;
                    } else {
                        sharedAlbumMainTabFragment = null;
                    }
                    if (sharedAlbumMainTabFragment != null) {
                        sharedAlbumMainTabFragment.m0();
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getInt("from_page", -1);
        }
        super.onCreate(bundle);
        c cVar = new c(this);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.oplus.gallery.framework.app.GalleryApplication");
        bja bja = (bja) ((GalleryApplication) context).a(bja.class);
        if (bja != null) {
            Boolean A1 = bja.A1("authorize_share_album");
            yfa.b(bja);
            z = Intrinsics.areEqual(A1, Boolean.TRUE);
        } else {
            z = false;
        }
        if (!z) {
            int i = mwe.f7357a;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            mwe.h(requireContext, new odk(cVar), new pdk(this));
        } else if (!vid.d()) {
            Context requireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
            er4.a aVar = new er4.a(requireContext2);
            int i2 = com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_option_allow;
            nld nld = new nld(cVar, 3);
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
            cOUIAlertDialogBuilder.setPositiveButton(i2, (DialogInterface.OnClickListener) nld);
            cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_option_refuse, (DialogInterface.OnClickListener) new old(this, 1));
            cOUIAlertDialogBuilder.setMessage((CharSequence) getString(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_share_album));
            aVar.i(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_title);
            aVar.e(false);
            aVar.a().k();
        } else {
            cVar.invoke();
        }
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final com.oplus.gallery.basebiz.sidepane.a K2() {
        return this;
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void g0(int i) {
    }
}
