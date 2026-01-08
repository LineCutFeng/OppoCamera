package com.oplus.gallery.business_lib.ui.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.bbm;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.bx1;
import com.oplus.aiunit.vision.c31;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.cph;
import com.oplus.aiunit.vision.cxc;
import com.oplus.aiunit.vision.d59;
import com.oplus.aiunit.vision.dv5;
import com.oplus.aiunit.vision.dvm;
import com.oplus.aiunit.vision.dx1;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e65;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.f5m;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fvk;
import com.oplus.aiunit.vision.fx1;
import com.oplus.aiunit.vision.gja;
import com.oplus.aiunit.vision.glg;
import com.oplus.aiunit.vision.gnb;
import com.oplus.aiunit.vision.gx1;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.hx1;
import com.oplus.aiunit.vision.jt1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.ku5;
import com.oplus.aiunit.vision.l7k;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.lhm;
import com.oplus.aiunit.vision.lx1;
import com.oplus.aiunit.vision.mrj;
import com.oplus.aiunit.vision.nol;
import com.oplus.aiunit.vision.ohm;
import com.oplus.aiunit.vision.ox1;
import com.oplus.aiunit.vision.phm;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.px1;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qu5;
import com.oplus.aiunit.vision.qx1;
import com.oplus.aiunit.vision.qz7;
import com.oplus.aiunit.vision.rcm;
import com.oplus.aiunit.vision.rhm;
import com.oplus.aiunit.vision.ria;
import com.oplus.aiunit.vision.rkb;
import com.oplus.aiunit.vision.rla;
import com.oplus.aiunit.vision.rx1;
import com.oplus.aiunit.vision.shm;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.thm;
import com.oplus.aiunit.vision.tlh;
import com.oplus.aiunit.vision.tqj;
import com.oplus.aiunit.vision.ufm;
import com.oplus.aiunit.vision.uhm;
import com.oplus.aiunit.vision.v9e;
import com.oplus.aiunit.vision.vm2;
import com.oplus.aiunit.vision.vnm;
import com.oplus.aiunit.vision.wj5;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.y9e;
import com.oplus.aiunit.vision.ybe;
import com.oplus.aiunit.vision.yhm;
import com.oplus.aiunit.vision.zhm;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zu5;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.addon.oshare.OShareServiceManager;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.basebiz.sidepane.a;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.basebiz.transition.widget.PhotoClipBoundTransitionView;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.business_lib.timeline.diff.ElementAdapter;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment;
import com.oplus.gallery.business_lib.util.FastScrollerMessageFormater;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import com.oplus.gallery.standard_lib.ui.toolbar.actionview.MenuButton;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: BaseTimeNodeFragment.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\nB\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/fragment/BaseTimeNodeFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "Lcom/oplus/aiunit/vision/y9e;", "Lcom/oplus/aiunit/vision/hbe;", "Lcom/oplus/aiunit/vision/fue;", "Lcom/oplus/aiunit/vision/v9e;", "Lcom/oplus/aiunit/vision/ria;", "Lcom/oplus/gallery/business_lib/timeline/view/TimelineView$e;", "Lcom/oplus/gallery/basebiz/sidepane/a;", "Lcom/oplus/aiunit/vision/rla;", "", "<init>", "()V", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseTimeNodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseTimeNodeFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseTimeNodeFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 CloseableExt.kt\ncom/oplus/gallery/foundation/util/ext/CloseableExtKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2057:1\n260#2:2058\n260#2:2059\n368#2:2071\n350#2:2072\n260#2,4:2076\n260#2,4:2080\n260#2:2084\n260#2:2085\n29#3:2060\n29#3:2073\n81#4:2061\n81#4:2074\n37#5,6:2062\n43#5,2:2069\n1#6:2068\n1#6:2075\n*S KotlinDebug\n*F\n+ 1 BaseTimeNodeFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseTimeNodeFragment\n*L\n672#1:2058\n922#1:2059\n1387#1:2071\n1387#1:2072\n1658#1:2076,4\n1669#1:2080,4\n1964#1:2084\n588#1:2085\n969#1:2060\n1465#1:2073\n969#1:2061\n1465#1:2074\n969#1:2062,6\n969#1:2069,2\n969#1:2068\n*E\n"})
/* loaded from: classes8.dex */
public abstract class BaseTimeNodeFragment extends TemplateFragment implements y9e, hbe<fue>, v9e, ria, TimelineView.e, com.oplus.gallery.basebiz.sidepane.a, rla {
    public static final /* synthetic */ int R0;
    public OneTouchShareController E0;
    public boolean H0;
    public View I0;
    public MenuItem J0;
    public MenuButton K0;
    public MenuItem L0;
    public boolean M0;
    public TimelineView g0;
    public BottomMenuHelper h0;
    public FastScrollerButtonView j0;
    public View l0;
    public PhotoClipBoundTransitionView m0;
    public f5m n0;
    public qlc o0;
    public float r0;
    public String s0;
    public Boolean t0;
    public boolean u0;
    public qu5 x0;
    public boolean y0;
    public final /* synthetic */ glg d0 = new glg();
    public final String e0 = "TIMELINE.".concat(getClass().getSimpleName());
    public final boolean f0 = true;
    public final Lazy i0 = LazyKt.lazy(new m(this));
    public final Lazy k0 = LazyKt.lazy(c.INSTANCE);
    public final i p0 = new i(this);
    public final Lazy q0 = LazyKt.lazy(new n(this));
    public final String v0 = String.valueOf(hashCode());
    public String w0 = "timeline_page";
    public final bx1 z0 = new bx1(this);
    public final boolean A0 = true;
    public final boolean B0 = true;
    public final boolean C0 = true;
    public final boolean D0 = true;
    public final Lazy F0 = LazyKt.lazy(new l(this));
    public final Lazy G0 = LazyKt.lazy(new b(this));
    public final boolean N0 = true;
    public final Lazy O0 = LazyKt.lazy(e.INSTANCE);
    public final Lazy P0 = LazyKt.lazy(new r(this));
    public final d Q0 = new d(this);

    /* compiled from: BaseTimeNodeFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment$doViewCreated$1", f = "BaseTimeNodeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseTimeNodeFragment baseTimeNodeFragment, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = baseTimeNodeFragment;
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
                this.this$0.t0 = Boxing.boxBoolean(d59.a());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<a> {
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* compiled from: BaseTimeNodeFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a implements ElementAdapter.b {

            /* renamed from: a */
            public final /* synthetic */ BaseTimeNodeFragment f13703a;

            public a(BaseTimeNodeFragment baseTimeNodeFragment) {
                this.f13703a = baseTimeNodeFragment;
            }

            @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter.b
            public final void onFinish() {
                this.f13703a.Q3().setNeedSkipRefreshData(false);
            }

