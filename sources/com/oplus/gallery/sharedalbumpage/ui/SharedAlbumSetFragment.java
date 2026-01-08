package com.oplus.gallery.sharedalbumpage.ui;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.stepper.ObservableStep;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.b73;
import com.oplus.aiunit.vision.c6a;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.dj0;
import com.oplus.aiunit.vision.dm2;
import com.oplus.aiunit.vision.ekb;
import com.oplus.aiunit.vision.ffk;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.gfk;
import com.oplus.aiunit.vision.gma;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.ibe;
import com.oplus.aiunit.vision.ilk;
import com.oplus.aiunit.vision.j0d;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.khk;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qmi;
import com.oplus.aiunit.vision.roh;
import com.oplus.aiunit.vision.sck;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.uyk;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wae;
import com.oplus.aiunit.vision.whk;
import com.oplus.aiunit.vision.xda;
import com.oplus.aiunit.vision.xek;
import com.oplus.aiunit.vision.yck;
import com.oplus.aiunit.vision.yhk;
import com.oplus.aiunit.vision.ynm;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.sidepane.SidePaneWithAlbumAnimation;
import com.oplus.gallery.basebiz.sidepane.a;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$dimen;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$menu;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.sharedalbumpage.push.SharedAlbumMessage;
import com.oplus.gallery.sharedalbumpage.ui.widget.SharedAlbumLoadingView;
import com.oplus.gallery.sharedalbumpage.ui.widget.SharedGridLayoutManager;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumListViewModel;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainTabViewModel;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel;
import com.oplus.gallery.standard_lib.baselist.view.GridItemGapDecoration;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.sharealbum.bean.NewMsgResponse;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\nB\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedAlbumSetFragment;", "Lcom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumTabListFragment;", "Lcom/oplus/gallery/business_lib/sharedalbum/SharedAlbumResponse;", "Lcom/oplus/aiunit/vision/whk;", "Lcom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumListViewModel;", "Lcom/oplus/aiunit/vision/ibe;", "Lcom/oplus/aiunit/vision/c6a;", "Lcom/oplus/aiunit/vision/xda;", "Lcom/oplus/gallery/foundation/uikit/responsiveui/c;", "Lcom/oplus/gallery/basebiz/sidepane/a;", "Lcom/oplus/aiunit/vision/wae;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumSetFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumSetFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,495:1\n78#2,5:496\n78#2,5:501\n1#3:506\n162#4,8:507\n*S KotlinDebug\n*F\n+ 1 SharedAlbumSetFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumSetFragment\n*L\n108#1:496,5\n110#1:501,5\n172#1:507,8\n*E\n"})
/* loaded from: classes10.dex */
public final class SharedAlbumSetFragment extends BaseSharedAlbumTabListFragment<SharedAlbumResponse, whk, SharedAlbumListViewModel> implements ibe, c6a, xda, com.oplus.gallery.basebiz.sidepane.a, wae {
    public static final /* synthetic */ int d0 = 0;
    public long U;
    public COUIToolbar V;
    public final Lazy W = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumMainViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSetFragment$special$$inlined$activityViewModels$default$1
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSetFragment$special$$inlined$activityViewModels$default$2
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });
    public final Lazy X = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(SharedAlbumMainTabViewModel.class), new Function0<ViewModelStore>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSetFragment$special$$inlined$activityViewModels$default$3
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelStore invoke() {
            return mq1.a(this.$this_activityViewModels, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new Function0<ViewModelProvider.Factory>(this) { // from class: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSetFragment$special$$inlined$activityViewModels$default$4
        final /* synthetic */ Fragment $this_activityViewModels;

        {
            this.$this_activityViewModels = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewModelProvider.Factory invoke() {
            return t58.b(this.$this_activityViewModels, "requireActivity()");
        }
    });
    public dj0 Y;
    public final roh Z;
    public DialogFragment a0;
    public SidePaneWithAlbumAnimation b0;
    public int c0;

    /* compiled from: SharedAlbumSetFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ SharedAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumSetFragment sharedAlbumSetFragment) {
            super(1);
            this.this$0 = sharedAlbumSetFragment;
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
                SharedAlbumSetFragment sharedAlbumSetFragment = this.this$0;
                int i = SharedAlbumSetFragment.d0;
                Context requireContext = sharedAlbumSetFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                sck.a(requireContext, null, "albums_page", new gfk(sharedAlbumSetFragment));
            }
        }
    }

    /* compiled from: SharedAlbumSetFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<NewMsgResponse, Unit> {
        final /* synthetic */ SharedAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SharedAlbumSetFragment sharedAlbumSetFragment) {
            super(1);
            this.this$0 = sharedAlbumSetFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(NewMsgResponse newMsgResponse) {
            invoke(newMsgResponse);
            return Unit.INSTANCE;
        }

        public final void invoke(NewMsgResponse newMsgResponse) {
            SharedAlbumSetFragment sharedAlbumSetFragment = this.this$0;
            int inviteMsgCount = newMsgResponse.getInviteMsgCount();
            boolean hasNew = newMsgResponse.getHasNew();
            COUIToolbar cOUIToolbar = sharedAlbumSetFragment.V;
            if (cOUIToolbar != null) {
                Menu menu = cOUIToolbar.getMenu();
                MenuItem findItem = menu != null ? menu.findItem(R$id.action_start_dynamic_panel) : null;
                if (findItem != null) {
                    Intrinsics.checkNotNull(findItem);
                    if (inviteMsgCount > 0) {
                        int i = R$id.action_start_dynamic_panel;
                        if (inviteMsgCount > 99) {
                            inviteMsgCount = ObservableStep.MAX_VALUE;
                        }
                        cOUIToolbar.setRedDot(i, inviteMsgCount);
                    } else if (hasNew) {
                        cOUIToolbar.setRedDot(R$id.action_start_dynamic_panel, 0);
                    } else {
                        cOUIToolbar.setRedDot(R$id.action_start_dynamic_panel, -1);
                    }
                }
            }
        }
    }

    /* compiled from: SharedAlbumSetFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<dj0> {
        final /* synthetic */ SharedAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SharedAlbumSetFragment sharedAlbumSetFragment) {
            super(0);
            this.this$0 = sharedAlbumSetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final dj0 invoke() {
            return this.this$0.Y;
        }
    }

    /* compiled from: SharedAlbumSetFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ AppUiResponder.b $uiConfig;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AppUiResponder.b bVar) {
            super(0);
            this.$uiConfig = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAppUiStateChanged,windowWidth:" + this.$uiConfig.f14055a + " windowHeight:" + this.$uiConfig.b;
        }
    }

    /* compiled from: SharedAlbumSetFragment.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ SharedAlbumMessage $sharedAlbumMessage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SharedAlbumMessage sharedAlbumMessage) {
            super(0);
            this.$sharedAlbumMessage = sharedAlbumMessage;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onPushProcess,type = " + this.$sharedAlbumMessage.getType();
        }
    }

    /* compiled from: SharedAlbumSetFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSetFragment$onResume$1", f = "SharedAlbumSetFragment.kt", i = {}, l = {Constant.CODE_REACH_DAY_LIMIT_ERROR}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SharedAlbumSetFragment this$0;

        /* compiled from: SharedAlbumSetFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSetFragment$onResume$1$hasNetPermission$1", f = "SharedAlbumSetFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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
        public f(SharedAlbumSetFragment sharedAlbumSetFragment, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = sharedAlbumSetFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.this$0, continuation);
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
                SharedAlbumSetFragment sharedAlbumSetFragment = this.this$0;
                int i2 = SharedAlbumSetFragment.d0;
                SharedAlbumMainTabViewModel b3 = sharedAlbumSetFragment.b3();
                b3.c.postValue(Boolean.TRUE);
                b3.D();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumSetFragment.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ SidePaneState $newState;
        final /* synthetic */ SharedAlbumSetFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SharedAlbumSetFragment sharedAlbumSetFragment, SidePaneState sidePaneState) {
            super(0);
            this.this$0 = sharedAlbumSetFragment;
            this.$newState = sidePaneState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onSidePaneSlideStart: isResumed:");
            sb.append(this.this$0.isResumed());
            sb.append(" newState=");
            sb.append(this.$newState);
            sb.append(' ');
            SharedAlbumSetFragment sharedAlbumSetFragment = this.this$0;
            int i = SharedAlbumSetFragment.d0;
            sb.append(sharedAlbumSetFragment.X1());
            return sb.toString();
        }
    }

    /* compiled from: SharedAlbumSetFragment.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "afterViewCreated, refreshAlbumInfo";
        }
    }

    /* compiled from: SharedAlbumSetFragment.kt */
    /* loaded from: classes10.dex */
    public static final class i implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15431a;

        public i(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15431a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15431a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15431a;
        }

        public final int hashCode() {
            return this.f15431a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15431a.invoke(obj);
        }
    }

    public SharedAlbumSetFragment() {
        dj0 dj0;
        int a3 = a3();
        if (ogj.q(a3) < 600) {
            dj0 = new uyk(a3);
        } else if (ogj.q(a3) < 840) {
            dj0 = new j0d(a3);
        } else {
            dj0 = new ekb(a3);
        }
        this.Y = dj0;
        this.Z = new roh(this, 1);
        this.c0 = -1;
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void A0(SidePaneState sidePaneState) {
        RecyclerView.LayoutManager layoutManager;
        GridLayoutManager gridLayoutManager;
        int i2;
        RecyclerView.LayoutManager layoutManager2;
        GridLayoutManager gridLayoutManager2;
        int i3;
        RecyclerView.LayoutManager layoutManager3;
        int i4;
        View childAt;
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        kg8.c("SharedAlbumSetFragment", 3, new g(this, sidePaneState));
        if (isResumed() && sidePaneState.isFlat()) {
            RecyclerView recyclerView = this.P;
            GridLayoutManager gridLayoutManager3 = null;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (layoutManager instanceof GridLayoutManager) {
                gridLayoutManager = (GridLayoutManager) layoutManager;
            } else {
                gridLayoutManager = null;
            }
            int i5 = 1;
            if (gridLayoutManager != null) {
                i2 = gridLayoutManager.getSpanCount();
            } else {
                i2 = 1;
            }
            RecyclerView recyclerView2 = this.P;
            if (recyclerView2 != null) {
                layoutManager2 = recyclerView2.getLayoutManager();
            } else {
                layoutManager2 = null;
            }
            if (layoutManager2 instanceof GridLayoutManager) {
                gridLayoutManager2 = (GridLayoutManager) layoutManager2;
            } else {
                gridLayoutManager2 = null;
            }
            if (gridLayoutManager2 == null || (childAt = gridLayoutManager2.getChildAt(0)) == null) {
                i3 = 0;
            } else {
                i3 = childAt.getWidth();
            }
            if (getContext() != null) {
                V2();
            }
            SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.b0;
            if (sidePaneWithAlbumAnimation != null) {
                RecyclerView recyclerView3 = this.P;
                if (recyclerView3 != null) {
                    layoutManager3 = recyclerView3.getLayoutManager();
                } else {
                    layoutManager3 = null;
                }
                if (layoutManager3 instanceof GridLayoutManager) {
                    gridLayoutManager3 = (GridLayoutManager) layoutManager3;
                }
                if (gridLayoutManager3 != null) {
                    i5 = gridLayoutManager3.getSpanCount();
                }
                jlb jlb = this.E;
                if (jlb != null) {
                    i4 = jlb.h;
                } else {
                    i4 = 0;
                }
                sidePaneWithAlbumAnimation.c(new ilk(i2, i5, i3, i4, hma.f(c3()), getResources().getDimensionPixelOffset(R$dimen.shared_album_tab_gap_in_my_album_fragment), sidePaneState));
            }
        }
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
        b3().C();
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
            com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainTabViewModel r0 = r2.b3()
            r0.D()
            com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainTabViewModel r0 = r2.b3()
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
            com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainTabViewModel r2 = r2.b3()
            r2.C()
            goto L_0x0077
        L_0x006c:
            com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSetFragment$e r2 = new com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSetFragment$e
            r2.<init>(r3)
            java.lang.String r3 = "SharedAlbumSetFragment"
            r0 = 3
            com.oplus.aiunit.vision.kg8.c(r3, r0, r2)
        L_0x0077:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSetFragment.D1(com.oplus.gallery.sharedalbumpage.push.SharedAlbumMessage):void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean F2() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.b0;
        if (sidePaneWithAlbumAnimation != null) {
            sidePaneWithAlbumAnimation.b(sidePaneState);
        }
        if (!isResumed() && sidePaneState.isFlat() && getContext() != null) {
            V2();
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
        Context context;
        ArrayList arrayList = new ArrayList();
        jlb jlb = this.E;
        if (!(jlb == null || (context = getContext()) == null)) {
            Intrinsics.checkNotNull(context);
            arrayList.add(new dbb(whk.class, new yhk(context, this, jlb, new c(this))));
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
        Context context;
        dj0 dj0;
        RecyclerView recyclerView = this.P;
        if (recyclerView != null) {
            context = recyclerView.getContext();
        } else {
            context = null;
        }
        if (context == null) {
            return new jlb();
        }
        int a3 = a3();
        Rect rect = ogj.f8043a;
        if (ogj.q(a3) < 600) {
            dj0 = new uyk(a3);
        } else if (ogj.q(a3) < 840) {
            dj0 = new j0d(a3);
        } else {
            dj0 = new ekb(a3);
        }
        this.Y = dj0;
        l99.a aVar = new l99.a();
        aVar.f(a3());
        aVar.d = context.getResources().getDimensionPixelOffset(com.oplus.gallery.basebiz.R$dimen.card_album_recyclerView_edge);
        aVar.e(this.Y.e(context));
        aVar.g(this.Y.f());
        l99 a2 = aVar.a();
        RectF rectF = a2.g;
        rectF.top = context.getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.base_album_set_fragment_item_view_top_gap);
        rectF.bottom = context.getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.base_album_set_fragment_item_view_bottom_gap);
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
        b3().e.postValue(Boolean.TRUE);
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final void T2() {
        M2();
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        View view2;
        fma c3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        ((SharedAlbumMainViewModel) this.W.getValue()).C(this);
        SharedAlbumMainTabViewModel b3 = b3();
        b3.f.observe(this, this.Z);
        b3.i.observe(this, new i(new a(this)));
        b3.h.observe(this, new i(new b(this)));
        RecyclerView recyclerView = this.P;
        if (recyclerView != null) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
        }
        if (hma.j(c3()) && (c3 = c3()) != null) {
            c3.b(this);
            c3.i(this);
        }
        fma c32 = c3();
        if (c32 != null) {
            SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = null;
            if (!hma.j(c3())) {
                c32 = null;
            }
            if (c32 != null) {
                RecyclerView recyclerView2 = this.P;
                if (recyclerView2 != null) {
                    sidePaneWithAlbumAnimation = new SidePaneWithAlbumAnimation(this, recyclerView2);
                }
                this.b0 = sidePaneWithAlbumAnimation;
            }
        }
        xek xek = xek.f12082a;
        xek.b(this);
        Bundle arguments = getArguments();
        boolean z = false;
        if (arguments != null && arguments.getBoolean("show_dynamic_panel", false)) {
            z = true;
        }
        if (z && (view2 = getView()) != null) {
            view2.post(new dm2(this, 6));
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.share_album_set_layout;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        AppCompatActivity appCompatActivity;
        ActionBar supportActionBar;
        int i2;
        LiveData liveData;
        List list;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        kg8.c("SharedAlbumSetFragment", 3, new d(bVar));
        if (bVar.f14055a.b() || bVar.g.b()) {
            V2();
            RecyclerView.Adapter adapter = this.D;
            boolean z = false;
            if (adapter != null) {
                SharedAlbumListViewModel sharedAlbumListViewModel = (SharedAlbumListViewModel) this.Q;
                if (sharedAlbumListViewModel == null || (liveData = sharedAlbumListViewModel.d) == null || (list = (List) liveData.getValue()) == null) {
                    i2 = 0;
                } else {
                    i2 = list.size();
                }
                adapter.notifyItemRangeChanged(0, i2);
            }
            FragmentActivity activity = getActivity();
            if (activity instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) activity;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null && (supportActionBar = appCompatActivity.getSupportActionBar()) != null) {
                if (this.c0 != 4 || !hma.k(c3())) {
                    z = true;
                }
                supportActionBar.setDisplayHomeAsUpEnabled(z);
            }
        }
    }

    public final int a3() {
        int i2;
        fma c3;
        if (!hma.j(c3()) || (c3 = c3()) == null || !hma.i(c3)) {
            i2 = 0;
        } else {
            i2 = hma.f(c3);
        }
        return k().f14055a.f14056a.intValue() - i2;
    }

    public final SharedAlbumMainTabViewModel b3() {
        return (SharedAlbumMainTabViewModel) this.X.getValue();
    }

    public final fma c3() {
        gma gma;
        FragmentActivity activity = getActivity();
        if (activity instanceof gma) {
            gma = (gma) activity;
        } else {
            gma = null;
        }
        if (gma != null) {
            return gma.e();
        }
        return null;
    }

    public final void d3() {
        FragmentManager fragmentManager;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            fragmentManager = activity.getSupportFragmentManager();
        } else {
            fragmentManager = null;
        }
        this.a0 = new a7l.b(fragmentManager, (Bundle) null, new pkh("router://main/share_dynamic_panel_dialog"), 10).a();
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        a.C0639a.a(sidePaneState, sidePaneState2);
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
    public final void o(int i2, int i3, View view, uln uln) {
        SharedAlbumResponse sharedAlbumResponse;
        whk whk = (whk) uln;
        if (whk != null) {
            sharedAlbumResponse = whk.f11700a;
        } else {
            sharedAlbumResponse = null;
        }
        if (sharedAlbumResponse == null) {
            kg8.s("SharedAlbumSetFragment", 3, null, ffk.INSTANCE, 4);
            return;
        }
        RecyclerView recyclerView = this.P;
        if (recyclerView != null) {
            qmi.c(recyclerView);
        }
        yck.a(this, sharedAlbumResponse, new ArrayList());
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.c0 = arguments.getInt("from_page", -1);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        if (isResumed()) {
            menu.clear();
            menuInflater.inflate(R$menu.share_album_set_toolbar_menu, menu);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        fma c3;
        super.onDestroy();
        DialogFragment dialogFragment = this.a0;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        b3().f.removeObserver(this.Z);
        xek xek = xek.f12082a;
        xek.c(this);
        ((SharedAlbumMainViewModel) this.W.getValue()).F(this);
        if (hma.j(c3()) && (c3 = c3()) != null) {
            c3.j(this);
            c3.g(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (!isResumed()) {
            return false;
        }
        int itemId = menuItem.getItemId();
        if (itemId == R$id.action_add_new_album) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            sck.a(requireContext, null, "albums_page", new gfk(this));
        } else if (itemId == R$id.action_start_dynamic_panel) {
            d3();
        }
        return super.onOptionsItemSelected(menuItem);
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
        setHasOptionsMenu(true);
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new f(this, null), 3, null);
        this.U = System.currentTimeMillis();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.coui.appcompat.statusbar.COUIStatusBarResponseUtil.StatusBarClickListener
    public final void onStatusBarClicked() {
        int i2;
        RecyclerView recyclerView = this.P;
        if (recyclerView != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                Intrinsics.checkNotNull(layoutManager);
                i2 = qmi.a(layoutManager);
            } else {
                i2 = 0;
            }
            recyclerView.scrollToPosition(RangesKt.coerceAtMost(i2, recyclerView.getChildCount()));
            recyclerView.post(new b73(recyclerView, 3));
        }
    }

    @Override // com.oplus.aiunit.vision.ibe
    public final void q1(SharedAlbumResponse sharedAlbumResponse) {
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        SharedAlbumListViewModel sharedAlbumListViewModel = (SharedAlbumListViewModel) this.Q;
        if (sharedAlbumListViewModel != null) {
            sharedAlbumListViewModel.M(sharedAlbumResponse);
        }
    }

    @Override // com.oplus.aiunit.vision.xda
    public final void r(COUIToolbar cOUIToolbar) {
        Intrinsics.checkNotNullParameter(cOUIToolbar, "toolbar");
        this.V = cOUIToolbar;
    }

    @Override // com.oplus.aiunit.vision.kma
    public final void y1(SidePaneState sidePaneState, float f2) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
        SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = this.b0;
        if (sidePaneWithAlbumAnimation != null) {
            sidePaneWithAlbumAnimation.d(sidePaneState, f2);
        }
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void g0(int i2) {
    }
}
