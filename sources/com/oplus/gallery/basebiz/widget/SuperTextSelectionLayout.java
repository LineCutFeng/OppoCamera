package com.oplus.gallery.basebiz.widget;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bil;
import com.oplus.aiunit.vision.j09;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.result.ocr.OCRResult;
import com.oplus.aiunit.vision.v3c;
import com.oplus.aiunit.vision.wjl;
import com.oplus.aiunit.vision.xil;
import com.oplus.aiunit.vision.ynm;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import com.oplus.supertext.interfaces.ToolbarItem;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SuperTextSelectionLayout.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?B\u0019\b\u0016\u0012\u0006\u0010=\u001a\u00020<\u0012\u0006\u0010A\u001a\u00020@¢\u0006\u0004\b>\u0010BB!\b\u0016\u0012\u0006\u0010=\u001a\u00020<\u0012\u0006\u0010A\u001a\u00020@\u0012\u0006\u0010D\u001a\u00020C¢\u0006\u0004\b>\u0010EJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0002R*\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R0\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR0\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR0\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR0\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR*\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010(8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u00103\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010(8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R$\u00108\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00068\u0002@BX\u000e¢\u0006\f\n\u0004\b4\u00105\"\u0004\b6\u00107R*\u00109\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00068F@FX\u000e¢\u0006\u0012\n\u0004\b9\u00105\u001a\u0004\b9\u0010:\"\u0004\b;\u00107¨\u0006F"}, d2 = {"Lcom/oplus/gallery/basebiz/widget/SuperTextSelectionLayout;", "Landroid/widget/FrameLayout;", "Lcom/oplus/aiunit/vision/result/ocr/OCRResult;", "ocrResult", "", "setData", "", "enable", "setLinkLineEnable", "selected", "setTextSelectedState", "Landroid/graphics/Matrix;", "value", com.baidu.mapauto.auth.net.a.b, "Landroid/graphics/Matrix;", "getImageMatrix", "()Landroid/graphics/Matrix;", "setImageMatrix", "(Landroid/graphics/Matrix;)V", "imageMatrix", "Lkotlin/Function1;", "b", "Lkotlin/jvm/functions/Function1;", "getInterceptParentMotionCallback", "()Lkotlin/jvm/functions/Function1;", "setInterceptParentMotionCallback", "(Lkotlin/jvm/functions/Function1;)V", "interceptParentMotionCallback", "c", "getNegateNextImmersionChangeCallback", "setNegateNextImmersionChangeCallback", "negateNextImmersionChangeCallback", "d", "getSingleTapCallback", "setSingleTapCallback", "singleTapCallback", "e", "getStateChangedCallback", "setStateChangedCallback", "stateChangedCallback", "Lkotlin/Function0;", "f", "Lkotlin/jvm/functions/Function0;", "getMultiPointerScrollerCallback", "()Lkotlin/jvm/functions/Function0;", "setMultiPointerScrollerCallback", "(Lkotlin/jvm/functions/Function0;)V", "multiPointerScrollerCallback", "g", "getOnTouchUpCallback", "setOnTouchUpCallback", "onTouchUpCallback", "j", "Z", "setInterceptParentMotion", "(Z)V", "interceptParentMotion", "isDoubleClickEnable", "()Z", "setDoubleClickEnable", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSuperTextSelectionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuperTextSelectionLayout.kt\ncom/oplus/gallery/basebiz/widget/SuperTextSelectionLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,705:1\n1#2:706\n*E\n"})
/* loaded from: classes8.dex */
public final class SuperTextSelectionLayout extends FrameLayout {
    public static final /* synthetic */ int u = 0;
    public Function1<? super Boolean, Unit> b;
    public Function1<? super Boolean, Unit> c;
    public Function1<? super Boolean, Unit> d;
    public Function1<? super Boolean, Unit> e;
    public Function0<Unit> f;
    public Function0<Unit> g;
    public final SuperTextView h;
    public final MagnifierView i;
    public boolean j;
    public boolean k;
    public final j09 l;
    public long m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean s;
    public boolean t;

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f13522a = new Matrix();
    public boolean r = true;

    /* compiled from: SuperTextSelectionLayout.kt */
    /* loaded from: classes8.dex */
    public static final class a extends bil {

        /* renamed from: a  reason: collision with root package name */
        public boolean f13523a;
        public final /* synthetic */ SuperTextSelectionLayout b;

        /* compiled from: SuperTextSelectionLayout.kt */
        /* renamed from: com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0643a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $touching;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0643a(boolean z) {
                super(0);
                this.$touching = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onHandlerTouchStateChanged isHandlerTouching=" + this.$touching;
            }
        }

        public a(SuperTextSelectionLayout superTextSelectionLayout) {
            this.b = superTextSelectionLayout;
        }

        @Override // com.oplus.aiunit.vision.bil, com.oplus.aiunit.vision.cil
        public final void b() {
            this.b.s = false;
            kg8.b("SuperTextSelectionLayout", 3, "onToolBarShowing");
        }

        @Override // com.oplus.aiunit.vision.bil, com.oplus.aiunit.vision.cil
        public final void c(ToolbarItem toolbarItem) {
            Intrinsics.checkNotNullParameter(toolbarItem, MapController.ITEM_LAYER_TAG);
            kg8.b("SuperTextSelectionLayout", 3, "onClickToolBarItem");
            this.b.s = false;
            String lowerCase = toolbarItem.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Intrinsics.checkNotNullParameter(lowerCase, MapController.ITEM_LAYER_TAG);
            ynm.c(kom.b, "2006007060", "2006007", null, false, new wjl(lowerCase), 12);
        }

        @Override // com.oplus.aiunit.vision.bil, com.oplus.aiunit.vision.cil
        public final void d(boolean z) {
            this.f13523a = z;
            kg8.c("SuperTextSelectionLayout", 3, new C0643a(z));
        }

        @Override // com.oplus.aiunit.vision.bil, com.oplus.aiunit.vision.cil
        public final void e(Rect rect, Rect rect2) {
            Intrinsics.checkNotNullParameter(rect, "rect1");
            Intrinsics.checkNotNullParameter(rect2, "rect2");
            if (!this.f13523a) {
                int i = SuperTextSelectionLayout.u;
                this.b.e();
            }
        }
    }

    /* compiled from: SuperTextSelectionLayout.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13524a;

        static {
            int[] iArr = new int[GestureType.values().length];
            try {
                iArr[GestureType.DOUBLE_TAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GestureType.LONG_PRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13524a = iArr;
        }
    }

    /* compiled from: SuperTextSelectionLayout.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function2<GestureType, MotionEvent, Unit> {
        final /* synthetic */ SuperTextSelectionLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SuperTextSelectionLayout superTextSelectionLayout) {
            super(2);
            this.this$0 = superTextSelectionLayout;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(GestureType gestureType, MotionEvent motionEvent) {
            invoke(gestureType, motionEvent);
            return Unit.INSTANCE;
        }

        public final void invoke(GestureType gestureType, MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(gestureType, "gestureType");
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            SuperTextSelectionLayout superTextSelectionLayout = this.this$0;
            int i = SuperTextSelectionLayout.u;
            superTextSelectionLayout.c(gestureType, motionEvent);
        }
    }

    /* compiled from: SuperTextSelectionLayout.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $selected;
        final /* synthetic */ SuperTextSelectionLayout this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SuperTextSelectionLayout superTextSelectionLayout, boolean z) {
            super(0);
            this.this$0 = superTextSelectionLayout;
            this.$selected = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setTextSelectedState lastTextSelectedState=" + this.this$0.k + " selected=" + this.$selected;
        }
    }

    /* compiled from: SuperTextSelectionLayout.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showTextToolAfterHandlerUpdateIfNecessary no need show tool since isActionUpCalled is false";
        }
    }

    /* compiled from: SuperTextSelectionLayout.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showTextToolAfterHandlerUpdateIfNecessary no need show tool since text handler is not showing";
        }
    }

    /* compiled from: SuperTextSelectionLayout.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showTextToolAfterHandlerUpdateIfNecessary no need show tool since text tool is showing";
        }
    }

    /* compiled from: SuperTextSelectionLayout.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showTextToolAfterHandlerUpdateIfNecessary no need show tool since link menu is showing";
        }
    }

    /* compiled from: SuperTextSelectionLayout.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showTextToolAfterHandlerUpdateIfNecessary no need show tool since clicked on ToolBar item";
        }
    }

    /* compiled from: SuperTextSelectionLayout.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showTextToolAfterHandlerUpdateIfNecessary show text tool";
        }
    }

    /* compiled from: SuperTextSelectionLayout.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ MotionEvent $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(MotionEvent motionEvent) {
            super(0);
            this.$this_apply = motionEvent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "touchTextView " + MotionEvent.actionToString(this.$this_apply.getAction());
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SuperTextSelectionLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        SuperTextView superTextView = new SuperTextView(context2);
        superTextView.setMagnifierEnable(false);
        superTextView.setLongPressTime((long) ViewConfiguration.getLongPressTimeout());
        superTextView.setHighlightAnimTime(150);
        superTextView.d.s = true;
        this.h = superTextView;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        MagnifierView magnifierView = new MagnifierView(context3, null, 6, 0);
        this.i = magnifierView;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.l = new j09(context4, new c(this));
        superTextView.setDebugMode(bi8.g0());
        a aVar = new a(this);
        Intrinsics.checkNotNullParameter(aVar, "superTextEventListener");
        superTextView.c.add(aVar);
        addView(superTextView, new ViewGroup.LayoutParams(-1, -1));
        addView(magnifierView, new ViewGroup.LayoutParams(-1, -1));
        magnifierView.setVisibility(8);
    }

    private final void setInterceptParentMotion(boolean z) {
        if (this.j != z) {
            this.j = z;
            Function1<? super Boolean, Unit> function1 = this.b;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z));
            }
        }
    }

    private final void setTextSelectedState(boolean z) {
        if (this.k != z) {
            kg8.c("SuperTextSelectionLayout", 3, new d(this, z));
            Function1<? super Boolean, Unit> function1 = this.e;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z));
            }
            this.k = z;
        }
    }

    public final void a() {
        SuperTextView superTextView = this.h;
        superTextView.n();
        superTextView.h();
        superTextView.a();
        setTextSelectedState(false);
    }

    public final boolean b() {
        return this.h.d.q();
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x016c  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x018c  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0231  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0240  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x010a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c(com.oplus.gallery.basebiz.widget.GestureType r28, android.view.MotionEvent r29) {
        /*
        // Method dump skipped, instructions count: 587
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout.c(com.oplus.gallery.basebiz.widget.GestureType, android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (motionEvent.getAction() == 0) {
            this.t = true;
        }
        if (!this.t) {
            return false;
        }
        GestureType b2 = this.l.b(motionEvent);
        if (motionEvent.getAction() == 0) {
            Function1<? super Boolean, Unit> function1 = this.c;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            this.p = false;
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            this.t = false;
        }
        return c(b2, motionEvent);
    }

    public final void e() {
        if (!this.q) {
            kg8.c("SuperTextSelectionLayout", 3, e.INSTANCE);
            return;
        }
        SuperTextView superTextView = this.h;
        if (!superTextView.q()) {
            kg8.c("SuperTextSelectionLayout", 3, f.INSTANCE);
        } else if (superTextView.r()) {
            kg8.c("SuperTextSelectionLayout", 3, g.INSTANCE);
        } else if (superTextView.P) {
            kg8.c("SuperTextSelectionLayout", 3, h.INSTANCE);
        } else if (!this.s) {
            kg8.c("SuperTextSelectionLayout", 3, i.INSTANCE);
        } else {
            kg8.c("SuperTextSelectionLayout", 3, j.INSTANCE);
            superTextView.d.c();
        }
    }

    public final boolean f(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        xil xil = this.h.d;
        PointF pointF = xil.n;
        pointF.set(x, y);
        xil.r(pointF);
        if (xil.u(pointF)) {
            int s = xil.s(pointF);
            int min = Math.min(xil.g, xil.h);
            if (s <= Math.max(xil.g, xil.h) && min <= s) {
                return true;
            }
        }
        return false;
    }

    public final boolean g(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        xil xil = this.h.d;
        PointF pointF = xil.n;
        pointF.set(x, y);
        xil.r(pointF);
        return xil.u(pointF);
    }

    public final Matrix getImageMatrix() {
        return this.f13522a;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> */
    public final Function1<Boolean, Unit> getInterceptParentMotionCallback() {
        return this.b;
    }

    public final Function0<Unit> getMultiPointerScrollerCallback() {
        return this.f;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> */
    public final Function1<Boolean, Unit> getNegateNextImmersionChangeCallback() {
        return this.c;
    }

    public final Function0<Unit> getOnTouchUpCallback() {
        return this.g;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> */
    public final Function1<Boolean, Unit> getSingleTapCallback() {
        return this.d;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> */
    public final Function1<Boolean, Unit> getStateChangedCallback() {
        return this.e;
    }

    public final boolean h(MotionEvent motionEvent, Integer num) {
        boolean z;
        SuperTextView superTextView = this.h;
        MotionEvent motionEvent2 = null;
        boolean z2 = false;
        if (num != null) {
            if (num.intValue() != motionEvent.getAction()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                num = null;
            }
            if (num != null) {
                int intValue = num.intValue();
                motionEvent2 = MotionEvent.obtain(motionEvent);
                motionEvent2.setAction(intValue);
                z2 = superTextView.onTouchEvent(motionEvent2);
                kg8.x("SuperTextSelectionLayout", 3, new k(motionEvent2));
                motionEvent2.recycle();
            }
        }
        if (motionEvent2 == null) {
            return superTextView.onTouchEvent(motionEvent);
        }
        return z2;
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new v3c(this, 1));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return false;
    }

    public final void setData(OCRResult oCRResult) {
        if (oCRResult != null) {
            SuperTextView superTextView = this.h;
            superTextView.getClass();
            Intrinsics.checkNotNullParameter(oCRResult, "ocrResult");
            superTextView.d.w(this.f13522a, oCRResult);
        }
    }

    public final void setDoubleClickEnable(boolean z) {
        this.h.setDoubleClickEnable(z);
    }

    public final void setImageMatrix(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "value");
        Matrix matrix2 = this.f13522a;
        if (!Intrinsics.areEqual(matrix2, matrix)) {
            matrix2.set(matrix);
            this.h.setMatrix(matrix2);
        }
    }

    public final void setInterceptParentMotionCallback(Function1<? super Boolean, Unit> function1) {
        this.b = function1;
    }

    public final void setLinkLineEnable(boolean z) {
        this.h.setLinkLineVisible(z);
    }

    public final void setMultiPointerScrollerCallback(Function0<Unit> function0) {
        this.f = function0;
    }

    public final void setNegateNextImmersionChangeCallback(Function1<? super Boolean, Unit> function1) {
        this.c = function1;
    }

    public final void setOnTouchUpCallback(Function0<Unit> function0) {
        this.g = function0;
    }

    public final void setSingleTapCallback(Function1<? super Boolean, Unit> function1) {
        this.d = function1;
    }

    public final void setStateChangedCallback(Function1<? super Boolean, Unit> function1) {
        this.e = function1;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SuperTextSelectionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        SuperTextView superTextView = new SuperTextView(context2);
        superTextView.setMagnifierEnable(false);
        superTextView.setLongPressTime((long) ViewConfiguration.getLongPressTimeout());
        superTextView.setHighlightAnimTime(150);
        superTextView.d.s = true;
        this.h = superTextView;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        MagnifierView magnifierView = new MagnifierView(context3, null, 6, 0);
        this.i = magnifierView;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.l = new j09(context4, new c(this));
        superTextView.setDebugMode(bi8.g0());
        a aVar = new a(this);
        Intrinsics.checkNotNullParameter(aVar, "superTextEventListener");
        superTextView.c.add(aVar);
        addView(superTextView, new ViewGroup.LayoutParams(-1, -1));
        addView(magnifierView, new ViewGroup.LayoutParams(-1, -1));
        magnifierView.setVisibility(8);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SuperTextSelectionLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        SuperTextView superTextView = new SuperTextView(context2);
        superTextView.setMagnifierEnable(false);
        superTextView.setLongPressTime((long) ViewConfiguration.getLongPressTimeout());
        superTextView.setHighlightAnimTime(150);
        superTextView.d.s = true;
        this.h = superTextView;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        MagnifierView magnifierView = new MagnifierView(context3, null, 6, 0);
        this.i = magnifierView;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.l = new j09(context4, new c(this));
        superTextView.setDebugMode(bi8.g0());
        a aVar = new a(this);
        Intrinsics.checkNotNullParameter(aVar, "superTextEventListener");
        superTextView.c.add(aVar);
        addView(superTextView, new ViewGroup.LayoutParams(-1, -1));
        addView(magnifierView, new ViewGroup.LayoutParams(-1, -1));
        magnifierView.setVisibility(8);
    }
}