            @Override // com.oplus.gallery.business_lib.timeline.diff.ElementAdapter.b
            public final void onStart() {
                BaseTimeNodeFragment baseTimeNodeFragment = this.f13703a;
                baseTimeNodeFragment.Q3().setNeedSkipRefreshData(baseTimeNodeFragment.P3().n.d.r());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseTimeNodeFragment baseTimeNodeFragment) {
            super(0);
            this.this$0 = baseTimeNodeFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<FastScrollerMessageFormater> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final FastScrollerMessageFormater invoke() {
            return new FastScrollerMessageFormater();
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function2<Context, List<? extends Integer>, ArrayList<Rect>> {
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(BaseTimeNodeFragment baseTimeNodeFragment) {
            super(2);
            this.this$0 = baseTimeNodeFragment;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ ArrayList<Rect> invoke(Context context, List<? extends Integer> list) {
            return invoke(context, (List<Integer>) list);
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x002f  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.ArrayList<android.graphics.Rect> invoke(android.content.Context r10, java.util.List<java.lang.Integer> r11) {
            /*
                r9 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                java.lang.String r0 = "indexList"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                boolean r10 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.e(r10)
                r1 = 1
                r2 = 0
                if (r10 != 0) goto L_0x0027
                com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment r10 = r9.this$0
                int r3 = com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment.R0
                com.oplus.aiunit.vision.fma r10 = r10.Z2()
                boolean r10 = com.oplus.aiunit.vision.hma.i(r10)
                if (r10 == 0) goto L_0x0027
                r10 = r1
                goto L_0x0028
            L_0x0027:
                r10 = r2
            L_0x0028:
                int r3 = r11.size()
                r4 = r2
            L_0x002d:
                if (r4 >= r3) goto L_0x00c8
                android.graphics.Rect r5 = new android.graphics.Rect
                r5.<init>()
                com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment r6 = r9.this$0
                com.oplus.gallery.business_lib.timeline.view.TimelineView r6 = r6.P3()
                com.oplus.aiunit.vision.cph r6 = r6.n
                com.oplus.aiunit.vision.jt1<?> r6 = r6.d
                com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r6 = r6.i()
                java.lang.Object r7 = r11.get(r4)
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                r6.P(r1, r7, r5)
                if (r10 == 0) goto L_0x0067
                com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment r6 = r9.this$0
                int r7 = r5.width()
                int r8 = r5.left
                com.oplus.aiunit.vision.fma r6 = r6.Z2()
                int r6 = com.oplus.aiunit.vision.hma.f(r6)
                int r6 = r6 + r8
                r5.left = r6
                int r6 = r6 + r7
                r5.right = r6
            L_0x0067:
                com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment r6 = r9.this$0
                com.oplus.gallery.business_lib.timeline.view.TimelineView r6 = r6.P3()
                int r6 = r6.getScrollY()
                if (r6 == 0) goto L_0x00a0
                com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment r7 = r9.this$0
                boolean r7 = r7.f3()
                if (r7 == 0) goto L_0x008e
                int r7 = r5.top
                int r8 = java.lang.Math.abs(r6)
                int r7 = r7 - r8
                r5.top = r7
                int r7 = r5.bottom
                int r6 = java.lang.Math.abs(r6)
                int r7 = r7 - r6
                r5.bottom = r7
                goto L_0x00a0
            L_0x008e:
                int r7 = r5.top
                int r8 = java.lang.Math.abs(r6)
                int r8 = r8 + r7
                r5.top = r8
                int r7 = r5.bottom
                int r6 = java.lang.Math.abs(r6)
                int r6 = r6 + r7
                r5.bottom = r6
            L_0x00a0:
                com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment r6 = r9.this$0
                com.oplus.aiunit.vision.qu5 r6 = r6.x0
                if (r6 == 0) goto L_0x00c1
                android.view.ViewGroup r6 = r6.f
                if (r6 == 0) goto L_0x00c1
                android.graphics.Rect r7 = new android.graphics.Rect
                r7.<init>()
                r6.getGlobalVisibleRect(r7)
                int r6 = r5.bottom
                int r8 = r7.top
                if (r6 < r8) goto L_0x00be
                int r6 = r5.top
                int r7 = r7.bottom
                if (r6 <= r7) goto L_0x00c1
            L_0x00be:
                r5.set(r2, r2, r2, r2)
            L_0x00c1:
                r0.add(r5)
                int r4 = r4 + 1
                goto L_0x002d
            L_0x00c8:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment.d.invoke(android.content.Context, java.util.List):java.util.ArrayList");
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Handler> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(BaseTimeNodeFragment baseTimeNodeFragment) {
            super(1);
            this.this$0 = baseTimeNodeFragment;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            BaseTimeNodeFragment baseTimeNodeFragment = this.this$0;
            if (baseTimeNodeFragment.h0 != null) {
                baseTimeNodeFragment.H3().k0();
            }
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<Set<? extends fue>, Unit> {
        final /* synthetic */ MenuItem $menuItem;
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* compiled from: BaseTimeNodeFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<Bundle, Unit> {
            final /* synthetic */ MenuItem $menuItem;
            final /* synthetic */ BaseTimeNodeFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(MenuItem menuItem, BaseTimeNodeFragment baseTimeNodeFragment) {
                super(1);
                this.$menuItem = menuItem;
                this.this$0 = baseTimeNodeFragment;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                invoke(bundle);
                return Unit.INSTANCE;
            }

            public final void invoke(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                int i = bundle.getInt("key_image_count", 0);
                int i2 = bundle.getInt("key_video_count", 0);
                int i3 = bundle.getInt("key_olive_image_count", 0);
                List integerArrayList = bundle.getIntegerArrayList("key_olive_image_duration");
                if (integerArrayList == null) {
                    integerArrayList = CollectionsKt.emptyList();
                }
                this.this$0.f4(integerArrayList, this.$menuItem.getItemId(), i, i2, i3);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(BaseTimeNodeFragment baseTimeNodeFragment, MenuItem menuItem) {
            super(1);
            this.this$0 = baseTimeNodeFragment;
            this.$menuItem = menuItem;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
            invoke((Set<fue>) set);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<fue> set) {
            Intrinsics.checkNotNullParameter(set, "it");
            BaseTimeNodeFragment baseTimeNodeFragment = this.this$0;
            a aVar = new a(this.$menuItem, baseTimeNodeFragment);
            baseTimeNodeFragment.getClass();
            Intrinsics.checkNotNullParameter(aVar, "getSpecifiedCount");
            baseTimeNodeFragment.Q3().getSelectedItemSpecifiedInfo(CollectionsKt.listOf((Object[]) new String[]{"key_image_count", "key_video_count", "key_olive_image_count", "key_olive_image_duration"}), aVar);
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment$onDragStart$2$1", f = "BaseTimeNodeFragment.kt", i = {}, l = {1695}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBaseTimeNodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseTimeNodeFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseTimeNodeFragment$onDragStart$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2057:1\n1549#2:2058\n1620#2,3:2059\n*S KotlinDebug\n*F\n+ 1 BaseTimeNodeFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseTimeNodeFragment$onDragStart$2$1\n*L\n1692#1:2058\n1692#1:2059,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ float $dragStartX;
        final /* synthetic */ float $dragStartY;
        final /* synthetic */ qu5 $this_apply;
        int label;
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* compiled from: BaseTimeNodeFragment.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment$onDragStart$2$1$1", f = "BaseTimeNodeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ float $dragStartX;
            final /* synthetic */ float $dragStartY;
            final /* synthetic */ List<Pair<Integer, Pair<String, Bitmap>>> $selectAllBitmapList;
            final /* synthetic */ qu5 $this_apply;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(qu5 qu5, List<Pair<Integer, Pair<String, Bitmap>>> list, float f, float f2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$this_apply = qu5;
                this.$selectAllBitmapList = list;
                this.$dragStartX = f;
                this.$dragStartY = f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$this_apply, this.$selectAllBitmapList, this.$dragStartX, this.$dragStartY, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    qu5 qu5 = this.$this_apply;
                    List<Pair<Integer, Pair<String, Bitmap>>> list = this.$selectAllBitmapList;
                    qu5.getClass();
                    Intrinsics.checkNotNullParameter(list, "dragAllSourceList");
                    qu5.k = list;
                    this.$this_apply.e(this.$dragStartX, this.$dragStartY);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(BaseTimeNodeFragment baseTimeNodeFragment, qu5 qu5, float f, float f2, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = baseTimeNodeFragment;
            this.$this_apply = qu5;
            this.$dragStartX = f;
            this.$dragStartY = f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, this.$this_apply, this.$dragStartX, this.$dragStartY, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<Pair<String, Bitmap>> Z = this.this$0.Q3().Z(this.$this_apply.b.b);
                BaseTimeNodeFragment baseTimeNodeFragment = this.this$0;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(Z, 10));
                Iterator it = ((ArrayList) Z).iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    arrayList.add(new Pair(Boxing.boxInt(baseTimeNodeFragment.Q3().M(baseTimeNodeFragment.P3().n.d.i.f4628a, (String) pair.getFirst())), pair));
                }
                MainCoroutineDispatcher i2 = tfj.i(Dispatchers.INSTANCE);
                a aVar = new a(this.$this_apply, arrayList, this.$dragStartX, this.$dragStartY, null);
                this.label = 1;
                if (BuildersKt.withContext(i2, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<Rect> {
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(BaseTimeNodeFragment baseTimeNodeFragment) {
            super(0);
            this.this$0 = baseTimeNodeFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Rect invoke() {
            FragmentActivity activity;
            Rect rect = new Rect();
            BaseTimeNodeFragment baseTimeNodeFragment = this.this$0;
            f5m f5m = baseTimeNodeFragment.n0;
            if (!(f5m == null || (activity = baseTimeNodeFragment.getActivity()) == null)) {
                Intrinsics.checkNotNull(activity);
                qlc qlc = baseTimeNodeFragment.o0;
                if (qlc != null) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(f5m, "thumbnail");
                    Intrinsics.checkNotNullParameter(qlc, "mediaItem");
                    baseTimeNodeFragment.d0.getClass();
                    rect.set(glg.c(activity, f5m, qlc));
                }
            }
            return rect;
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment$onItemLongClick$2", f = "BaseTimeNodeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionEvent $downEvent;
        final /* synthetic */ int $index;
        int label;
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* compiled from: BaseTimeNodeFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<List<? extends fue>, Unit> {
            final /* synthetic */ MotionEvent $downEvent;
            final /* synthetic */ ku5 $dragData;
            final /* synthetic */ BaseTimeNodeFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseTimeNodeFragment baseTimeNodeFragment, ku5 ku5, MotionEvent motionEvent) {
                super(1);
                this.this$0 = baseTimeNodeFragment;
                this.$dragData = ku5;
                this.$downEvent = motionEvent;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list) {
                invoke((List<fue>) list);
                return Unit.INSTANCE;
            }

            public final void invoke(List<fue> list) {
                int i;
                boolean i2;
                FragmentActivity activity;
                Window window;
                FragmentActivity activity2;
                int i3;
                BaseLayouter i4;
                Intrinsics.checkNotNullParameter(list, "it");
                Context context = this.this$0.getContext();
                if (context != null) {
                    BaseTimeNodeFragment baseTimeNodeFragment = this.this$0;
                    ku5 ku5 = this.$dragData;
                    MotionEvent motionEvent = this.$downEvent;
                    if (baseTimeNodeFragment.i2() || baseTimeNodeFragment.k().i.f14056a.booleanValue()) {
                        i3 = zu5.c(context);
                    } else {
                        TimelineView P3 = baseTimeNodeFragment.P3();
                        String L = baseTimeNodeFragment.Q3().L();
                        P3.getClass();
                        Intrinsics.checkNotNullParameter(L, "type");
                        jt1<?> f = P3.n.f(L);
                        if (f == null || (i4 = f.i()) == null) {
                            i = 0;
                            dv5.f3434a = false;
                            i2 = baseTimeNodeFragment.i2();
                            List<String> list2 = zu5.f13140a;
                            if ((!i2) && (activity2 = baseTimeNodeFragment.getActivity()) != null) {
                                Intrinsics.checkNotNull(activity2);
                                qu5 qu5 = new qu5(activity2, ku5, i, baseTimeNodeFragment.Q0);
                                baseTimeNodeFragment.x0 = qu5;
                                qu5.e = true;
                            }
                            activity = baseTimeNodeFragment.getActivity();
                            if (activity != null && (window = activity.getWindow()) != null) {
                                Intrinsics.checkNotNull(window);
                                dv5.a(window, baseTimeNodeFragment.i2(), ku5, i, motionEvent, baseTimeNodeFragment);
                                return;
                            }
                        }
                        i3 = i4.H;
                    }
                    i = i3;
                    dv5.f3434a = false;
                    i2 = baseTimeNodeFragment.i2();
                    List<String> list2 = zu5.f13140a;
                    if (!i2) {
                        Intrinsics.checkNotNull(activity2);
                        qu5 qu5 = new qu5(activity2, ku5, i, baseTimeNodeFragment.Q0);
                        baseTimeNodeFragment.x0 = qu5;
                        qu5.e = true;
                    }
                    activity = baseTimeNodeFragment.getActivity();
                    if (activity != null) {
                    }
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(BaseTimeNodeFragment baseTimeNodeFragment, int i, MotionEvent motionEvent, Continuation<? super j> continuation) {
            super(2, continuation);
            this.this$0 = baseTimeNodeFragment;
            this.$index = i;
            this.$downEvent = motionEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.this$0, this.$index, this.$downEvent, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ku5 ku5 = new ku5();
                BaseTimeNodeFragment baseTimeNodeFragment = this.this$0;
                int i = this.$index;
                List<fue> list = CollectionsKt.toList(baseTimeNodeFragment.Q3().getSelectedItems());
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                ku5.f6473a = list;
                ArrayList c0 = baseTimeNodeFragment.Q3().c0(i);
                Intrinsics.checkNotNullParameter(c0, "<set-?>");
                ku5.b = c0;
                List<String> list2 = zu5.f13140a;
                FragmentActivity activity = this.this$0.getActivity();
                Lifecycle lifecycle = this.this$0.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                zu5.b(activity, lifecycle, ku5.f6473a, new a(this.this$0, ku5, this.$downEvent));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class k implements Observer, FunctionAdapter {

        /* renamed from: a */
        public final /* synthetic */ Function1 f13704a;

        public k(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13704a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13704a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13704a;
        }

        public final int hashCode() {
            return this.f13704a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13704a.invoke(obj);
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<nol> {
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* compiled from: BaseTimeNodeFragment.kt */
        @SourceDebugExtension({"SMAP\nBaseTimeNodeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseTimeNodeFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/BaseTimeNodeFragment$synergyTouchInterceptor$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2057:1\n1#2:2058\n*E\n"})
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function2<Float, Float, Set<? extends fue>> {
            final /* synthetic */ BaseTimeNodeFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseTimeNodeFragment baseTimeNodeFragment) {
                super(2);
                this.this$0 = baseTimeNodeFragment;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Set<? extends fue> invoke(Float f, Float f2) {
                return invoke(f.floatValue(), f2.floatValue());
            }

            public final Set<fue> invoke(float f, float f2) {
                int o = this.this$0.P3().o((int) f, (int) f2);
                fue S = this.this$0.Q3().S(o);
                boolean w = this.this$0.P3().w();
                String str = this.this$0.e0;
                kg8.e(str, "synergyTouch. pos:" + o + ",selectionMode=" + w + ",path=" + S, null);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (w) {
                    boolean unused = this.this$0.Q3().selectItem(o, true);
                    linkedHashSet.addAll(this.this$0.Q3().getSelectedItems());
                } else if (S != null) {
                    linkedHashSet.add(S);
                }
                return linkedHashSet;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(BaseTimeNodeFragment baseTimeNodeFragment) {
            super(0);
            this.this$0 = baseTimeNodeFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final nol invoke() {
            return new nol(new a(this.this$0));
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<TimelineViewModel> {
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(BaseTimeNodeFragment baseTimeNodeFragment) {
            super(0);
            this.this$0 = baseTimeNodeFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TimelineViewModel invoke() {
            return this.this$0.i4();
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<PhotoPageTransitionManager> {
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(BaseTimeNodeFragment baseTimeNodeFragment) {
            super(0);
            this.this$0 = baseTimeNodeFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PhotoPageTransitionManager invoke() {
            PhotoClipBoundTransitionView photoClipBoundTransitionView;
            BaseTimeNodeFragment baseTimeNodeFragment = this.this$0;
            View view = baseTimeNodeFragment.l0;
            if (view == null || (photoClipBoundTransitionView = baseTimeNodeFragment.m0) == null || !dvm.a()) {
                return null;
            }
            BaseTimeNodeFragment baseTimeNodeFragment2 = this.this$0;
            i iVar = baseTimeNodeFragment2.p0;
            Intrinsics.checkNotNullParameter(baseTimeNodeFragment2, "pageInstance");
            Intrinsics.checkNotNullParameter(photoClipBoundTransitionView, "preTransition");
            Intrinsics.checkNotNullParameter(view, TtmlNode.RUBY_CONTAINER);
            Intrinsics.checkNotNullParameter(iVar, "transitionRegion");
            baseTimeNodeFragment2.d0.getClass();
            return glg.a(baseTimeNodeFragment2, photoClipBoundTransitionView, view, iVar);
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ int $cnt;
        final /* synthetic */ tqj<fue> $pathSet;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(int i, tqj<fue> tqj) {
            super(0);
            this.$cnt = i;
            this.$pathSet = tqj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "BaseTimeNodeFragment updateBottomBar cnt:" + this.$cnt + ' ' + this.$pathSet.b.size() + ' ' + this.$pathSet.c();
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<Unit> {
        final /* synthetic */ int $cnt;
        final /* synthetic */ tqj<fue> $pathSet;
        final /* synthetic */ BottomNavigationView $this_apply;
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* compiled from: BaseTimeNodeFragment.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<mrj<fue>, Unit> {
            final /* synthetic */ BottomNavigationView $this_apply;
            final /* synthetic */ BaseTimeNodeFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(BaseTimeNodeFragment baseTimeNodeFragment, BottomNavigationView bottomNavigationView) {
                super(1);
                this.this$0 = baseTimeNodeFragment;
                this.$this_apply = bottomNavigationView;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(mrj<fue> mrj) {
                invoke(mrj);
                return Unit.INSTANCE;
            }

            public final void invoke(mrj<fue> mrj) {
                Intrinsics.checkNotNullParameter(mrj, MapController.ITEM_LAYER_TAG);
                BottomMenuHelper H3 = this.this$0.H3();
                LinkedHashSet<fue> linkedHashSet = mrj.f7304a;
                BottomNavigationView bottomNavigationView = this.$this_apply;
                H3.getClass();
                BottomMenuHelper.i0(linkedHashSet, bottomNavigationView);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(BaseTimeNodeFragment baseTimeNodeFragment, int i, BottomNavigationView bottomNavigationView, tqj<fue> tqj) {
            super(0);
            this.this$0 = baseTimeNodeFragment;
            this.$cnt = i;
            this.$this_apply = bottomNavigationView;
            this.$pathSet = tqj;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BottomMenuHelper H3 = this.this$0.H3();
            int i = this.$cnt;
            BottomNavigationView bottomNavigationView = this.$this_apply;
            H3.getClass();
            BottomMenuHelper.j0(i, null, bottomNavigationView);
            this.$pathSet.b(new a(this.this$0, this.$this_apply));
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Pair<Integer, Integer>> $pair;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(Ref.ObjectRef<Pair<Integer, Integer>> objectRef) {
            super(0);
            this.$pair = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateFastScrollerMessage] getTimeNode of index " + this.$pair.element.getFirst().intValue() + " is null , return";
        }
    }

    /* compiled from: BaseTimeNodeFragment.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<Runnable> {
        final /* synthetic */ BaseTimeNodeFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(BaseTimeNodeFragment baseTimeNodeFragment) {
            super(0);
            this.this$0 = baseTimeNodeFragment;
        }

        public static final void invoke$lambda$0(BaseTimeNodeFragment baseTimeNodeFragment) {
            LifecycleCoroutineScope lifecycleCoroutineScope;
            Intrinsics.checkNotNullParameter(baseTimeNodeFragment, "this$0");
            if (baseTimeNodeFragment.getContext() == null) {
                kg8.l(baseTimeNodeFragment.e0, 3, "onSelectionChange. Fragment " + baseTimeNodeFragment + " not attached to a context.", null);
                return;
            }
            int selectedItemCount = baseTimeNodeFragment.Q3().getSelectedItemCount();
            tqj<fue> A4 = baseTimeNodeFragment.A4(selectedItemCount);
            sum.a("[onSelectItemChange] count = ", selectedItemCount, baseTimeNodeFragment.e0, null);
            OneTouchShareController oneTouchShareController = baseTimeNodeFragment.E0;
            if (oneTouchShareController != null) {
                Intrinsics.checkNotNullParameter(A4, "pathSet");
                kg8.b("OneTouchShareController", 3, "[setOrUpdateSharePaths] pathSet item size = " + A4.c() + " , isNfcContracting = " + oneTouchShareController.m);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                A4.b(new ybe(linkedHashSet));
                oneTouchShareController.l = linkedHashSet;
                synchronized (oneTouchShareController) {
                    if (!oneTouchShareController.m) {
                        Unit unit = Unit.INSTANCE;
                        Lazy lazy = l7k.f6653a;
                        if (l7k.d(A4.c(), l7k.c())) {
                            int c = A4.c();
                            LifecycleOwner lifecycleOwner = oneTouchShareController.f13595a;
                            if (lifecycleOwner != null) {
                                lifecycleCoroutineScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner);
                            } else {
                                lifecycleCoroutineScope = null;
                            }
                            if (lifecycleCoroutineScope != null) {
                                Job unused = BuildersKt__Builders_commonKt.launch$default(lifecycleCoroutineScope, tfj.h(Dispatchers.INSTANCE), null, new com.oplus.gallery.business_lib.onetouchshare.a(oneTouchShareController, c, null), 2, null);
                                return;
                            }
                            return;
                        }
                        oneTouchShareController.j(linkedHashSet);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final Runnable invoke() {
            return new c31(this.this$0, 3);
        }
    }

    public static void B3(FastScrollerButtonView fastScrollerButtonView, BaseTimeNodeFragment baseTimeNodeFragment, MotionEvent motionEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(fastScrollerButtonView, "$it");
        Intrinsics.checkNotNullParameter(baseTimeNodeFragment, "this$0");
        int action = motionEvent.getAction();
        boolean z2 = false;
        if (action == 0) {
            fastScrollerButtonView.getParent().requestDisallowInterceptTouchEvent(true);
            TimelineView.l lVar = baseTimeNodeFragment.P3().h;
            TimelineView timelineView = TimelineView.this;
            timelineView.h.f13668a = false;
            timelineView.removeCallbacks(lVar);
            timelineView.getOverScroller().abortAnimation();
            baseTimeNodeFragment.r0 = motionEvent.getRawY();
            baseTimeNodeFragment.m4();
        } else if (action == 1) {
            fastScrollerButtonView.getParent().requestDisallowInterceptTouchEvent(false);
            baseTimeNodeFragment.o4();
        } else if (action == 2) {
            float rawY = motionEvent.getRawY() - baseTimeNodeFragment.r0;
            baseTimeNodeFragment.r0 = motionEvent.getRawY();
            float F3 = (float) baseTimeNodeFragment.F3();
            baseTimeNodeFragment.P3().scrollBy(0, (int) ((rawY * ((float) baseTimeNodeFragment.P3().F())) / F3));
            if (fastScrollerButtonView.getTranslationY() == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            if (fastScrollerButtonView.getTranslationY() >= F3) {
                z2 = true;
            }
            baseTimeNodeFragment.n4(z, z2);
        }
    }

    public static void C3(FastScrollerButtonView fastScrollerButtonView, BaseTimeNodeFragment baseTimeNodeFragment) {
        boolean z;
        Intrinsics.checkNotNullParameter(fastScrollerButtonView, "$it");
        Intrinsics.checkNotNullParameter(baseTimeNodeFragment, "this$0");
        boolean z2 = true;
        if (fastScrollerButtonView.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int F3 = baseTimeNodeFragment.F3();
            float F = (float) baseTimeNodeFragment.P3().F();
            if (F != 0.0f) {
                z2 = false;
            }
            if (!z2) {
                fastScrollerButtonView.setTranslationY(((float) F3) * (((float) baseTimeNodeFragment.P3().G()) / F));
            }
        }
    }

    private final void E3() {
        boolean O3 = O3();
        String str = this.e0;
        if (!O3 || !bq4.e("feature_is_support_one_touch_share", false, 6)) {
            kg8.K(str, "[enableOneTouchShare] Failed : OneTouchShare is not supported!", null);
            return;
        }
        if (this.E0 == null) {
            OneTouchShareController oneTouchShareController = new OneTouchShareController(getActivity(), this, c2(), (OShareServiceManager) null, 24);
            this.E0 = oneTouchShareController;
            oneTouchShareController.d();
        }
        kg8.e(str, "[enableOneTouchShare] registerShareEvent : selectedItems = " + Q3().getSelectedItems() + ' ', null);
        OneTouchShareController oneTouchShareController2 = this.E0;
        if (oneTouchShareController2 != null) {
            oneTouchShareController2.j(Q3().getSelectedItems());
        }
    }

    private final int F3() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        FastScrollerButtonView fastScrollerButtonView = this.j0;
        int i3 = 0;
        if (fastScrollerButtonView == null) {
            return 0;
        }
        int height = P3().getHeight();
        ViewGroup.LayoutParams layoutParams = fastScrollerButtonView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            i2 = marginLayoutParams.bottomMargin;
        } else {
            i2 = 0;
        }
        int i4 = height - i2;
        ViewGroup.LayoutParams layoutParams2 = fastScrollerButtonView.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        }
        if (marginLayoutParams2 != null) {
            i3 = marginLayoutParams2.topMargin;
        }
        return (i4 - i3) - fastScrollerButtonView.getHeight();
    }

    public static /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a L3(BaseTimeNodeFragment baseTimeNodeFragment, String str, int i2) {
        Bundle bundle;
        if ((i2 & 1) != 0) {
            str = "/Local/TimelineAlbum";
        }
        if ((i2 & 2) != 0) {
            bundle = new Bundle();
        } else {
            bundle = null;
        }
        return baseTimeNodeFragment.K3(bundle, str);
    }

    public static /* synthetic */ boolean X3(BaseTimeNodeFragment baseTimeNodeFragment) {
        return baseTimeNodeFragment.W3(baseTimeNodeFragment.P3().l());
    }

    @Override // com.oplus.aiunit.vision.ria
    public final int A(fue fue) {
        return -1;
    }

    @Override // com.oplus.aiunit.vision.kma
    public void A0(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    public final tqj<fue> A4(int i2) {
        if (i2 < 0) {
            i2 = Q3().getSelectedItemCount();
        }
        tqj<fue> x = Q3().getSelectionModel().x();
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            qi8.c(new o(i2, x), new p(this, i2, Q2, x));
        }
        return x;
    }

    @Override // com.oplus.aiunit.vision.ria
    public final void B1(int i2) {
        int D3 = D3(i2);
        kg8.e(this.e0, cfi.a("onPullDownStart. index=", i2, ", timelineIndex=", D3), null);
        P3().setPlaceHolder(new TimelineView.k(D3, false));
        P3().n.d.M();
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [T, kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r1v12, types: [T, kotlin.Pair] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B4() {
        /*
        // Method dump skipped, instructions count: 236
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment.B4():void");
    }

    @Override // com.oplus.aiunit.vision.v9e
    public final void C0(boolean z) {
        boolean z2;
        boolean z3;
        Window window;
        qu5 qu5;
        if (!isDetached()) {
            FragmentActivity activity = getActivity();
            if (activity == null || activity.isDestroyed()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                FragmentActivity activity2 = getActivity();
                if (activity2 == null || activity2.isFinishing()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    kg8.e(this.e0, vm2.b("onDragEnd. ", z), null);
                    FragmentActivity activity3 = getActivity();
                    if (activity3 != null) {
                        window = activity3.getWindow();
                    } else {
                        window = null;
                    }
                    if (window != null) {
                        window.getDecorView().getRootView().setOnDragListener(null);
                    }
                    if (!this.y0 && !z) {
                        kim.g(R$string.drag_currentpage_not_support);
                    }
                    dv5.f3434a = true;
                    boolean i2 = i2();
                    List<String> list = zu5.f13140a;
                    if ((!i2) && (qu5 = this.x0) != null) {
                        qu5.e = false;
                    }
                    Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new rx1(new WeakReference(Q3()), z, null), 3, null);
                    return;
                }
            }
        }
        kg8.K("BaseTimeNodeFragment", "onDragEnd fragment isDetached", null);
    }

    public void C4(int i2) {
        if (!Intrinsics.areEqual(Q3().D.getValue(), Boolean.TRUE)) {
            kg8.K("BaseTimeNodeFragment", "updateToolbarSelectedTitle return isSelectionMode.vale:" + Q3().D.getValue(), null);
            return;
        }
        TemplateFragment.a aVar = this.T;
        if (aVar != null) {
            aVar.setTitle(R3(Integer.valueOf(i2)));
        }
    }

    public final int D3(int i2) {
        jt1<?> jt1 = P3().n.d;
        if (jt1.k()) {
            return (jt1.j - i2) - 1;
        }
        return i2;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean F2() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ria
    public final void G(int i2, boolean z) {
        kg8.e(this.e0, "onPullDownFinish. index=" + i2 + ", complete=" + z, null);
        P3().setPlaceHolder(null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x006b, code lost:
        if (r12.equals("elementSlotItem") == false) goto L_0x014e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x006f, code lost:
        x4(r11, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x004a, code lost:
        if (r12.equals("elementSlotItemExpand") == false) goto L_0x014e;
     */
    @Override // com.oplus.aiunit.vision.y9e
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void G1(int r10, int r11, java.lang.String r12, android.os.Bundle r13) {
        /*
        // Method dump skipped, instructions count: 364
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment.G1(int, int, java.lang.String, android.os.Bundle):void");
    }

    public String G3(long j2, String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        if (j2 == 0) {
            return "";
        }
        return ((FastScrollerMessageFormater) this.k0.getValue()).a(j2, FastScrollerMessageFormater.Formater.YYYY_MM_DD);
    }

    @Override // com.oplus.aiunit.vision.kma
    public void H(SidePaneState sidePaneState) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    public final BottomMenuHelper H3() {
        BottomMenuHelper bottomMenuHelper = this.h0;
        if (bottomMenuHelper != null) {
            return bottomMenuHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomMenuHelper");
        return null;
    }

    public String I3() {
        return null;
    }

    public abstract int J3();

    public abstract com.oplus.gallery.framework.abilities.data.model.a K3(Bundle bundle, String str);

    public String M3(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        return null;
    }

    public String N3(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        return null;
    }

    public boolean O3() {
        return false;
    }

    public final TimelineView P3() {
        TimelineView timelineView = this.g0;
        if (timelineView != null) {
            return timelineView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("timelineView");
        return null;
    }

    public final TimelineViewModel Q3() {
        return (TimelineViewModel) this.i0.getValue();
    }

    public final String R3(Integer num) {
        int i2;
        String str;
        if (num == null || num.intValue() < 0) {
            i2 = Q3().getSelectedItemCount();
        } else {
            i2 = num.intValue();
        }
        if (i2 == 0) {
            str = getResources().getString(R$string.base_title_select_image);
        } else {
            str = getResources().getQuantityString(R$plurals.base_title_has_select, i2, Integer.valueOf(i2));
        }
        Intrinsics.checkNotNull(str);
        return str;
    }

    @Override // com.oplus.aiunit.vision.v9e
    public final void S0(float f2, float f3) {
        qu5 qu5 = null;
        if (isDetached()) {
            kg8.K("BaseTimeNodeFragment", "onDrop fragment isDetached", null);
            return;
        }
        boolean z = true;
        this.y0 = true;
        kg8.e(this.e0, "onDrop.dragStartX= " + f2 + ",dragStartY=" + f3, null);
        qu5 qu52 = this.x0;
        if (qu52 != null) {
            boolean i2 = i2();
            List<String> list = zu5.f13140a;
            if (!(!i2) || !qu52.e) {
                z = false;
            }
            if (z) {
                qu5 = qu52;
            }
            if (qu5 != null) {
                qu5.f(f2, f3);
            }
        }
    }

    public Map<String, String> S3(int i2) {
        return null;
    }

    public final void T3(BottomMenuHelper.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "failureCode");
        if (Intrinsics.areEqual(bVar, BottomMenuHelper.b.a.f13562a)) {
            kim.g(R$string.base_synthesis_enter_error_has_video_tip);
        } else if (Intrinsics.areEqual(bVar, BottomMenuHelper.b.C0650b.f13563a)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String string = context.getResources().getString(R$string.base_collage_image_tips);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String format = String.format(string, Arrays.copyOf(new Object[]{2, 9}, 2));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            kim.h(format);
        } else if (Intrinsics.areEqual(bVar, BottomMenuHelper.b.d.f13565a)) {
            kim.g(R$string.collage_only_support_live_photo_under_limited_seconds_v2);
        } else if (Intrinsics.areEqual(bVar, BottomMenuHelper.b.c.f13564a)) {
            kim.g(R$string.common_collage_unsupported_photo);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void U3(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        FastScrollerButtonView fastScrollerButtonView = (FastScrollerButtonView) view.findViewById(J3());
        this.j0 = fastScrollerButtonView;
        if (fastScrollerButtonView != null) {
            TimelineView P3 = P3();
            P3.q = fastScrollerButtonView;
            fastScrollerButtonView.setOnPressedListener(new ufm(P3));
            P3().setOnScrollChangeListener(new View.OnScrollChangeListener(this) { // from class: com.oplus.aiunit.vision.cx1
                public final /* synthetic */ BaseTimeNodeFragment b;

                {
                    this.b = r2;
                }

                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view2, int i2, int i3, int i4, int i5) {
                    BaseTimeNodeFragment.C3(FastScrollerButtonView.this, this.b);
                }
            });
            fastScrollerButtonView.setOnTouchListener(new dx1(0, fastScrollerButtonView, this));
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public int V2() {
        if (X3(this)) {
            return R$raw.base_empty_view_search_result;
        }
        return R$raw.base_empty_view_normal;
    }

    public final boolean V3() {
        if (P3().n.d.j == 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        qi8.b("BaseTimeNodeFragment.initView", new b(this, view));
        this.G = getResources().getDimensionPixelSize(R$dimen.common_toolbar_padding_top);
        qi8.b("BaseTimeNodeFragment.observeTimelineViewModel", new c(this));
        Unit unit = (Unit) qi8.b("BaseTimeNodeFragment.initSidePaneAccessor", new fx1(this));
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.b(Dispatchers.INSTANCE), null, new a(this, null), 2, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean W3(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r1 = r3.b4()
            r2 = 0
            if (r1 == 0) goto L_0x0054
            com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel r3 = r3.Q3()
            r3.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.oplus.gallery.business_lib.timeline.viewmodel.e r3 = r3.p
            r0 = 0
            if (r3 == 0) goto L_0x0027
            com.oplus.gallery.business_lib.timeline.viewmodel.a r3 = r3.d(r4)
            if (r3 == 0) goto L_0x0027
            com.oplus.gallery.framework.abilities.data.model.a r3 = r3.p()
            goto L_0x0028
        L_0x0027:
            r3 = r0
        L_0x0028:
            boolean r4 = r3 instanceof com.oplus.aiunit.vision.dh0
            if (r4 == 0) goto L_0x002f
            com.oplus.aiunit.vision.dh0 r3 = (com.oplus.aiunit.vision.dh0) r3
            goto L_0x0030
        L_0x002f:
            r3 = r0
        L_0x0030:
            r4 = 1
            if (r3 == 0) goto L_0x0050
            com.oplus.aiunit.vision.wmc r3 = r3.getMediaSet()
            com.oplus.aiunit.vision.shc r3 = (com.oplus.aiunit.vision.shc) r3
            if (r3 == 0) goto L_0x003f
            java.util.Map r0 = r3.j0()
        L_0x003f:
            if (r0 != 0) goto L_0x0045
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
        L_0x0045:
            if (r0 == 0) goto L_0x0050
            boolean r3 = r0.isEmpty()
            r3 = r3 ^ r4
            if (r3 != r4) goto L_0x0050
            r3 = r4
            goto L_0x0051
        L_0x0050:
            r3 = r2
        L_0x0051:
            if (r3 == 0) goto L_0x0054
            r2 = r4
        L_0x0054:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment.W3(java.lang.String):boolean");
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.aiunit.vision.obe
    public void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        BottomNavigationView Q2 = Q2();
        if (Q2 != null) {
            zln.p(Q2, 0, 0, 0, T2(), 7);
        }
    }

    public boolean Y3() {
        return this.D0;
    }

    public boolean Z3() {
        return this.C0;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public void a(AppUiResponder.b bVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        boolean d4 = d4(bVar);
        kg8.e(this.e0, "onAppUiStateChanged, isConfigChanged = " + d4 + ", config = " + bVar, null);
        if (d4) {
            if (getContext() != null) {
                Q3().o0(h4());
                List<jt1<?>> g4 = g4();
                int size = g4.size();
                Integer p0 = Q3().p0();
                if (p0 == null || size != p0.intValue()) {
                    throw new IllegalStateException("Presentations size should equals to slidingWindows size.");
                }
                boolean w4 = w4(bVar);
                Lazy lazy = bbm.f2297a;
                boolean i2 = bbm.i(P3().l());
                TimelineView P3 = P3();
                if (!i2 || !w4) {
                    z = false;
                } else {
                    z = true;
                }
                P3.P(g4, w4, z);
                TimelineViewModel Q3 = Q3();
                boolean f3 = f3();
                com.oplus.gallery.business_lib.timeline.viewmodel.e eVar = Q3.p;
                if (eVar != null) {
                    eVar.a(new fvk(f3));
                }
                P3().B(500);
            } else {
                return;
            }
        }
        com.oplus.gallery.foundation.uikit.responsiveui.b.a(bVar, new f(this));
    }

    @Override // com.oplus.aiunit.vision.v9e
    public final void a0(float f2, float f3) {
        qu5 qu5 = null;
        if (isDetached()) {
            kg8.K("BaseTimeNodeFragment", "onDragLocation fragment isDetached", null);
            return;
        }
        qu5 qu52 = this.x0;
        if (qu52 != null) {
            boolean i2 = i2();
            List<String> list = zu5.f13140a;
            boolean z = true;
            if (!(!i2) || !qu52.e) {
                z = false;
            }
            if (z) {
                qu5 = qu52;
            }
            if (qu5 != null) {
                qu5.d(f2, f3);
            }
        }
    }

    public boolean a4() {
        return this.B0;
    }

    public boolean b4() {
        return false;
    }

    public final boolean c4() {
        if (this.g0 != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public String d2() {
        return this.w0;
    }

    public boolean d4(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (bVar.f14055a.b() || bVar.g.b()) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lma
    public void e0(SidePaneState sidePaneState, SidePaneState sidePaneState2) {
        a.C0639a.a(sidePaneState, sidePaneState2);
    }

    public final void e4(int i2) {
        kg8.e(this.e0, bic.a("onActionCallback, state: ", i2), null);
        TimelineViewModel Q3 = Q3();
        boolean z = true;
        if (i2 != 1) {
            z = false;
        }
        Q3.setNeedSkipRefreshData(z);
    }

    @Override // com.oplus.aiunit.vision.rla
    public final void exitSelectionMode() {
        if (c4() && P3().w()) {
            Q3().exitSelectionMode();
        }
    }

    public void f4(List list, int i2, int i3, int i4, int i5) {
        Unit unit;
        Intrinsics.checkNotNullParameter(list, "oliveImageDurations");
        if (!e8k.g()) {
            TrackCallerEntry trackCallerEntry = new TrackCallerEntry(e2(), Q3().O(), d2(), null, null, 24, null);
            fue fue = null;
            if (i2 == R$id.action_share) {
                int i6 = Integer.MAX_VALUE;
                for (fue fue2 : Q3().getSelectedItems()) {
                    TimelineViewModel Q3 = Q3();
                    String str = P3().n.d.i.f4628a;
                    String fue3 = fue2.toString();
                    Intrinsics.checkNotNullExpressionValue(fue3, "toString(...)");
                    int M = Q3.M(str, fue3);
                    if (M < i6) {
                        fue = fue2;
                        i6 = M;
                    }
                }
                if (Intrinsics.areEqual(Q3().F.getValue(), Boolean.TRUE)) {
                    i6 = P3().n.d.j - i6;
                }
                Pair pair = new Pair(Integer.valueOf(i6), fue);
                int intValue = ((Number) pair.component1()).intValue();
                fue fue4 = (fue) pair.component2();
                Bundle bundle = new Bundle();
                bundle.putInt("key_selection_data_id", Q3().b);
                bundle.putString("view_data_id", Q3().O());
                bundle.putString("model_type", Q3().P());
                H3().E(getContext(), bundle, new gx1(this), fue4, intValue, trackCallerEntry);
                rkb.b("1", d2(), i3, i4, new hx1(this, i2), 16);
            } else if (i2 == R$id.action_video_trim) {
                H3().F(this, g2(null), trackCallerEntry);
                rkb.b("34", d2(), i3, i4, null, 48);
            } else if (i2 == R$id.action_photo_creation) {
                rkb.b("24", d2(), i3, i4, null, 48);
                H3().z(this, Q2(), g2(null), trackCallerEntry, d2(), new Function1<BottomMenuHelper.b, Unit>(this) { // from class: com.oplus.aiunit.vision.ix1
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BottomMenuHelper.b bVar) {
                        invoke(bVar);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(BottomMenuHelper.b bVar) {
                        Intrinsics.checkNotNullParameter(bVar, "p0");
                        ((BaseTimeNodeFragment) this.receiver).T3(bVar);
                    }
                });
            } else if (i2 == R$id.action_photo_jigsaw) {
                H3().s(this, Q2(), i3, i4, i5, list, g2(null), trackCallerEntry, new Function1<BottomMenuHelper.b, Unit>(this) { // from class: com.oplus.aiunit.vision.jx1
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BottomMenuHelper.b bVar) {
                        invoke(bVar);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(BottomMenuHelper.b bVar) {
                        Intrinsics.checkNotNullParameter(bVar, "p0");
                        ((BaseTimeNodeFragment) this.receiver).T3(bVar);
                    }
                });
                rkb.b("4", d2(), i3, i4, null, 48);
            } else if (i2 == R$id.action_recycle) {
                BottomMenuHelper H3 = H3();
                boolean areEqual = Intrinsics.areEqual(d2(), "timeline_page");
                Lifecycle lifecycle = getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                BottomMenuHelper.D(H3, "action_recycle", 0, null, trackCallerEntry, areEqual, null, null, new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.aiunit.vision.kx1
                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                        invoke((List<fue>) list2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(List<fue> list2, int i7) {
                        ((BaseTimeNodeFragment) this.receiver).e4(i7);
                    }
                }), EventType.SCENE_MODE_DOWNLOAD);
                rkb.b(TrackHelper.VALUE_SOURCE_QQ_0, d2(), i3, i4, new lx1(this, i2), 16);
            } else if (i2 == R$id.action_move_to) {
                fue K = Q3().K();
                if (K != null) {
                    BottomMenuHelper H32 = H3();
                    boolean areEqual2 = Intrinsics.areEqual(d2(), "timeline_page");
                    Lifecycle lifecycle2 = getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
                    H32.o(this, K, trackCallerEntry, areEqual2, new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle2, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.aiunit.vision.mx1
                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                            invoke((List<fue>) list2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(List<fue> list2, int i7) {
                            ((BaseTimeNodeFragment) this.receiver).e4(i7);
                        }
                    }));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.o(this.e0, "onBottomNavBarItemClicked, action_append_to path = null", null);
                }
                rkb.b("3", d2(), i3, i4, null, 48);
            } else {
                int i7 = R$id.action_more;
                if (i2 == i7) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new cxc(R$string.base_export_video, true, 2));
                    arrayList.add(new cxc(R$string.base_move_to_gallery, false, 6));
                    arrayList.add(new cxc(R$string.base_copy_to, false, 6));
                    if (this.t0 == null) {
                        this.t0 = Boolean.valueOf(d59.a());
                    }
                    if (Intrinsics.areEqual(this.t0, Boolean.TRUE)) {
                        arrayList.add(new cxc(R$string.gif_synthesis_item_gif_composition, false, 6));
                    }
                    arrayList.add(new cxc(R$string.base_convert_photo_to_pdf_photopage, false, 6));
                    if (bq4.e("feature_is_support_safe_box_album", false, 6)) {
                        arrayList.add(new cxc(R$string.base_safe_encryption_nemu, false, 6));
                    }
                    BottomMenuHelper H33 = H3();
                    BottomNavigationView Q2 = Q2();
                    String g2 = g2(null);
                    fue K2 = P3().getTimelineViewModel().K();
                    Lifecycle lifecycle3 = getLifecycle();
                    Intrinsics.checkNotNullExpressionValue(lifecycle3, "<get-lifecycle>(...)");
                    H33.v(this, Q2, g2, K2, new BottomMenuHelper.LifecycleCallbackWrapper(lifecycle3, new Function2<List<? extends fue>, Integer, Unit>(this) { // from class: com.oplus.aiunit.vision.nx1
                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list2, Integer num) {
                            invoke((List<fue>) list2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(List<fue> list2, int i8) {
                            ((BaseTimeNodeFragment) this.receiver).e4(i8);
                        }
                    }), trackCallerEntry, i7, arrayList);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.v9e
    public final void g1(float f2, float f3) {
        qu5 qu5;
        if (isDetached()) {
            kg8.K("BaseTimeNodeFragment", "onDragStart fragment isDetached", null);
            return;
        }
        boolean z = false;
        this.y0 = false;
        qu5 qu52 = this.x0;
        if (qu52 != null) {
            boolean i2 = i2();
            List<String> list = zu5.f13140a;
            if ((!i2) && qu52.e) {
                z = true;
            }
            if (z) {
                qu5 = qu52;
            } else {
                qu5 = null;
            }
            if (qu5 != null) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new h(this, qu5, f2, f3, null), 2, null);
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public boolean g3() {
        return hma.j(Z2());
    }

    public abstract List<jt1<?>> g4();

    @Override // com.oplus.gallery.business_lib.timeline.view.TimelineView.e
    public final boolean h0(int i2, MotionEvent motionEvent) {
        boolean w = P3().w();
        String str = this.e0;
        if (!w || !Q3().isItemSelected(i2)) {
            kg8.e(str, "onItemLongClick, Does not meet the drag sharing conditions!", null);
            return false;
        } else if (e01.n().c()) {
            return false;
        } else {
            if (!zu5.a(Q3().getSelectedItemCount(), getActivity())) {
                kg8.e(str, "onItemLongClick, Exceeded the limit of number of shares!", null);
                return true;
            }
            Context context = getContext();
            if (context != null) {
                VibratorUtils.d(context, VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new j(this, i2, motionEvent, null), 2, null);
            return true;
        }
    }

    public abstract ArrayList h4();

    public abstract TimelineViewModel i4();

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void j3(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        H3().c = menuItem.getItemId();
        g gVar = new g(this, menuItem);
        Intrinsics.checkNotNullParameter(gVar, "completedHandle");
        Q3().submitSelection(gVar);
    }

    public void j4(String str) {
        Intrinsics.checkNotNullParameter(str, "type");
    }

    public void k4() {
        Context context = getContext();
        String str = this.e0;
        if (context == null) {
            kg8.o(str, "onEnterSelectionMode. " + this + " not attached to a context.", null);
            return;
        }
        kg8.e(str, "onEnterSelectionMode.", null);
        E3();
        P3().setSelectionMode(true);
        x3();
        A4(Integer.MIN_VALUE);
        P3().setMaskVisible(true);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final void l3() {
        boolean z;
        if (this.h0 != null) {
            BottomNavigationView Q2 = Q2();
            boolean z2 = false;
            if (Q2 != null) {
                if (Q2.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    z2 = true;
                }
            }
            if (z2) {
                H3().k0();
            }
        }
    }

    public void l4() {
        Context context = getContext();
        String str = this.e0;
        if (context == null) {
            kg8.o(str, "onExitSelectionMode. " + this + " not attached to a context.", null);
            return;
        }
        kg8.e(str, "onExitSelectionMode.", null);
        OneTouchShareController oneTouchShareController = this.E0;
        if (oneTouchShareController != null) {
            oneTouchShareController.b();
        }
        this.E0 = null;
        P3().setSelectionMode(false);
        A4(0);
        b3();
        P3().setMaskVisible(false);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void m3(gnb gnb, wj5 wj5, ArrayList arrayList) {
        MenuItem menuItem;
        boolean z;
        Drawable icon;
        boolean z2;
        Drawable overflowIcon;
        Intrinsics.checkNotNullParameter(gnb, "lightNightDriver");
        Intrinsics.checkNotNullParameter(wj5, "directionAnimDriver");
        Intrinsics.checkNotNullParameter(arrayList, "elementList");
        super.m3(gnb, wj5, arrayList);
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(gnb, "changer");
            Intrinsics.checkNotNullParameter(arrayList, "elementList");
            FragmentActivity activity = getActivity();
            boolean z3 = false;
            if (activity != null) {
                thm thm = new thm(activity, gnb, false);
                thm.f();
                arrayList.add(thm);
                if (!s()) {
                    lhm lhm = new lhm(context, activity, gnb, false);
                    lhm.f();
                    arrayList.add(lhm);
                }
            }
            COUIToolbar cOUIToolbar = this.F;
            if (cOUIToolbar != null) {
                yhm yhm = new yhm(cOUIToolbar, gnb, false);
                yhm.f();
                arrayList.add(yhm);
                uhm uhm = new uhm(context, cOUIToolbar, gnb, false);
                uhm.f();
                arrayList.add(uhm);
                if (!s() && (overflowIcon = cOUIToolbar.getOverflowIcon()) != null) {
                    Intrinsics.checkNotNull(overflowIcon);
                    ohm ohm = new ohm(overflowIcon, (gja) gnb, false, 8);
                    ohm.f();
                    arrayList.add(ohm);
                }
            }
            MenuButton menuButton = this.K0;
            if (menuButton != null) {
                if (menuButton.getVisibility() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    menuButton = null;
                }
                if (menuButton != null) {
                    rhm rhm = new rhm(context, menuButton, gnb, new px1(this));
                    rhm.f();
                    arrayList.add(rhm);
                    shm shm = new shm(context, menuButton, gnb, new qx1(this));
                    shm.f();
                    arrayList.add(shm);
                }
            }
            MenuItem menuItem2 = this.J0;
            if (menuItem2 != null) {
                if (!menuItem2.isVisible()) {
                    menuItem2 = null;
                }
                if (!(menuItem2 == null || (icon = menuItem2.getIcon()) == null)) {
                    ohm ohm2 = new ohm(icon, (gja) gnb, false, 8);
                    ohm2.f();
                    arrayList.add(ohm2);
                }
            }
            View view = this.I0;
            if (view != null) {
                boolean L2 = L2();
                if (this.u0 != L2) {
                    z = true;
                } else {
                    z = false;
                }
                this.u0 = L2;
                zhm zhm = new zhm(view, gnb, z, L2);
                zhm.f();
                arrayList.add(zhm);
            }
            fma Z2 = Z2();
            if (Z2 != null) {
                if (!(!Z2.f().isOpen())) {
                    Z2 = null;
                }
                if (Z2 != null) {
                    qz7 qz7 = new qz7(context, Z2, gnb);
                    qz7.f();
                    arrayList.add(qz7);
                }
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(gnb, "changer");
            Intrinsics.checkNotNullParameter(arrayList, "elementList");
            MenuItem menuItem3 = this.L0;
            if (menuItem3 != null) {
                if (menuItem3.isVisible() && !X3(this)) {
                    z3 = true;
                }
                if (z3) {
                    menuItem = menuItem3;
                } else {
                    menuItem = null;
                }
                if (menuItem != null) {
                    phm phm = new phm(context, menuItem, gnb, false, new ox1(this));
                    phm.f();
                    arrayList.add(phm);
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000a, code lost:
        if (r0.e() == true) goto L_0x000e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void m4() {
        /*
            r3 = this;
            com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView r0 = r3.j0
            r1 = 0
            if (r0 == 0) goto L_0x000d
            boolean r0 = r0.e()
            r2 = 1
            if (r0 != r2) goto L_0x000d
            goto L_0x000e
        L_0x000d:
            r2 = r1
        L_0x000e:
            if (r2 == 0) goto L_0x0011
            goto L_0x0018
        L_0x0011:
            com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView r0 = r3.j0
            if (r0 == 0) goto L_0x0018
            r0.setMessageVisibility(r1)
        L_0x0018:
            r3.B4()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment.m4():void");
    }

    @Override // com.oplus.aiunit.vision.ria
    public Rect n1(int i2, boolean z) {
        if (i2 == -1) {
            return new Rect();
        }
        int D3 = D3(i2);
        kg8.e(this.e0, cfi.a("getItemRect. index=", i2, ", timelineIndex=", D3), null);
        P3().E(D3);
        return P3().p(D3);
    }

    public void n4(boolean z, boolean z2) {
        boolean z3;
        FastScrollerButtonView fastScrollerButtonView;
        FastScrollerButtonView fastScrollerButtonView2 = this.j0;
        boolean z4 = true;
        if (fastScrollerButtonView2 == null || fastScrollerButtonView2.e()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            FastScrollerButtonView fastScrollerButtonView3 = this.j0;
            if (fastScrollerButtonView3 == null || !fastScrollerButtonView3.e()) {
                z4 = false;
            }
            if (!z4 && (fastScrollerButtonView = this.j0) != null) {
                fastScrollerButtonView.setMessageVisibility(0);
            }
        }
        B4();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void o3() {
        if (P3().w()) {
            Q3().exitSelectionMode();
            P3().setSelectionMode(false);
        }
    }

    public void o4() {
        boolean z;
        FastScrollerButtonView fastScrollerButtonView;
        FastScrollerButtonView fastScrollerButtonView2 = this.j0;
        if (fastScrollerButtonView2 == null || fastScrollerButtonView2.e()) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (fastScrollerButtonView = this.j0) != null) {
            fastScrollerButtonView.setMessageVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        BottomMenuHelper H3 = H3();
        if (intent != null) {
            intent.putExtra("navigate_title_text", P3().l());
            Unit unit = Unit.INSTANCE;
        } else {
            intent = null;
        }
        H3.J(i2, i3, intent);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        boolean z;
        com.oplus.gallery.business_lib.timeline.viewmodel.a aVar;
        super.onCreate(bundle);
        this.O = true;
        Bundle arguments = getArguments();
        BaseActivity baseActivity = null;
        if (arguments != null) {
            str = arguments.getString("gallery-id-list");
        } else {
            str = null;
        }
        this.s0 = str;
        if (bundle != null) {
            u4(bundle);
        }
        e01.e().b(this.v0, this);
        Boolean bool = rcm.j.get();
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = Q3().a0();
        }
        this.M0 = z;
        ArrayList h4 = h4();
        TimelineViewModel Q3 = Q3();
        String I3 = I3();
        Q3.getClass();
        Intrinsics.checkNotNullParameter(h4, "slidingWindows");
        kg8.e(Q3.f13675a, lda.b("init, defaultType=", I3), null);
        Q3.E.setValue(Boolean.valueOf(Q3.isPositiveOrderFromSetting()));
        Q3.p = new com.oplus.gallery.business_lib.timeline.viewmodel.e(Q3, Q3.getSelectionModel(), Q3.X(), Q3.getDecodeSession());
        Q3.m.clear();
        com.oplus.gallery.business_lib.timeline.viewmodel.e eVar = Q3.p;
        if (eVar != null) {
            eVar.b(I3, h4);
            if (Q3.O) {
                Q3.T().a();
            }
            eVar.a(new com.oplus.gallery.business_lib.timeline.viewmodel.h(Q3));
            com.oplus.gallery.business_lib.timeline.viewmodel.e eVar2 = Q3.p;
            if (eVar2 != null) {
                eVar2.a(new com.oplus.gallery.business_lib.timeline.viewmodel.m(Q3));
            }
        }
        Q3.getSelectionModel().h(Q3);
        com.oplus.gallery.business_lib.timeline.viewmodel.e eVar3 = Q3.p;
        if (eVar3 != null) {
            aVar = eVar3.e;
        } else {
            aVar = null;
        }
        Q3.f0(TimelineViewModel.H(Q3, aVar, "init"), false);
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        }
        BottomMenuHelper bottomMenuHelper = new BottomMenuHelper(baseActivity, Q3());
        Intrinsics.checkNotNullParameter(bottomMenuHelper, "<set-?>");
        this.h0 = bottomMenuHelper;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        Intrinsics.checkNotNullParameter(menu, NveFxParam.NVE_PARAM_TYPE_MENU);
        Intrinsics.checkNotNullParameter(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        this.K0 = null;
        v4(null);
        this.J0 = null;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PhotoPageTransitionManager photoPageTransitionManager = (PhotoPageTransitionManager) this.q0.getValue();
        if (photoPageTransitionManager != null) {
            photoPageTransitionManager.e.release();
        }
        e01.e().g(this.v0);
        Q3().F.removeObserver(this.z0);
        if (this.h0 != null) {
            H3().T();
        }
        if (c4()) {
            TimelineView P3 = P3();
            b.a aVar = (b.a) this.G0.getValue();
            P3.getClass();
            Intrinsics.checkNotNullParameter(aVar, "listener");
            cph cph = P3.n;
            cph.getClass();
            Intrinsics.checkNotNullParameter(aVar, "listener");
            cph.k.remove(aVar);
        }
        Q3().k = null;
        TimelineViewModel Q3 = Q3();
        Q3.o = null;
        com.oplus.gallery.business_lib.timeline.viewmodel.e eVar = Q3.p;
        if (eVar != null) {
            eVar.a(new com.oplus.gallery.business_lib.timeline.viewmodel.k(Q3));
        }
        OneTouchShareController oneTouchShareController = this.E0;
        if (oneTouchShareController != null) {
            oneTouchShareController.b();
        }
        this.E0 = null;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (c4()) {
            TimelineView P3 = P3();
            P3.s = false;
            P3.o.a();
            TimelineView.l lVar = P3.h;
            TimelineView timelineView = TimelineView.this;
            timelineView.h.f13668a = false;
            timelineView.removeCallbacks(lVar);
            timelineView.getOverScroller().abortAnimation();
            P3.z();
            FastScrollerButtonView fastScrollerButtonView = P3.q;
            if (fastScrollerButtonView != null) {
                fastScrollerButtonView.setVisibility(8);
            }
            P3().setSynergyTouchInterceptor(null);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (c4()) {
            TimelineView P3 = P3();
            P3.s = true;
            if (P3.u()) {
                P3.h.a(P3.getScrollY() - P3.H(), 300);
            }
            P3.setTouchEventEnabled(true);
        }
        if (this.f0) {
            R1();
            Q1();
        } else {
            t();
            this.d.f14017a.a();
        }
        if (P3().w()) {
            onSelectItemChange(-1, false);
            E3();
        }
        TemplateFragment.a aVar = this.T;
        if (aVar != null) {
            aVar.V(P3().G());
        }
        if (this.A0) {
            P3().setSynergyTouchInterceptor((nol) this.F0.getValue());
        }
    }

    @Override // com.oplus.aiunit.vision.hbe
    public void onSelectItemChange(int i2, boolean z) {
        boolean z2;
        FastScrollerButtonView fastScrollerButtonView = null;
        if (getContext() == null) {
            kg8.l(this.e0, 3, "onSelectItemChange: Fragment " + this + " not attached to a context.", null);
        } else {
            C4(Q3().getSelectedItemCount());
        }
        FastScrollerButtonView fastScrollerButtonView2 = this.j0;
        if (fastScrollerButtonView2 != null) {
            if (fastScrollerButtonView2.getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                fastScrollerButtonView = fastScrollerButtonView2;
            }
        }
        if (fastScrollerButtonView != null) {
            fastScrollerButtonView.setVisibility(8);
        }
        Lazy lazy = this.O0;
        Lazy lazy2 = this.P0;
        ((Handler) lazy.getValue()).removeCallbacks((Runnable) lazy2.getValue());
        ((Handler) lazy.getValue()).postDelayed((Runnable) lazy2.getValue(), 200);
    }

    @Override // com.oplus.aiunit.vision.hbe
    public void onSelectItemsChange(Set<Integer> set, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(set, "positions");
        FastScrollerButtonView fastScrollerButtonView = null;
        if (getContext() == null) {
            kg8.l(this.e0, 3, "onSelectItemsChange: Fragment " + this + " not attached to a context.", null);
        } else {
            C4(Q3().getSelectedItemCount());
        }
        FastScrollerButtonView fastScrollerButtonView2 = this.j0;
        if (fastScrollerButtonView2 != null) {
            if (fastScrollerButtonView2.getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                fastScrollerButtonView = fastScrollerButtonView2;
            }
        }
        if (fastScrollerButtonView != null) {
            fastScrollerButtonView.setVisibility(8);
        }
        Lazy lazy = this.O0;
        Lazy lazy2 = this.P0;
        ((Handler) lazy.getValue()).removeCallbacks((Runnable) lazy2.getValue());
        ((Handler) lazy.getValue()).postDelayed((Runnable) lazy2.getValue(), 200);
    }

    @Override // com.oplus.aiunit.vision.fbe
    public final void onSelectionChange(Object obj, NotifyState notifyState) {
        fue fue = (fue) obj;
        Intrinsics.checkNotNullParameter(notifyState, "state");
        if (fue == null) {
            onSelectItemChange(-1, false);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (c4()) {
            jt1<?> jt1 = P3().n.d;
            if (!jt1.h) {
                jt1.h = true;
                jt1.z();
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.coui.appcompat.statusbar.COUIStatusBarResponseUtil.StatusBarClickListener
    public final void onStatusBarClicked() {
        P3().I(300);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (c4()) {
            jt1<?> jt1 = P3().n.d;
            if (jt1.h) {
                jt1.h = false;
                jt1.s();
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public boolean q2() {
        if (!c4() || !P3().w() || !isResumed()) {
            return true;
        }
        exitSelectionMode();
        return false;
    }

    public void q4(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public abstract void r4(int i2, String str);

    @Override // com.oplus.aiunit.vision.rla
    public final boolean s() {
        return P3().w();
    }

    public void s4(int i2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public void u4(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "savedInstanceState");
    }

    public final void v4(MenuItem menuItem) {
        if (!Intrinsics.areEqual(this.L0, menuItem)) {
            this.L0 = menuItem;
            if (menuItem != null) {
                menuItem.setVisible(b4());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ria
    public void w0(int i2) {
        PhotoPageTransitionManager photoPageTransitionManager = (PhotoPageTransitionManager) this.q0.getValue();
        if (photoPageTransitionManager != null) {
            photoPageTransitionManager.e.c(i2);
        }
        int D3 = D3(i2);
        kg8.e(this.e0, cfi.a("onPictureChanged. index=", i2, ", timelineIndex=", D3), null);
        if (D3 != -1) {
            P3().E(D3);
        }
    }

    public boolean w4(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        return false;
    }

    @Override // com.oplus.aiunit.vision.v9e
    public final void x1() {
        qu5 qu5 = this.x0;
        if (qu5 != null) {
            qu5.g();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public void x2(String str) {
        this.w0 = str;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public void x3() {
        super.x3();
        if (this.h0 != null) {
            H3().k(Q2());
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:84:0x0021 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:28:0x0068 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.Class, java.lang.Class<com.oplus.aiunit.vision.a8a>] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00ce A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x020c  */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void x4(int r9, boolean r10) {
        /*
        // Method dump skipped, instructions count: 531
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment.x4(int, boolean):void");
    }

    @Override // com.oplus.aiunit.vision.kma
    public void y1(SidePaneState sidePaneState, float f2) {
        Intrinsics.checkNotNullParameter(sidePaneState, "newState");
    }

    public void y4(Bundle bundle, boolean z) {
        Context context;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intent intent = null;
        kg8.e("BaseTimeNodeFragment", "startPicture: bundle: " + bundle + ", isPreview: " + z, null);
        PhotoPageTransitionManager photoPageTransitionManager = (PhotoPageTransitionManager) this.q0.getValue();
        if (!(photoPageTransitionManager == null || e8k.g() || (context = getContext()) == null)) {
            Intrinsics.checkNotNull(context);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                intent = activity.getIntent();
            }
            if (intent == null) {
                intent = new Intent();
            } else {
                Intrinsics.checkNotNull(intent);
            }
            fue b2 = fue.b(bundle.getString("media-item-path"));
            Intrinsics.checkNotNullExpressionValue(b2, "fromString(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(b2, "path");
            this.d0.getClass();
            f5m b3 = glg.b(context, b2);
            if (b3 != null) {
                this.n0 = b3;
                tlh tlh = new tlh(intent, bundle, this.o0, b3);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(tlh, "startInfo");
                i iVar = this.p0;
                Intrinsics.checkNotNullParameter(iVar, "transitionRegion");
                Intrinsics.checkNotNullParameter(photoPageTransitionManager, "transitionManager");
                glg.e(context, tlh, iVar, photoPageTransitionManager);
            }
        }
        BaseFragment.D2(this, null, e65.c(getActivity()), new pkh("router://picture3d/picture_fragment"), null, null, bundle, null, 89);
    }

    public boolean z4() {
        return true;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final com.oplus.gallery.basebiz.sidepane.a K2() {
        return this;
    }

    public void p4() {
    }

    public void t4() {
    }

    @Override // com.oplus.aiunit.vision.lma
    public final void g0(int i2) {
    }
}
