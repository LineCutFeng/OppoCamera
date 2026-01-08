package com.oplus.gallery.framework.abilities.hardware;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.af2;
import com.oplus.aiunit.vision.bf2;
import com.oplus.aiunit.vision.cf2;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.cq9;
import com.oplus.aiunit.vision.df2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m7a;
import com.oplus.aiunit.vision.o7l;
import com.oplus.aiunit.vision.ovb;
import com.oplus.aiunit.vision.pq5;
import com.oplus.aiunit.vision.pvb;
import com.oplus.aiunit.vision.px6;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.rx6;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.ux6;
import com.oplus.aiunit.vision.w4a;
import com.oplus.aiunit.vision.xad;
import com.oplus.aiunit.vision.xe2;
import com.oplus.aiunit.vision.xp1;
import com.oplus.aiunit.vision.xzb;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yad;
import com.oplus.aiunit.vision.zad;
import com.oplus.aiunit.vision.ze2;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.hdr.MaskAnimationManager;
import com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaStateMachine;
import com.oplus.gallery.framework.abilities.hardware.hdr.g;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: HardwareScreenImpl.kt */
@SourceDebugExtension({"SMAP\nHardwareScreenImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HardwareScreenImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/HardwareScreenImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,611:1\n11065#2:612\n11400#2,3:613\n11065#2:616\n11400#2,3:617\n1282#2,2:620\n*S KotlinDebug\n*F\n+ 1 HardwareScreenImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/HardwareScreenImpl\n*L\n225#1:612\n225#1:613,3\n233#1:616\n233#1:617,3\n252#1:620,2\n*E\n"})
/* loaded from: classes9.dex */
public final class f implements IScreen {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14146a;
    public final m7a b;
    public w4a c;
    public final Lazy d = LazyKt.lazy(new b(this));
    public final Lazy e = LazyKt.lazy(new d(this));
    public final Lazy f = LazyKt.lazy(new C0792f(this));
    public final Lazy g = LazyKt.lazy(new a(this));
    public int h;

    /* compiled from: HardwareScreenImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<C0790a> {
        final /* synthetic */ f this$0;

        /* compiled from: HardwareScreenImpl.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.hardware.f$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0790a implements IScreen.IBrightenUniformityOperator {

            /* renamed from: a  reason: collision with root package name */
            public final Lazy f14147a;
            public final /* synthetic */ f b;

            /* compiled from: HardwareScreenImpl.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.hardware.f$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public /* synthetic */ class C0791a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f14148a;

