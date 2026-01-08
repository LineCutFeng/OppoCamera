package com.oplus.gallery.business_lib.ui.fragment;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;
import androidx.annotation.VisibleForTesting;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GalleryGridLayoutManager;
import androidx.recyclerview.widget.GalleryLinearLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneFragment;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.aiunit.vision.ar1;
import com.oplus.aiunit.vision.bgi;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.bob;
import com.oplus.aiunit.vision.br1;
import com.oplus.aiunit.vision.cbb;
import com.oplus.aiunit.vision.cr1;
import com.oplus.aiunit.vision.d41;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.dr1;
import com.oplus.aiunit.vision.er1;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gr1;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.hr1;
import com.oplus.aiunit.vision.ir1;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.jr1;
import com.oplus.aiunit.vision.ju5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kr1;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.ll5;
import com.oplus.aiunit.vision.mhc;
import com.oplus.aiunit.vision.mj5;
import com.oplus.aiunit.vision.mqk;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.oj5;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.rla;
import com.oplus.aiunit.vision.t9e;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.vm2;
import com.oplus.aiunit.vision.x4i;
import com.oplus.aiunit.vision.x8a;
import com.oplus.aiunit.vision.xqk;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yim;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zq1;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.sidepane.a;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.widget.scroller.RecyclerViewFastScroller;
import com.oplus.gallery.business_lib.drag.DraggableListAdapter;
import com.oplus.gallery.business_lib.drag.ItemDragHelper;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer;
import com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.BaseListItemAnimator;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.GridItemGapDecoration;
import com.oplus.gallery.standard_lib.baselist.view.ItemGapDecoration;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.support.appcompat.R$color;
import java.util.List;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseListFragment.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u00052\b\u0012\u0004\u0012\u00028\u00010\u00062\b\u0012\u0004\u0012\u00020\b0\u00072\u00020\t2\u00020\n2\u00020\u000b2\u00020\f:\u0003\u000f\u0010\u0011B\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/fragment/BaseListFragment;", "Lcom/oplus/gallery/business_lib/model/data/base/MediaObject;", "Data", "Lcom/oplus/aiunit/vision/uln;", "TViewData", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "Lcom/oplus/aiunit/vision/cbb;", "Lcom/oplus/aiunit/vision/hbe;", "Lcom/oplus/aiunit/vision/fue;", "Lcom/oplus/gallery/standard_lib/baselist/view/BaseListAdapter$a;", "Lcom/oplus/gallery/basebiz/sidepane/a;", "Lcom/oplus/aiunit/vision/rla;", "Lcom/oplus/aiunit/vision/t9e;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "c", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseListFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseListFragment\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1148:1\n33#2,3:1149\n315#3:1152\n329#3,4:1153\n316#3:1157\n162#3,8:1159\n281#3:1167\n1#4:1158\n*S KotlinDebug\n*F\n+ 1 BaseListFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseListFragment\n*L\n133#1:1149,3\n292#1:1152\n292#1:1153,4\n292#1:1157\n596#1:1159,8\n696#1:1167\n*E\n"})
/* loaded from: classes8.dex */
public abstract class BaseListFragment<Data extends MediaObject, TViewData extends uln> extends TemplateFragment implements cbb<TViewData>, hbe<fue>, BaseListAdapter.a, com.oplus.gallery.basebiz.sidepane.a, rla, t9e {
    public static final /* synthetic */ KProperty<Object>[] B0 = {it1.a(BaseListFragment.class, "canShowSelectionMode", "getCanShowSelectionMode()Z", 0)};
    public long A0;
    public boolean g0;
    public BaseListAdapter<TViewData> h0;
    public jlb i0;
    public RecyclerView j0;
    public ListViewModel<Data, TViewData> k0;
    public boolean n0;
    public xqk o0;
    public mqk p0;
    public RecyclerViewFastScroller q0;
    public AppBarLayout r0;
    public ItemDragHelper t0;
    public boolean x0;
    public boolean y0;
    public final String d0 = "BaseListFragment." + X1();
    public final p e0 = new p(Boolean.TRUE, this);
    public boolean f0 = true;
    public final boolean l0 = true;
    public final Lazy m0 = LazyKt.lazy(new e(this));
    public final Lazy s0 = LazyKt.lazy(new o(this));
    public int u0 = -1;
    public int v0 = -1;
    public boolean w0 = true;
    public final Lazy z0 = LazyKt.lazy(new q(this));

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public class a extends n58 {
        public final boolean b;

        public a(boolean z) {
            super(BaseListFragment.this);
            this.b = z;
        }

        @Override // com.oplus.aiunit.vision.n58
        public final void a() {
            boolean z = this.b;
            TemplateFragment templateFragment = BaseListFragment.this;
            templateFragment.O1(z);
            templateFragment.N1(COUIThemeUtils.getThemeAttrColor(templateFragment.getContext(), R$attr.gColorBackgroundWithCard));
        }

        @Override // com.oplus.aiunit.vision.n58
        public void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            int i;
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            TemplateFragment templateFragment = BaseListFragment.this;
            if (z && c()) {
                templateFragment.q(templateFragment.h3());
                hma.d(templateFragment.Z2(), templateFragment.getContext(), templateFragment.L2());
            }
            boolean z2 = true;
            Insets d = qol.d(windowInsetsCompat, true);
            int B = templateFragment.B(true);
            KProperty<Object>[] kPropertyArr = BaseListFragment.B0;
            int i2 = 0;
            if (templateFragment.O) {
                B = 0;
            }
            if (templateFragment.W()) {
                i = d.bottom;
            } else {
                i = 0;
            }
            templateFragment.I0(d.left, B, d.right, i);
            qol.d(windowInsetsCompat, true);
            templateFragment.y(0);
            BottomNavigationView Q2 = templateFragment.Q2();
            if (Q2 == null || !Q2.a()) {
                z2 = false;
            }
            boolean z3 = this.b;
            if (z2) {
                Context context = templateFragment.getContext();
                if (context != null) {
                    i2 = context.getColor(R$color.coui_color_bottom_bar);
                }
                if (z3) {
                    templateFragment.N1(i2);
                } else {
                    templateFragment.y(i2);
                }
            } else if (z3) {
                templateFragment.N1(0);
            } else {
                templateFragment.y(0);
            }
        }

