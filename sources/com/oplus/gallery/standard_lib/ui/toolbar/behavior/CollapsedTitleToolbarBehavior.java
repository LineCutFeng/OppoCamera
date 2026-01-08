package com.oplus.gallery.standard_lib.ui.toolbar.behavior;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.aiunit.vision.f4l;
import com.oplus.aiunit.vision.u4l;
import com.oplus.aiunit.vision.zqk;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.standard_lib.ui.toolbar.behavior.CollapsedTitleToolbarBehavior;
import com.support.appcompat.R$attr;
import com.support.preference.R$id;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollapsedTitleToolbarBehavior.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\tB\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/standard_lib/ui/toolbar/behavior/CollapsedTitleToolbarBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "Lcom/google/android/material/appbar/AppBarLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", com.baidu.mapauto.auth.net.a.b, "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCollapsedTitleToolbarBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollapsedTitleToolbarBehavior.kt\ncom/oplus/gallery/standard_lib/ui/toolbar/behavior/CollapsedTitleToolbarBehavior\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,295:1\n55#2,2:296\n58#2:299\n260#3:298\n329#3,4:300\n329#3,4:304\n*S KotlinDebug\n*F\n+ 1 CollapsedTitleToolbarBehavior.kt\ncom/oplus/gallery/standard_lib/ui/toolbar/behavior/CollapsedTitleToolbarBehavior\n*L\n211#1:296,2\n211#1:299\n212#1:298\n261#1:300,4\n272#1:304,4\n*E\n"})
/* loaded from: classes10.dex */
public final class CollapsedTitleToolbarBehavior extends CoordinatorLayout.Behavior<AppBarLayout> {

    /* renamed from: a  reason: collision with root package name */
    public COUIToolbar f15565a;
    public View b;
    public TextView c;
    public View d;
    public int e;
    public int f;
    public int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public int r;
    public int s;
    public final int[] t = new int[2];
    public final boolean u = true;
    public final Lazy v = LazyKt.lazy(c.INSTANCE);
    public final Lazy w = LazyKt.lazy(new b(this));
    public final CollapsedTitleToolbarBehavior$mScrollListener$1 x = new CollapsedTitleToolbarBehavior$mScrollListener$1(this);

    /* compiled from: CollapsedTitleToolbarBehavior.kt */
    /* loaded from: classes10.dex */
    public final class a extends zqk {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.aiunit.vision.zqk, com.oplus.aiunit.vision.t4l
        public final void onSpringUpdate(f4l f4l) {
            Intrinsics.checkNotNullParameter(f4l, "spring");
            CollapsedTitleToolbarBehavior collapsedTitleToolbarBehavior = CollapsedTitleToolbarBehavior.this;
            if (collapsedTitleToolbarBehavior.r != ((int) CollapsedTitleToolbarBehavior.b(collapsedTitleToolbarBehavior).f)) {
                View view = collapsedTitleToolbarBehavior.b;
                if (view != null) {
                    view.scrollBy(0, ((int) f4l.c.f3991a) - collapsedTitleToolbarBehavior.r);
                }
                collapsedTitleToolbarBehavior.r = (int) CollapsedTitleToolbarBehavior.b(collapsedTitleToolbarBehavior).c.f3991a;
                return;
            }
            CollapsedTitleToolbarBehavior.b(collapsedTitleToolbarBehavior).c();
        }
    }