                static {
                    int[] iArr = new int[IScreen.IBrightenUniformityOperator.DetachOperate.values().length];
                    try {
                        iArr[IScreen.IBrightenUniformityOperator.DetachOperate.RESET.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[IScreen.IBrightenUniformityOperator.DetachOperate.CLEAR.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f14148a = iArr;
                }
            }

            /* compiled from: HardwareScreenImpl.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.hardware.f$a$a$b */
            /* loaded from: classes9.dex */
            public static final class b extends Lambda implements Function0<String> {
                final /* synthetic */ boolean $shouldEnable;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(boolean z) {
                    super(0);
                    this.$shouldEnable = z;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[attachBrightenUniformity] shouldEnable=" + this.$shouldEnable;
                }
            }

            /* compiled from: HardwareScreenImpl.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.hardware.f$a$a$c */
            /* loaded from: classes9.dex */
            public static final class c extends Lambda implements Function0<String> {
                final /* synthetic */ IScreen.IBrightenUniformityOperator.DetachOperate $detachOperate;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public c(IScreen.IBrightenUniformityOperator.DetachOperate detachOperate) {
                    super(0);
                    this.$detachOperate = detachOperate;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[detachBrightenUniformity] detachOperator=" + this.$detachOperate;
                }
            }

            /* compiled from: HardwareScreenImpl.kt */
            /* renamed from: com.oplus.gallery.framework.abilities.hardware.f$a$a$d */
            /* loaded from: classes9.dex */
            public static final class d extends Lambda implements Function0<Boolean> {
                final /* synthetic */ f this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public d(f fVar) {
                    super(0);
                    this.this$0 = fVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    m7a m7a = this.this$0.b;
                    boolean z = false;
                    Boolean l6 = m7a != null ? m7a.l6("is_support_brighten_uniformity", false) : null;
                    kg8.K("HardwareScreenImpl", "[isSupportBrightenUniformity]: " + l6, null);
                    if (l6 != null) {
                        z = l6.booleanValue();
                    }
                    return Boolean.valueOf(z);
                }
            }

            public C0790a(f fVar) {
                this.b = fVar;
                this.f14147a = LazyKt.lazy(new d(fVar));
            }

            @Override // com.oplus.gallery.framework.abilities.hardware.IScreen.IBrightenUniformityOperator
            public final boolean a() {
                return ((Boolean) this.f14147a.getValue()).booleanValue();
            }

            @Override // com.oplus.gallery.framework.abilities.hardware.IScreen.IBrightenUniformityOperator
            public final void b(Window window, boolean z) {
                Intrinsics.checkNotNullParameter(window, "window");
                if (a()) {
                    kg8.i("HardwareScreenImpl", new b(z), 2);
                    if (z) {
                        this.b.f(window, IScreen.BrightnessMode.CAMERA, false);
                    }
                }
            }

            @Override // com.oplus.gallery.framework.abilities.hardware.IScreen.IBrightenUniformityOperator
            public final void c(IScreen.IBrightenUniformityOperator.DetachOperate detachOperate) {
                Intrinsics.checkNotNullParameter(detachOperate, "detachOperate");
                if (a()) {
                    kg8.i("HardwareScreenImpl", new c(detachOperate), 2);
                    int i = C0791a.f14148a[detachOperate.ordinal()];
                    f fVar = this.b;
                    if (i == 1) {
                        fVar.d(IScreen.ClearBrightnessMode.RESET, false);
                    } else if (i == 2) {
                        fVar.d(IScreen.ClearBrightnessMode.CLEAR, false);
                    }
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(f fVar) {
            super(0);
            this.this$0 = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0790a invoke() {
            return new C0790a(this.this$0);
        }
    }

    /* compiled from: HardwareScreenImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<af2> {
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(f fVar) {
            super(0);
            this.this$0 = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final af2 invoke() {
            return new af2(this.this$0.b);
        }
    }

    /* compiled from: HardwareScreenImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ IScreen.BrightnessMode $mode;
        final /* synthetic */ Window $window;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Window window, IScreen.BrightnessMode brightnessMode) {
            super(0);
            this.$window = window;
            this.$mode = brightnessMode;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[clearBrightnessEnhanceMode] window: " + this.$window + ", mode: " + this.$mode;
        }
    }

    /* compiled from: HardwareScreenImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<DisplayManager> {
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(f fVar) {
            super(0);
            this.this$0 = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final DisplayManager invoke() {
            Object systemService = this.this$0.f14146a.getSystemService(IndexProtocol.CONFIG_DISPLAY);
            if (systemService instanceof DisplayManager) {
                return (DisplayManager) systemService;
            }
            return null;
        }
    }

    /* compiled from: HardwareScreenImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ w4a $expectedBrightnessModeSwitcher;
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(f fVar, w4a w4a) {
            super(0);
            this.this$0 = fVar;
            this.$expectedBrightnessModeSwitcher = w4a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[enableBrightnessMode] change switcher, old=" + this.this$0.c + ", new=" + this.$expectedBrightnessModeSwitcher;
        }
    }

    /* compiled from: HardwareScreenImpl.kt */
    /* renamed from: com.oplus.gallery.framework.abilities.hardware.f$f  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0792f extends Lambda implements Function0<Boolean> {
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0792f(f fVar) {
            super(0);
            this.this$0 = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Boolean l6;
            m7a m7a = this.this$0.b;
            boolean z = false;
            if (!(m7a == null || (l6 = m7a.l6("feature_is_support_backlight_optimize", false)) == null)) {
                z = l6.booleanValue();
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: HardwareScreenImpl.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ float $frameRate;
        final /* synthetic */ SurfaceControl $surfaceControl;

        /* compiled from: HardwareScreenImpl.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ float $frameRate;
            final /* synthetic */ SurfaceControl $surfaceControl;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(float f, SurfaceControl surfaceControl) {
                super(0);
                this.$frameRate = f;
                this.$surfaceControl = surfaceControl;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[maintainFrameRate] otiFrameRate: " + this.$frameRate + ", sfc=" + this.$surfaceControl;
            }
        }

        /* compiled from: HardwareScreenImpl.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[maintainFrameRate] failed! error occur.";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SurfaceControl surfaceControl, float f) {
            super(0);
            this.$surfaceControl = surfaceControl;
            this.$frameRate = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            if (this.$surfaceControl.isValid()) {
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                try {
                    try {
                        kg8.c("HardwareScreenImpl", 5, new a(this.$frameRate, this.$surfaceControl));
                        transaction.setFrameRate(this.$surfaceControl, this.$frameRate, 1);
                        transaction.apply();
                    } catch (Exception e) {
                        kg8.m("HardwareScreenImpl", 3, e, b.INSTANCE);
                    }
                } finally {
                    transaction.close();
                }
            }
        }
    }

    /* compiled from: HardwareScreenImpl.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[querySupportedMainDisplayWindowRefreshRates] displayManager null? check what happened.";
        }
    }

    /* compiled from: HardwareScreenImpl.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isKeepScreenOn;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z) {
            super(0);
            this.$isKeepScreenOn = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setKeepScreenOn] isKeepScreenOn: " + this.$isKeepScreenOn;
        }
    }

    /* compiled from: HardwareScreenImpl.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setWindowRefreshRate] can not get default display. set refresh rate failed.";
        }
    }

    /* compiled from: HardwareScreenImpl.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setWindowRefreshRate] displayManager null? check what happened. set refresh rate failed.";
        }
    }

    /* compiled from: HardwareScreenImpl.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ int $expectRefreshRate;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i) {
            super(0);
            this.$expectRefreshRate = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[setWindowRefreshRate] refresh rate: "), this.$expectRefreshRate, " not support! set failed.");
        }
    }

    public f(Context context, m7a m7a) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14146a = context;
        this.b = m7a;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.IScreen
    public final xe2 a(IScreen.BrightenScene brightenScene) {
        Intrinsics.checkNotNullParameter(brightenScene, "scene");
        af2 h2 = h();
        h2.getClass();
        Intrinsics.checkNotNullParameter(brightenScene, "inScene");
        switch (af2.a.f1906a[brightenScene.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return new cq9(brightenScene, h2);
            case 5:
            case 6:
                return new xp1(brightenScene, h2);
            case 7:
            case 8:
            case 9:
            case 10:
                return new pq5(brightenScene, h2);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.IScreen
    public final void b(SurfaceControl surfaceControl) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        l(surfaceControl, (float) this.h);
    }

    public final Boolean c(IScreen.EdrScene edrScene, int i2, long j2) {
        boolean z;
        Object obj;
        Job job;
        Intrinsics.checkNotNullParameter(edrScene, "scene");
        af2 h2 = h();
        Context context = this.f14146a;
        h2.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(edrScene, "scene");
        if (i2 <= 0 || j2 <= 0) {
            kg8.s("BrightenSessionManager", 3, null, new bf2(i2, j2), 4);
        } else {
            z = true;
            try {
                Result.Companion companion = Result.Companion;
                int[] iArr = af2.a.b;
                int i3 = iArr[edrScene.ordinal()];
                if (i3 == 1) {
                    job = h2.e;
                } else if (i3 == 2) {
                    job = h2.f;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                af2.r(context, edrScene, i2);
                Job job2 = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new cf2(j2, h2, context, edrScene, null), 2, null);
                int i4 = iArr[edrScene.ordinal()];
                if (i4 == 1) {
                    h2.e = job2;
                } else if (i4 == 2) {
                    h2.f = job2;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.H("BrightenSessionManager", 3, new df2(r0));
                af2.r(context, edrScene, h2.o(edrScene));
            }
            return Boolean.valueOf(z);
        }
        z = false;
        return Boolean.valueOf(z);
    }

    public final synchronized void d(IScreen.ClearBrightnessMode clearBrightnessMode, boolean z) {
        w4a w4a;
        Intrinsics.checkNotNullParameter(clearBrightnessMode, "clearMode");
        kg8.e("HardwareScreenImpl", "[clearBrightnessMode] switcher: " + this.c, null);
        if (IScreen.ClearBrightnessMode.RESET == clearBrightnessMode) {
            if (z && (w4a = this.c) != null) {
                w4a.a();
            }
            w4a w4a2 = this.c;
            if (w4a2 != null) {
                w4a2.disable();
            }
        }
        this.c = null;
    }

    public final synchronized void e(Window window, IScreen.BrightnessMode brightnessMode) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(brightnessMode, RequestParamConstant.RSP_KEY_MODE);
        Context applicationContext = window.getContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        w4a g2 = g(window, brightnessMode, applicationContext);
        kg8.i("HardwareScreenImpl", new c(window, brightnessMode), 2);
        g2.disable();
    }

    public final synchronized void f(Window window, IScreen.BrightnessMode brightnessMode, boolean z) {
        boolean z2;
        w4a w4a;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(brightnessMode, RequestParamConstant.RSP_KEY_MODE);
        Context applicationContext = window.getContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        w4a g2 = g(window, brightnessMode, applicationContext);
        if (!Intrinsics.areEqual(g2, this.c)) {
            z2 = true;
        } else {
            z2 = false;
        }
        kg8.e("HardwareScreenImpl", "[enableBrightnessMode] window: " + window + ", mode: " + brightnessMode + ", shouldChangeSwitcher=" + z2, null);
        if (z2) {
            kg8.i("HardwareScreenImpl", new e(this, g2), 2);
            w4a w4a2 = this.c;
            if (w4a2 != null) {
                w4a2.disable();
            }
            this.c = g2;
        }
        if (z && (w4a = this.c) != null) {
            w4a.b();
        }
        w4a w4a3 = this.c;
        if (w4a3 != null) {
            w4a3.enable();
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final w4a g(Window window, IScreen.BrightnessMode brightnessMode, Context context) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(brightnessMode, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(context, "context");
        if (((Boolean) this.f.getValue()).booleanValue()) {
            return new c(brightnessMode);
        }
        return new a(this.b, brightnessMode, context);
    }

    public final af2 h() {
        return (af2) this.d.getValue();
    }

    public final IScreen.IBrightenUniformityOperator i() {
        return (IScreen.IBrightenUniformityOperator) this.g.getValue();
    }

    public final Integer j(IScreen.EdrScene edrScene) {
        Intrinsics.checkNotNullParameter(edrScene, "scene");
        return Integer.valueOf(h().o(edrScene));
    }

    public final boolean k(int i2) {
        if (i2 == 0) {
            return true;
        }
        return o().contains(Integer.valueOf(i2));
    }

    public final void l(SurfaceControl surfaceControl, float f) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        qi8.b("HardwareScreenImpl.maintainFrameRate", new g(surfaceControl, f));
    }

    public final void m(SurfaceControl surfaceControl, IBrightenSession.SessionEvent sessionEvent) {
        Unit unit;
        Intrinsics.checkNotNullParameter(sessionEvent, NotificationCompat.CATEGORY_EVENT);
        af2 h2 = h();
        h2.getClass();
        Intrinsics.checkNotNullParameter(sessionEvent, NotificationCompat.CATEGORY_EVENT);
        com.oplus.gallery.framework.abilities.hardware.hdr.g gVar = h2.d;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(sessionEvent, NotificationCompat.CATEGORY_EVENT);
        int i2 = g.a.b[sessionEvent.ordinal()];
        y41 y41 = y41.f12395a;
        ze2 ze2 = gVar.e;
        switch (i2) {
            case 1:
                List<MultiBrightenAreaStateMachine> b2 = gVar.b(xzb.e(surfaceControl), false);
                if (b2.size() != 1) {
                    kg8.o("MultiBrightenAreaScheduler", "Current StateMachine list size " + b2.size() + " is invalidwhen surface " + xzb.e(surfaceControl) + " receive event " + sessionEvent, null);
                    return;
                }
                ((MultiBrightenAreaStateMachine) CollectionsKt.first((List<? extends Object>) b2)).e(MultiBrightenAreaStateMachine.BrightenMessage.PHOTO_START_PRESENT.getWhat());
                return;
            case 2:
            default:
                return;
            case 3:
                for (MultiBrightenAreaStateMachine multiBrightenAreaStateMachine : gVar.b(xzb.e(surfaceControl), false)) {
                    multiBrightenAreaStateMachine.e(MultiBrightenAreaStateMachine.BrightenMessage.PHOTO_START_INVALIDATE.getWhat());
                }
                return;
            case 4:
                for (MultiBrightenAreaStateMachine multiBrightenAreaStateMachine2 : gVar.b(xzb.e(surfaceControl), false)) {
                    multiBrightenAreaStateMachine2.e(MultiBrightenAreaStateMachine.BrightenMessage.PHOTO_START_RECYCLE.getWhat());
                }
                return;
            case 5:
                if (surfaceControl != null) {
                    com.oplus.gallery.framework.abilities.hardware.hdr.g.d(surfaceControl, EdrFlags.DISABLE_HDR_IMAGE);
                    ux6 ux6 = new ux6(0);
                    ux6.b();
                    for (Number number : CollectionsKt.toList(RangesKt.until(0, ((Number) ze2.f12963a.getValue()).intValue()))) {
                        int intValue = number.intValue();
                        rx6.b(surfaceControl, null, new SurfaceControl.Transaction(), ux6, intValue, px6.c.f8729a);
                        ((MaskAnimationManager) gVar.f.getValue()).a(xzb.e(surfaceControl), intValue, MaskAnimationManager.AnimationCloseReason.BRIGHTEN_AREA_INVISIBLE);
                    }
                    kg8.i("MultiBrightenAreaScheduler", xad.INSTANCE, 2);
                    return;
                }
                return;
            case 6:
                if (surfaceControl != null) {
                    com.oplus.gallery.framework.abilities.hardware.hdr.g.d(surfaceControl, EdrFlags.DISABLE_DOLBY_EDR);
                    return;
                }
                return;
            case 7:
                List<MultiBrightenAreaStateMachine> b3 = gVar.b(xzb.e(surfaceControl), false);
                if (b3.size() != 1) {
                    kg8.o("MultiBrightenAreaScheduler", "Error, StateMachine size is " + b3.size() + ", with surface " + surfaceControl + " when receive event " + sessionEvent, null);
                    return;
                }
                ((MultiBrightenAreaStateMachine) CollectionsKt.first((List<? extends Object>) b3)).e(MultiBrightenAreaStateMachine.BrightenMessage.PHOTO_FOCUS_CHANGED.getWhat());
                return;
            case 8:
                if (surfaceControl != null) {
                    int e2 = xzb.e(surfaceControl);
                    gVar.b.g(e2, IBrightenSession.ChannelState.RESET);
                    for (xe2 xe2 : gVar.f14157a.invoke(null, Integer.valueOf(e2))) {
                        xe2.close();
                    }
                    com.oplus.gallery.framework.abilities.hardware.hdr.g.d(surfaceControl, EdrFlags.DISABLE_HDR_IMAGE_ANIMATED);
                    List<MultiBrightenAreaStateMachine> b4 = gVar.b(e2, false);
                    if (b4.size() > 1) {
                        kg8.o("MultiBrightenAreaScheduler", "release，Error StateMachine size is more than 1", null);
                    }
                    for (MultiBrightenAreaStateMachine multiBrightenAreaStateMachine3 : b4) {
                        o7l.c cVar = multiBrightenAreaStateMachine3.b;
                        if (cVar != null) {
                            cVar.sendMessageAtFrontOfQueue(cVar.obtainMessage(-1, o7l.c.r));
                        }
                        gVar.d.remove(Integer.valueOf(e2));
                    }
                    ze2.a(e2);
                    kg8.A("MultiBrightenAreaScheduler", "release the resources of key " + e2);
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41, tfj.h(Dispatchers.INSTANCE), null, new zad(gVar, null), 2, null);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.o("MultiBrightenAreaScheduler", "onReceiveSessionEvent SurfaceControl is invalid when receive Rest event", null);
                    return;
                }
                return;
            case 9:
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.h(Dispatchers.INSTANCE), null, new yad(gVar, null), 2, null);
                return;
            case 10:
                if (surfaceControl != null) {
                    com.oplus.gallery.framework.abilities.hardware.hdr.g.d(surfaceControl, EdrFlags.DEFAULT_EDR_VALUE);
                    return;
                }
                return;
            case 11:
                for (MultiBrightenAreaStateMachine multiBrightenAreaStateMachine4 : gVar.b(xzb.e(surfaceControl), false)) {
                    multiBrightenAreaStateMachine4.e(MultiBrightenAreaStateMachine.BrightenMessage.ENTER_EDIT_PAGE.getWhat());
                }
                return;
            case 12:
                for (MultiBrightenAreaStateMachine multiBrightenAreaStateMachine5 : gVar.b(xzb.e(surfaceControl), false)) {
                    multiBrightenAreaStateMachine5.e(MultiBrightenAreaStateMachine.BrightenMessage.EXIT_EDIT_PAGE.getWhat());
                }
                return;
            case 13:
                if (surfaceControl != null) {
                    com.oplus.gallery.framework.abilities.hardware.hdr.g.d(surfaceControl, EdrFlags.FORCE_RENDERING_BY_GPU);
                    return;
                }
                return;
            case 14:
                if (surfaceControl != null) {
                    com.oplus.gallery.framework.abilities.hardware.hdr.g.d(surfaceControl, EdrFlags.DEFAULT_RENDERING_TYPE);
                    return;
                }
                return;
        }
    }

    public final void n() {
        m7a m7a = this.b;
        if (m7a != null) {
            ovb ovb = ovb.j;
            ovb.getClass();
            Intrinsics.checkNotNullParameter(m7a, "ability");
            kg8.i("LocalHdrConfig", pvb.INSTANCE, 2);
            ovb.k = m7a;
            ovb.e();
        }
    }

    public final List<Integer> o() {
        DisplayManager displayManager = (DisplayManager) this.e.getValue();
        if (displayManager != null) {
            Display.Mode[] supportedModes = displayManager.getDisplay(0).getSupportedModes();
            Intrinsics.checkNotNullExpressionValue(supportedModes, "getSupportedModes(...)");
            ArrayList arrayList = new ArrayList(supportedModes.length);
            for (Display.Mode mode : supportedModes) {
                arrayList.add(Integer.valueOf(tgc.x(mode.getRefreshRate())));
            }
            return arrayList;
        }
        kg8.H("HardwareScreenImpl", 3, h.INSTANCE);
        return CollectionsKt.emptyList();
    }

    public final void p(SurfaceControl surfaceControl, com.oplus.gallery.framework.abilities.hardware.screen.hdr.a aVar) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
        af2 h2 = h();
        h2.getClass();
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
        int e2 = xzb.e(surfaceControl);
        CopyOnWriteArrayList<com.oplus.gallery.framework.abilities.hardware.screen.hdr.a> copyOnWriteArrayList = h2.p().get(Integer.valueOf(e2));
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            h2.p().put(Integer.valueOf(e2), copyOnWriteArrayList);
        }
        copyOnWriteArrayList.addIfAbsent(aVar);
    }

    public final void q(Window window, boolean z) {
        Intrinsics.checkNotNullParameter(window, "window");
        kg8.i("HardwareScreenImpl", new i(z), 2);
        if (z) {
            window.addFlags(128);
        } else {
            window.clearFlags(128);
        }
    }

    public final boolean r(Window window, int i2) {
        Display.Mode mode;
        boolean z;
        Intrinsics.checkNotNullParameter(window, "window");
        DisplayManager displayManager = (DisplayManager) this.e.getValue();
        int i3 = 0;
        if (displayManager == null) {
            kg8.H("HardwareScreenImpl", 3, k.INSTANCE);
            return false;
        }
        Display display = displayManager.getDisplay(0);
        if (display == null) {
            kg8.H("HardwareScreenImpl", 3, j.INSTANCE);
            return false;
        }
        if (i2 != 0) {
            Display.Mode[] supportedModes = display.getSupportedModes();
            Intrinsics.checkNotNullExpressionValue(supportedModes, "getSupportedModes(...)");
            int length = supportedModes.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    mode = null;
                    break;
                }
                mode = supportedModes[i4];
                if (tgc.x(mode.getRefreshRate()) == i2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    break;
                }
                i4++;
            }
            if (mode != null) {
                i3 = mode.getModeId();
            } else {
                kg8.H("HardwareScreenImpl", 3, new l(i2));
                return false;
            }
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes.preferredDisplayModeId == i3) {
            return true;
        }
        attributes.preferredDisplayModeId = i3;
        window.getWindowManager().updateViewLayout(window.getDecorView(), attributes);
        this.h = i2;
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x004f, code lost:
        if (r4.isEmpty() == true) goto L_0x0053;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s(android.view.SurfaceControl r3, com.oplus.gallery.framework.abilities.hardware.screen.hdr.a r4) {
        /*
            r2 = this;
            java.lang.String r0 = "surfaceControl"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r1 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            com.oplus.aiunit.vision.af2 r2 = r2.h()
            r2.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            int r3 = com.oplus.aiunit.vision.xzb.e(r3)
            java.util.concurrent.ConcurrentHashMap r0 = r2.p()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r0.get(r1)
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            if (r0 == 0) goto L_0x0060
            boolean r4 = r0.remove(r4)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L_0x0060
            java.util.concurrent.ConcurrentHashMap r4 = r2.p()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object r4 = r4.get(r0)
            java.util.concurrent.CopyOnWriteArrayList r4 = (java.util.concurrent.CopyOnWriteArrayList) r4
            if (r4 == 0) goto L_0x0052
            boolean r4 = r4.isEmpty()
            r0 = 1
            if (r4 != r0) goto L_0x0052
            goto L_0x0053
        L_0x0052:
            r0 = 0
        L_0x0053:
            if (r0 == 0) goto L_0x0060
            java.util.concurrent.ConcurrentHashMap r2 = r2.p()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.remove(r3)
        L_0x0060:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.hardware.f.s(android.view.SurfaceControl, com.oplus.gallery.framework.abilities.hardware.screen.hdr.a):void");
    }
}
