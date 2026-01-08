package com.oplus.gallery.sharedalbumpage.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.c6a;
import com.oplus.aiunit.vision.cim;
import com.oplus.aiunit.vision.d9b;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.df7;
import com.oplus.aiunit.vision.ez5;
import com.oplus.aiunit.vision.f9b;
import com.oplus.aiunit.vision.fck;
import com.oplus.aiunit.vision.fz5;
import com.oplus.aiunit.vision.gck;
import com.oplus.aiunit.vision.gz5;
import com.oplus.aiunit.vision.jck;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kck;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.kpi;
import com.oplus.aiunit.vision.l06;
import com.oplus.aiunit.vision.lm2;
import com.oplus.aiunit.vision.m06;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.n06;
import com.oplus.aiunit.vision.ohk;
import com.oplus.aiunit.vision.rv1;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.z8b;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.model.SharedAlbumSingleLiveData;
import com.oplus.gallery.sharedalbumpage.ui.widget.SharedAlbumLoadingView;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumDynamicViewModel;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainTabViewModel;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumDynamicFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedAlbumDynamicFragment;", "Lcom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumTabListFragment;", "Lcom/oplus/aiunit/vision/n06;", "Lcom/oplus/aiunit/vision/rv1;", "Lcom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumDynamicViewModel;", "Lcom/oplus/aiunit/vision/c6a;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumDynamicFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumDynamicFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumDynamicFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,303:1\n78#2,5:304\n1#3:309\n*S KotlinDebug\n*F\n+ 1 SharedAlbumDynamicFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumDynamicFragment\n*L\n67#1:304,5\n*E\n"})
/* loaded from: classes10.dex */
public final class SharedAlbumDynamicFragment extends BaseSharedAlbumTabListFragment<n06, rv1<n06>, SharedAlbumDynamicViewModel> implements c6a {
    public static final /* synthetic */ int Y = 0;
    public COUIToolbar U;
    public PanelDialog.g V;
    public boolean W;
    public final Lazy X = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumMainTabViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumDynamicFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumDynamicFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });

    /* compiled from: SharedAlbumDynamicFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ SharedAlbumDynamicFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumDynamicFragment sharedAlbumDynamicFragment) {
            super(1);
            this.this$0 = sharedAlbumDynamicFragment;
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
                kg8.e("SharedAlbumDynamicFragment", "afterViewCreated, refreshDynamicInfo", null);
                this.this$0.U2();
            }
        }
    }

    /* compiled from: SharedAlbumDynamicFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ SharedAlbumDynamicFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SharedAlbumDynamicFragment sharedAlbumDynamicFragment) {
            super(1);
            this.this$0 = sharedAlbumDynamicFragment;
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
                SharedAlbumDynamicFragment sharedAlbumDynamicFragment = this.this$0;
                int i = SharedAlbumDynamicFragment.Y;
                sharedAlbumDynamicFragment.a3().D();
            }
        }
    }

    /* compiled from: SharedAlbumDynamicFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function2<String, String, Unit> {
        final /* synthetic */ SharedAlbumDynamicFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SharedAlbumDynamicFragment sharedAlbumDynamicFragment) {
            super(2);
            this.this$0 = sharedAlbumDynamicFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
            invoke(str, str2);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "albumId");
            Intrinsics.checkNotNullParameter(str2, "userId");
            SharedAlbumDynamicFragment sharedAlbumDynamicFragment = this.this$0;
            int i = SharedAlbumDynamicFragment.Y;
            sharedAlbumDynamicFragment.getClass();
            if (!NetworkMonitor.d) {
                kim.g(R$string.shared_album_no_network_operation_failed);
                Intrinsics.checkNotNullParameter("news_page", "pageId");
                Intrinsics.checkNotNullParameter(str2, "invitationId");
                Intrinsics.checkNotNullParameter("fail_01", "operResult");
                ynm.c(kom.b, "2006021008", "2006021", null, false, new ohk("news_page", str2, 1, "fail_01"), 12);
                return;
            }
            SharedAlbumDynamicViewModel sharedAlbumDynamicViewModel = (SharedAlbumDynamicViewModel) sharedAlbumDynamicFragment.Q;
            if (sharedAlbumDynamicViewModel != null) {
                Intrinsics.checkNotNullParameter(str, "albumId");
                Intrinsics.checkNotNullParameter(str2, "inviter");
                kg8.e("SharedAlbumDynamicViewModel", "acceptInvite: albumId = " + str + ", inviter = " + str2, null);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new jck(sharedAlbumDynamicViewModel, str, str2, null), 2, null);
            }
        }
    }

    /* compiled from: SharedAlbumDynamicFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function2<String, String, Unit> {
        final /* synthetic */ SharedAlbumDynamicFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SharedAlbumDynamicFragment sharedAlbumDynamicFragment) {
            super(2);
            this.this$0 = sharedAlbumDynamicFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
            invoke(str, str2);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "albumId");
            Intrinsics.checkNotNullParameter(str2, "userId");
            SharedAlbumDynamicFragment sharedAlbumDynamicFragment = this.this$0;
            int i = SharedAlbumDynamicFragment.Y;
            sharedAlbumDynamicFragment.getClass();
            if (!NetworkMonitor.d) {
                kim.g(R$string.shared_album_no_network_operation_failed);
                Intrinsics.checkNotNullParameter("news_page", "pageId");
                Intrinsics.checkNotNullParameter(str2, "invitationId");
                Intrinsics.checkNotNullParameter("fail_01", "operResult");
                ynm.c(kom.b, "2006021008", "2006021", null, false, new ohk("news_page", str2, 0, "fail_01"), 12);
                return;
            }
            SharedAlbumDynamicViewModel sharedAlbumDynamicViewModel = (SharedAlbumDynamicViewModel) sharedAlbumDynamicFragment.Q;
            if (sharedAlbumDynamicViewModel != null) {
                Intrinsics.checkNotNullParameter(str, "albumId");
                Intrinsics.checkNotNullParameter(str2, "inviter");
                kg8.e("SharedAlbumDynamicViewModel", "refuseInvite: albumId = " + str + ", inviter = " + str2, null);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new kck(sharedAlbumDynamicViewModel, str, str2, null), 2, null);
            }
        }
    }

    /* compiled from: SharedAlbumDynamicFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumDynamicFragment$onResume$1", f = "SharedAlbumDynamicFragment.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SharedAlbumDynamicFragment this$0;

        /* compiled from: SharedAlbumDynamicFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumDynamicFragment$onResume$1$hasNetPermission$1", f = "SharedAlbumDynamicFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            int label;

            public a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!vid.d() || !NetworkMonitor.d) {
                        z = false;
                    } else {
                        z = true;
                    }
                    return Boxing.boxBoolean(z);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SharedAlbumDynamicFragment sharedAlbumDynamicFragment, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = sharedAlbumDynamicFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                a aVar = new a(null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, aVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (((Boolean) obj).booleanValue() && this.this$0.isAdded()) {
                SharedAlbumDynamicFragment sharedAlbumDynamicFragment = this.this$0;
                int i2 = SharedAlbumDynamicFragment.Y;
                SharedAlbumMainTabViewModel a3 = sharedAlbumDynamicFragment.a3();
                a3.c.postValue(Boolean.TRUE);
                a3.D();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumDynamicFragment.kt */
    /* loaded from: classes10.dex */
    public static final class f implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15423a;

        public f(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15423a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15423a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15423a;
        }

        public final int hashCode() {
            return this.f15423a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15423a.invoke(obj);
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final void I2() {
        SharedAlbumLoadingView sharedAlbumLoadingView = this.G;
        if (sharedAlbumLoadingView != null) {
            sharedAlbumLoadingView.setVisibility(0);
            sharedAlbumLoadingView.bringToFront();
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final List<dbb<rv1<n06>>> J2() {
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            arrayList.add(new dbb(cim.class, new m06(context)));
            arrayList.add(new dbb(d9b.class, new fz5(context, this, new c(this), new d(this))));
            arrayList.add(new dbb(z8b.class, new ez5(context)));
            arrayList.add(new dbb(f9b.class, new gz5(context, this)));
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final jlb O2() {
        return new jlb();
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final void P2(COUIEmptyStateView cOUIEmptyStateView) {
        Intrinsics.checkNotNullParameter(cOUIEmptyStateView, "emptyView");
        cOUIEmptyStateView.setAnimRes(R$raw.base_empty_view_no_msg);
        String string = getString(R$string.shared_album_no_moving);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        cOUIEmptyStateView.setTitleText(string);
    }

    /* Return type fixed from 'com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel' to match base method */
    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final SharedAlbumDynamicViewModel Q2() {
        return (SharedAlbumDynamicViewModel) new ViewModelProvider(this).get(SharedAlbumDynamicViewModel.class);
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final void T2() {
        M2();
        if (isResumed()) {
            b3();
        } else {
            this.W = true;
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        AppCompatActivity appCompatActivity;
        SharedAlbumSingleLiveData sharedAlbumSingleLiveData;
        ActionBar supportActionBar;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        if (!NetworkMonitor.d) {
            Y2();
        }
        COUIToolbar cOUIToolbar = (COUIToolbar) view.findViewById(R$id.toolbar);
        if (cOUIToolbar != null) {
            this.U = cOUIToolbar;
        }
        COUIToolbar cOUIToolbar2 = this.U;
        if (cOUIToolbar2 != null) {
            cOUIToolbar2.setIsTitleCenterStyle(false);
            cOUIToolbar2.setTitle(getText(R$string.shared_album_news_title));
        }
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity2 = null;
        if (activity instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            appCompatActivity.setSupportActionBar(this.U);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 instanceof AppCompatActivity) {
            appCompatActivity2 = (AppCompatActivity) activity2;
        }
        if (!(appCompatActivity2 == null || (supportActionBar = appCompatActivity2.getSupportActionBar()) == null)) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        COUIToolbar cOUIToolbar3 = this.U;
        if (cOUIToolbar3 != null) {
            cOUIToolbar3.setNavigationOnClickListener(new lm2(this, 5));
        }
        setHasOptionsMenu(true);
        a3().g.observe(this, new f(new a(this)));
        SharedAlbumDynamicViewModel sharedAlbumDynamicViewModel = (SharedAlbumDynamicViewModel) this.Q;
        if (!(sharedAlbumDynamicViewModel == null || (sharedAlbumSingleLiveData = sharedAlbumDynamicViewModel.m) == null)) {
            sharedAlbumSingleLiveData.observe(this, new f(new b(this)));
        }
        SharedAlbumDynamicViewModel sharedAlbumDynamicViewModel2 = (SharedAlbumDynamicViewModel) this.Q;
        if (sharedAlbumDynamicViewModel2 != null) {
            sharedAlbumDynamicViewModel2.n.observe(this, new f(new fck(sharedAlbumDynamicViewModel2, this)));
        }
        SharedAlbumDynamicViewModel sharedAlbumDynamicViewModel3 = (SharedAlbumDynamicViewModel) this.Q;
        if (sharedAlbumDynamicViewModel3 != null) {
            sharedAlbumDynamicViewModel3.o.observe(this, new f(new gck(sharedAlbumDynamicViewModel3, this)));
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.fragment_share_dynamic_layout;
    }

    public final SharedAlbumMainTabViewModel a3() {
        return (SharedAlbumMainTabViewModel) this.X.getValue();
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [T, java.util.Set] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b3() {
        /*
            r14 = this;
            VM extends com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel<TData, TViewData> r0 = r14.Q
            com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumDynamicViewModel r0 = (com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumDynamicViewModel) r0
            r1 = 0
            if (r0 == 0) goto L_0x0081
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            kotlin.jvm.internal.Ref$LongRef r3 = new kotlin.jvm.internal.Ref$LongRef
            r3.<init>()
            kotlin.Lazy r4 = r0.b
            java.lang.Object r4 = r4.getValue()
            com.oplus.aiunit.vision.kpi r4 = (com.oplus.aiunit.vision.kpi) r4
            java.lang.String r5 = "null cannot be cast to non-null type com.oplus.gallery.sharedalbumpage.viewmodel.DynamicReloadTask"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)
            com.oplus.aiunit.vision.l06 r4 = (com.oplus.aiunit.vision.l06) r4
            com.oplus.sharealbum.bean.QueryActivityResponse r4 = r4.c
            r5 = 0
            if (r4 == 0) goto L_0x002a
            java.util.List r6 = r4.getActivities()
            goto L_0x002b
        L_0x002a:
            r6 = r5
        L_0x002b:
            java.util.Collection r6 = (java.util.Collection) r6
            r7 = 1
            if (r6 == 0) goto L_0x0039
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L_0x0037
            goto L_0x0039
        L_0x0037:
            r6 = r1
            goto L_0x003a
        L_0x0039:
            r6 = r7
        L_0x003a:
            if (r6 != 0) goto L_0x0081
            if (r4 == 0) goto L_0x0043
            java.util.Set r6 = r4.getAlbumIds()
            goto L_0x0044
        L_0x0043:
            r6 = r5
        L_0x0044:
            if (r6 == 0) goto L_0x004e
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L_0x004d
            goto L_0x004e
        L_0x004d:
            r7 = r1
        L_0x004e:
            if (r7 == 0) goto L_0x0051
            goto L_0x0081
        L_0x0051:
            if (r4 == 0) goto L_0x0081
            java.util.Set r6 = r4.getAlbumIds()
            if (r6 != 0) goto L_0x005a
            goto L_0x0081
        L_0x005a:
            r2.element = r6
            java.util.List r4 = r4.getActivities()
            if (r4 == 0) goto L_0x0081
            java.lang.Object r4 = r4.get(r1)
            com.oplus.sharealbum.bean.ActivityItem r4 = (com.oplus.sharealbum.bean.ActivityItem) r4
            if (r4 == 0) goto L_0x0081
            long r6 = r4.getCreateTime()
            r3.element = r6
            com.oplus.aiunit.vision.y41 r8 = com.oplus.aiunit.vision.y41.f12395a
            kotlinx.coroutines.CoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getIO()
            r10 = 0
            com.oplus.aiunit.vision.lck r11 = new com.oplus.aiunit.vision.lck
            r11.<init>(r0, r2, r3, r5)
            r12 = 2
            r13 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r8, r9, r10, r11, r12, r13)
        L_0x0081:
            r14.W = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumDynamicFragment.b3():void");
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
        n06 n06;
        rv1 rv1 = (rv1) uln;
        if (rv1 != null && (n06 = (n06) rv1.f9641a) != null && (n06 instanceof df7)) {
            df7 df7 = (df7) n06;
            boolean z = !Boolean.valueOf(df7.b).booleanValue();
            df7.b = z;
            SharedAlbumDynamicViewModel sharedAlbumDynamicViewModel = (SharedAlbumDynamicViewModel) this.Q;
            if (sharedAlbumDynamicViewModel != null) {
                boolean booleanValue = Boolean.valueOf(z).booleanValue();
                kpi kpi = (kpi) sharedAlbumDynamicViewModel.b.getValue();
                Intrinsics.checkNotNull(kpi, "null cannot be cast to non-null type com.oplus.gallery.sharedalbumpage.viewmodel.DynamicReloadTask");
                ArrayList d2 = ((l06) kpi).d(booleanValue);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(d2, 10));
                Iterator it = d2.iterator();
                while (it.hasNext()) {
                    arrayList.add(SharedAlbumDynamicViewModel.K((n06) it.next()));
                }
                sharedAlbumDynamicViewModel.d.postValue(arrayList);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        if (isResumed()) {
            menu.clear();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.W) {
            b3();
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new e(this, null), 3, null);
    }
}
