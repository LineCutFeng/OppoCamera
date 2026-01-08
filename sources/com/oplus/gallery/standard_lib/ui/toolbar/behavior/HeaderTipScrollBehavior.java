package com.oplus.gallery.standard_lib.ui.toolbar.behavior;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.aiunit.vision.dv9;
import com.oplus.aiunit.vision.ev9;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.ru9;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.foundation.ui.R$id;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.gallery.standard_lib.ui.toolbar.behavior.HeaderTipScrollBehavior;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: HeaderTipScrollBehavior.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\nB\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/standard_lib/ui/toolbar/behavior/HeaderTipScrollBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "Lcom/google/android/material/appbar/AppBarLayout;", "Lcom/oplus/gallery/foundation/uikit/responsiveui/c;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", com.baidu.mapauto.auth.net.a.b, "libuikit_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nHeaderTipScrollBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderTipScrollBehavior.kt\ncom/oplus/gallery/standard_lib/ui/toolbar/behavior/HeaderTipScrollBehavior\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,542:1\n260#2:543\n260#2:544\n329#2,4:545\n260#2:550\n260#2:551\n260#2:552\n260#2:553\n315#2:554\n329#2,4:555\n316#2:559\n84#2:560\n315#2:561\n329#2,4:562\n316#2:566\n315#2:567\n329#2,4:568\n316#2:572\n1#3:549\n*S KotlinDebug\n*F\n+ 1 HeaderTipScrollBehavior.kt\ncom/oplus/gallery/standard_lib/ui/toolbar/behavior/HeaderTipScrollBehavior\n*L\n126#1:543\n177#1:544\n184#1:545,4\n239#1:550\n253#1:551\n280#1:552\n356#1:553\n360#1:554\n360#1:555,4\n360#1:559\n366#1:560\n423#1:561\n423#1:562,4\n423#1:566\n424#1:567\n424#1:568,4\n424#1:572\n*E\n"})
/* loaded from: classes10.dex */
public final class HeaderTipScrollBehavior extends CoordinatorLayout.Behavior<AppBarLayout> implements com.oplus.gallery.foundation.uikit.responsiveui.c {
    public static final Lazy<LinearInterpolator> t = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<PathInterpolator> u = LazyKt.lazy(c.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final Context f15568a;
    public RecyclerView b;
    public boolean c;
    public ViewGroup d;
    public int h;
    public AppBarLayout k;
    public int l;
    public final ValueAnimator m;
    public Function0<Unit> n;
    public Function0<Unit> o;
    public Function0<Unit> p;
    public int e = -1;
    public final int[] f = new int[2];
    public int g = -1;
    public final Lazy i = LazyKt.lazy(new e(this));
    public boolean j = true;
    public final ru9 q = new ru9(this);
    public final HeaderTipScrollBehavior$itemOnTouchListener$1 r = new HeaderTipScrollBehavior$itemOnTouchListener$1(this);
    public final HeaderTipScrollBehavior$scrollStateListener$1 s = new HeaderTipScrollBehavior$scrollStateListener$1(this);

    /* compiled from: HeaderTipScrollBehavior.kt */
    /* loaded from: classes10.dex */
    public static final class a implements Interpolator {

        /* renamed from: a  reason: collision with root package name */
        public static final C1020a f15569a;
        public static final float b;
        public static final float c;

        /* compiled from: HeaderTipScrollBehavior.kt */
        /* renamed from: com.oplus.gallery.standard_lib.ui.toolbar.behavior.HeaderTipScrollBehavior$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C1020a {
            public static final float a(C1020a aVar, float f) {
                float f2 = f * 8.0f;
                if (f2 < 1.0f) {
                    return f2 - (1.0f - ((float) Math.exp(-((double) f2))));
                }
                return kw5.a(1.0f, (float) Math.exp((double) (1.0f - f2)), 0.63212055f, 0.36787945f);
            }
        }

        static {
            C1020a aVar = new C1020a();
            f15569a = aVar;
            float a2 = 1.0f / C1020a.a(aVar, 1.0f);
            b = a2;
            c = 1.0f - (C1020a.a(aVar, 1.0f) * a2);
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float a2 = C1020a.a(f15569a, f) * b;
            if (a2 > 0.0f) {
                return a2 + c;
            }
            return a2;
        }
    }

    /* compiled from: HeaderTipScrollBehavior.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<LinearInterpolator> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final LinearInterpolator invoke() {
            return new LinearInterpolator();
        }
    }

    /* compiled from: HeaderTipScrollBehavior.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<PathInterpolator> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final PathInterpolator invoke() {
            return new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
        }
    }

    /* compiled from: HeaderTipScrollBehavior.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ HeaderTipScrollBehavior this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(HeaderTipScrollBehavior headerTipScrollBehavior) {
            super(1);
            this.this$0 = headerTipScrollBehavior;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            HeaderTipScrollBehavior headerTipScrollBehavior = this.this$0;
            if (headerTipScrollBehavior.d != null) {
                headerTipScrollBehavior.j = true;
                headerTipScrollBehavior.e = -1;
                headerTipScrollBehavior.g = -1;
                headerTipScrollBehavior.f(-2, false);
            }
        }
    }

    /* compiled from: HeaderTipScrollBehavior.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ HeaderTipScrollBehavior this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(HeaderTipScrollBehavior headerTipScrollBehavior) {
            super(0);
            this.this$0 = headerTipScrollBehavior;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.f15568a.getResources().getDimensionPixelSize(R$dimen.common_toolbar_category_top_padding));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderTipScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15568a = context;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(ofFloat, "ofFloat(...)");
        this.m = ofFloat;
    }

    public static final ObjectAnimator b(HeaderTipScrollBehavior headerTipScrollBehavior, View view, float f, float f2, long j) {
        headerTipScrollBehavior.getClass();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", f, f2);
        ofFloat.setDuration(j);
        ofFloat.setInterpolator(t.getValue());
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
        return ofFloat;
    }

    public static final void c(HeaderTipScrollBehavior headerTipScrollBehavior, View view, View view2) {
        ViewGroup viewGroup = headerTipScrollBehavior.d;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        view2.setAlpha(1.0f);
        view2.setId(R$id.card_case_header_tips);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -2;
    }

    public static final void d(HeaderTipScrollBehavior headerTipScrollBehavior) {
        boolean z;
        RecyclerView recyclerView;
        boolean z2;
        int i;
        float f;
        RecyclerView recyclerView2;
        ViewGroup viewGroup;
        int i2;
        long j;
        boolean z3;
        int i3;
        int i4;
        int i5;
        View view;
        ViewGroup viewGroup2 = headerTipScrollBehavior.d;
        if (viewGroup2 != null) {
            if (viewGroup2.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && viewGroup2.getHeight() > 0 && viewGroup2.getHeight() < headerTipScrollBehavior.e && (recyclerView = headerTipScrollBehavior.b) != null && !headerTipScrollBehavior.e()) {
                RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(0);
                int[] iArr = headerTipScrollBehavior.f;
                if (!(findViewHolderForAdapterPosition == null || (view = findViewHolderForAdapterPosition.itemView) == null)) {
                    view.getLocationInWindow(iArr);
                }
                int i6 = iArr[1];
                if (i6 - headerTipScrollBehavior.g < 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                kg8.c("HeaderTipScrollBehavior", 5, new dv9(i6, headerTipScrollBehavior));
                int i7 = headerTipScrollBehavior.h;
                if (i6 < headerTipScrollBehavior.e + i7 && i6 > i7) {
                    int height = viewGroup2.getHeight();
                    float alpha = viewGroup2.getAlpha();
                    if (z2) {
                        i = 0;
                        f = 0.0f;
                    } else {
                        i = headerTipScrollBehavior.e;
                        f = 1.0f;
                    }
                    ValueAnimator valueAnimator = headerTipScrollBehavior.m;
                    valueAnimator.cancel();
                    valueAnimator.removeAllUpdateListeners();
                    valueAnimator.setInterpolator(new a());
                    int i8 = i - height;
                    RecyclerView recyclerView3 = headerTipScrollBehavior.b;
                    if (recyclerView3 != null) {
                        i2 = height;
                        double d2 = (double) 0;
                        int abs = (int) Math.abs(d2);
                        recyclerView2 = recyclerView;
                        viewGroup = viewGroup2;
                        int abs2 = (int) Math.abs((double) i8);
                        if (abs > abs2) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        int sqrt = (int) Math.sqrt(d2);
                        int sqrt2 = (int) Math.sqrt((double) ((i8 * i8) + 0));
                        if (z3) {
                            i3 = recyclerView3.getWidth();
                        } else {
                            i3 = recyclerView3.getHeight();
                        }
                        int i9 = i3 / 2;
                        float f2 = (float) i3;
                        float f3 = (float) i9;
                        float sin = (((float) Math.sin((double) ((((float) Math.min(1.0d, (double) ((((float) sqrt2) * 1.0f) / f2))) - 0.5f) * 0.47123894f))) * f3) + f3;
                        if (sqrt > 0) {
                            i4 = (int) (Math.round(Math.abs((double) (sin / ((float) sqrt))) * ((double) 1000)) * ((long) 4));
                        } else {
                            if (z3) {
                                i5 = abs;
                            } else {
                                i5 = abs2;
                            }
                            i4 = (int) (((((float) i5) / f2) + ((float) 1)) * ((float) 300));
                        }
                        j = (long) Math.min((double) i4, 2000.0d);
                    } else {
                        recyclerView2 = recyclerView;
                        viewGroup = viewGroup2;
                        i2 = height;
                        j = 0;
                    }
                    valueAnimator.setDuration(j);
                    valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(i2, i, alpha, f, headerTipScrollBehavior, recyclerView2, viewGroup, ((float) RangesKt.coerceAtLeast(headerTipScrollBehavior.e / 2, 1)) * 1.0f) { // from class: com.oplus.aiunit.vision.tu9

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ int f10524a;
                        public final /* synthetic */ int b;
                        public final /* synthetic */ float c;
                        public final /* synthetic */ float d;
                        public final /* synthetic */ HeaderTipScrollBehavior e;
                        public final /* synthetic */ RecyclerView f;
                        public final /* synthetic */ ViewGroup g;
                        public final /* synthetic */ float h;

                        {
                            this.f10524a = r1;
                            this.b = r2;
                            this.c = r3;
                            this.d = r4;
                            this.e = r5;
                            this.f = r6;
                            this.g = r7;
                            this.h = r8;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            Lazy<LinearInterpolator> lazy = HeaderTipScrollBehavior.t;
                            HeaderTipScrollBehavior headerTipScrollBehavior2 = this.e;
                            Intrinsics.checkNotNullParameter(headerTipScrollBehavior2, "this$0");
                            RecyclerView recyclerView4 = this.f;
                            Intrinsics.checkNotNullParameter(recyclerView4, "$scrollView");
                            ViewGroup viewGroup3 = this.g;
                            Intrinsics.checkNotNullParameter(viewGroup3, "$tips");
                            Intrinsics.checkNotNullParameter(valueAnimator2, "it");
                            Object animatedValue = valueAnimator2.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                            float floatValue = ((Float) animatedValue).floatValue();
                            int i10 = this.f10524a;
                            float f4 = (float) i10;
                            float f5 = (((float) (this.b - i10)) * floatValue) + f4;
                            float f6 = this.d;
                            float f7 = this.c;
                            float a2 = kw5.a(f6, f7, floatValue, f7);
                            headerTipScrollBehavior2.f((int) f5, false);
                            recyclerView4.setTranslationY(f5 - f4);
                            if (f5 <= this.h) {
                                a2 = 0.0f;
                            }
                            viewGroup3.setAlpha(a2);
                        }
                    });
                    valueAnimator.start();
                    kg8.c("HeaderTipScrollBehavior", 5, new ev9(j, i, i2));
                }
            }
        }
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        com.oplus.gallery.foundation.uikit.responsiveui.b.a(bVar, new d(this));
    }

    public final boolean e() {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = this.b;
        BaseListAdapter baseListAdapter = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if (adapter instanceof BaseListAdapter) {
            baseListAdapter = (BaseListAdapter) adapter;
        }
        if (baseListAdapter == null || baseListAdapter.L() != 0) {
            return false;
        }
        return true;
    }

    public final void f(int i, boolean z) {
        ViewGroup viewGroup = this.d;
        if (viewGroup == null) {
            return;
        }
        if (i != viewGroup.getHeight() || z) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
                ((LinearLayout.LayoutParams) layoutParams2).height = i;
                viewGroup.setLayoutParams(layoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        RecyclerView recyclerView = this.b;
        com.oplus.gallery.foundation.uikit.responsiveui.d dVar = null;
        if (recyclerView != null) {
            recyclerView.setOnScrollChangeListener(null);
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.removeOnItemTouchListener(this.r);
        }
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 != null) {
            recyclerView3.removeOnScrollListener(this.s);
        }
        this.b = null;
        Context context = this.f15568a;
        if (context instanceof com.oplus.gallery.foundation.uikit.responsiveui.d) {
            dVar = (com.oplus.gallery.foundation.uikit.responsiveui.d) context;
        }
        if (dVar != null) {
            dVar.l(this);
        }
        this.c = false;
        this.j = true;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0107  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onLayoutChild(androidx.coordinatorlayout.widget.CoordinatorLayout r5, com.google.android.material.appbar.AppBarLayout r6, int r7) {
        /*
        // Method dump skipped, instructions count: 288
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.standard_lib.ui.toolbar.behavior.HeaderTipScrollBehavior.onLayoutChild(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int):boolean");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, android.view.View, int, int] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
        boolean z;
        boolean z2;
        int i3;
        int i4;
        boolean z3;
        AppBarLayout appBarLayout2 = appBarLayout;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(appBarLayout2, "appBarLayout");
        Intrinsics.checkNotNullParameter(view, "directTargetChild");
        Intrinsics.checkNotNullParameter(view2, TypedValues.AttributesType.S_TARGET);
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int[] iArr = new int[2];
            appBarLayout2.getLocationInWindow(iArr);
            ViewGroup viewGroup = this.d;
            if (viewGroup != null) {
                if (viewGroup.getAlpha() == 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Lazy lazy = this.i;
                if (!z2) {
                    if (viewGroup.getVisibility() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        i4 = appBarLayout2.getMeasuredHeight();
                        i3 = ((Number) lazy.getValue()).intValue();
                        this.g = i3 + i4 + iArr[1];
                    }
                }
                i4 = appBarLayout2.getMeasuredHeight() - viewGroup.getHeight();
                i3 = ((Number) lazy.getValue()).intValue();
                this.g = i3 + i4 + iArr[1];
            }
        }
        return false;
    }
}
