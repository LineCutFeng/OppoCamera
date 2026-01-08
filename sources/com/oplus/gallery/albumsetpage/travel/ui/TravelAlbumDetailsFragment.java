package com.oplus.gallery.albumsetpage.travel.ui;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.awm;
import com.oplus.aiunit.vision.gc7;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.ima;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kxm;
import com.oplus.aiunit.vision.kzm;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.lzm;
import com.oplus.aiunit.vision.mxm;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.prk;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.uzm;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.xvm;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yvm;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.travel.TravelHeaderView;
import com.oplus.gallery.albumsetpage.travel.viewdata.TravelAlbumViewData;
import com.oplus.gallery.albumsetpage.travel.viewmodel.TravelAlbumDetailsViewModel;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.SidePaneDependencyAnimation;
import com.oplus.gallery.basebiz.sidepane.SidePaneWithAlbumAnimation;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Result;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TravelAlbumDetailsFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/travel/ui/TravelAlbumDetailsFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class TravelAlbumDetailsFragment extends BaseAlbumFragment {
    public static final /* synthetic */ int Z1 = 0;
    public awm U1;
    public ima V1;
    public prk X1;
    public final boolean S1 = true;
    public final boolean T1 = true;
    public final c W1 = new c(this);
    public final e Y1 = new e(this);

    /* compiled from: TravelAlbumDetailsFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Integer, Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    /* compiled from: TravelAlbumDetailsFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ TravelAlbumDetailsFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TravelAlbumDetailsFragment travelAlbumDetailsFragment) {
            super(1);
            this.this$0 = travelAlbumDetailsFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            TravelAlbumDetailsFragment.i5(this.this$0);
        }
    }

    /* compiled from: TravelAlbumDetailsFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<View, Unit> {
        final /* synthetic */ TravelAlbumDetailsFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(TravelAlbumDetailsFragment travelAlbumDetailsFragment) {
            super(1);
            this.this$0 = travelAlbumDetailsFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            invoke(view);
            return Unit.INSTANCE;
        }

        public final void invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "headView");
            TravelAlbumDetailsFragment travelAlbumDetailsFragment = this.this$0;
            SidePaneDependencyAnimation sidePaneDependencyAnimation = null;
            if (travelAlbumDetailsFragment.U1 != null) {
                RecyclerView recyclerView = travelAlbumDetailsFragment.j0;
                if (recyclerView != null) {
                    sidePaneDependencyAnimation = new SidePaneDependencyAnimation(view, recyclerView, view.findViewById(R$id.travel_cover));
                }
                SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation = travelAlbumDetailsFragment.p1;
                if (sidePaneWithAlbumAnimation != null) {
                    sidePaneWithAlbumAnimation.g(travelAlbumDetailsFragment.V1);
                }
                SidePaneWithAlbumAnimation sidePaneWithAlbumAnimation2 = travelAlbumDetailsFragment.p1;
                if (!(sidePaneWithAlbumAnimation2 == null || sidePaneDependencyAnimation == null)) {
                    sidePaneWithAlbumAnimation2.e().add(sidePaneDependencyAnimation);
                }
            }
            travelAlbumDetailsFragment.V1 = sidePaneDependencyAnimation;
        }
    }

    /* compiled from: TravelAlbumDetailsFragment.kt */
    @SourceDebugExtension({"SMAP\nTravelAlbumDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelAlbumDetailsFragment.kt\ncom/oplus/gallery/albumsetpage/travel/ui/TravelAlbumDetailsFragment$onPostRegisterLiveDataObserver$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,312:1\n1#2:313\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<AlbumViewData, Unit> {
        final /* synthetic */ TravelAlbumDetailsFragment this$0;

        /* compiled from: TravelAlbumDetailsFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ AlbumViewData $albumViewData;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AlbumViewData albumViewData) {
                super(0);
                this.$albumViewData = albumViewData;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "travelViewDataBinding " + this.$albumViewData;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(TravelAlbumDetailsFragment travelAlbumDetailsFragment) {
            super(1);
            this.this$0 = travelAlbumDetailsFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AlbumViewData albumViewData) {
            invoke(albumViewData);
            return Unit.INSTANCE;
        }

        public final void invoke(AlbumViewData albumViewData) {
            if (albumViewData != null) {
                TravelAlbumDetailsFragment travelAlbumDetailsFragment = this.this$0;
                awm awm = travelAlbumDetailsFragment.U1;
                if (awm != null) {
                    Intrinsics.checkNotNullParameter(albumViewData, "<set-?>");
                    awm.g = albumViewData;
                    awm.v();
                    return;
                }
                kg8.c(travelAlbumDetailsFragment.d0, 3, new a(albumViewData));
                Context context = travelAlbumDetailsFragment.getContext();
                if (context != null) {
                    Intrinsics.checkNotNull(context);
                    travelAlbumDetailsFragment.U1 = new awm(context, albumViewData, travelAlbumDetailsFragment.W1, travelAlbumDetailsFragment.k0, LifecycleOwnerKt.getLifecycleScope(travelAlbumDetailsFragment));
                    TravelAlbumDetailsFragment.i5(travelAlbumDetailsFragment);
                    awm awm2 = travelAlbumDetailsFragment.U1;
                    if (awm2 != null) {
                        travelAlbumDetailsFragment.O3().A(awm2);
                    }
                    MultiTypeListAdapter.S(travelAlbumDetailsFragment.O3(), null, true, 1);
                    awm awm3 = travelAlbumDetailsFragment.U1;
                    if (awm3 != null) {
                        awm3.v();
                    }
                }
            }
        }
    }

    /* compiled from: TravelAlbumDetailsFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e implements prk.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TravelAlbumDetailsFragment f13446a;

        /* compiled from: TravelAlbumDetailsFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.albumsetpage.travel.ui.TravelAlbumDetailsFragment$renameDialogConfirmListener$1$onSaved$2", f = "TravelAlbumDetailsFragment.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_E_AC3}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $text;
            int label;
            final /* synthetic */ TravelAlbumDetailsFragment this$0;

            /* compiled from: TravelAlbumDetailsFragment.kt */
            @DebugMetadata(c = "com.oplus.gallery.albumsetpage.travel.ui.TravelAlbumDetailsFragment$renameDialogConfirmListener$1$onSaved$2$1", f = "TravelAlbumDetailsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nTravelAlbumDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelAlbumDetailsFragment.kt\ncom/oplus/gallery/albumsetpage/travel/ui/TravelAlbumDetailsFragment$renameDialogConfirmListener$1$onSaved$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,312:1\n1#2:313\n*E\n"})
            /* renamed from: com.oplus.gallery.albumsetpage.travel.ui.TravelAlbumDetailsFragment$e$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0637a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ String $text;
                int label;
                final /* synthetic */ TravelAlbumDetailsFragment this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0637a(TravelAlbumDetailsFragment travelAlbumDetailsFragment, String str, Continuation<? super C0637a> continuation) {
                    super(2, continuation);
                    this.this$0 = travelAlbumDetailsFragment;
                    this.$text = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0637a(this.this$0, this.$text, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    TravelAlbumViewData travelAlbumViewData;
                    boolean z;
                    Context context;
                    Object obj2;
                    boolean z2;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        TravelAlbumDetailsFragment travelAlbumDetailsFragment = this.this$0;
                        int i = TravelAlbumDetailsFragment.Z1;
                        AlbumViewData albumViewData = travelAlbumDetailsFragment.I0;
                        String str = null;
                        if (albumViewData instanceof TravelAlbumViewData) {
                            travelAlbumViewData = (TravelAlbumViewData) albumViewData;
                        } else {
                            travelAlbumViewData = null;
                        }
                        if (travelAlbumViewData != null) {
                            str = travelAlbumViewData.getTravelId();
                        }
                        boolean z3 = false;
                        if (str == null || StringsKt.isBlank(str)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z && (context = this.this$0.getContext()) != null) {
                            String str2 = this.$text;
                            if (str == null) {
                                str = "";
                            }
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(str, "travelId");
                            Intrinsics.checkNotNullParameter(str2, "name");
                            mxm.f7372a.getClass();
                            ArrayList d = mxm.d(str);
                            Intrinsics.checkNotNullParameter(str2, "name");
                            Intrinsics.checkNotNullParameter(str, "travelId");
                            Ref.IntRef intRef = new Ref.IntRef();
                            long currentTimeMillis = System.currentTimeMillis();
                            String a2 = gc7.a("travel_id = '", str, '\'');
                            try {
                                Result.Companion companion = Result.Companion;
                                h6n.a aVar = new h6n.a();
                                aVar.f6623a = 0;
                                aVar.b = 40;
                                aVar.g = a2;
                                aVar.f = new kxm(str2, 0);
                                Integer a3 = new h6n(aVar).a();
                                Intrinsics.checkNotNullExpressionValue(a3, "exec(...)");
                                intRef.element = a3.intValue();
                                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.Companion;
                                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                            }
                            Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
                            if (r1 != null) {
                                kg8.c("TravelDBTableHelper", 3, new kzm(r1));
                            }
                            kg8.c("TravelDBTableHelper", 3, new lzm(intRef, currentTimeMillis));
                            if (intRef.element > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                uzm.a(context, str2, d);
                                kg8.c("TravelAlbumFunctionHelper", 3, new xvm(str2));
                                z3 = true;
                            } else {
                                kg8.c("TravelAlbumFunctionHelper", 3, new yvm(str2));
                            }
                            Boxing.boxBoolean(z3);
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0637a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(TravelAlbumDetailsFragment travelAlbumDetailsFragment, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = travelAlbumDetailsFragment;
                this.$text = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$text, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    C0637a aVar = new C0637a(this.this$0, this.$text, null);
                    this.label = 1;
                    if (BuildersKt.withContext(io2, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TravelAlbumDetailsFragment travelAlbumDetailsFragment = this.this$0;
                int i2 = TravelAlbumDetailsFragment.Z1;
                TemplateFragment.a aVar2 = travelAlbumDetailsFragment.T;
                if (aVar2 != null) {
                    aVar2.setTitle(this.$text);
                }
                awm awm = this.this$0.U1;
                if (awm != null) {
                    String str = this.$text;
                    Intrinsics.checkNotNullParameter(str, "title");
                    TravelHeaderView travelHeaderView = awm.j;
                    if (travelHeaderView != null) {
                        travelHeaderView.setTitle(str);
                    }
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public e(TravelAlbumDetailsFragment travelAlbumDetailsFragment) {
            this.f13446a = travelAlbumDetailsFragment;
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void a() {
            TravelAlbumDetailsFragment travelAlbumDetailsFragment = this.f13446a;
            prk prk = travelAlbumDetailsFragment.X1;
            if (prk != null) {
                prk.a();
            }
            travelAlbumDetailsFragment.X1 = null;
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void b(String str) {
            TravelAlbumDetailsFragment travelAlbumDetailsFragment = this.f13446a;
            if (str == null) {
                int i = TravelAlbumDetailsFragment.Z1;
                kg8.G(3, travelAlbumDetailsFragment.d0, "onSaved, text is null");
                return;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new a(travelAlbumDetailsFragment, str, null), 2, null);
            prk prk = travelAlbumDetailsFragment.X1;
            if (prk != null) {
                prk.a();
            }
            travelAlbumDetailsFragment.X1 = null;
        }
    }

    /* compiled from: TravelAlbumDetailsFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13447a;

        public f(d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "function");
            this.f13447a = dVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13447a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13447a;
        }

        public final int hashCode() {
            return this.f13447a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13447a.invoke(obj);
        }
    }

    public static final void i5(TravelAlbumDetailsFragment travelAlbumDetailsFragment) {
        float f2;
        boolean z;
        boolean z2;
        Context requireContext = travelAlbumDetailsFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        if (ogj.j(requireContext)) {
            f2 = travelAlbumDetailsFragment.getResources().getDimension(R$dimen.basebiz_travel_details_header_height_large);
        } else {
            AppUiResponder.b k = travelAlbumDetailsFragment.k();
            boolean z3 = true;
            if (k.e.f14056a.intValue() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (k.g.f14056a == AppUiResponder.ScreenMode.SMALL) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z || !z2) {
                z3 = false;
            }
            if (z3) {
                f2 = travelAlbumDetailsFragment.getResources().getDimension(R$dimen.basebiz_travel_details_header_height_landscape_small);
            } else {
                f2 = travelAlbumDetailsFragment.getResources().getDimension(R$dimen.basebiz_travel_details_header_height);
            }
        }
        awm awm = travelAlbumDetailsFragment.U1;
        if (awm != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) f2);
            Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
            awm.k = layoutParams;
            TravelHeaderView travelHeaderView = awm.j;
            if (travelHeaderView != null) {
                travelHeaderView.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean C3(int i, MotionEvent motionEvent) {
        return super.C3(i - O3().F(), motionEvent);
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final int H4() {
        int i;
        RecyclerView.LayoutManager layoutManager;
        View childAt;
        if (this.U1 == null) {
            i = 0;
        } else {
            i = 1;
        }
        RecyclerView recyclerView = this.j0;
        GridLayoutManager gridLayoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof GridLayoutManager) {
            gridLayoutManager = (GridLayoutManager) layoutManager;
        }
        if (gridLayoutManager == null || (childAt = gridLayoutManager.getChildAt(i)) == null) {
            return 0;
        }
        return childAt.getWidth();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final boolean J4() {
        return this.T1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final Function1<Integer, Integer> L4() {
        return a.INSTANCE;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final jlb U3(Context context) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        l99.a aVar = new l99.a();
        float dimension = context.getResources().getDimension(R$dimen.base_album_fragment_item_view_horizontal_gap);
        aVar.f(S2());
        aVar.e((int) dimension);
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        if (ogj.j(requireContext)) {
            if (!hma.j(Z2()) || !hma.g(Z2())) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                i = 7;
                aVar.g(i);
                l99 a2 = aVar.a();
                a2.b = 0;
                a2.f5942a = 1;
                RectF rectF = a2.g;
                rectF.top = context.getResources().getDimension(R$dimen.main_memories_detail_fragment_item_padding_top);
                rectF.bottom = context.getResources().getDimension(R$dimen.main_memories_detail_fragment_item_padding_bottom);
                return a2;
            }
        }
        i = 5;
        aVar.g(i);
        l99 a2 = aVar.a();
        a2.b = 0;
        a2.f5942a = 1;
        RectF rectF = a2.g;
        rectF.top = context.getResources().getDimension(R$dimen.main_memories_detail_fragment_item_padding_top);
        rectF.bottom = context.getResources().getDimension(R$dimen.main_memories_detail_fragment_item_padding_bottom);
        return a2;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final boolean U4() {
        return this.S1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final void Y4(AlbumViewData albumViewData, TrackCallerEntry trackCallerEntry) {
        prk prk;
        String str;
        Intrinsics.checkNotNullParameter(trackCallerEntry, "trackCallerEntry");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            prk.a aVar = new prk.a();
            Intrinsics.checkNotNullParameter(activity, "context");
            aVar.b = activity;
            aVar.d(activity.getString(R$string.base_rename_album));
            aVar.c(activity.getString(R$string.base_edit_text_hint));
            aVar.g = Integer.valueOf(R$string.base_album_rename_invalid_string);
            aVar.f8660a = this.Y1;
            if (albumViewData == null || (str = albumViewData.getTitle()) == null) {
                str = "";
            }
            aVar.b(str);
            prk = aVar.a();
        } else {
            prk = null;
        }
        this.X1 = prk;
        if (prk != null) {
            prk.c();
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        com.oplus.gallery.foundation.uikit.responsiveui.b.a(bVar, new b(this));
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<qlc, vbb> e4() {
        ViewModel viewModel = new ViewModelProvider(this).get(TravelAlbumDetailsViewModel.class);
        ((TravelAlbumDetailsViewModel) viewModel).s = this.S1;
        return (ListViewModel) viewModel;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final String g2(String str) {
        return "travel_album_page";
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void h4() {
        TravelAlbumDetailsViewModel travelAlbumDetailsViewModel;
        super.h4();
        AndroidViewModel androidViewModel = this.k0;
        if (androidViewModel instanceof TravelAlbumDetailsViewModel) {
            travelAlbumDetailsViewModel = (TravelAlbumDetailsViewModel) androidViewModel;
        } else {
            travelAlbumDetailsViewModel = null;
        }
        if (travelAlbumDetailsViewModel != null) {
            travelAlbumDetailsViewModel.v.observe(this, new f(new d(this)));
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final void l4(ListViewModel<qlc, vbb> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
        super.l4(listViewModel);
        Context context = getContext();
        if (context != null) {
            StyleData styleData = new StyleData();
            styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, 1);
            styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(getResources().getDimension(com.oplus.gallery.foundation.ui.R$dimen.common_round_drawable_frame_stroke_width)));
            styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(getResources().getColor(R$color.common_round_drawable_frame_stroke_color, null)));
            styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(lm5.a(getResources().getColor(R$color.standard_default_bg_color_for_transparent, null), context)));
            styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
            listViewModel.addStyle(StyleType.TYPE_TRAVEL_DETAIL_THUMB_STYLE, styleData);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        List<String> list = zu5.f13140a;
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.Q0 = false;
    }
}
