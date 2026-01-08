package com.oplus.gallery.photo_page.ui.section.details.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.k1n;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m1n;
import com.oplus.aiunit.vision.woa;
import com.oplus.gallery.photo_page.ui.section.photopagersection.z;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OverlayConstraintLayout.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001R.\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nRi\u0010\u0019\u001aI\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 RR\u0010(\u001a2\u0012\u0013\u0012\u00110#¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b($\u0012\u0013\u0012\u00110#¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00040\"8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001c\u001a\u0004\b-\u0010\u001e\"\u0004\b.\u0010 R\u001b\u00104\u001a\u00020/8BX\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/details/widget/OverlayConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lkotlin/Function1;", "Lcom/oplus/gallery/photo_page/ui/section/photopagersection/z;", "", com.baidu.mapauto.auth.net.a.b, "Lkotlin/jvm/functions/Function1;", "getPanelSlideDownListener", "()Lkotlin/jvm/functions/Function1;", "setPanelSlideDownListener", "(Lkotlin/jvm/functions/Function1;)V", "panelSlideDownListener", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "isHorizontalScroll", "isVerticalUpScroll", "isVerticalDownScroll", "", "b", "Lkotlin/jvm/functions/Function3;", "getOnOverlayTouchStateChanged", "()Lkotlin/jvm/functions/Function3;", "setOnOverlayTouchStateChanged", "(Lkotlin/jvm/functions/Function3;)V", "onOverlayTouchStateChanged", "Lkotlin/Function0;", "c", "Lkotlin/jvm/functions/Function0;", "getShouldJudgeOverlayTouchableGetter", "()Lkotlin/jvm/functions/Function0;", "setShouldJudgeOverlayTouchableGetter", "(Lkotlin/jvm/functions/Function0;)V", "shouldJudgeOverlayTouchableGetter", "Lkotlin/Function2;", "", "x", "y", "d", "Lkotlin/jvm/functions/Function2;", "isDownOnPanelGetter", "()Lkotlin/jvm/functions/Function2;", "setDownOnPanelGetter", "(Lkotlin/jvm/functions/Function2;)V", "e", "isPanelContentOnTopWhenDownGetter", "setPanelContentOnTopWhenDownGetter", "Landroid/view/GestureDetector;", "m", "Lkotlin/Lazy;", "getOverlayGestureDetector", "()Landroid/view/GestureDetector;", "overlayGestureDetector", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class OverlayConstraintLayout extends ConstraintLayout {

    /* renamed from: a  reason: collision with root package name */
    public Function1<? super z, Boolean> f14365a;
    public Function3<? super Boolean, ? super Boolean, ? super Boolean, Unit> b;
    public Function0<Boolean> c;
    public Function2<? super Float, ? super Float, Boolean> d;
    public Function0<Boolean> e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public MotionEvent l;
    public final Lazy m;

    /* compiled from: OverlayConstraintLayout.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Canvas $canvas;
        final /* synthetic */ OverlayConstraintLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(OverlayConstraintLayout overlayConstraintLayout, Canvas canvas) {
            super(0);
            this.this$0 = overlayConstraintLayout;
            this.$canvas = canvas;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            OverlayConstraintLayout.super.dispatchDraw(this.$canvas);
        }
    }

    /* compiled from: OverlayConstraintLayout.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ MotionEvent $event;
        final /* synthetic */ OverlayConstraintLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(OverlayConstraintLayout overlayConstraintLayout, MotionEvent motionEvent) {
            super(0);
            this.this$0 = overlayConstraintLayout;
            this.$event = motionEvent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<dispatchTouchEvent> isHorizontalScroll=" + this.this$0.g + " isVerticalUpScroll=" + this.this$0.h + " isVerticalDownScroll=" + this.this$0.i + " isDownOnPanel=" + this.this$0.j + "  event=" + MotionEvent.actionToString(this.$event.getAction());
        }
    }

    /* compiled from: OverlayConstraintLayout.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function2<Float, Float, Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(2);
        }

        public final Boolean invoke(float f, float f2) {
            return Boolean.FALSE;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Boolean invoke(Float f, Float f2) {
            return invoke(f.floatValue(), f2.floatValue());
        }
    }

    /* compiled from: OverlayConstraintLayout.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: OverlayConstraintLayout.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<onInterceptTouchEvent>";
        }
    }

    /* compiled from: OverlayConstraintLayout.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<GestureDetector> {
        final /* synthetic */ Context $context;
        final /* synthetic */ OverlayConstraintLayout this$0;

        /* compiled from: OverlayConstraintLayout.kt */
        /* loaded from: classes9.dex */
        public static final class a extends GestureDetector.SimpleOnGestureListener {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ OverlayConstraintLayout f14366a;
            public final /* synthetic */ int b;

            public a(OverlayConstraintLayout overlayConstraintLayout, int i) {
                this.f14366a = overlayConstraintLayout;
                this.b = i;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent motionEvent) {
                Intrinsics.checkNotNullParameter(motionEvent, "e");
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                Intrinsics.checkNotNullParameter(motionEvent2, "e2");
                OverlayConstraintLayout overlayConstraintLayout = this.f14366a;
                if (overlayConstraintLayout.f) {
                    return super.onScroll(motionEvent, motionEvent2, f, f2);
                }
                float abs = Math.abs(f);
                int i = this.b;
                if (abs > ((float) i) || Math.abs(f2) > ((float) i)) {
                    if (Math.abs(f) > Math.abs(f2)) {
                        overlayConstraintLayout.g = true;
                    } else if (f2 < 0.0f) {
                        overlayConstraintLayout.i = true;
                    } else {
                        overlayConstraintLayout.h = true;
                    }
                    overlayConstraintLayout.f = true;
                    Function3<Boolean, Boolean, Boolean, Unit> onOverlayTouchStateChanged = overlayConstraintLayout.getOnOverlayTouchStateChanged();
                    if (onOverlayTouchStateChanged != null) {
                        onOverlayTouchStateChanged.invoke(Boolean.valueOf(overlayConstraintLayout.g), Boolean.valueOf(overlayConstraintLayout.h), Boolean.valueOf(overlayConstraintLayout.i));
                    }
                }
                return super.onScroll(motionEvent, motionEvent2, f, f2);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context, OverlayConstraintLayout overlayConstraintLayout) {
            super(0);
            this.$context = context;
            this.this$0 = overlayConstraintLayout;
        }

        @Override // kotlin.jvm.functions.Function0
        public final GestureDetector invoke() {
            return new GestureDetector(this.$context, new a(this.this$0, ViewConfiguration.get(this.$context).getScaledTouchSlop()));
        }
    }

    /* compiled from: OverlayConstraintLayout.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function1<z, Boolean> {
        public static final g INSTANCE = new g();

        public g() {
            super(1);
        }

        public final Boolean invoke(z zVar) {
            Intrinsics.checkNotNullParameter(zVar, "<anonymous parameter 0>");
            return Boolean.FALSE;
        }
    }

    /* compiled from: OverlayConstraintLayout.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Boolean> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OverlayConstraintLayout(Context context) {
        this(context, null, 0, 14, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final GestureDetector getOverlayGestureDetector() {
        return (GestureDetector) this.m.getValue();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Unit unit;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        a aVar = new a(this, canvas);
        int i = m1n.f7011a;
        k1n k1n = k1n.INSTANCE;
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(k1n, "onCannotDraw");
        Intrinsics.checkNotNullParameter(aVar, "onCanDraw");
        woa a2 = m1n.a(this);
        if (a2 != null) {
            a2.a(k1n, aVar);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            aVar.invoke();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.c.invoke().booleanValue()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = this.d.invoke(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY())).booleanValue();
            this.l = null;
            this.k = this.e.invoke().booleanValue();
            Function3<? super Boolean, ? super Boolean, ? super Boolean, Unit> function3 = this.b;
            if (function3 != null) {
                function3.invoke(Boolean.valueOf(this.g), Boolean.valueOf(this.h), Boolean.valueOf(this.i));
            }
        }
        getOverlayGestureDetector().onTouchEvent(motionEvent);
        if (bi8.Q()) {
            kg8.c("OverlayConstraintLayout", 5, new b(this, motionEvent));
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (motionEvent.getAction() == 2 && this.i && this.k && this.j) {
            requestDisallowInterceptTouchEvent(false);
        }
        return dispatchTouchEvent;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super java.lang.Boolean, ? super java.lang.Boolean, kotlin.Unit>, kotlin.jvm.functions.Function3<java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, kotlin.Unit> */
    public final Function3<Boolean, Boolean, Boolean, Unit> getOnOverlayTouchStateChanged() {
        return this.b;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super com.oplus.gallery.photo_page.ui.section.photopagersection.z, java.lang.Boolean>, kotlin.jvm.functions.Function1<com.oplus.gallery.photo_page.ui.section.photopagersection.z, java.lang.Boolean> */
    public final Function1<z, Boolean> getPanelSlideDownListener() {
        return this.f14365a;
    }

    public final Function0<Boolean> getShouldJudgeOverlayTouchableGetter() {
        return this.c;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.c.invoke().booleanValue()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (bi8.Q()) {
            kg8.c("OverlayConstraintLayout", 5, e.INSTANCE);
        }
        if ((!this.j && this.f) || this.g) {
            return true;
        }
        if (this.h) {
            return false;
        }
        if (!this.i) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (!this.k) {
            return false;
        }
        this.f14365a.invoke(z.a.f14450a);
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x005c, code lost:
        if (r1 != false) goto L_0x005e;
     */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r4.c
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x0013
            boolean r4 = super.onTouchEvent(r5)
            return r4
        L_0x0013:
            boolean r0 = r4.j
            r1 = 0
            if (r0 != 0) goto L_0x0019
            return r1
        L_0x0019:
            boolean r0 = r4.g
            if (r0 == 0) goto L_0x001e
            return r1
        L_0x001e:
            boolean r0 = r4.i
            if (r0 == 0) goto L_0x0066
            boolean r0 = r4.k
            if (r0 == 0) goto L_0x0066
            android.view.MotionEvent r0 = r4.l
            if (r0 != 0) goto L_0x002c
            r4.l = r5
        L_0x002c:
            android.view.MotionEvent r0 = r4.l
            if (r0 == 0) goto L_0x0044
            if (r5 == 0) goto L_0x0044
            if (r0 == 0) goto L_0x0044
            kotlin.jvm.functions.Function1<? super com.oplus.gallery.photo_page.ui.section.photopagersection.z, java.lang.Boolean> r2 = r4.f14365a
            com.oplus.gallery.photo_page.ui.section.photopagersection.z$c r3 = new com.oplus.gallery.photo_page.ui.section.photopagersection.z$c
            r3.<init>(r0, r5)
            java.lang.Object r0 = r2.invoke(r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.booleanValue()
        L_0x0044:
            r0 = 1
            if (r5 == 0) goto L_0x004f
            int r2 = r5.getAction()
            if (r2 != r0) goto L_0x004f
            r2 = r0
            goto L_0x0050
        L_0x004f:
            r2 = r1
        L_0x0050:
            if (r2 != 0) goto L_0x005e
            if (r5 == 0) goto L_0x005c
            int r5 = r5.getAction()
            r2 = 3
            if (r5 != r2) goto L_0x005c
            r1 = r0
        L_0x005c:
            if (r1 == 0) goto L_0x0065
        L_0x005e:
            kotlin.jvm.functions.Function1<? super com.oplus.gallery.photo_page.ui.section.photopagersection.z, java.lang.Boolean> r4 = r4.f14365a
            com.oplus.gallery.photo_page.ui.section.photopagersection.z$b r5 = com.oplus.gallery.photo_page.ui.section.photopagersection.z.b.f14451a
            r4.invoke(r5)
        L_0x0065:
            return r0
        L_0x0066:
            boolean r4 = super.onTouchEvent(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.widget.OverlayConstraintLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setDownOnPanelGetter(Function2<? super Float, ? super Float, Boolean> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.d = function2;
    }

    public final void setOnOverlayTouchStateChanged(Function3<? super Boolean, ? super Boolean, ? super Boolean, Unit> function3) {
        this.b = function3;
    }

    public final void setPanelContentOnTopWhenDownGetter(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.e = function0;
    }

    public final void setPanelSlideDownListener(Function1<? super z, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.f14365a = function1;
    }

    public final void setShouldJudgeOverlayTouchableGetter(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.c = function0;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OverlayConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OverlayConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ OverlayConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OverlayConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14365a = g.INSTANCE;
        this.c = h.INSTANCE;
        this.d = c.INSTANCE;
        this.e = d.INSTANCE;
        this.m = LazyKt.lazy(new f(context, this));
    }
}
