package com.oplus.aiunit.vision;

import android.view.View;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneLayout;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.coui.appcompat.sidenavigation.COUISideNavigationBar;
import com.oplus.aiunit.vision.gmk;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SidePaneLayout.kt */
@SourceDebugExtension({"SMAP\nSidePaneLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SidePaneLayout.kt\ncom/coloros/gallery3d/app/sidepane/ui/SidePaneLayout$initSidePaneAnimListener$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,483:1\n1855#2,2:484\n*S KotlinDebug\n*F\n+ 1 SidePaneLayout.kt\ncom/coloros/gallery3d/app/sidepane/ui/SidePaneLayout$initSidePaneAnimListener$1\n*L\n244#1:484,2\n*E\n"})
/* loaded from: classes5.dex */
public final class gmk implements COUISideNavigationBar.COUISideNavigationBarListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SidePaneLayout f4657a;

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDrawerClosed";
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $drawerMode;
        final /* synthetic */ SidePaneState $state;
        final /* synthetic */ SidePaneLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, SidePaneState sidePaneState, SidePaneLayout sidePaneLayout) {
            super(0);
            this.$drawerMode = i;
            this.$state = sidePaneState;
            this.this$0 = sidePaneLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDrawerModeChanged:drawerMode=" + this.$drawerMode + ",state=" + this.$state + ",isAnimating=" + this.this$0.e;
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDrawerOpened";
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(0);
            this.$state = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDrawerStateChanged  state:" + this.$state;
        }
    }

    /* compiled from: SidePaneLayout.kt */
    /* loaded from: classes5.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $mode;
        final /* synthetic */ int $newWidth;
        final /* synthetic */ int $oldWidth;
        final /* synthetic */ Integer $tempWidth;
        final /* synthetic */ SidePaneLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, int i2, Integer num, int i3, SidePaneLayout sidePaneLayout) {
            super(0);
            this.$oldWidth = i;
            this.$newWidth = i2;
            this.$tempWidth = num;
            this.$mode = i3;
            this.this$0 = sidePaneLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDrawerWidthChanged:old=" + this.$oldWidth + "->" + this.$newWidth + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.$tempWidth + ",mode=" + this.$mode + ",isOpen=" + this.this$0.isOpen();
        }
    }

    public gmk(SidePaneLayout sidePaneLayout) {
        this.f4657a = sidePaneLayout;
    }

    @Override // com.coui.appcompat.sidenavigation.COUISideNavigationBar.COUISideNavigationBarListener
    public final void onDrawerClosed(View view) {
        kg8.c("SidePaneLayout", 3, a.INSTANCE);
    }

    @Override // com.coui.appcompat.sidenavigation.COUISideNavigationBar.COUISideNavigationBarListener
    public final void onDrawerModeChanged(int i) {
        SidePaneLayout sidePaneLayout = this.f4657a;
        kg8.c("SidePaneLayout", 3, new b(i, sidePaneLayout.getState(), sidePaneLayout));
        sidePaneLayout.n();
        if (sidePaneLayout.i && sidePaneLayout.getState() != SidePaneState.GONE) {
            View contentView = sidePaneLayout.getContentView();
            if (contentView != null) {
                contentView.setPaddingRelative(sidePaneLayout.getDrawerViewWidth(), 0, 0, 0);
            }
            sidePaneLayout.i = false;
        }
        sidePaneLayout.post(new fmk(sidePaneLayout, 0));
    }

    @Override // com.coui.appcompat.sidenavigation.COUISideNavigationBar.COUISideNavigationBarListener
    public final void onDrawerOpened(View view) {
        kg8.c("SidePaneLayout", 3, c.INSTANCE);
    }

    @Override // com.coui.appcompat.sidenavigation.COUISideNavigationBar.COUISideNavigationBarListener
    public final void onDrawerSlide(View view, float f, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "drawerView");
        SidePaneLayout sidePaneLayout = this.f4657a;
        if (!sidePaneLayout.g && sidePaneLayout.e) {
            sidePaneLayout.r();
            SidePaneLayout.c(sidePaneLayout, f);
        }
    }

    @Override // com.coui.appcompat.sidenavigation.COUISideNavigationBar.COUISideNavigationBarListener
    public final void onDrawerStateChanged(int i) {
        kg8.c("SidePaneLayout", 3, new d(i));
        SidePaneLayout sidePaneLayout = this.f4657a;
        if (i == 0) {
            SidePaneLayout.f(sidePaneLayout);
        } else if (i == 2) {
            int i2 = SidePaneLayout.n;
            sidePaneLayout.m();
        }
    }

    @Override // com.coui.appcompat.sidenavigation.COUISideNavigationBar.COUISideNavigationBarListener
    public final void onDrawerWidthChanged(int i, int i2, int i3) {
        SidePaneLayout sidePaneLayout = this.f4657a;
        Integer num = sidePaneLayout.m;
        sidePaneLayout.m = null;
        sidePaneLayout.post(new Runnable(i, i2, num, i3, sidePaneLayout) { // from class: com.oplus.aiunit.vision.emk

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ SidePaneLayout f3759a;
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;
            public final /* synthetic */ Integer d;
            public final /* synthetic */ int e;

            {
                this.f3759a = r5;
                this.b = r1;
                this.c = r2;
                this.d = r3;
                this.e = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                SidePaneLayout sidePaneLayout2 = this.f3759a;
                int i4 = this.b;
                int i5 = this.c;
                Integer num2 = this.d;
                int i6 = this.e;
                Intrinsics.checkNotNullParameter(sidePaneLayout2, "this$0");
                kg8.c("SidePaneLayout", 3, new gmk.e(i4, i5, num2, i6, sidePaneLayout2));
                if (sidePaneLayout2.getDrawerMode() == 0 && !sidePaneLayout2.getState().isVisible() && sidePaneLayout2.isOpen()) {
                    View drawerView = sidePaneLayout2.getDrawerView();
                    Intrinsics.checkNotNullExpressionValue(drawerView, "getDrawerView(...)");
                    sidePaneLayout2.closeDrawer(drawerView, false);
                }
                sidePaneLayout2.r();
                for (lma lma : sidePaneLayout2.getStateListeners()) {
                    lma.g0(i5);
                }
            }
        });
    }
}
