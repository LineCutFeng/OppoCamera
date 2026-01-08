package com.oplus.gallery.photo_page.ui.section.intelliRecommend;

import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lim;
import com.oplus.aiunit.vision.lwf;
import com.oplus.aiunit.vision.mwf;
import com.oplus.aiunit.vision.nim;
import com.oplus.aiunit.vision.nwf;
import com.oplus.aiunit.vision.rc8;
import com.oplus.aiunit.vision.rwf;
import com.oplus.aiunit.vision.sc8;
import com.oplus.aiunit.vision.tc8;
import com.oplus.aiunit.vision.zf5;
import com.oplus.aiunit.vision.zln;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.details.PanelStructure;
import com.oplus.gallery.photo_page.ui.section.details.widget.OverlayConstraintLayout;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.FuncAdapter;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.PhotoIntelliFuncComponent;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.anim.NormalFuncItemAnimator;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.c;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.Status;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.IntelliFuncTrackDataHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoIntelliFuncComponent.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/intelliRecommend/PhotoIntelliFuncComponent;", "Landroidx/lifecycle/LifecycleOwner;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoIntelliFuncComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoIntelliFuncComponent.kt\ncom/oplus/gallery/photo_page/ui/section/intelliRecommend/PhotoIntelliFuncComponent\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,402:1\n260#2:403\n1603#3,9:404\n1855#3:413\n1856#3:415\n1612#3:416\n1#4:414\n*S KotlinDebug\n*F\n+ 1 PhotoIntelliFuncComponent.kt\ncom/oplus/gallery/photo_page/ui/section/intelliRecommend/PhotoIntelliFuncComponent\n*L\n247#1:403\n258#1:404,9\n258#1:413\n258#1:415\n258#1:416\n258#1:414\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoIntelliFuncComponent implements LifecycleOwner {

    /* renamed from: a  reason: collision with root package name */
    public final cla<PhotoFragment, PhotoViewModel> f14393a;
    public RecyclerView b;
    public FuncAdapter c;
    public tc8 d;
    public rc8 e;
    public String f;
    public final String g = "PhotoIntelliFuncComponent" + hashCode();
    public Integer h;

    /* compiled from: PhotoIntelliFuncComponent.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14394a;

        static {
            int[] iArr = new int[PanelStructure.values().length];
            try {
                iArr[PanelStructure.VERTICAL_SLIDE_UP_SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PanelStructure.VERTICAL_SLIDE_UP_DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PanelStructure.HORIZONTAL_SLIDE_SINGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14394a = iArr;
        }
    }

    /* compiled from: PhotoIntelliFuncComponent.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $extBottomPadding;
        final /* synthetic */ int $marginEnd;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, Ref.IntRef intRef) {
            super(0);
            this.$marginEnd = i;
            this.$extBottomPadding = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[adaptScreen] end:" + this.$marginEnd + ", extBottomPadding:" + this.$extBottomPadding.element;
        }
    }

    /* compiled from: PhotoIntelliFuncComponent.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ rc8 $info;
        final /* synthetic */ PhotoIntelliFuncComponent this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoIntelliFuncComponent photoIntelliFuncComponent, rc8 rc8) {
            super(0);
            this.this$0 = photoIntelliFuncComponent;
            this.$info = rc8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onFuncDetectInfoChanged old:" + this.this$0.e + ", new:" + this.$info + ", canVisible:" + this.this$0.f14393a.B0().T().p.getValue();
        }
    }

    /* compiled from: PhotoIntelliFuncComponent.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "current view need show info’s id not same get Info";
        }
    }

    /* compiled from: PhotoIntelliFuncComponent.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onFuncDetectInfoChanged, skip!";
        }
    }

    /* compiled from: PhotoIntelliFuncComponent.kt */
    /* loaded from: classes9.dex */
    public static final class f implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f14395a;

        public f(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f14395a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f14395a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f14395a;
        }

        public final int hashCode() {
            return this.f14395a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f14395a.invoke(obj);
        }
    }

    public PhotoIntelliFuncComponent(cla<PhotoFragment, PhotoViewModel> cla) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        this.f14393a = cla;
    }

    public static void c(PhotoIntelliFuncComponent photoIntelliFuncComponent, rwf rwf, int i) {
        boolean z;
        List<FuncItem> list;
        if ((i & 2) != 0) {
            rwf = null;
        }
        rc8 rc8 = photoIntelliFuncComponent.e;
        if (rc8 == null || (list = rc8.c) == null || !(!list.isEmpty())) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            kg8.c(photoIntelliFuncComponent.g, 3, lwf.INSTANCE);
            return;
        }
        tc8 tc8 = photoIntelliFuncComponent.d;
        if (tc8 != null) {
            tc8.a(true, new mwf(null), new nwf(rwf));
        }
    }

    public final void a() {
        RecyclerView recyclerView;
        FuncLayoutManager funcLayoutManager;
        int i;
        int i2;
        int i3;
        int i4;
        cla<PhotoFragment, PhotoViewModel> cla = this.f14393a;
        Context P = cla.P();
        if (P != null && (recyclerView = this.b) != null) {
            AppUiResponder.b k = cla.w1().k();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof FuncLayoutManager) {
                funcLayoutManager = (FuncLayoutManager) layoutManager;
            } else {
                funcLayoutManager = null;
            }
            PanelStructure b2 = zf5.b(k);
            Ref.IntRef intRef = new Ref.IntRef();
            PanelStructure panelStructure = PanelStructure.HORIZONTAL_SLIDE_SINGLE;
            boolean z = false;
            if (b2 == panelStructure) {
                if (funcLayoutManager != null && funcLayoutManager.b) {
                    funcLayoutManager.b = false;
                    funcLayoutManager.requestLayout();
                }
                if (cla.w1().D3()) {
                    i4 = cla.w1().i1(true);
                } else {
                    i4 = 0;
                }
                intRef.element = i4;
            } else if (!(funcLayoutManager == null || funcLayoutManager.b)) {
                funcLayoutManager.b = true;
                funcLayoutManager.requestLayout();
            }
            if (ResourceUtils.e(P)) {
                i = cla.w1().O0(true);
            } else {
                i = cla.w1().k1(true);
            }
            Resources resources = P.getResources();
            Intrinsics.checkNotNullParameter(k, "appUiConfig");
            if (b2 == null) {
                b2 = zf5.b(k);
            }
            float intValue = ((float) k.c.f14056a.intValue()) / ((float) k.d.f14056a.intValue());
            if (b2 == panelStructure && intValue >= 1.85f) {
                z = true;
            }
            if (z) {
                i2 = R$dimen.photopage_intelli_func_small_horizontal_screen_margin_start;
            } else {
                i2 = R$dimen.photopage_intelli_func_normal_margin_start;
            }
            int dimensionPixelSize = resources.getDimensionPixelSize(i2);
            if (ResourceUtils.e(P)) {
                i3 = cla.w1().k1(true);
            } else {
                i3 = cla.w1().O0(true);
            }
            zln.r(recyclerView, dimensionPixelSize + i3, 0, i, intRef.element, 2);
            kg8.c(this.g, 3, new b(i, intRef));
        }
    }

    public final void b(boolean z) {
        float f2;
        tc8 tc8 = this.d;
        int i = 0;
        if (tc8 != null) {
            AtomicBoolean atomicBoolean = tc8.c;
            if (atomicBoolean.get()) {
                kg8.c("FuncFadeAnimator", 3, sc8.INSTANCE);
                atomicBoolean.set(false);
                ConcurrentHashMap<String, COUISpringAnimation> concurrentHashMap = tc8.f.f7197a;
                concurrentHashMap.forEach(new lim(nim.INSTANCE));
                concurrentHashMap.clear();
            }
        }
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            if (!z) {
                i = 4;
            }
            recyclerView.setVisibility(i);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            recyclerView.setAlpha(f2);
        }
    }

    public final void d(rc8 rc8) {
        RecyclerView.ItemAnimator itemAnimator;
        c cVar = new c(this, rc8);
        String str = this.g;
        kg8.c(str, 3, cVar);
        if (rc8.f9368a == Status.END && !Intrinsics.areEqual(rc8, this.e)) {
            if (!Intrinsics.areEqual(this.f, rc8.b)) {
                kg8.c(str, 3, d.INSTANCE);
                return;
            }
            rc8 rc82 = this.e;
            this.e = rc8;
            List reversed = CollectionsKt.reversed(h(rc8.c));
            RecyclerView recyclerView = this.b;
            if (recyclerView != null && (itemAnimator = recyclerView.getItemAnimator()) != null) {
                itemAnimator.isRunning(new RecyclerView.ItemAnimator.ItemAnimatorFinishedListener(this, rc82, reversed) { // from class: com.oplus.aiunit.vision.kwf
                    public final /* synthetic */ PhotoIntelliFuncComponent b;
                    public final /* synthetic */ rc8 c;
                    public final /* synthetic */ List d;

                    {
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.ItemAnimatorFinishedListener
                    public final void onAnimationsFinished() {
                        boolean z;
                        boolean z2;
                        boolean z3;
                        boolean z4;
                        List<FuncItem> list;
                        List<FuncItem> list2;
                        rc8 rc83 = rc8.this;
                        Intrinsics.checkNotNullParameter(rc83, "$info");
                        PhotoIntelliFuncComponent photoIntelliFuncComponent = this.b;
                        Intrinsics.checkNotNullParameter(photoIntelliFuncComponent, "this$0");
                        List<? extends c> list3 = this.d;
                        Intrinsics.checkNotNullParameter(list3, "$funcList");
                        if (Intrinsics.areEqual(rc83, photoIntelliFuncComponent.e)) {
                            boolean z5 = false;
                            rc8 rc84 = this.c;
                            if (rc84 == null || (list2 = rc84.c) == null || !(!list2.isEmpty())) {
                                z = false;
                            } else {
                                z = true;
                            }
                            cla<PhotoFragment, PhotoViewModel> cla = photoIntelliFuncComponent.f14393a;
                            if (z || !(!list3.isEmpty())) {
                                if (rc84 == null || (list = rc84.c) == null || !(!list.isEmpty())) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (!z2 || !list3.isEmpty()) {
                                    IntelliFuncTrackDataHelper.e(list3);
                                    FuncAdapter funcAdapter = photoIntelliFuncComponent.c;
                                    if (funcAdapter != null) {
                                        RecyclerView recyclerView2 = photoIntelliFuncComponent.b;
                                        if (recyclerView2 != null) {
                                            if (recyclerView2.getVisibility() == 0) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (z4) {
                                                z3 = true;
                                                funcAdapter.z(list3, z3);
                                            }
                                        }
                                        z3 = false;
                                        funcAdapter.z(list3, z3);
                                    }
                                    if (Intrinsics.areEqual(cla.B0().I().l.getValue(), Boolean.TRUE) && !list3.isEmpty()) {
                                        z5 = true;
                                    }
                                    photoIntelliFuncComponent.b(z5);
                                    return;
                                }
                                twf twf = new twf(photoIntelliFuncComponent);
                                tc8 tc8 = photoIntelliFuncComponent.d;
                                if (tc8 == null) {
                                    twf.invoke();
                                } else {
                                    tc8.a(false, null, twf);
                                }
                            } else {
                                IntelliFuncTrackDataHelper.e(list3);
                                if (Intrinsics.areEqual(cla.B0().I().l.getValue(), Boolean.TRUE)) {
                                    FuncAdapter funcAdapter2 = photoIntelliFuncComponent.c;
                                    if (funcAdapter2 != null) {
                                        funcAdapter2.z(list3, false);
                                    }
                                    RecyclerView recyclerView3 = photoIntelliFuncComponent.b;
                                    if (recyclerView3 != null) {
                                        recyclerView3.post(new yb0(photoIntelliFuncComponent, list3, 1));
                                        return;
                                    }
                                    return;
                                }
                                tc8 tc82 = photoIntelliFuncComponent.d;
                                if (tc82 != null) {
                                    swf swf = new swf(photoIntelliFuncComponent, list3);
                                    Intrinsics.checkNotNullParameter(swf, "doEnd");
                                    if (!tc82.c.get()) {
                                        swf.invoke();
                                    } else {
                                        tc82.e.add(swf);
                                    }
                                }
                            }
                        } else {
                            kg8.H(photoIntelliFuncComponent.g, 3, PhotoIntelliFuncComponent.e.INSTANCE);
                        }
                    }
                });
            }
        }
    }

    public final void e(OverlayConstraintLayout overlayConstraintLayout) {
        Intrinsics.checkNotNullParameter(overlayConstraintLayout, "view");
        cla<PhotoFragment, PhotoViewModel> cla = this.f14393a;
        if (cla.P() != null) {
            RecyclerView recyclerView = (RecyclerView) overlayConstraintLayout.findViewById(R$id.vs_intelli_func);
            recyclerView.setHasFixedSize(true);
            recyclerView.setClipToPadding(false);
            recyclerView.setLayoutManager(new FuncLayoutManager());
            Intrinsics.checkNotNull(recyclerView);
            recyclerView.setItemAnimator(new NormalFuncItemAnimator(recyclerView));
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FuncAdapter funcAdapter = new FuncAdapter(context, false);
            this.c = funcAdapter;
            recyclerView.setAdapter(funcAdapter);
            this.b = recyclerView;
            this.d = new tc8(recyclerView);
            a();
            cla.B0().T().n.observe(this, new f(new Function1<rc8, Unit>(this) { // from class: com.oplus.aiunit.vision.pwf
                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(rc8 rc8) {
                    invoke(rc8);
                    return Unit.INSTANCE;
                }

                public final void invoke(rc8 rc8) {
                    Intrinsics.checkNotNullParameter(rc8, "p0");
                    ((PhotoIntelliFuncComponent) this.receiver).d(rc8);
                }
            }));
            cla.B0().I().l.observe(this, new f(new Function1<Boolean, Unit>(this) { // from class: com.oplus.aiunit.vision.qwf
                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    PhotoIntelliFuncComponent photoIntelliFuncComponent = (PhotoIntelliFuncComponent) this.receiver;
                    rc8 rc8 = photoIntelliFuncComponent.e;
                    String str = rc8 != null ? rc8.b : null;
                    cla<PhotoFragment, PhotoViewModel> cla2 = photoIntelliFuncComponent.f14393a;
                    PhotoItemViewData f2 = e7j.f(cla2.B0().H());
                    boolean areEqual = Intrinsics.areEqual(str, f2 != null ? f2.c : null);
                    FuncAdapter funcAdapter2 = photoIntelliFuncComponent.c;
                    boolean z2 = false;
                    boolean z3 = (funcAdapter2 != null ? funcAdapter2.getItemCount() : 0) > 0;
                    boolean z4 = cla2.B0().I().s && areEqual && z3;
                    if (z4 && z) {
                        PhotoIntelliFuncComponent.c(photoIntelliFuncComponent, null, 3);
                    } else if (z4) {
                        owf owf = new owf(photoIntelliFuncComponent);
                        tc8 tc8 = photoIntelliFuncComponent.d;
                        if (tc8 == null) {
                            owf.invoke();
                        } else {
                            tc8.a(false, null, owf);
                        }
                    } else {
                        if (z && z3) {
                            z2 = true;
                        }
                        photoIntelliFuncComponent.b(z2);
                    }
                }
            }));
        }
    }

    public final void f() {
        int intValue = this.f14393a.w1().k().k.f14056a.intValue();
        Integer num = this.h;
        if (num == null || num.intValue() != intValue) {
            this.h = Integer.valueOf(intValue);
            rc8 rc8 = this.e;
            if (rc8 != null) {
                List<? extends c> reversed = CollectionsKt.reversed(h(rc8.c));
                FuncAdapter funcAdapter = this.c;
                if (funcAdapter != null) {
                    funcAdapter.z(reversed, false);
                }
            }
        }
    }

    public final void g(float f2, float f3) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            if (ResourceUtils.e(this.f14393a.P())) {
                f2 = -f2;
            }
            recyclerView.setTranslationX(f2);
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setTranslationY(f3);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.f14393a.d();
    }

    public final ArrayList h(List list) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(list, "funcItems");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            FuncItem funcItem = (FuncItem) obj2;
            if ((funcItem instanceof FuncItem.i) || (funcItem instanceof FuncItem.m) || (funcItem instanceof FuncItem.e)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FuncItem funcItem2 = (FuncItem) it.next();
            boolean z2 = funcItem2 instanceof FuncItem.f;
            cla<PhotoFragment, PhotoViewModel> cla = this.f14393a;
            if (z2) {
                obj = new c.e(cla.B0());
            } else if (funcItem2 instanceof FuncItem.n) {
                obj = new c.l(cla.B0());
            } else if (funcItem2 instanceof FuncItem.j) {
                obj = new c.h(cla.B0());
            } else if (funcItem2 instanceof FuncItem.h) {
                obj = new c.g(cla.B0());
            } else if (funcItem2 instanceof FuncItem.k) {
                obj = new c.i(cla.B0());
            } else if (funcItem2 instanceof FuncItem.c) {
                obj = new c.C0843c(cla.B0());
            } else if (funcItem2 instanceof FuncItem.d) {
                obj = new c.d(cla.B0());
            } else if (funcItem2 instanceof FuncItem.l) {
                obj = new c.j(cla.B0());
            } else if (funcItem2 instanceof FuncItem.g) {
                obj = new c.f(cla.B0());
            } else if (funcItem2 instanceof FuncItem.b) {
                obj = new c.b(cla.B0());
            } else if (funcItem2 instanceof FuncItem.a) {
                obj = new c.a(cla.B0());
            } else {
                obj = null;
            }
            if (obj != null) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
