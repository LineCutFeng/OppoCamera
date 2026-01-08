package com.coloros.gallery3d.app.sidepane.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.sidenavigation.COUISideNavigationBar;
import com.oplus.aiunit.vision.gmk;
import com.oplus.aiunit.vision.hmk;
import com.oplus.aiunit.vision.imk;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kma;
import com.oplus.aiunit.vision.lma;
import com.oplus.aiunit.vision.qi8;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SidePaneLayout.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010\"\u001a\u00020\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\n\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002R!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\f8BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001b\u0010\u001a\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001d\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u001c\u0010\u0019¨\u0006%"}, d2 = {"Lcom/coloros/gallery3d/app/sidepane/ui/SidePaneLayout;", "Lcom/coui/appcompat/sidenavigation/COUISideNavigationBar;", "", "getDrawerViewPaddingTop", "()Ljava/lang/Integer;", "Lcom/oplus/gallery/basebiz/sidepane/SidePaneState;", "getSidePaneState", "getSidePaneSlideWidth", "getFinalState", "getState", "Landroid/graphics/Point;", "getWindowSize", "", "Lcom/oplus/aiunit/vision/lma;", com.baidu.mapauto.auth.net.a.b, "Lkotlin/Lazy;", "getStateListeners", "()Ljava/util/List;", "stateListeners", "Lcom/oplus/aiunit/vision/kma;", "b", "getSlideListeners", "slideListeners", "j", "getDrawerWidthInTemporaryMode", "()I", "drawerWidthInTemporaryMode", "k", "getMaxDrawerWidth", "maxDrawerWidth", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSidePaneLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SidePaneLayout.kt\ncom/coloros/gallery3d/app/sidepane/ui/SidePaneLayout\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,483:1\n1855#2,2:484\n1855#2,2:486\n1855#2,2:488\n1855#2,2:490\n*S KotlinDebug\n*F\n+ 1 SidePaneLayout.kt\ncom/coloros/gallery3d/app/sidepane/ui/SidePaneLayout\n*L\n168#1:484,2\n187#1:486,2\n194#1:488,2\n298#1:490,2\n*E\n"})
/* loaded from: classes5.dex */
public final class SidePaneLayout extends COUISideNavigationBar {
    public static final /* synthetic */ int n = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f1293a;
    public final Lazy b;
    public SidePaneState c;
    public SidePaneState d;
    public boolean e;
    public boolean f;
    public boolean g;
    public SidePaneState h;
    public boolean i;
    public final Lazy j;
    public final Lazy k;
    public Point l;
    public Integer m;

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f1294a;

        static {
            int[] iArr = new int[SidePaneState.values().length];
            try {
                iArr[SidePaneState.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f1294a = iArr;
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "closeDrawer Close Drawer";
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ SidePaneLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SidePaneLayout sidePaneLayout) {
            super(0);
            this.this$0 = sidePaneLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(2131167560));
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class d extends Lambda implements Function0<Point> {
        final /* synthetic */ SidePaneLayout this$0;

        /* compiled from: SidePaneLayout.kt */
        /* loaded from: classes5.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "getWindowSize: windowSize is null";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SidePaneLayout sidePaneLayout) {
            super(0);
            this.this$0 = sidePaneLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Point invoke() {
            WindowManager windowManager;
            WindowMetrics currentWindowMetrics;
            Rect bounds;
            Context context = this.this$0.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null && (windowManager = activity.getWindowManager()) != null && (currentWindowMetrics = windowManager.getCurrentWindowMetrics()) != null && (bounds = currentWindowMetrics.getBounds()) != null) {
                return new Point(bounds.width(), bounds.height());
            }
            kg8.c("SidePaneLayout", 3, a.INSTANCE);
            return null;
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ SidePaneState $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(SidePaneState sidePaneState) {
            super(0);
            this.$state = sidePaneState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initDrawerLayout  state=" + this.$state + ' ';
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        final /* synthetic */ SidePaneLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SidePaneLayout sidePaneLayout) {
            super(0);
            this.this$0 = sidePaneLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(2131167559));
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ SidePaneState $state;
        final /* synthetic */ SidePaneLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SidePaneLayout sidePaneLayout, SidePaneState sidePaneState) {
            super(0);
            this.this$0 = sidePaneLayout;
            this.$state = sidePaneState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyStateChanged: " + this.this$0.d + "->" + this.$state;
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ SidePaneLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(SidePaneLayout sidePaneLayout) {
            super(0);
            this.this$0 = sidePaneLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAttachedToWindow: " + this.this$0.d;
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Point $windowSize;
        final /* synthetic */ SidePaneLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(SidePaneLayout sidePaneLayout, Point point) {
            super(0);
            this.this$0 = sidePaneLayout;
            this.$windowSize = point;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onConfigurationChangedBefore: width=" + this.this$0.getDrawerViewWidth() + "->" + this.this$0.m + ",size=" + this.this$0.l + "->" + this.$windowSize;
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onLayout error. " + this.$it;
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ SidePaneLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(SidePaneLayout sidePaneLayout) {
            super(0);
            this.this$0 = sidePaneLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onPanelAnimStart:currentState=" + this.this$0.d + ",isIntercept=" + this.this$0.g;
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "openDrawer Open Drawer";
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class m extends Lambda implements Function0<List<kma>> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<kma> invoke() {
            return new ArrayList();
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class n extends Lambda implements Function0<List<lma>> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<lma> invoke() {
            return new ArrayList();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SidePaneLayout(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void b(SidePaneLayout sidePaneLayout) {
        int i2;
        Intrinsics.checkNotNullParameter(sidePaneLayout, "this$0");
        SidePaneState state = sidePaneLayout.getState();
        kg8.c("SidePaneLayout", 3, new imk(sidePaneLayout, state));
        View drawerView = sidePaneLayout.getDrawerView();
        if (a.f1294a[state.ordinal()] == 1) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        drawerView.setVisibility(i2);
        sidePaneLayout.r();
        sidePaneLayout.k();
    }

    public static final void c(SidePaneLayout sidePaneLayout, float f2) {
        SidePaneState finalState = sidePaneLayout.getFinalState();
        for (kma kma : sidePaneLayout.getSlideListeners()) {
            kma.y1(finalState, f2);
        }
    }

    public static final void f(SidePaneLayout sidePaneLayout) {
        sidePaneLayout.getClass();
        kg8.c("SidePaneLayout", 3, new hmk(sidePaneLayout));
        if (!sidePaneLayout.g && sidePaneLayout.e) {
            sidePaneLayout.r();
            sidePaneLayout.e = false;
            SidePaneState finalState = sidePaneLayout.getFinalState();
            for (kma kma : sidePaneLayout.getSlideListeners()) {
                kma.H(finalState);
            }
            sidePaneLayout.k();
        }
    }

    private final int getDrawerWidthInTemporaryMode() {
        return ((Number) this.j.getValue()).intValue();
    }

    private final SidePaneState getFinalState() {
        SidePaneState sidePaneState = this.h;
        if (sidePaneState == null) {
            return getState();
        }
        return sidePaneState;
    }

    private final int getMaxDrawerWidth() {
        return ((Number) this.k.getValue()).intValue();
    }

    private final List<kma> getSlideListeners() {
        return (List) this.b.getValue();
    }

    /* access modifiers changed from: private */
    public final SidePaneState getState() {
        SidePaneState sidePaneState = this.c;
        boolean z = false;
        if (sidePaneState != null && sidePaneState.isOpen()) {
            z = true;
        }
        if (!j()) {
            return SidePaneState.GONE;
        }
        if (z) {
            return SidePaneState.FLAT_OPEN;
        }
        return SidePaneState.FLAT_CLOSE;
    }

    /* access modifiers changed from: private */
    public final List<lma> getStateListeners() {
        return (List) this.f1293a.getValue();
    }

    private final Point getWindowSize() {
        return (Point) qi8.b("getWindowSize", new d(this));
    }

    @Override // com.coui.appcompat.sidenavigation.COUISideNavigationBar, androidx.drawerlayout.widget.DrawerLayout
    public final void closeDrawer(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "drawerView");
        kg8.c("SidePaneLayout", 3, b.INSTANCE);
        SidePaneState sidePaneState = SidePaneState.FLAT_CLOSE;
        if (getState() != SidePaneState.GONE) {
            this.c = sidePaneState;
        }
        if (this.e) {
            this.g = true;
            m();
        }
        super.closeDrawer(view, z);
    }

    public final void g(kma kma) {
        Intrinsics.checkNotNullParameter(kma, "slideListener");
        if (!getSlideListeners().contains(kma)) {
            getSlideListeners().add(kma);
        }
    }

    public final Integer getDrawerViewPaddingTop() {
        View drawerView = getDrawerView();
        if (drawerView != null) {
            return Integer.valueOf(drawerView.getPaddingTop());
        }
        return null;
    }

    public final int getSidePaneSlideWidth() {
        if (!getState().isOpen()) {
            return 0;
        }
        Integer num = this.m;
        if (num != null) {
            return num.intValue();
        }
        return getDrawerViewWidth();
    }

    public final SidePaneState getSidePaneState() {
        return getState();
    }

    public final void h(lma lma) {
        Intrinsics.checkNotNullParameter(lma, "stateListener");
        if (!getStateListeners().contains(lma)) {
            getStateListeners().add(lma);
        }
    }

    public final void i() {
        setParentChildHierarchy(false);
        SidePaneState state = getState();
        kg8.c("SidePaneLayout", 3, new e(state));
        if (state == SidePaneState.GONE) {
            View drawerView = getDrawerView();
            Intrinsics.checkNotNullExpressionValue(drawerView, "getDrawerView(...)");
            closeDrawer(drawerView, false);
            return;
        }
        View drawerView2 = getDrawerView();
        Intrinsics.checkNotNullExpressionValue(drawerView2, "getDrawerView(...)");
        openDrawer(drawerView2, false);
    }

    public final boolean j() {
        Point windowSize;
        if ((getContext() instanceof Activity) && (windowSize = getWindowSize()) != null) {
            return !COUIResponsiveUtils.isSmallScreen(getContext(), windowSize.x);
        }
        return false;
    }

    public final void k() {
        SidePaneState state = getState();
        kg8.c("SidePaneLayout", 3, new g(this, state));
        for (lma lma : getStateListeners()) {
            lma.e0(state, this.d);
        }
        this.d = state;
    }

    public final void l(AppUiResponder.b bVar) {
        int i2;
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        Point windowSize = getWindowSize();
        if (windowSize != null) {
            Point point = this.l;
            if (point == null || !Intrinsics.areEqual(point, windowSize)) {
                int i3 = windowSize.x;
                int i4 = windowSize.y;
                if (COUIResponsiveUtils.isSmallScreen(getContext(), i3)) {
                    i2 = getDrawerWidthInTemporaryMode();
                } else if (COUIResponsiveUtils.isMediumScreen(getContext(), i3, i4) || COUIResponsiveUtils.isLargeScreen(getContext(), i3, i4)) {
                    i2 = (int) Math.min((float) getMaxDrawerWidth(), ((float) i3) * 0.382f);
                } else {
                    i2 = 0;
                }
                this.m = Integer.valueOf(i2);
                kg8.c("SidePaneLayout", 3, new i(this, windowSize));
                this.l = windowSize;
            }
        }
    }

    public final void m() {
        kg8.c("SidePaneLayout", 3, new k(this));
        this.g = false;
        this.e = true;
        SidePaneState state = getState();
        this.h = state;
        for (kma kma : getSlideListeners()) {
            kma.A0(state);
        }
    }

    public final void n() {
        SidePaneState state = getState();
        if (!j()) {
            if (isDrawerOpening()) {
                View drawerView = getDrawerView();
                Intrinsics.checkNotNullExpressionValue(drawerView, "getDrawerView(...)");
                closeDrawer(drawerView, false);
            }
        } else if (this.f) {
            if (this.d == SidePaneState.GONE) {
                View drawerView2 = getDrawerView();
                Intrinsics.checkNotNullExpressionValue(drawerView2, "getDrawerView(...)");
                openDrawer(drawerView2, false);
            }
            this.f = false;
        } else if (state.isOpen() && !isDrawerOpening()) {
            View drawerView3 = getDrawerView();
            Intrinsics.checkNotNullExpressionValue(drawerView3, "getDrawerView(...)");
            openDrawer(drawerView3, false);
        } else if (state.isClose() && isDrawerOpening()) {
            View drawerView4 = getDrawerView();
            Intrinsics.checkNotNullExpressionValue(drawerView4, "getDrawerView(...)");
            closeDrawer(drawerView4, false);
        }
    }

    public final void o() {
        getStateListeners().clear();
        getSlideListeners().clear();
    }

    @Override // com.coui.appcompat.sidenavigation.COUISideNavigationBar, androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = getState();
        kg8.c("SidePaneLayout", 3, new h(this));
        super.addSideNavigationBarListener(new gmk(this));
    }

    @Override // com.coui.appcompat.sidenavigation.COUISideNavigationBar, androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            super.onLayout(z, i2, i3, i4, i5);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.s("SidePaneLayout", 3, null, new j(r1), 4);
        }
    }

    @Override // com.coui.appcompat.sidenavigation.COUISideNavigationBar, androidx.drawerlayout.widget.DrawerLayout
    public final void openDrawer(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "drawerView");
        kg8.c("SidePaneLayout", 3, l.INSTANCE);
        SidePaneState sidePaneState = SidePaneState.FLAT_OPEN;
        if (getState() != SidePaneState.GONE) {
            this.c = sidePaneState;
        }
        if (this.e) {
            this.g = true;
            m();
        }
        super.openDrawer(view, z);
    }

    public final void p(kma kma) {
        Intrinsics.checkNotNullParameter(kma, "slideListener");
        getSlideListeners().remove(kma);
    }

    public final void q(lma lma) {
        Intrinsics.checkNotNullParameter(lma, "stateListener");
        getStateListeners().remove(lma);
    }

    public final void r() {
        int i2;
        int i3;
        if (getDrawerView().getLayoutDirection() == 1) {
            i2 = getWidth() - getDrawerView().getLeft();
        } else {
            i2 = getDrawerView().getRight();
        }
        if (getState() == SidePaneState.GONE || getDrawerViewWidth() == 0) {
            i3 = 0;
        } else {
            i3 = (int) ((((float) i2) / ((float) getDrawerViewWidth())) * ((float) getDrawerViewWidth()));
        }
        View contentView = getContentView();
        if (contentView != null) {
            contentView.setPaddingRelative(i3, 0, 0, 0);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SidePaneLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SidePaneLayout(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SidePaneLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f1293a = LazyKt.lazy(n.INSTANCE);
        this.b = LazyKt.lazy(m.INSTANCE);
        this.d = getState();
        this.f = true;
        this.i = true;
        this.j = LazyKt.lazy(new c(this));
        this.k = LazyKt.lazy(new f(this));
    }

    @Override // com.coui.appcompat.sidenavigation.COUISideNavigationBar
    public final void addSideNavigationBarListener(COUISideNavigationBar.COUISideNavigationBarListener cOUISideNavigationBarListener) {
    }
}