        public boolean c() {
            return true;
        }
    }

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public static class b<TViewData extends uln> extends mj5<BaseListViewHolder<TViewData>> {
        public final BaseListAdapter<TViewData> c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseListAdapter<TViewData> baseListAdapter) {
            super(baseListAdapter);
            Intrinsics.checkNotNullParameter(baseListAdapter, "recyclerAdapter");
            this.c = baseListAdapter;
        }

        @Override // com.oplus.aiunit.vision.mj5
        public final int b(int i) {
            return this.c.F() + i;
        }
    }

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c implements ViewTreeObserver.OnDrawListener {

        /* renamed from: a  reason: collision with root package name */
        public final String f13698a;
        public View b;

        /* compiled from: BaseListFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseListFragment$MyViewTreeObserver$onDraw$1", f = "BaseListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ c this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(c cVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ViewTreeObserver viewTreeObserver;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    c cVar = this.this$0;
                    View view = cVar.b;
                    if (!(view == null || (viewTreeObserver = view.getViewTreeObserver()) == null)) {
                        viewTreeObserver.removeOnDrawListener(cVar);
                    }
                    cVar.b = null;
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public c(String str) {
            Intrinsics.checkNotNullParameter(str, "clazzSimpleName");
            this.f13698a = str;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            bgi.a(this.f13698a);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new a(this, null), 2, null);
        }
    }

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ BaseListFragment<Data, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BaseListFragment<Data, TViewData> baseListFragment) {
            super(0);
            this.this$0 = baseListFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("addItemDecoration, isComputingLayout = ");
            RecyclerView recyclerView = this.this$0.j0;
            sb.append(recyclerView != null ? Boolean.valueOf(recyclerView.isComputingLayout()) : null);
            return sb.toString();
        }
    }

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<b<TViewData>> {
        final /* synthetic */ BaseListFragment<Data, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(BaseListFragment<Data, TViewData> baseListFragment) {
            super(0);
            this.this$0 = baseListFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final b<TViewData> invoke() {
            return new b<>(this.this$0.O3());
        }
    }

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function2<Integer, Integer, Unit> {
        final /* synthetic */ BaseListFragment<Data, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(BaseListFragment<Data, TViewData> baseListFragment) {
            super(2);
            this.this$0 = baseListFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            invoke(num.intValue(), num2.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i, int i2) {
            BaseListFragment<Data, TViewData> baseListFragment = this.this$0;
            baseListFragment.u0 = i;
            baseListFragment.v0 = i2;
            ListViewModel<Data, TViewData> listViewModel = baseListFragment.k0;
            if (listViewModel != null) {
                listViewModel.setVisibleRange(i, i2);
            }
        }
    }

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ BaseListFragment<Data, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(BaseListFragment<Data, TViewData> baseListFragment) {
            super(1);
            this.this$0 = baseListFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            ListViewModel<Data, TViewData> listViewModel = this.this$0.k0;
            if (listViewModel != null) {
                listViewModel.isActive = z;
            }
        }
    }

    /* compiled from: BaseListFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseListFragment$onSelectItemChange$1", f = "BaseListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $fixPosition;
        int label;
        final /* synthetic */ BaseListFragment<Data, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(BaseListFragment<Data, TViewData> baseListFragment, int i, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = baseListFragment;
            this.$fixPosition = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, this.$fixPosition, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.O3().notifyItemChanged(this.$fixPosition);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onBindViewHolder error: " + this.$it;
        }
    }

    /* compiled from: BaseListFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseListFragment$onSelectionChange$1$1", f = "BaseListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ fue $item;
        int label;
        final /* synthetic */ BaseListFragment<Data, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(fue fue, BaseListFragment<Data, TViewData> baseListFragment, Continuation<? super j> continuation) {
            super(2, continuation);
            this.$item = fue;
            this.this$0 = baseListFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.$item, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$item == null) {
                    this.this$0.O3().notifyItemRangeChanged(0, this.this$0.O3().L());
                } else if (!this.this$0.isResumed()) {
                    BaseListAdapter O3 = this.this$0.O3();
                    BaseListFragment<Data, TViewData> baseListFragment = this.this$0;
                    int i = baseListFragment.u0;
                    O3.notifyItemRangeChanged(i, (baseListFragment.v0 - i) + 1);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public static final class k implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13700a;

        public k(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13700a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13700a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13700a;
        }

        public final int hashCode() {
            return this.f13700a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13700a.invoke(obj);
        }
    }

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ BaseListFragment<Data, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(BaseListFragment<Data, TViewData> baseListFragment) {
            super(0);
            this.this$0 = baseListFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("setLiveDataObserver: return false cpu=");
            FragmentSystemBarController.a aVar = this.this$0;
            KProperty<Object>[] kPropertyArr = BaseListFragment.B0;
            aVar.getClass();
            sb.append(PerformanceLevelUtils.b());
            return sb.toString();
        }
    }

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $force;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(boolean z) {
            super(0);
            this.$force = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setLiveDataObserver: force=" + this.$force;
        }
    }

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function1<ListViewModel<Data, TViewData>.a, Unit> {
        final /* synthetic */ BaseListFragment<Data, TViewData> this$0;

        /* compiled from: BaseListFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ ListViewModel<Data, TViewData>.a $activeDataInfo;
            final /* synthetic */ int $lastTotalCount;
            final /* synthetic */ int $totalCount;
            final /* synthetic */ BaseListFragment<Data, TViewData> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, int i2, BaseListFragment<Data, TViewData> baseListFragment, ListViewModel<Data, TViewData>.a aVar) {
                super(0);
                this.$lastTotalCount = i;
                this.$totalCount = i2;
                this.this$0 = baseListFragment;
                this.$activeDataInfo = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "setLiveDataObserver.totalCount:" + this.$lastTotalCount + "->" + this.$totalCount + " first=" + this.this$0.w0 + ",cpu=" + PerformanceLevelUtils.b() + FileHighlighter.PARAMS_DIVIDER + this.$activeDataInfo.b;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(BaseListFragment<Data, TViewData> baseListFragment) {
            super(1);
            this.this$0 = baseListFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke((ListViewModel.a) ((ListViewModel.a) obj));
            return Unit.INSTANCE;
        }

        public final void invoke(ListViewModel<Data, TViewData>.a aVar) {
            int L = this.this$0.O3().L();
            ListViewModel<Data, TViewData> listViewModel = this.this$0.k0;
            boolean z = false;
            int totalSize = listViewModel != null ? listViewModel.getTotalSize() : 0;
            BaseListFragment<Data, TViewData> baseListFragment = this.this$0;
            kg8.c(baseListFragment.d0, 3, new a(L, totalSize, baseListFragment, aVar));
            BaseListFragment<Data, TViewData> baseListFragment2 = this.this$0;
            boolean z2 = baseListFragment2.w0;
            if (z2 || totalSize != 0 || L != 0) {
                if (totalSize == 0 || L != totalSize || z2) {
                    baseListFragment2.w0 = false;
                    baseListFragment2.x0 = true;
                    baseListFragment2.O3().T(totalSize);
                    z = mhc.e(aVar.b);
                    this.this$0.m4(totalSize);
                }
                BaseListAdapter O3 = this.this$0.O3();
                List<? extends TViewData> asList = ArraysKt.asList(aVar.f13734a);
                SectionDiffer<Data> sectionDiffer = aVar.b;
                O3.R(asList, mhc.e(sectionDiffer));
                if (z) {
                    this.this$0.O3().notifyDataSetChanged();
                } else if (sectionDiffer != 0) {
                    sectionDiffer.b(this.this$0.I3());
                }
                this.this$0.n4((uln[]) aVar.f13734a);
            }
        }
    }

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<Boolean> {
        final /* synthetic */ BaseListFragment<Data, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(BaseListFragment<Data, TViewData> baseListFragment) {
            super(0);
            this.this$0 = baseListFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Bundle arguments = this.this$0.getArguments();
            boolean z = false;
            if (arguments != null && arguments.getBoolean("hide_internal_toolbar")) {
                z = true;
            }
            return Boolean.valueOf(!z);
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 BaseListFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseListFragment\n*L\n1#1,73:1\n134#2,13:74\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class p extends ObservableProperty<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ BaseListFragment f13701a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(Boolean bool, BaseListFragment baseListFragment) {
            super(bool);
            this.f13701a = baseListFragment;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Boolean bool, Boolean bool2) {
            Intrinsics.checkNotNullParameter(kProperty, "property");
            boolean booleanValue = bool2.booleanValue();
            boolean booleanValue2 = bool.booleanValue();
            BaseListFragment baseListFragment = this.f13701a;
            if (baseListFragment.n0 && booleanValue2 != booleanValue) {
                String b = vm2.b("canShowSelectionMode: new: ", booleanValue);
                String str = baseListFragment.d0;
                kg8.e(str, b, null);
                if (baseListFragment.h0 != null) {
                    if (bi8.f2380a) {
                        kg8.e(str, "canShowSelectionMode trigger notifyDataSetChanged, thread:" + Thread.currentThread().getId() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + Thread.currentThread().getName(), null);
                    }
                    baseListFragment.O3().notifyDataSetChanged();
                }
            }
        }
    }

    /* compiled from: BaseListFragment.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<c> {
        final /* synthetic */ BaseListFragment<Data, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(BaseListFragment<Data, TViewData> baseListFragment) {
            super(0);
            this.this$0 = baseListFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final c invoke() {
            TemplateFragment templateFragment = this.this$0;
            KProperty<Object>[] kPropertyArr = BaseListFragment.B0;
            return new c(templateFragment.X1());
        }
    }

    public BaseListFragment() {
        Delegates delegates = Delegates.INSTANCE;
    }

    public static String x4(AlbumViewData albumViewData) {
        String str;
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Bundle supportedAbilities = albumViewData.getSupportedAbilities();
        boolean z = false;
        if (supportedAbilities != null) {
            z = supportedAbilities.getBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM, false);
        }
        Bundle supportedAbilities2 = albumViewData.getSupportedAbilities();
        String str2 = "";
        if (supportedAbilities2 != null) {
            str = supportedAbilities2.getString("bucketPath", str2);
        } else {
            str = null;
        }
        if (str != null) {
            str2 = str;
        }
        if (z) {
            return "user_created_album";
        }
        if (StringsKt.isBlank(str2) || StringsKt.startsWith(str2, oj5.e.c(), true)) {
            return "system_album";
        }
        return "non_system_app_album";
    }

    @Override // com.oplus.aiunit.vision.kma
    public void A0(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    public void B3() {
        RecyclerView.ItemDecoration itemDecoration;
        RecyclerView recyclerView = this.j0;
        Unit unit = null;
        if (recyclerView != null) {
            if (!(!recyclerView.isComputingLayout())) {
                recyclerView = null;
            }
            if (recyclerView != null) {
                if (K3() instanceof l99) {
                    jlb K3 = K3();
                    Intrinsics.checkNotNull(K3, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.baselist.bean.GridLayoutDetail");
                    itemDecoration = new GridItemGapDecoration((l99) K3);
                } else {
                    itemDecoration = new ItemGapDecoration(K3());
                }
                recyclerView.addItemDecoration(itemDecoration);
                unit = Unit.INSTANCE;
            }
        }
        if (unit == null) {
            kg8.H("BaseListFragment", 3, new d(this));
        }
    }

    public boolean C3(int i2, MotionEvent motionEvent) {
        return this instanceof SidePaneFragment;
    }

    public int D3() {
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != null) {
            return listViewModel.enterSelectionMode();
        }
        return -1;
    }

    public abstract TemplateFragment.b E3();

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public boolean F2() {
        return true;
    }

    public abstract List<dbb<TViewData>> F3();

    public final int G3() {
        if (Z3()) {
            return O3().L();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.kma
    public void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    public final boolean H3() {
        return this.e0.getValue(this, B0[0]).booleanValue();
    }

    public b<TViewData> I3() {
        return (b) this.m0.getValue();
    }

    public x8a<TViewData> J3() {
        return null;
    }

    public final jlb K3() {
        jlb jlb = this.i0;
        if (jlb != null) {
            return jlb;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layoutDetail");
        return null;
    }

    public BaseListAdapter<TViewData> L3() {
        if (!T3()) {
            return new BaseListAdapter<>(K3(), new gr1(this));
        }
        DraggableListAdapter draggableListAdapter = new DraggableListAdapter(K3(), new gr1(this), J3());
        draggableListAdapter.C = this;
        return draggableListAdapter;
    }

    public int M3() {
        return RangesKt.coerceAtLeast(O3().L() - 1, 0);
    }

    public boolean N3() {
        return this.l0;
    }

    @Override // com.oplus.aiunit.vision.t9e
    public void O(ju5 ju5, ju5 ju52) {
        Intrinsics.checkNotNullParameter(ju5, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(ju52, TypedValues.TransitionType.S_TO);
    }

    public final BaseListAdapter<TViewData> O3() {
        BaseListAdapter<TViewData> baseListAdapter = this.h0;
        if (baseListAdapter != null) {
            return baseListAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerAdapter");
        return null;
    }

    public abstract int P3();

    public abstract int Q3();

    public final boolean R3() {
        return ((Boolean) this.s0.getValue()).booleanValue();
    }

    public int S3(int i2, uln uln, int i3) {
        return 1;
    }

    public boolean T3() {
        return false;
    }

    public abstract jlb U3(Context context);

    public void V3(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.r0 = (AppBarLayout) view.findViewById(R$id.appbar_layout);
        if (R3()) {
            AppBarLayout appBarLayout = this.r0;
            if (appBarLayout != null) {
                appBarLayout.setVisibility(0);
            }
            yim.c(this, true, 1, this.j0, this.O, null, 76);
            this.T = E3();
            return;
        }
        AppBarLayout appBarLayout2 = this.r0;
        if (appBarLayout2 != null) {
            appBarLayout2.setVisibility(8);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public void W1(View view, Bundle bundle) {
        RecyclerView.LayoutManager layoutManager;
        xqk xqk;
        DraggableListAdapter draggableListAdapter;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.j0 = (RecyclerView) view.findViewById(P3());
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        jlb U3 = U3(requireContext);
        Intrinsics.checkNotNullParameter(U3, "<set-?>");
        this.i0 = U3;
        ListViewModel<Data, TViewData> e4 = e4();
        e4.setSpanCount(K3().c);
        l4(e4);
        this.k0 = e4;
        BaseListAdapter<TViewData> L3 = L3();
        Intrinsics.checkNotNullParameter(L3, "<set-?>");
        this.h0 = L3;
        BaseListAdapter<TViewData> O3 = O3();
        a aVar = new a(this);
        O3.getClass();
        Intrinsics.checkNotNullParameter(aVar, "firstItemDrawCallback");
        O3.p = aVar;
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.setMotionEventSplittingEnabled(false);
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            jlb K3 = K3();
            if (K3 instanceof l99) {
                layoutManager = new GalleryGridLayoutManager(recyclerView, (l99) K3);
            } else {
                layoutManager = new GalleryLinearLayoutManager(context);
            }
            recyclerView.setLayoutManager(layoutManager);
            B3();
            recyclerView.setAdapter(O3());
            BaseListItemAnimator baseListItemAnimator = new BaseListItemAnimator();
            baseListItemAnimator.b(new zq1(recyclerView, this));
            recyclerView.setItemAnimator(baseListItemAnimator);
            mqk mqk = null;
            if (T3() && this.t0 == null) {
                BaseListAdapter<TViewData> O32 = O3();
                if (O32 instanceof DraggableListAdapter) {
                    draggableListAdapter = (DraggableListAdapter) O32;
                } else {
                    draggableListAdapter = null;
                }
                if (draggableListAdapter != null) {
                    ItemDragHelper itemDragHelper = new ItemDragHelper(draggableListAdapter);
                    RecyclerView recyclerView2 = this.j0;
                    Intrinsics.checkNotNull(recyclerView2);
                    itemDragHelper.a(recyclerView2);
                    this.t0 = itemDragHelper;
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (Y3()) {
                RecyclerView recyclerView3 = this.j0;
                if (recyclerView3 != null) {
                    BaseListAdapter<TViewData> O33 = O3();
                    Intrinsics.checkNotNull(O33, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.baselist.view.ISlidingSelector");
                    xqk = new xqk(recyclerView3, O33, new ar1(this), new br1(recyclerView3, this), new cr1(this));
                } else {
                    xqk = null;
                }
                this.o0 = xqk;
                RecyclerView recyclerView4 = this.j0;
                if (recyclerView4 != null) {
                    BaseListAdapter<TViewData> O34 = O3();
                    Intrinsics.checkNotNull(O34, "null cannot be cast to non-null type com.oplus.gallery.standard_lib.baselist.view.ISlidingSelector");
                    mqk = new mqk(recyclerView4, O34, new dr1(recyclerView4), new er1(this));
                }
                this.p0 = mqk;
                recyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener(this) { // from class: com.oplus.gallery.business_lib.ui.fragment.BaseListFragment$initRecyclerView$1$3

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ BaseListFragment<MediaObject, uln> f13699a;

                    /* compiled from: BaseListFragment.kt */
                    /* loaded from: classes8.dex */
                    public static final class a extends Lambda implements Function0<String> {
                        final /* synthetic */ boolean $dragHelperHandled;
                        final /* synthetic */ MotionEvent $e;
                        final /* synthetic */ boolean $slidingSelectHandled;
                        final /* synthetic */ boolean $touchClickHandled;

                        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                        public a(MotionEvent motionEvent, boolean z, boolean z2, boolean z3) {
                            super(0);
                            this.$e = motionEvent;
                            this.$touchClickHandled = z;
                            this.$slidingSelectHandled = z2;
                            this.$dragHelperHandled = z3;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            return "onInterceptTouchEvent event:" + this.$e + " touchClickHandled:" + this.$touchClickHandled + " slidingSelectHandled:" + this.$slidingSelectHandled + " dragHelperHandled:" + this.$dragHelperHandled;
                        }
                    }

                    {
                        this.f13699a = r1;
                    }

                    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
                    /* JADX WARNING: Removed duplicated region for block: B:13:0x003b  */
                    /* JADX WARNING: Removed duplicated region for block: B:16:0x0040  */
                    /* JADX WARNING: Removed duplicated region for block: B:17:0x0045  */
                    /* JADX WARNING: Removed duplicated region for block: B:23:0x0050  */
                    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final boolean onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView r7, android.view.MotionEvent r8) {
                        /*
                            r6 = this;
                            java.lang.String r0 = "rv"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                            java.lang.String r0 = "e"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            com.oplus.gallery.business_lib.ui.fragment.BaseListFragment<com.oplus.gallery.business_lib.model.data.base.MediaObject, com.oplus.aiunit.vision.uln> r6 = r6.f13699a
                            com.oplus.aiunit.vision.mqk r0 = r6.p0
                            r1 = 1
                            r2 = 0
                            if (r0 == 0) goto L_0x0031
                            java.lang.String r3 = "event"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)
                            com.oplus.aiunit.vision.up r3 = new com.oplus.aiunit.vision.up
                            r3.<init>(r8)
                            java.lang.String r4 = "AbstractItemClickProcessor"
                            r5 = 2
                            com.oplus.aiunit.vision.kg8.i(r4, r3, r5)
                            boolean r3 = r0.b
                            if (r3 == 0) goto L_0x0031
                            android.view.GestureDetector r0 = r0.f
                            boolean r0 = r0.onTouchEvent(r8)
                            if (r0 == 0) goto L_0x0031
                            r0 = r1
                            goto L_0x0032
                        L_0x0031:
                            r0 = r2
                        L_0x0032:
                            com.oplus.aiunit.vision.xqk r3 = r6.o0
                            if (r3 == 0) goto L_0x003b
                            boolean r3 = r3.g(r8)
                            goto L_0x003c
                        L_0x003b:
                            r3 = r2
                        L_0x003c:
                            com.oplus.gallery.business_lib.drag.ItemDragHelper r6 = r6.t0
                            if (r6 == 0) goto L_0x0045
                            boolean r6 = r6.onInterceptTouchEvent(r7, r8)
                            goto L_0x0046
                        L_0x0045:
                            r6 = r2
                        L_0x0046:
                            if (r0 != 0) goto L_0x004e
                            if (r3 != 0) goto L_0x004e
                            if (r6 == 0) goto L_0x004d
                            goto L_0x004e
                        L_0x004d:
                            r1 = r2
                        L_0x004e:
                            if (r1 == 0) goto L_0x005b
                            com.oplus.gallery.business_lib.ui.fragment.BaseListFragment$initRecyclerView$1$3$a r7 = new com.oplus.gallery.business_lib.ui.fragment.BaseListFragment$initRecyclerView$1$3$a
                            r7.<init>(r8, r0, r3, r6)
                            java.lang.String r6 = "BaseListFragment"
                            r8 = 3
                            com.oplus.aiunit.vision.kg8.c(r6, r8, r7)
                        L_0x005b:
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseListFragment$initRecyclerView$1$3.onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                    public final void onTouchEvent(RecyclerView recyclerView5, MotionEvent motionEvent) {
                        Intrinsics.checkNotNullParameter(recyclerView5, "rv");
                        Intrinsics.checkNotNullParameter(motionEvent, "e");
                        BaseListFragment<MediaObject, uln> baseListFragment = this.f13699a;
                        xqk xqk2 = baseListFragment.o0;
                        if (xqk2 != null) {
                            xqk2.h(motionEvent);
                        }
                        ItemDragHelper itemDragHelper2 = baseListFragment.t0;
                        if (itemDragHelper2 != null) {
                            itemDragHelper2.onTouchEvent(recyclerView5, motionEvent);
                        }
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                    public final void onRequestDisallowInterceptTouchEvent(boolean z) {
                    }
                });
            } else {
                ItemDragHelper itemDragHelper2 = this.t0;
                if (itemDragHelper2 != null) {
                    recyclerView.addOnItemTouchListener(itemDragHelper2);
                }
            }
        }
        q4();
        O3().c = new f(this);
        O3().s = new g(this);
        O3().n = this;
        O3().x = this;
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != null) {
            listViewModel.registerOnSelectionListener(this);
        }
        V3(view);
        ListViewModel<Data, TViewData> listViewModel2 = this.k0;
        if (listViewModel2 != null) {
            listViewModel2.setVisibleRange(this.u0, this.v0);
        }
        s4();
    }

    public boolean W3() {
        return false;
    }

    public final boolean X3(int i2) {
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel == null || !listViewModel.isItemSelected(i2)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            zln.p(Q2, 0, 0, 0, T2(), 7);
        }
    }

    public boolean Y3() {
        return !(this instanceof SidePaneFragment);
    }

    public final boolean Z3() {
        if (this.h0 != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        StringBuilder sb = new StringBuilder("onAppUiStateChanged,windowWidth:");
        AppUiResponder.c<Integer> cVar = bVar.f14055a;
        sb.append(cVar);
        sb.append(" windowHeight:");
        sb.append(bVar.b);
        kg8.e(this.d0, sb.toString(), null);
        if (cVar.b() || bVar.g.b()) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            p4(requireContext);
            ListViewModel<Data, TViewData> listViewModel = this.k0;
            if (listViewModel != null && c4()) {
                l4(listViewModel);
                listViewModel.releaseViewDataAndRange();
            }
            BaseListAdapter<TViewData> O3 = O3();
            vei vei = O3.h;
            vei.f11210a = -1;
            vei.b = -1;
            O3.N();
        }
    }

    public final boolean a4() {
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel == null || !listViewModel.isSelectAll()) {
            return false;
        }
        return true;
    }

    public boolean b4() {
        return true;
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter.a
    public void c(int i2, int i3, int i4, boolean z) {
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != null) {
            listViewModel.onSlidingSelectRangeChanged(i2, i3, i4, z);
        }
    }

    public boolean c4() {
        return !(this instanceof SidePaneFragment);
    }

    public void d4(SelectLimitType selectLimitType) {
        Intrinsics.checkNotNullParameter(selectLimitType, "selectLimitType");
    }

    @Override // com.oplus.aiunit.vision.lma
    public void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        a.C0639a.a(sidePaneState, sidePaneState2);
    }

    public abstract ListViewModel<Data, TViewData> e4();

    @Override // com.oplus.aiunit.vision.rla
    public void exitSelectionMode() {
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != null) {
            listViewModel.exitSelectionMode();
        }
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter.a
    public void f() {
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != null) {
            listViewModel.onSlidingSelectEnd();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public boolean g3() {
        return hma.j(Z2());
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public n58 i() {
        return new a(true);
    }

    public void i4(int i2, List list) {
        kg8.e(this.d0, bic.a("onRecycleActionCallback, state: ", i2), null);
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != null) {
            boolean z = true;
            if (i2 != 1) {
                z = false;
            }
            listViewModel.setNeedSkipRefreshData(z);
        }
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter.a
    public final boolean j(int i2, boolean z) {
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel == null || !listViewModel.onSlidingSelectStart(i2, z)) {
            return false;
        }
        return true;
    }

    /* renamed from: j4 */
    public void onSelectionChange(fue fue, NotifyState notifyState) {
        Intrinsics.checkNotNullParameter(notifyState, "state");
        View view = getView();
        if (view != null) {
            view.post(new ll5(2, this, fue));
        }
    }

    public void l4(ListViewModel<Data, TViewData> listViewModel) {
        Intrinsics.checkNotNullParameter(listViewModel, "viewModel");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000e, code lost:
        if (r0.b == true) goto L_0x0012;
     */
    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.aiunit.vision.c6a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void m0() {
        /*
            r4 = this;
            boolean r0 = r4.f3()
            if (r0 == 0) goto L_0x0046
            com.oplus.aiunit.vision.xqk r0 = r4.o0
            r1 = 0
            if (r0 == 0) goto L_0x0011
            boolean r0 = r0.b
            r2 = 1
            if (r0 != r2) goto L_0x0011
            goto L_0x0012
        L_0x0011:
            r2 = r1
        L_0x0012:
            if (r2 == 0) goto L_0x0015
            return
        L_0x0015:
            int r0 = r4.M3()
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            androidx.recyclerview.widget.RecyclerView r4 = r4.j0
            if (r4 == 0) goto L_0x0049
            androidx.recyclerview.widget.RecyclerView$LayoutManager r2 = r4.getLayoutManager()
            if (r2 == 0) goto L_0x002f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            int r2 = com.oplus.aiunit.vision.qmi.b(r2)
            goto L_0x0030
        L_0x002f:
            r2 = r1
        L_0x0030:
            int r3 = r4.getChildCount()
            int r3 = r0 - r3
            int r2 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r3)
            r4.scrollToPosition(r2)
            com.oplus.aiunit.vision.yq1 r2 = new com.oplus.aiunit.vision.yq1
            r2.<init>(r0, r1, r4)
            r4.post(r2)
            goto L_0x0049
        L_0x0046:
            r4.onStatusBarClicked()
        L_0x0049:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseListFragment.m0():void");
    }

    public void n4(TViewData[] tviewdataArr) {
        Intrinsics.checkNotNullParameter(tviewdataArr, "viewDataArray");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void o3() {
        if (this.n0) {
            exitSelectionMode();
            g4();
            this.n0 = false;
        }
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel != null) {
            l4(listViewModel);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        ViewTreeObserver viewTreeObserver;
        if (this.h0 != null) {
            O3().x = null;
        }
        c cVar = (c) this.z0.getValue();
        View view = cVar.b;
        if (!(view == null || (viewTreeObserver = view.getViewTreeObserver()) == null)) {
            viewTreeObserver.removeOnDrawListener(cVar);
        }
        cVar.b = null;
        super.onDestroy();
        ItemDragHelper itemDragHelper = this.t0;
        if (itemDragHelper != null) {
            itemDragHelper.c(false);
        }
        this.t0 = null;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        boolean z = false;
        if (listViewModel != null && listViewModel.getTotalSize() == 0) {
            z = true;
        }
        if (z && N3()) {
            N2();
        }
        r4();
    }

    @Override // com.oplus.aiunit.vision.hbe
    public void onSelectItemChange(int i2, boolean z) {
        RecyclerView.ViewHolder viewHolder;
        BaseListViewHolder baseListViewHolder;
        bob<TViewData> bob;
        Object obj;
        Context context = getContext();
        String str = this.d0;
        if (context == null) {
            kg8.o(str, "onSelectionChange. Fragment " + this + " not attached to a context.", null);
            return;
        }
        int F = O3().F() + i2;
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            viewHolder = recyclerView.findViewHolderForAdapterPosition(F);
        } else {
            viewHolder = null;
        }
        if (viewHolder instanceof BaseListViewHolder) {
            baseListViewHolder = (BaseListViewHolder) viewHolder;
        } else {
            baseListViewHolder = null;
        }
        if (baseListViewHolder != null) {
            bob = baseListViewHolder.c;
        } else {
            bob = null;
        }
        if (bob != null) {
            bob.m(z, !O3().v);
        }
        if (viewHolder == null || bob == null) {
            kg8.o(str, "onSelectionChange. position=" + i2 + ", selected=" + z + ", viewHolder=" + viewHolder + ", viewData=" + bob + ", thread:" + Thread.currentThread().getId() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + Thread.currentThread().getName(), null);
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.i(Dispatchers.INSTANCE).plus(tfj.f10336a), null, new h(this, F, null), 2, null);
        } else {
            try {
                Result.Companion companion = Result.Companion;
                O3().onBindViewHolder((BaseListViewHolder) viewHolder, F);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r10 = Result.m102exceptionOrNullimpl(obj);
            if (r10 != null) {
                kg8.s("BaseListFragment", 5, null, new i(r10), 4);
            }
        }
        k4();
    }

    @Override // com.oplus.aiunit.vision.hbe
    public void onSelectItemsChange(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0008, code lost:
        if (r0.b == true) goto L_0x000c;
     */
    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.coui.appcompat.statusbar.COUIStatusBarResponseUtil.StatusBarClickListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onStatusBarClicked() {
        /*
            r3 = this;
            com.oplus.aiunit.vision.xqk r0 = r3.o0
            r1 = 0
            if (r0 == 0) goto L_0x000b
            boolean r0 = r0.b
            r2 = 1
            if (r0 != r2) goto L_0x000b
            goto L_0x000c
        L_0x000b:
            r2 = r1
        L_0x000c:
            if (r2 == 0) goto L_0x000f
            return
        L_0x000f:
            androidx.recyclerview.widget.RecyclerView r3 = r3.j0
            if (r3 == 0) goto L_0x0034
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r3.getLayoutManager()
            if (r0 == 0) goto L_0x0020
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = com.oplus.aiunit.vision.qmi.a(r0)
        L_0x0020:
            int r0 = r3.getChildCount()
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r1, r0)
            r3.scrollToPosition(r0)
            com.oplus.aiunit.vision.uo4 r0 = new com.oplus.aiunit.vision.uo4
            r1 = 2
            r0.<init>(r3, r1)
            r3.post(r0)
        L_0x0034:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseListFragment.onStatusBarClicked():void");
    }

    public void p4(Context context) {
        RecyclerView.LayoutManager layoutManager;
        GridLayoutManager gridLayoutManager;
        l99 l99;
        ItemDragHelper itemDragHelper;
        boolean z;
        l99 l992;
        float[] fArr;
        Intrinsics.checkNotNullParameter(context, "context");
        RecyclerView recyclerView = this.j0;
        Unit unit = null;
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
        if (gridLayoutManager != null) {
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            jlb U3 = U3(requireContext);
            K3().c = U3.c;
            K3().h = U3.h;
            jlb K3 = K3();
            if (K3 instanceof l99) {
                l99 = (l99) K3;
            } else {
                l99 = null;
            }
            if (l99 != null) {
                if (U3 instanceof l99) {
                    l992 = (l99) U3;
                } else {
                    l992 = null;
                }
                if (l992 != null) {
                    fArr = l992.i;
                } else {
                    fArr = null;
                }
                l99.i = fArr;
            }
            RecyclerView recyclerView2 = this.j0;
            if (recyclerView2 != null) {
                if (recyclerView2.getItemDecorationCount() <= 0 || recyclerView2.isComputingLayout()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    recyclerView2 = null;
                }
                if (recyclerView2 != null) {
                    for (int itemDecorationCount = recyclerView2.getItemDecorationCount() - 1; -1 < itemDecorationCount; itemDecorationCount--) {
                        recyclerView2.removeItemDecoration(recyclerView2.getItemDecorationAt(itemDecorationCount));
                    }
                    unit = Unit.INSTANCE;
                }
            }
            if (unit == null) {
                kg8.H(this.d0, 3, new hr1(this));
            }
            B3();
            if (T3() && this.n0 && (itemDragHelper = this.t0) != null) {
                Interpolator interpolator = ItemDragHelper.C;
                itemDragHelper.c(true);
                RecyclerView recyclerView3 = this.j0;
                Intrinsics.checkNotNull(recyclerView3);
                itemDragHelper.a(recyclerView3);
            }
            gridLayoutManager.setSpanCount(U3.c);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public boolean q2() {
        DraggableListAdapter draggableListAdapter;
        boolean z = true;
        if (!this.n0 || !isResumed()) {
            return true;
        }
        BaseListAdapter<TViewData> O3 = O3();
        if (O3 instanceof DraggableListAdapter) {
            draggableListAdapter = (DraggableListAdapter) O3;
        } else {
            draggableListAdapter = null;
        }
        if (draggableListAdapter == null || !draggableListAdapter.O) {
            z = false;
        }
        if (!z) {
            exitSelectionMode();
        }
        return false;
    }

    public void q4() {
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), Q3());
        }
    }

    @Override // com.oplus.aiunit.vision.rla
    public final boolean s() {
        return this.n0;
    }

    public void s4() {
        w4(false);
    }

    @VisibleForTesting(otherwise = 4)
    public boolean t4(int i2, boolean z) {
        ListViewModel<Data, TViewData> listViewModel = this.k0;
        if (listViewModel == null || !listViewModel.selectItem(i2, z)) {
            return false;
        }
        return true;
    }

    public final void u4(boolean z) {
        this.e0.setValue(this, B0[0], Boolean.valueOf(z));
    }

    public final void v4(int i2) {
        DraggableListAdapter draggableListAdapter;
        BaseListAdapter<TViewData> O3 = O3();
        if (O3 instanceof DraggableListAdapter) {
            draggableListAdapter = (DraggableListAdapter) O3;
        } else {
            draggableListAdapter = null;
        }
        if (draggableListAdapter != null) {
            draggableListAdapter.G = i2;
        }
    }

    public final void w4(boolean z) {
        LiveData<Boolean> forceRefreshDataSetLiveData;
        LiveData<Boolean> selectionMode;
        LiveData<SelectLimitType> selectLimitLiveData;
        LiveData<ListViewModel<Data, TViewData>.a> activeInfoLiveData;
        if (!this.y0) {
            String str = this.d0;
            if (z || !W3()) {
                kg8.c(str, 3, new m(z));
                this.y0 = true;
                ListViewModel<Data, TViewData> listViewModel = this.k0;
                if (!(listViewModel == null || (activeInfoLiveData = listViewModel.getActiveInfoLiveData()) == null)) {
                    activeInfoLiveData.observe(this, new k(new n(this)));
                }
                ListViewModel<Data, TViewData> listViewModel2 = this.k0;
                if (!(listViewModel2 == null || (selectLimitLiveData = listViewModel2.getSelectLimitLiveData()) == null)) {
                    selectLimitLiveData.observe(this, new k(new ir1(this)));
                }
                ListViewModel<Data, TViewData> listViewModel3 = this.k0;
                if (!(listViewModel3 == null || (selectionMode = listViewModel3.getSelectionMode()) == null)) {
                    selectionMode.observe(this, new k(new jr1(this)));
                }
                ListViewModel<Data, TViewData> listViewModel4 = this.k0;
                if (!(listViewModel4 == null || (forceRefreshDataSetLiveData = listViewModel4.getForceRefreshDataSetLiveData()) == null)) {
                    forceRefreshDataSetLiveData.observe(this, new k(new kr1(this)));
                }
                View view = getView();
                if (view != null) {
                    view.post(new x4i(this, 4));
                    return;
                }
                return;
            }
            kg8.H(str, 3, new l(this));
            View view2 = getView();
            if (view2 != null) {
                view2.postDelayed(new d41(this, 2), 290);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.kma
    public void y1(SidePaneState sidePaneState, float f2) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    public final void y4(int i2) {
        RecyclerView recyclerView = this.j0;
        if (recyclerView != null && recyclerView.getLayoutParams().height != i2) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i2;
                recyclerView.setLayoutParams(layoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public com.oplus.gallery.basebiz.sidepane.a K2() {
        return this;
    }

    @Override // com.oplus.aiunit.vision.t9e
    public final void c0() {
    }

    public void f4() {
    }

    public void g4() {
    }

    public void h4() {
    }

    public void k4() {
    }

    public void r4() {
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void g0(int i2) {
    }

    public void m4(int i2) {
    }

    public void o4(int i2) {
    }

    @Override // com.oplus.aiunit.vision.cbb
    public void o(int i2, int i3, View view, uln uln) {
    }
}