    /* compiled from: CollapsedTitleToolbarBehavior.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<f4l> {
        final /* synthetic */ CollapsedTitleToolbarBehavior this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CollapsedTitleToolbarBehavior collapsedTitleToolbarBehavior) {
            super(0);
            this.this$0 = collapsedTitleToolbarBehavior;
        }

        @Override // kotlin.jvm.functions.Function0
        public final f4l invoke() {
            Object value = this.this$0.v.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            f4l b = ((u4l) value).b();
            b.a(new a());
            return b;
        }
    }

    /* compiled from: CollapsedTitleToolbarBehavior.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<u4l> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final u4l invoke() {
            return u4l.e();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CollapsedTitleToolbarBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.h = resources.getDimensionPixelOffset(R$dimen.common_toolbar_divider_margin_horizontal);
        this.i = resources.getDimensionPixelOffset(R$dimen.common_toolbar_category_top_padding);
        this.j = resources.getDimensionPixelOffset(R$dimen.common_toolbar_divider_alpha_change_distance);
        this.k = resources.getDimensionPixelOffset(R$dimen.common_toolbar_divider_width_change_distance);
        this.l = resources.getDimensionPixelOffset(R$dimen.common_toolbar_divider_width_change_start_offset2);
        this.m = resources.getDimensionPixelOffset(R$dimen.common_toolbar_large_title_alpha_change_distance);
        this.n = resources.getDimensionPixelOffset(R$dimen.common_toolbar_large_title_margin_top_change_distance);
        this.o = resources.getDimensionPixelOffset(R$dimen.common_toolbar_title_alpha_change_distance);
        this.p = resources.getDimensionPixelOffset(R$dimen.common_toolbar_title_alpha_change_start_offset);
        this.q = COUIContextUtil.getAttrColor(context, R$attr.couiColorPrimaryNeutral);
    }

    public static final f4l b(CollapsedTitleToolbarBehavior collapsedTitleToolbarBehavior) {
        Object value = collapsedTitleToolbarBehavior.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (f4l) value;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, android.view.View, int, int] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
        boolean z;
        COUIRecyclerView cOUIRecyclerView;
        int i3;
        AppBarLayout appBarLayout2 = appBarLayout;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "parent");
        Intrinsics.checkNotNullParameter(appBarLayout2, "appbar");
        Intrinsics.checkNotNullParameter(view, "directTargetChild");
        Intrinsics.checkNotNullParameter(view2, TypedValues.AttributesType.S_TARGET);
        if ((i & 2) == 0 || coordinatorLayout.getHeight() - view.getHeight() > appBarLayout2.getHeight()) {
            z = false;
        } else {
            z = true;
        }
        if (z && this.e <= 0) {
            this.f15565a = (COUIToolbar) appBarLayout2.findViewById(R$id.toolbar);
            this.b = view2;
            this.d = appBarLayout2.findViewById(com.oplus.gallery.foundation.ui.R$id.divider);
            TextView textView = (TextView) appBarLayout2.findViewById(com.oplus.gallery.foundation.ui.R$id.title);
            this.c = textView;
            if (textView != null) {
                this.e = appBarLayout2.getMeasuredHeight() + this.i;
                int measuredHeight = appBarLayout2.getMeasuredHeight();
                View view3 = this.d;
                if (view3 != null) {
                    i3 = view3.getHeight();
                } else {
                    i3 = 0;
                }
                this.f = measuredHeight - i3;
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
                if (((LinearLayout.LayoutParams) ((AppBarLayout.LayoutParams) layoutParams)).topMargin == (-textView.getHeight())) {
                    this.e = textView.getHeight() + this.e;
                } else {
                    this.f -= textView.getHeight();
                }
                this.g = textView.getHeight() + this.f;
                this.s = this.e - textView.getHeight();
            }
            View view4 = this.b;
            if (view4 != null) {
                view4.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.qi4
                    @Override // android.view.View.OnScrollChangeListener
                    public final void onScrollChange(View view5, int i4, int i5, int i6, int i7) {
                        ViewGroup viewGroup;
                        Unit unit;
                        int i8;
                        int i9;
                        boolean z2;
                        CollapsedTitleToolbarBehavior collapsedTitleToolbarBehavior = CollapsedTitleToolbarBehavior.this;
                        Intrinsics.checkNotNullParameter(collapsedTitleToolbarBehavior, "this$0");
                        View view6 = collapsedTitleToolbarBehavior.b;
                        if (view6 instanceof ViewGroup) {
                            viewGroup = (ViewGroup) view6;
                        } else {
                            viewGroup = null;
                        }
                        if (viewGroup != null) {
                            int childCount = viewGroup.getChildCount();
                            int i10 = 0;
                            while (true) {
                                if (i10 >= childCount) {
                                    break;
                                }
                                View childAt = viewGroup.getChildAt(i10);
                                if (childAt.getVisibility() == 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    view6 = childAt;
                                    break;
                                }
                                i10++;
                            }
                        }
                        int[] iArr = collapsedTitleToolbarBehavior.t;
                        if (view6 != null) {
                            view6.getLocationOnScreen(iArr);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        if (unit != null) {
                            boolean z3 = collapsedTitleToolbarBehavior.u;
                            if (z3) {
                                i9 = collapsedTitleToolbarBehavior.e;
                                i8 = iArr[1];
                            } else {
                                i9 = collapsedTitleToolbarBehavior.s;
                                i8 = iArr[1];
                            }
                            int i11 = i9 - i8;
                            COUIToolbar cOUIToolbar = collapsedTitleToolbarBehavior.f15565a;
                            if (cOUIToolbar != null) {
                                if (z3) {
                                    int i12 = collapsedTitleToolbarBehavior.o;
                                    float f = (float) i12;
                                    if (f <= 0.0f) {
                                        kg8.o("BehaviorHelper", "calculateProgress. range should > 0f", null);
                                    }
                                    int floatValue = (int) (((float) 255) * (((Number) tgc.f(Integer.valueOf(i11 - collapsedTitleToolbarBehavior.p), 0, Integer.valueOf(i12))).floatValue() / f));
                                    int i13 = collapsedTitleToolbarBehavior.q;
                                    cOUIToolbar.setTitleTextColor(Color.argb(floatValue, Color.red(i13), Color.green(i13), Color.blue(i13)));
                                }
                                TextView textView2 = collapsedTitleToolbarBehavior.c;
                                if (textView2 != null) {
                                    if (z3) {
                                        textView2.setAlpha(1.0f - k12.a(i11, 0, collapsedTitleToolbarBehavior.m));
                                        float a2 = k12.a(i11, 0, collapsedTitleToolbarBehavior.n);
                                        ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
                                        if (layoutParams2 != null) {
                                            AppBarLayout.LayoutParams layoutParams3 = (AppBarLayout.LayoutParams) layoutParams2;
                                            ((LinearLayout.LayoutParams) layoutParams3).topMargin = -((int) (((float) ((LinearLayout.LayoutParams) layoutParams3).height) * a2));
                                            textView2.setLayoutParams(layoutParams3);
                                        } else {
                                            throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
                                        }
                                    }
                                    View view7 = collapsedTitleToolbarBehavior.d;
                                    if (view7 != null) {
                                        float a3 = k12.a(i11, collapsedTitleToolbarBehavior.l, collapsedTitleToolbarBehavior.k);
                                        ViewGroup.LayoutParams layoutParams4 = view7.getLayoutParams();
                                        if (layoutParams4 != null) {
                                            AppBarLayout.LayoutParams layoutParams5 = (AppBarLayout.LayoutParams) layoutParams4;
                                            int i14 = (int) ((((float) 1) - a3) * ((float) collapsedTitleToolbarBehavior.h));
                                            layoutParams5.setMargins(i14, ((LinearLayout.LayoutParams) layoutParams5).topMargin, i14, ((LinearLayout.LayoutParams) layoutParams5).bottomMargin);
                                            view7.setLayoutParams(layoutParams5);
                                            view7.setAlpha(k12.a(i11, 0, collapsedTitleToolbarBehavior.j));
                                            return;
                                        }
                                        throw new NullPointerException("null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
                                    }
                                }
                            }
                        }
                    }
                });
            }
            View view5 = this.b;
            if (view5 instanceof COUIRecyclerView) {
                cOUIRecyclerView = (COUIRecyclerView) view5;
            } else {
                cOUIRecyclerView = null;
            }
            if (cOUIRecyclerView != null) {
                cOUIRecyclerView.addOnScrollListener(this.x);
            }
        }
        return false;
    }
}
