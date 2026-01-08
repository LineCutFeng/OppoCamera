package com.oplus.gallery.albumsetpage.base;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bgi;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.fn0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.ip0;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.ju5;
import com.oplus.aiunit.vision.jxc;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.o79;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.q9j;
import com.oplus.aiunit.vision.qm1;
import com.oplus.aiunit.vision.rmn;
import com.oplus.aiunit.vision.shc;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.t53;
import com.oplus.aiunit.vision.thc;
import com.oplus.aiunit.vision.uaa;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.uo0;
import com.oplus.aiunit.vision.v53;
import com.oplus.aiunit.vision.vo0;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.x8a;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yn;
import com.oplus.aiunit.vision.yo0;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zo0;
import com.oplus.gallery.albumsetpage.allalbum.view.AllAlbumSetItemGapDecoration;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel;
import com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment;
import com.oplus.gallery.albumsetpage.cardcase.ui.CardCaseBannerViewData;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.drag.DraggableListAdapter;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.MoveAlbumAction$OperationType;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.data.sortablemodel.AllAlbumSetModel;
import com.oplus.gallery.framework.abilities.data.sortablemodel.SortableAlbumSetModel;
import com.oplus.gallery.framework.abilities.data.sortablemodel.sort.AlbumMovable;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import com.support.toolbar.R$dimen;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: BaseAlbumSetTabFragment.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/albumsetpage/base/BaseAlbumSetTabFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumSetFragment;", "Lcom/oplus/aiunit/vision/q9j$a;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseAlbumSetTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/base/BaseAlbumSetTabFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1155:1\n162#2,8:1156\n162#2,8:1165\n1#3:1164\n*S KotlinDebug\n*F\n+ 1 BaseAlbumSetTabFragment.kt\ncom/oplus/gallery/albumsetpage/base/BaseAlbumSetTabFragment\n*L\n420#1:1156,8\n1152#1:1165,8\n*E\n"})
/* loaded from: classes8.dex */
public class BaseAlbumSetTabFragment extends BaseAlbumSetFragment implements q9j.a {
    public static final /* synthetic */ int V0 = 0;
    public int J0;
    public MenuItem K0;
    public Menu L0;
    public AllAlbumSetViewModel M0;
    public final ActivityResultLauncher<Intent> O0;
    public uo0 S0;
    public boolean T0;
    public int U0;
    public final boolean G0 = true;
    public final String H0 = "all_album_fragment";
    public final Lazy I0 = LazyKt.lazy(new w(this));
    public final Lazy N0 = LazyKt.lazy(new a(this));
    public final v P0 = new v(this);
    public final BaseAlbumSetTabFragment$allPictureAlbumSetObserver$1 Q0 = new BaseAlbumSetTabFragment$allPictureAlbumSetObserver$1(this);
    public final qm1 R0 = new qm1(this);

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<ConstraintLayout> {
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(0);
            this.this$0 = baseAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConstraintLayout invoke() {
            View view = this.this$0.getView();
            if (view != null) {
                return (ConstraintLayout) view.findViewById(R$id.bottomMenuBarContainer);
            }
            return null;
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<List<? extends thc>, Unit> {
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(1);
            this.this$0 = baseAlbumSetTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends thc> list) {
            invoke((List<thc>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<thc> list) {
            uo0 uo0 = this.this$0.S0;
            if (uo0 != null) {
                Intrinsics.checkNotNull(list);
                uo0.r(list);
            }
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<Pair<? extends thc, ? extends Boolean>, Unit> {
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(1);
            this.this$0 = baseAlbumSetTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends thc, ? extends Boolean> pair) {
            invoke((Pair<thc, Boolean>) pair);
            return Unit.INSTANCE;
        }

        public final void invoke(Pair<thc, Boolean> pair) {
            kg8.e("BaseAlbumSetTabFragment", "safeBoxEntry observe : " + pair, null);
            BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.this$0;
            int i = BaseAlbumSetTabFragment.V0;
            Pair pair2 = (Pair) baseAlbumSetTabFragment.K4().m.getValue();
            if (pair2 != null && ((Boolean) pair2.getSecond()).booleanValue()) {
                boolean z = q9j.f8880a;
                q9j.a(((thc) pair2.getFirst()).d);
            }
            this.this$0.P4(true);
            this.this$0.N4();
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<Pair<? extends thc, ? extends Boolean>, Unit> {
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(1);
            this.this$0 = baseAlbumSetTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends thc, ? extends Boolean> pair) {
            invoke((Pair<thc, Boolean>) pair);
            return Unit.INSTANCE;
        }

        public final void invoke(Pair<thc, Boolean> pair) {
            uo0 uo0 = this.this$0.S0;
            if (uo0 != null) {
                uo0.u(pair.getFirst());
            }
            this.this$0.N4();
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<Pair<? extends thc, ? extends Boolean>, Unit> {
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(1);
            this.this$0 = baseAlbumSetTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends thc, ? extends Boolean> pair) {
            invoke((Pair<thc, Boolean>) pair);
            return Unit.INSTANCE;
        }

        public final void invoke(Pair<thc, Boolean> pair) {
            kg8.e("BaseAlbumSetTabFragment", "showPhotoClean observe : " + pair, null);
            BaseAlbumSetTabFragment.G4(this.this$0);
            this.this$0.N4();
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<t53, Unit> {
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(1);
            this.this$0 = baseAlbumSetTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t53 t53) {
            invoke(t53);
            return Unit.INSTANCE;
        }

        public final void invoke(t53 t53) {
            Unit unit = null;
            kg8.e("BaseAlbumSetTabFragment", "afterViewCreated movableCardCaseInfo=" + t53, null);
            if (t53 != null) {
                BaseAlbumSetTabFragment.H4(this.this$0, t53.g, t53.h);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                BaseAlbumSetTabFragment.H4(this.this$0, -1, false);
            }
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment$doViewCreated$7", f = "BaseAlbumSetTabFragment.kt", i = {}, l = {295}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* compiled from: BaseAlbumSetTabFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment$doViewCreated$7$1", f = "BaseAlbumSetTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ BaseAlbumSetTabFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseAlbumSetTabFragment baseAlbumSetTabFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = baseAlbumSetTabFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    LiveData<ListViewModel<wmc, AlbumViewData>.a> activeInfoLiveData = this.this$0.K4().getActiveInfoLiveData();
                    BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.this$0;
                    activeInfoLiveData.observe(baseAlbumSetTabFragment, baseAlbumSetTabFragment.Q0);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(BaseAlbumSetTabFragment baseAlbumSetTabFragment, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = baseAlbumSetTabFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Intent intent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z = false;
                if (ps7.o()) {
                    FragmentActivity activity = this.this$0.getActivity();
                    if (activity != null) {
                        intent = activity.getIntent();
                    } else {
                        intent = null;
                    }
                    if (p7b.b("isOpenAllMedia", false, intent)) {
                        z = true;
                    }
                }
                if (z) {
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    a aVar = new a(this.this$0, null);
                    this.label = 1;
                    if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(1);
            this.this$0 = baseAlbumSetTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool);
            return Unit.INSTANCE;
        }

        public final void invoke(Boolean bool) {
            DraggableListAdapter draggableListAdapter = null;
            kg8.e("BaseAlbumSetTabFragment", "afterViewCreated clearDraggingPositionMap=" + bool, null);
            if (Intrinsics.areEqual(this.this$0.K4().u.getValue(), Boolean.TRUE)) {
                BaseListAdapter<AlbumViewData> O3 = this.this$0.O3();
                if (O3 instanceof DraggableListAdapter) {
                    draggableListAdapter = (DraggableListAdapter) O3;
                }
                if (draggableListAdapter != null) {
                    draggableListAdapter.H.clear();
                }
            }
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<Integer> {
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(0);
            this.this$0 = baseAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.this$0;
            int i = BaseAlbumSetTabFragment.V0;
            return Integer.valueOf(baseAlbumSetTabFragment.G3());
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Boolean> {
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(0);
            this.this$0 = baseAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.this$0;
            int i = BaseAlbumSetTabFragment.V0;
            return Boolean.valueOf(baseAlbumSetTabFragment.B4());
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<Boolean> {
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(0);
            this.this$0 = baseAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.this$0;
            int i = BaseAlbumSetTabFragment.V0;
            return Boolean.valueOf(baseAlbumSetTabFragment.z4());
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<Boolean> {
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(0);
            this.this$0 = baseAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.this$0;
            int i = BaseAlbumSetTabFragment.V0;
            return Boolean.valueOf(baseAlbumSetTabFragment.B4());
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<Boolean> {
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(0);
            this.this$0 = baseAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.this$0;
            int i = BaseAlbumSetTabFragment.V0;
            return Boolean.valueOf(baseAlbumSetTabFragment.z4());
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class o implements x8a<AlbumViewData> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BaseAlbumSetTabFragment f13344a;

        public o(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            this.f13344a = baseAlbumSetTabFragment;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, com.oplus.aiunit.vision.uln] */
        @Override // com.oplus.aiunit.vision.x8a
        public final boolean a(int i, AlbumViewData albumViewData) {
            String str;
            AlbumViewData albumViewData2 = albumViewData;
            int i2 = BaseAlbumSetTabFragment.V0;
            BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.f13344a;
            baseAlbumSetTabFragment.getClass();
            boolean L4 = BaseAlbumSetTabFragment.L4(albumViewData2);
            String str2 = baseAlbumSetTabFragment.d0;
            if (L4) {
                kg8.c(str2, 3, new a(i));
            } else {
                if (albumViewData2 != null) {
                    str = albumViewData2.getModelType();
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, "/Local/OtherAlbumSet")) {
                    return true;
                }
                kg8.c(str2, 3, new b(i));
            }
            return false;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, com.oplus.aiunit.vision.uln] */
        @Override // com.oplus.aiunit.vision.x8a
        public final boolean b(int i, AlbumViewData albumViewData) {
            String str;
            AlbumViewData albumViewData2 = albumViewData;
            int i2 = BaseAlbumSetTabFragment.V0;
            BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.f13344a;
            baseAlbumSetTabFragment.getClass();
            boolean L4 = BaseAlbumSetTabFragment.L4(albumViewData2);
            String str2 = baseAlbumSetTabFragment.d0;
            if (L4) {
                kg8.c(str2, 3, new c(i));
            } else {
                if (albumViewData2 != null) {
                    str = albumViewData2.getModelType();
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, "/Local/OtherAlbumSet")) {
                    return true;
                }
                kg8.c(str2, 3, new d(i));
            }
            return false;
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class p extends n58 {
        public final /* synthetic */ BaseAlbumSetTabFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(baseAlbumSetTabFragment);
            this.b = baseAlbumSetTabFragment;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.b;
            if (z) {
                baseAlbumSetTabFragment.q(baseAlbumSetTabFragment.h3());
                hma.d(baseAlbumSetTabFragment.Z2(), baseAlbumSetTabFragment.getContext(), baseAlbumSetTabFragment.P);
            }
            baseAlbumSetTabFragment.I0(0, baseAlbumSetTabFragment.B(true) + baseAlbumSetTabFragment.getResources().getDimensionPixelSize(R$dimen.toolbar_min_height), 0, 0);
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(1);
            this.this$0 = baseAlbumSetTabFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.this$0;
            int i2 = BaseAlbumSetTabFragment.V0;
            BottomMenuHelper bottomMenuHelper = baseAlbumSetTabFragment.D0;
            if (bottomMenuHelper != null) {
                bottomMenuHelper.k0();
            }
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment$onResume$1", f = "BaseAlbumSetTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class t extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(BaseAlbumSetTabFragment baseAlbumSetTabFragment, Continuation<? super t> continuation) {
            super(2, continuation);
            this.this$0 = baseAlbumSetTabFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new t(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.this$0;
                int i = BaseAlbumSetTabFragment.V0;
                baseAlbumSetTabFragment.J4();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((t) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment$onResume$3", f = "BaseAlbumSetTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class u extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public u(Continuation<? super u> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new u(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                e01.h().b();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((u) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class v implements v53.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BaseAlbumSetTabFragment f13345a;

        /* compiled from: BaseAlbumSetTabFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ int $position;
            final /* synthetic */ v this$0;
            final /* synthetic */ BaseAlbumSetTabFragment this$1;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(v vVar, BaseAlbumSetTabFragment baseAlbumSetTabFragment, int i) {
                super(0);
                this.this$0 = vVar;
                this.this$1 = baseAlbumSetTabFragment;
                this.$position = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                Resources resources;
                v vVar = this.this$0;
                BaseAlbumSetTabFragment baseAlbumSetTabFragment = vVar.f13345a;
                t53 t53 = (t53) baseAlbumSetTabFragment.K4().D.getValue();
                Boolean valueOf = t53 != null ? Boolean.valueOf(t53.a()) : null;
                Context context = baseAlbumSetTabFragment.getContext();
                String string = (context == null || (resources = context.getResources()) == null) ? null : resources.getString(R$string.main_title_card_case);
                pkh pkh = new pkh("router://main/card_case_fragment");
                int[] iArr = BaseFragment.B;
                Bundle bundle = new Bundle();
                String fue = t1l.G1.toString();
                Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM, true);
                Unit unit = Unit.INSTANCE;
                bundle.putParcelable("albumViewData.key", new AlbumViewData(fue, 0, "/Local/CardCaseAlbum", true, 0, 0, string, null, null, null, null, bundle2, 0, 6016, null));
                bundle.putBoolean("is_first_preview", valueOf != null ? valueOf.booleanValue() : true);
                BaseFragment.D2(vVar.f13345a, null, 0, pkh, null, null, bundle, iArr, 27);
                AllAlbumSetViewModel K4 = this.this$1.K4();
                int i = this.$position;
                K4.getClass();
                Job unused = BuildersKt__Builders_commonKt.launch$default(K4, Dispatchers.getIO(), null, new ip0(K4, i, null), 2, null);
            }
        }

        public v(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            this.f13345a = baseAlbumSetTabFragment;
        }

        @Override // com.oplus.aiunit.vision.v53.a
        public final void a(int i) {
            AllAlbumSetViewModel K4 = this.f13345a.K4();
            int i2 = AllAlbumSetViewModel.S;
            yo0 yo0 = yo0.INSTANCE;
            K4.getClass();
            Intrinsics.checkNotNullParameter(yo0, "uiFunc");
            Job unused = BuildersKt__Builders_commonKt.launch$default(K4, Dispatchers.getIO(), null, new zo0(false, K4, yo0, null), 2, null);
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(K4, Dispatchers.getIO(), null, new ip0(K4, i, null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.v53.a
        public final void b(int i) {
            BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.f13345a;
            AllAlbumSetViewModel K4 = baseAlbumSetTabFragment.K4();
            a aVar = new a(this, baseAlbumSetTabFragment, i);
            K4.getClass();
            Intrinsics.checkNotNullParameter(aVar, "uiFunc");
            Job unused = BuildersKt__Builders_commonKt.launch$default(K4, Dispatchers.getIO(), null, new zo0(true, K4, aVar, null), 2, null);
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class w extends Lambda implements Function0<Integer> {
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(0);
            this.this$0 = baseAlbumSetTabFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.main_all_album_fragment_padding_bottom));
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment$refreshSafeBoxItem$2", f = "BaseAlbumSetTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class x extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(BaseAlbumSetTabFragment baseAlbumSetTabFragment, Continuation<? super x> continuation) {
            super(2, continuation);
            this.this$0 = baseAlbumSetTabFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new x(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AllAlbumSetViewModel K4 = this.this$0.K4();
                int i = AllAlbumSetViewModel.S;
                K4.K(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((x) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class y implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13346a;

        public y(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13346a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13346a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13346a;
        }

        public final int hashCode() {
            return this.f13346a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13346a.invoke(obj);
        }
    }

    public BaseAlbumSetTabFragment() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.pm1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ActivityResult activityResult = (ActivityResult) obj;
                int i2 = BaseAlbumSetTabFragment.V0;
                BaseAlbumSetTabFragment baseAlbumSetTabFragment = BaseAlbumSetTabFragment.this;
                Intrinsics.checkNotNullParameter(baseAlbumSetTabFragment, "this$0");
                kg8.e("BaseAlbumSetTabFragment", "resultLauncher privacy password result " + activityResult.getResultCode(), null);
                if (activityResult.getResultCode() == -1) {
                    baseAlbumSetTabFragment.M4(0);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.O0 = registerForActivityResult;
    }

    public static final void G4(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
        int i2;
        boolean z;
        uo0 uo0;
        int totalSize = baseAlbumSetTabFragment.K4().getTotalSize();
        Pair<Integer, Integer> value = baseAlbumSetTabFragment.K4().s.getValue();
        boolean z2 = false;
        if (value != null) {
            i2 = value.getSecond().intValue();
        } else {
            i2 = 0;
        }
        if (totalSize > 0) {
            z = true;
        } else {
            z = false;
        }
        if (i2 > 0) {
            z2 = true;
        }
        if (z || z2) {
            Pair pair = (Pair) baseAlbumSetTabFragment.K4().q.getValue();
            if (pair != null && (uo0 = baseAlbumSetTabFragment.S0) != null) {
                uo0.s((thc) pair.getFirst());
                return;
            }
            return;
        }
        uo0 uo02 = baseAlbumSetTabFragment.S0;
        if (uo02 != null) {
            uo02.s(null);
        }
    }

    public static final void H4(BaseAlbumSetTabFragment baseAlbumSetTabFragment, int i2, boolean z) {
        if (i2 <= 0) {
            baseAlbumSetTabFragment.O3().notifyDataSetChanged();
        } else if (z) {
            baseAlbumSetTabFragment.O3().notifyItemChanged(i2);
        } else {
            MultiTypeListAdapter.S(baseAlbumSetTabFragment.O3(), null, true, 1);
        }
    }

    public static boolean L4(uln uln) {
        String str;
        if (uln != null) {
            str = uln.getId();
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "/local/album/title/item");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0021, code lost:
        if (com.oplus.aiunit.vision.hma.k(r4) == true) goto L_0x0025;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void Q4() {
        /*
            r4 = this;
            com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView r0 = r4.Q2()
            if (r0 == 0) goto L_0x003b
            android.view.Menu r0 = r0.getMenu()
            if (r0 == 0) goto L_0x003b
            int r1 = com.oplus.gallery.basebiz.R$id.action_move_to_sidepane
            android.view.MenuItem r1 = r0.findItem(r1)
            r2 = 0
            if (r1 != 0) goto L_0x0016
            goto L_0x0028
        L_0x0016:
            com.oplus.aiunit.vision.fma r4 = r4.Z2()
            if (r4 == 0) goto L_0x0024
            boolean r4 = com.oplus.aiunit.vision.hma.k(r4)
            r3 = 1
            if (r4 != r3) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r3 = r2
        L_0x0025:
            r1.setVisible(r3)
        L_0x0028:
            int r4 = com.oplus.gallery.basebiz.R$id.action_encrypt_album
            android.view.MenuItem r4 = r0.findItem(r4)
            if (r4 != 0) goto L_0x0031
            goto L_0x003b
        L_0x0031:
            r0 = 6
            java.lang.String r1 = "feature_is_support_album_safe_box"
            boolean r0 = com.oplus.aiunit.vision.bq4.e(r1, r2, r0)
            r4.setVisible(r0)
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment.Q4():void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void B3() {
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            jlb K3 = K3();
            Intrinsics.checkNotNull(K3, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.baselist.bean.GridLayoutDetail");
            recyclerView.addItemDecoration(new AllAlbumSetItemGapDecoration(requireContext, (l99) K3));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public boolean C3(int i2, MotionEvent motionEvent) {
        if (L4(MultiTypeListAdapter.J(O3(), i2))) {
            return true;
        }
        return this instanceof SidePaneFragment;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment
    /* renamed from: C4 */
    public void o(int i2, int i3, View view, AlbumViewData albumViewData) {
        boolean z;
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        kg8.e("BaseAlbumSetTabFragment", "onItemClick: viewData: " + albumViewData, null);
        if (albumViewData != null) {
            boolean z2 = false;
            if (this.n0) {
                Bundle supportedAbilities = albumViewData.getSupportedAbilities();
                if (supportedAbilities != null) {
                    z2 = supportedAbilities.getBoolean("isSupportDelete");
                }
                if (!z2) {
                    kg8.e("BaseAlbumSetTabFragment", "onItemClick, this album cannot be selected", null);
                    return;
                }
                ListViewModel<Data, TViewData> listViewModel = this.k0;
                if (listViewModel != 0) {
                    listViewModel.toggleItemSelection(i2);
                }
            } else if (Intrinsics.areEqual(albumViewData.getModelType(), "/Local/OtherAlbumSet")) {
                g2("2006002");
                fn0.d("main_album_set_page", albumViewData.getId(), albumViewData.getTitle(), "not_commonly_used_album_set_page");
                fn0.c(null, null, albumViewData.getTitle(), String.valueOf(albumViewData.getTotalCount()), null, null, null, null, null, 1011);
                FragmentActivity activity = getActivity();
                if (activity != null && (supportFragmentManager2 = activity.getSupportFragmentManager()) != null) {
                    pkh pkh = new pkh("router://main/other_album_set_fragment");
                    int i4 = R$id.base_fragment_container;
                    int[] iArr = BaseFragment.B;
                    FragmentActivity activity2 = getActivity();
                    Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack");
                    i58.e(supportFragmentManager2, 1, i4, pkh, null, null, null, (uaa) activity2, true, iArr, 0, 568);
                }
            } else if (Intrinsics.areEqual(albumViewData.getModelType(), "/Shared/SharedAlbumSet")) {
                if (!e01.l().b()) {
                    kg8.o("BaseAlbumSetTabFragment", "dealShareAlbumSetClick isShareAlbumEnable false", null);
                } else if (!this.T0) {
                    if (J4()) {
                        kg8.e("BaseAlbumSetTabFragment", "dealShareAlbumSetClick show off shelf tip !", null);
                        return;
                    }
                    g2("2006002");
                    fn0.d("main_album_set_page", albumViewData.getId(), albumViewData.getTitle(), "shared_album_entrance");
                    FragmentActivity activity3 = getActivity();
                    if (activity3 != null && (supportFragmentManager = activity3.getSupportFragmentManager()) != null) {
                        pkh pkh2 = new pkh("router://shared_album/main_fragment");
                        int i5 = R$id.base_fragment_container;
                        int[] iArr2 = BaseFragment.B;
                        FragmentActivity activity4 = getActivity();
                        Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.fragment.base.IFragmentStack");
                        i58.e(supportFragmentManager, 1, i5, pkh2, null, null, null, (uaa) activity4, true, iArr2, 0, 568);
                    }
                }
            } else if (Intrinsics.areEqual(albumViewData.getModelType(), "/Local/CardCaseAlbum")) {
                g2("2006002");
                fn0.d("main_album_set_page", albumViewData.getId(), albumViewData.getTitle(), BaseListFragment.x4(albumViewData));
                fn0.c(null, null, albumViewData.getTitle(), null, null, null, null, null, String.valueOf(albumViewData.getTotalCount()), 763);
                pkh pkh3 = new pkh("router://main/card_case_fragment");
                int[] iArr3 = BaseFragment.B;
                Bundle bundle = new Bundle();
                bundle.putParcelable("albumViewData.key", albumViewData);
                BaseFragment.D2(this, null, 0, pkh3, null, null, bundle, iArr3, 27);
            } else if (!Intrinsics.areEqual(albumViewData.getModelType(), "/Local/TitleAlbum")) {
                g2("2006002");
                fn0.d("main_album_set_page", albumViewData.getId(), albumViewData.getTitle(), BaseListFragment.x4(albumViewData));
                fn0.c(null, null, albumViewData.getTitle(), null, null, null, null, null, String.valueOf(albumViewData.getTotalCount()), 763);
                pkh pkh4 = new pkh("router://main/album_fragment");
                Bundle bundle2 = new Bundle();
                Bundle supportedAbilities2 = albumViewData.getSupportedAbilities();
                if (supportedAbilities2 != null) {
                    z = supportedAbilities2.getBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM);
                } else {
                    z = false;
                }
                Bundle supportedAbilities3 = albumViewData.getSupportedAbilities();
                if (supportedAbilities3 != null) {
                    z2 = supportedAbilities3.getBoolean(AlbumViewData.SUPPORT_IS_THIRD_APP_ALBUM);
                }
                if (z) {
                    bundle2.putString("ALBUM_NAVIGATION_TRACK_PAGE_ID", "user_created_album");
                } else if (z2) {
                    bundle2.putString("ALBUM_NAVIGATION_TRACK_PAGE_ID", "non_system_app_album");
                }
                bundle2.putParcelable("albumViewData.key", albumViewData);
                Unit unit = Unit.INSTANCE;
                BaseFragment.D2(this, null, 0, pkh4, null, null, bundle2, BaseFragment.B, 27);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean F2() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public List<dbb<AlbumViewData>> F3() {
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            arrayList.add(new dbb(AlbumViewData.class, new vo0(context, this.k0, new m(this), new n(this))));
            arrayList.add(new dbb(CardCaseBannerViewData.class, new v53(context, this.k0, new j(this), new k(this), new l(this), this.P0)));
        }
        return arrayList;
    }

    public final void I4(int i2, int i3) {
        String str;
        com.oplus.gallery.albumsetpage.allalbum.ui.g F = K4().F();
        if (F != null) {
            AlbumViewData e2 = F.e(i2);
            g2("2006002");
            String id = e2.getId();
            String title = e2.getTitle();
            if (i2 == 0) {
                str = "recycle_album";
            } else {
                str = "media_album";
            }
            fn0.d("main_album_set_page", id, title, str);
            fn0.c(null, null, e2.getTitle(), null, String.valueOf(i3), null, null, null, null, 1003);
        }
    }

    @Override // com.oplus.aiunit.vision.q9j.a
    public final void J1(boolean z) {
        P4(z);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final x8a<AlbumViewData> J3() {
        return new o(this);
    }

    public final boolean J4() {
        FragmentActivity activity = getActivity();
        if (activity == null || !e01.c().g1(activity)) {
            return false;
        }
        e01.c().G(activity, new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.nm1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                int i2 = BaseAlbumSetTabFragment.V0;
                BaseAlbumSetTabFragment baseAlbumSetTabFragment = BaseAlbumSetTabFragment.this;
                Intrinsics.checkNotNullParameter(baseAlbumSetTabFragment, "this$0");
                baseAlbumSetTabFragment.T0 = false;
            }
        });
        this.T0 = true;
        AllAlbumSetModel allAlbumSetModel = null;
        kg8.e("BaseAlbumSetTabFragment", "checkToShowShareAlbumTip show off shelf tip !", null);
        SortableAlbumSetModel E = K4().E();
        if (E instanceof AllAlbumSetModel) {
            allAlbumSetModel = (AllAlbumSetModel) E;
        }
        if (allAlbumSetModel != null) {
            allAlbumSetModel.setShareAlbumCoverShow(false);
        }
        return true;
    }

    public final AllAlbumSetViewModel K4() {
        AllAlbumSetViewModel allAlbumSetViewModel = this.M0;
        if (allAlbumSetViewModel != null) {
            return allAlbumSetViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("allAlbumSetViewModel");
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001e, code lost:
        if (r4 == null) goto L_0x0020;
     */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter<com.oplus.gallery.basebiz.uikit.AlbumViewData> L3() {
        /*
            r4 = this;
            com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter r0 = super.L3()
            android.content.Context r4 = r4.getContext()
            r1 = 0
            if (r4 == 0) goto L_0x0020
            boolean r4 = r0 instanceof com.oplus.gallery.business_lib.drag.DraggableListAdapter
            if (r4 == 0) goto L_0x0013
            r4 = r0
            com.oplus.gallery.business_lib.drag.DraggableListAdapter r4 = (com.oplus.gallery.business_lib.drag.DraggableListAdapter) r4
            goto L_0x0014
        L_0x0013:
            r4 = r1
        L_0x0014:
            if (r4 == 0) goto L_0x001d
            r2 = r0
            com.oplus.gallery.business_lib.drag.DraggableListAdapter r2 = (com.oplus.gallery.business_lib.drag.DraggableListAdapter) r2
            r3 = 0
            r2.E = r3
            goto L_0x001e
        L_0x001d:
            r4 = r1
        L_0x001e:
            if (r4 != 0) goto L_0x0029
        L_0x0020:
            java.lang.String r4 = "BaseAlbumSetTabFragment"
            java.lang.String r2 = "getListAdapter, context is null"
            com.oplus.aiunit.vision.kg8.K(r4, r2, r1)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L_0x0029:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment.L3():com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter");
    }

    public final void M4(int i2) {
        String str;
        com.oplus.gallery.albumsetpage.allalbum.ui.g F = K4().F();
        if (F != null) {
            if (i2 == 0) {
                str = "router://main/recycle_fragment";
            } else {
                str = "router://main/album_fragment";
            }
            pkh pkh = new pkh(str);
            int[] iArr = BaseFragment.B;
            Bundle a2 = yn.a("ALBUM_NAVIGATION_TRACK_PAGE_ID", "media_album");
            a2.putParcelable("albumViewData.key", F.e(i2));
            a2.putBundle("albumModelBundle.key", F.b(i2));
            BaseFragment.D2(this, null, 0, pkh, null, null, a2, iArr, 27);
        }
    }

    public void N4() {
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        Pair pair;
        int totalSize = K4().getTotalSize();
        Pair<Integer, Integer> value = K4().s.getValue();
        if (value != null) {
            i2 = value.getSecond().intValue();
        } else {
            i2 = 0;
        }
        Pair pair2 = (Pair) K4().o.getValue();
        if (pair2 != null) {
            z = ((Boolean) pair2.getSecond()).booleanValue();
        } else {
            z = false;
        }
        if (totalSize == 0 || (pair = (Pair) K4().q.getValue()) == null) {
            z2 = false;
        } else {
            z2 = ((Boolean) pair.getSecond()).booleanValue();
        }
        k3c.a(bl2.a("refreshEmptyView albumSetCount : ", totalSize, ", recycleCount : ", i2, ", hasSafeBoxData : "), z, "BaseAlbumSetTabFragment", null);
        boolean z4 = true;
        if (totalSize > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i2 <= 0) {
            z4 = false;
        }
        if (z3 || z4 || z || z2) {
            y4(-1);
            c3();
        } else if (totalSize == 0) {
            y4(-2);
            y3(false);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.aiunit.vision.t9e
    public final void O(ju5 ju5, ju5 ju52) {
        Intrinsics.checkNotNullParameter(ju5, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(ju52, TypedValues.TransitionType.S_TO);
        K4().notifyUserOrderUpdated(ju5, ju52);
    }

    public final void O4() {
        int i2;
        boolean z;
        int totalSize = K4().getTotalSize();
        Pair<Integer, Integer> value = K4().s.getValue();
        boolean z2 = false;
        if (value != null) {
            i2 = value.getSecond().intValue();
        } else {
            i2 = 0;
        }
        kg8.e("BaseAlbumSetTabFragment", cfi.a("refreshRecycleItem. albumSetCount=", totalSize, ", recycleCount=", i2), null);
        if (totalSize > 0) {
            z = true;
        } else {
            z = false;
        }
        if (i2 > 0) {
            z2 = true;
        }
        if (z || z2) {
            uo0 uo0 = this.S0;
            if (uo0 != null) {
                uo0.t(K4().s.getValue());
                return;
            }
            return;
        }
        uo0 uo02 = this.S0;
        if (uo02 != null) {
            uo02.t(null);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int P2() {
        return R$menu.base_selection_album_set;
    }

    public final void P4(boolean z) {
        if (z) {
            Pair pair = (Pair) K4().m.getValue();
            if (pair != null) {
                kg8.e("BaseAlbumSetTabFragment", "refreshSafeBoxItem -> updateSafeBoxEntry : " + pair, null);
                uo0 uo0 = this.S0;
                if (uo0 != null) {
                    uo0.u((thc) pair.getFirst());
                    return;
                }
                return;
            }
            return;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new x(this, null), 2, null);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public int Q3() {
        return ((Number) this.I0.getValue()).intValue();
    }

    public final void R4(int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z;
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                if (i2 != marginLayoutParams.bottomMargin) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    marginLayoutParams2 = marginLayoutParams;
                }
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.bottomMargin = i2;
                    recyclerView.setLayoutParams(marginLayoutParams2);
                }
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final int S3(int i2, uln uln, int i3) {
        if (L4(uln)) {
            return i3;
        }
        return 1;
    }

    public final void S4(int i2) {
        if (i2 < 0) {
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            if (listViewModel != 0) {
                i2 = listViewModel.getSelectedItemCount();
            } else {
                i2 = 0;
            }
        }
        if (i2 <= 0) {
            TemplateFragment.a aVar = this.T;
            if (aVar != null) {
                aVar.setTitle(getResources().getString(R$string.base_title_select_album));
                return;
            }
            return;
        }
        TemplateFragment.a aVar2 = this.T;
        if (aVar2 != null) {
            aVar2.setTitle(getResources().getQuantityString(R$plurals.base_title_has_select, i2, Integer.valueOf(i2)));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public boolean T3() {
        return this.G0;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public jlb U3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        jlb U3 = super.U3(context);
        U3.b = 1;
        RectF rectF = U3.g;
        rectF.top = context.getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.main_all_album_fragment_item_padding_top);
        rectF.bottom = context.getResources().getDimension(com.oplus.gallery.basebiz.R$dimen.main_all_album_fragment_item_padding_bottom);
        return U3;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int V2() {
        return R$raw.base_empty_view_normal;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        AndroidViewModel androidViewModel = this.k0;
        Intrinsics.checkNotNull(androidViewModel, "null cannot be cast to non-null type com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel");
        AllAlbumSetViewModel allAlbumSetViewModel = (AllAlbumSetViewModel) androidViewModel;
        Intrinsics.checkNotNullParameter(allAlbumSetViewModel, "<set-?>");
        this.M0 = allAlbumSetViewModel;
        K4().j.observe(this, new y(new b(this)));
        K4().m.observe(this, new y(new c(this)));
        K4().o.observe(this, new y(new d(this)));
        K4().q.observe(this, new y(new e(this)));
        K4().s.observe(this, new y(new f(this)));
        K4().D.observe(this, new y(new g(this)));
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new h(this, null), 2, null);
        if (g3() && hma.k(Z2())) {
            R4(0);
        }
        K4().u.observe(this, new y(new i(this)));
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public int Z1() {
        return R$layout.main_fragment_all_album;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        Q4();
        com.oplus.gallery.foundation.uikit.responsiveui.b.a(bVar, new q(this));
        q4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void b3() {
        if (g3() && hma.k(Z2())) {
            k3(0);
            BottomNavigationView Q2 = Q2();
            if (Q2 != null) {
                Q2.hide();
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String e2() {
        throw null;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public ListViewModel<wmc, AlbumViewData> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(AllAlbumSetViewModel.class);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void f4() {
        super.f4();
        kg8.e("BaseAlbumSetTabFragment", "onEnterSelection", null);
        TemplateFragment.a aVar = this.T;
        if (aVar != null) {
            aVar.h(true);
        }
        BottomMenuHelper bottomMenuHelper = this.D0;
        if (bottomMenuHelper != null) {
            bottomMenuHelper.k(Q2());
        }
        S4(Integer.MIN_VALUE);
        uo0 uo0 = this.S0;
        if (uo0 != null) {
            uo0.n(rmn.d(true, true, false, 12));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String g2(String str) {
        Intrinsics.areEqual(str, "2006002");
        return "main_album_set_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void g4() {
        Menu menu;
        MenuItem findItem;
        super.g4();
        kg8.e("BaseAlbumSetTabFragment", "onExitSelection", null);
        TemplateFragment.a aVar = this.T;
        if (aVar != null) {
            aVar.h(false);
        }
        Menu menu2 = this.L0;
        if (!(menu2 == null || (findItem = menu2.findItem(R$id.action_cancel)) == null)) {
            findItem.setVisible(false);
        }
        BottomNavigationView Q2 = Q2();
        if (!(Q2 == null || (menu = Q2.getMenu()) == null)) {
            MenuItem findItem2 = menu.findItem(R$id.action_recycle_album);
            if (findItem2.isEnabled()) {
                findItem2.setEnabled(false);
            }
            MenuItem findItem3 = menu.findItem(R$id.action_rename_album);
            if (findItem3.isEnabled()) {
                findItem3.setEnabled(false);
            }
            MenuItem findItem4 = menu.findItem(R$id.action_move_to_sidepane);
            if (findItem4.isEnabled()) {
                findItem4.setEnabled(false);
            }
            MenuItem findItem5 = menu.findItem(R$id.action_encrypt_album);
            if (findItem5.isEnabled()) {
                findItem5.setEnabled(false);
            }
        }
        uo0 uo0 = this.S0;
        if (uo0 != null) {
            uo0.n(rmn.d(false, true, false, 12));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public n58 i() {
        return new p(this);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void j3(MenuItem menuItem) {
        String str;
        BottomMenuHelper bottomMenuHelper;
        BottomMenuHelper bottomMenuHelper2;
        fue fue;
        Set<fue> selectedItems;
        List list;
        AllAlbumSetViewModel allAlbumSetViewModel;
        BottomMenuHelper bottomMenuHelper3;
        AllAlbumSetViewModel allAlbumSetViewModel2;
        String str2;
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        super.j3(menuItem);
        if (this.D0 != null) {
            String str3 = this.H0;
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            SortableAlbumSetModel sortableAlbumSetModel = null;
            if (listViewModel != 0) {
                str = listViewModel.getTrackPath();
            } else {
                str = null;
            }
            g2("2006002");
            TrackCallerEntry trackCallerEntry = new TrackCallerEntry(str3, str, null, null, "main_album_set_page", 12, null);
            int itemId = menuItem.getItemId();
            if (itemId == R$id.action_recycle_album) {
                BottomMenuHelper bottomMenuHelper4 = this.D0;
                if (bottomMenuHelper4 != null) {
                    AndroidViewModel androidViewModel = this.k0;
                    if (androidViewModel instanceof AllAlbumSetViewModel) {
                        allAlbumSetViewModel2 = (AllAlbumSetViewModel) androidViewModel;
                    } else {
                        allAlbumSetViewModel2 = null;
                    }
                    if (allAlbumSetViewModel2 != null) {
                        str2 = allAlbumSetViewModel2.getSelectSingleAlbumName();
                    } else {
                        str2 = null;
                    }
                    Lifecycle lifecycle = getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                    BottomMenuHelper.D(bottomMenuHelper4, "action_recycle_album", 0, null, trackCallerEntry, false, str2, null, new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment.r
                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                            invoke((List<fue>) list2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(List<fue> list2, int i2) {
                            int i3 = BaseAlbumSetTabFragment.V0;
                            ((BaseAlbumSetTabFragment) this.receiver).i4(i2, list2);
                        }
                    }), 174);
                }
            } else if (itemId == R$id.action_move_to_sidepane) {
                AndroidViewModel androidViewModel2 = this.k0;
                if (androidViewModel2 instanceof AllAlbumSetViewModel) {
                    allAlbumSetViewModel = (AllAlbumSetViewModel) androidViewModel2;
                } else {
                    allAlbumSetViewModel = null;
                }
                if (allAlbumSetViewModel != null && (bottomMenuHelper3 = this.D0) != null) {
                    MoveAlbumAction$OperationType moveAlbumAction$OperationType = MoveAlbumAction$OperationType.MOVE_TO_SIDEPANE;
                    Set<fue> selectedItems2 = allAlbumSetViewModel.getSelectedItems();
                    SortableAlbumSetModel E = allAlbumSetViewModel.E();
                    if (E instanceof AlbumMovable) {
                        sortableAlbumSetModel = E;
                    }
                    bottomMenuHelper3.w(moveAlbumAction$OperationType, selectedItems2, sortableAlbumSetModel, trackCallerEntry, null);
                }
            } else if (itemId == R$id.action_rename_album) {
                if (!e8k.g()) {
                    fn0.g(null, null, "24", null, null, null, null, null, null, null, null, 8183);
                    Context context = getContext();
                    if (context != null && (bottomMenuHelper2 = this.D0) != null) {
                        ListViewModel<Data, TViewData> listViewModel2 = this.k0;
                        if (!(listViewModel2 == 0 || (selectedItems = listViewModel2.getSelectedItems()) == null || (list = CollectionsKt.toList(selectedItems)) == null)) {
                            if (!(!list.isEmpty())) {
                                list = null;
                            }
                            if (list != null) {
                                fue = (fue) list.get(0);
                                Lazy<Integer> lazy = BottomMenuHelper.o;
                                bottomMenuHelper2.B(context, trackCallerEntry, null, fue);
                            }
                        }
                        fue = null;
                        Lazy<Integer> lazy = BottomMenuHelper.o;
                        bottomMenuHelper2.B(context, trackCallerEntry, null, fue);
                    }
                }
            } else if (itemId == R$id.action_encrypt_album && !e8k.g() && (bottomMenuHelper = this.D0) != null) {
                Context context2 = getContext();
                Lifecycle lifecycle2 = getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
                Lifecycle lifecycle3 = getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle3, "<get-lifecycle>(...)");
                bottomMenuHelper.n(context2, lifecycle2, trackCallerEntry, new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle3, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment.s
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                        invoke((List<fue>) list2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<fue> list2, int i2) {
                        int i3 = BaseAlbumSetTabFragment.V0;
                        ((BaseAlbumSetTabFragment) this.receiver).i4(i2, list2);
                    }
                }));
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void k3(int i2) {
        COUIEmptyStateView cOUIEmptyStateView = this.D;
        if (cOUIEmptyStateView != null) {
            zln.p(cOUIEmptyStateView, 0, 0, 0, i2, 7);
        }
        R4(i2);
        q4();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void k4() {
        int i2;
        Menu menu;
        boolean z;
        boolean z2;
        boolean z3;
        ListViewModel<Data, TViewData> listViewModel;
        ListViewModel<Data, TViewData> listViewModel2 = this.k0;
        boolean z4 = false;
        if (listViewModel2 != 0) {
            i2 = listViewModel2.getSelectedItemCount();
        } else {
            i2 = 0;
        }
        S4(i2);
        BottomNavigationView Q2 = Q2();
        if (Q2 != null && (menu = Q2.getMenu()) != null) {
            if (i2 >= 1) {
                z = true;
            } else {
                z = false;
            }
            menu.findItem(R$id.action_recycle_album).setEnabled(z);
            MenuItem findItem = menu.findItem(R$id.action_move_to_sidepane);
            if (!z || (listViewModel = this.k0) == 0) {
                z2 = false;
            } else {
                List<fue> list = CollectionsKt.toList(listViewModel.getSelectedItems());
                AllAlbumSetViewModel K4 = K4();
                K4.getClass();
                Intrinsics.checkNotNullParameter(list, "paths");
                z2 = K4.E().canMoveInSidePane(list);
            }
            findItem.setEnabled(z2);
            MenuItem findItem2 = menu.findItem(R$id.action_encrypt_album);
            if (findItem2 != null) {
                Intrinsics.checkNotNull(findItem2);
                findItem2.setEnabled(z);
            }
            if (i2 == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            MenuItem findItem3 = menu.findItem(R$id.action_rename_album);
            if (z3) {
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                ListViewModel<Data, TViewData> listViewModel3 = this.k0;
                if (listViewModel3 != 0) {
                    List list2 = CollectionsKt.toList(listViewModel3.getSelectedItems());
                    shc shc = null;
                    if (!Boolean.valueOf(true ^ list2.isEmpty()).booleanValue()) {
                        list2 = null;
                    }
                    if (list2 != null) {
                        MediaObject f2 = ((fue) list2.get(0)).f();
                        if (f2 instanceof shc) {
                            shc = (shc) f2;
                        }
                        if (shc != null) {
                            z4 = MediaSetUtils.g(shc);
                        }
                        z4 = Boolean.valueOf(z4).booleanValue();
                    }
                    booleanRef.element = z4;
                }
                z4 = booleanRef.element;
            }
            findItem3.setEnabled(z4);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void l4(ListViewModel<wmc, AlbumViewData> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        super.l4(listViewModel);
        Context context = getContext();
        if (context != null) {
            StyleData style = listViewModel.getStyle(StyleType.TYPE_GRID_THUMB_STYLE);
            Drawable drawable = ContextCompat.getDrawable(context, R$drawable.main_share_album_set_bg);
            if (drawable != null) {
                style.put(StyleData.KEY_THUMB_BACKGROUND_DEFAULT, drawable);
            }
            listViewModel.addStyle(StyleType.TYPE_SHARE_ALBUM_THUMB_STYLE, style);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void m4(int i2) {
        boolean z;
        int i3;
        super.m4(i2);
        d3c.a(be8.a("onTotalCountChanged : ", i2, ", albumCount:"), this.J0, "BaseAlbumSetTabFragment", null);
        if (i2 >= 0 && (i3 = this.J0) > 0 && i2 < i3) {
            bgi.a("AlbumRecycle");
            BottomMenuHelper bottomMenuHelper = this.D0;
            if (bottomMenuHelper != null) {
                bottomMenuHelper.U();
            }
        }
        this.J0 = i2;
        MenuItem menuItem = this.K0;
        if (menuItem != null) {
            if (i2 > 0) {
                z = true;
            } else {
                z = false;
            }
            menuItem.setVisible(z);
        }
        P4(false);
        O4();
        N4();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void n3(COUIEmptyStateView cOUIEmptyStateView) {
        Intrinsics.checkNotNullParameter(cOUIEmptyStateView, "emptyView");
        zln.p(cOUIEmptyStateView, 0, 0, 0, R2(), 7);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        COUITextView cOUITextView;
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        if (isResumed()) {
            menu.clear();
            if (this.n0) {
                TemplateFragment.t3(this, false);
                menuInflater.inflate(R$menu.base_opt_album_cancel, menu);
                MenuItem findItem = menu.findItem(R$id.action_cancel);
                if (findItem != null) {
                    View actionView = findItem.getActionView();
                    if (actionView instanceof COUITextView) {
                        cOUITextView = (COUITextView) actionView;
                    } else {
                        cOUITextView = null;
                    }
                    if (cOUITextView != null) {
                        cOUITextView.setOnClickListener(new View.OnClickListener(findItem) { // from class: com.oplus.aiunit.vision.om1
                            public final /* synthetic */ MenuItem b;

                            {
                                this.b = r2;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i2 = BaseAlbumSetTabFragment.V0;
                                BaseAlbumSetTabFragment baseAlbumSetTabFragment = BaseAlbumSetTabFragment.this;
                                Intrinsics.checkNotNullParameter(baseAlbumSetTabFragment, "this$0");
                                MenuItem menuItem = this.b;
                                Intrinsics.checkNotNullParameter(menuItem, "$menuItem");
                                bc3.a();
                                baseAlbumSetTabFragment.onOptionsItemSelected(menuItem);
                            }
                        });
                    }
                }
                this.L0 = menu;
                return;
            }
            menuInflater.inflate(com.oplus.gallery.albumsetpage.R$menu.main_opt_all_album, menu);
            MenuItem findItem2 = menu.findItem(com.oplus.gallery.albumsetpage.R$id.allalbum_edit_album);
            this.K0 = findItem2;
            if (this.J0 <= 0 && findItem2 != null) {
                findItem2.setVisible(false);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.S0 = null;
        if (this.M0 != null) {
            K4().g = null;
        }
        ActivityResultLauncher<Intent> activityResultLauncher = this.O0;
        if (activityResultLauncher != null) {
            activityResultLauncher.unregister();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        String str;
        Intrinsics.checkNotNullParameter(menuItem, MapController.ITEM_LAYER_TAG);
        if (!isResumed()) {
            return false;
        }
        String str2 = this.H0;
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != 0) {
            str = listViewModel.getTrackPath();
        } else {
            str = null;
        }
        TrackCallerEntry trackCallerEntry = new TrackCallerEntry(str2, str, null, null, null, 28, null);
        int itemId = menuItem.getItemId();
        if (itemId == com.oplus.gallery.albumsetpage.R$id.allalbum_edit_album) {
            fn0.c(null, null, null, null, null, "2", null, null, null, 991);
            D3();
            return true;
        } else if (itemId == com.oplus.gallery.albumsetpage.R$id.main_tab_settings) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return true;
            }
            o79 o79 = new o79();
            o79.e(activity);
            o79.f8198a = trackCallerEntry;
            jxc.f(13, o79.a(), null, 12);
            return true;
        } else if (itemId == R$id.action_cancel) {
            exitSelectionMode();
            return true;
        } else {
            kim.h(menuItem.getTitle());
            return true;
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        boolean z = q9j.f8880a;
        qm1 qm1 = this.R0;
        Intrinsics.checkNotNullParameter(qm1, "safeBoxSwitchChangeListener");
        bq4.k("show_safe_box_album", qm1);
        Intrinsics.checkNotNullParameter(this, "listener");
        q9j.d.remove(this);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new t(this, null), 2, null);
        setHasOptionsMenu(true);
        TemplateFragment.a aVar = this.T;
        if (aVar != null) {
            aVar.x(true);
            RecyclerView recyclerView = this.j0;
            if (recyclerView != null) {
                aVar.V(recyclerView.computeVerticalScrollOffset());
            }
        }
        e01.h().d();
        boolean z = q9j.f8880a;
        qm1 qm1 = this.R0;
        Intrinsics.checkNotNullParameter(qm1, "safeBoxSwitchChangeListener");
        bq4.j("show_safe_box_album", qm1);
        Intrinsics.checkNotNullParameter(this, "listener");
        ArrayList<q9j.a> arrayList = q9j.d;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new u(null), 3, null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0018, code lost:
        if (r0.O == true) goto L_0x001c;
     */
    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.coui.appcompat.statusbar.COUIStatusBarResponseUtil.StatusBarClickListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onStatusBarClicked() {
        /*
            r3 = this;
            boolean r0 = r3.Z3()
            if (r0 == 0) goto L_0x0027
            com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter r0 = r3.O3()
            boolean r1 = r0 instanceof com.oplus.gallery.business_lib.drag.DraggableListAdapter
            r2 = 0
            if (r1 == 0) goto L_0x0012
            com.oplus.gallery.business_lib.drag.DraggableListAdapter r0 = (com.oplus.gallery.business_lib.drag.DraggableListAdapter) r0
            goto L_0x0013
        L_0x0012:
            r0 = r2
        L_0x0013:
            if (r0 == 0) goto L_0x001b
            boolean r0 = r0.O
            r1 = 1
            if (r0 != r1) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r1 = 0
        L_0x001c:
            if (r1 == 0) goto L_0x0027
            java.lang.String r3 = "BaseAlbumSetTabFragment"
            java.lang.String r0 = "onStatusBarClicked. isDragging. skip"
            com.oplus.aiunit.vision.kg8.e(r3, r0, r2)
            return
        L_0x0027:
            super.onStatusBarClicked()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.base.BaseAlbumSetTabFragment.onStatusBarClicked():void");
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void p4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.p4(context);
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            Resources resources = context.getResources();
            int i2 = com.oplus.gallery.basebiz.R$dimen.main_all_album_fragment_recycler_view_horizontal_padding;
            recyclerView.setPadding(resources.getDimensionPixelSize(i2), recyclerView.getPaddingTop(), context.getResources().getDimensionPixelSize(i2), recyclerView.getPaddingBottom());
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void q4() {
        if (!Z3()) {
            kg8.e("BaseAlbumSetTabFragment", "refreshRecyclerPadding, recycleViewAdapter is not initialized, return.", null);
            return;
        }
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), getResources().getDimensionPixelSize(com.oplus.gallery.basebiz.R$dimen.main_all_album_fragment_padding_bottom));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void x3() {
        J2((ConstraintLayout) this.N0.getValue());
        Q4();
        if (g3() && hma.k(Z2())) {
            k3(R2());
            BottomNavigationView Q2 = Q2();
            if (Q2 != null) {
                Q2.show();
            }
        }
    }

    /* compiled from: BaseAlbumSetTabFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<Pair<? extends Integer, ? extends Integer>, Unit> {
        final /* synthetic */ BaseAlbumSetTabFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(BaseAlbumSetTabFragment baseAlbumSetTabFragment) {
            super(1);
            this.this$0 = baseAlbumSetTabFragment;
        }

        public final void invoke(Pair<Integer, Integer> pair) {
            kg8.e("BaseAlbumSetTabFragment", "recycle observe", null);
            BaseAlbumSetTabFragment baseAlbumSetTabFragment = this.this$0;
            int i = BaseAlbumSetTabFragment.V0;
            baseAlbumSetTabFragment.O4();
            BaseAlbumSetTabFragment.G4(this.this$0);
            this.this$0.N4();
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Integer, ? extends Integer> pair) {
            invoke((Pair<Integer, Integer>) pair);
            return Unit.INSTANCE;
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public void r4() {
    }
}
