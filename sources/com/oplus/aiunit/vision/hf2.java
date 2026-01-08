package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewTreeObserver;
import com.oplus.aiunit.vision.hf2;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BrightenVideoRenderer.kt */
@SourceDebugExtension({"SMAP\nBrightenVideoRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrightenVideoRenderer.kt\ncom/oplus/gallery/business/renderer/brighten/BrightenVideoRenderer\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,521:1\n50#2:522\n29#2:523\n29#2:525\n29#2:527\n81#3:524\n81#3:526\n81#3:528\n1#4:529\n*S KotlinDebug\n*F\n+ 1 BrightenVideoRenderer.kt\ncom/oplus/gallery/business/renderer/brighten/BrightenVideoRenderer\n*L\n245#1:522\n245#1:523\n284#1:525\n299#1:527\n245#1:524\n284#1:526\n299#1:528\n*E\n"})
/* loaded from: classes8.dex */
public final class hf2 extends dw5<SurfaceView, mcn> implements ViewTreeObserver.OnWindowFocusChangeListener, com.oplus.gallery.framework.abilities.hardware.screen.hdr.a, SurfaceHolder.Callback, BaseActivity.b, tha, qha, qda, k8a, yba, vja, sha {
    public final if2 A;
    public boolean B;
    public h7a C;
    public final ff2 D;
    public final Context j;
    public final boolean k;
    public boolean l;
    public final boolean m;
    public final /* synthetic */ lsi n;
    public final k8a o;
    public final SurfaceView p;
    public final z11 q;
    public IBrightenSession r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public ViewTreeObserver x;
    public BaseActivity y;
    public final kf2 z;

    /* compiled from: BrightenVideoRenderer.kt */
    @DebugMetadata(c = "com.oplus.gallery.business.renderer.brighten.BrightenVideoRenderer$brightVideo$1$1$1$1$1", f = "BrightenVideoRenderer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBrightenVideoRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrightenVideoRenderer.kt\ncom/oplus/gallery/business/renderer/brighten/BrightenVideoRenderer$brightVideo$1$1$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,521:1\n1#2:522\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ IBrightenSession $session;
        int label;
        final /* synthetic */ hf2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(hf2 hf2, IBrightenSession iBrightenSession, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = hf2;
            this.$session = iBrightenSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$session, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            EdrFlags S;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                hf2 hf2 = this.this$0;
                if (hf2.v && (S = hf2.S(false, true)) != null) {
                    this.$session.K2(S);
                    Boxing.boxBoolean(true);
                }
                this.this$0.r = this.$session;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BrightenVideoRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ hf2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(hf2 hf2) {
            super(0);
            this.this$0 = hf2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "dispatchOnPageIdle. isPresent=" + this.this$0.v + ", isPrepared=" + this.this$0.u;
        }
    }

    /* compiled from: BrightenVideoRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasAnimation;
        final /* synthetic */ boolean $isEnable;
        final /* synthetic */ hf2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(hf2 hf2, boolean z, boolean z2) {
            super(0);
            this.this$0 = hf2;
            this.$hasAnimation = z;
            this.$isEnable = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getSetEdrFlag. isHdrVideo= " + this.this$0.l + ", canHdrVideoPresent=" + this.this$0.B + ",hasAnimation= " + this.$hasAnimation + ", isEnable= " + this.$isEnable + ", isDolbyVideo= " + this.this$0.k;
        }
    }

    /* compiled from: BrightenVideoRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ hf2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(hf2 hf2) {
            super(0);
            this.this$0 = hf2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startPresent. isSupportBrightenUniformity=" + this.this$0.V();
        }
    }

    /* compiled from: BrightenVideoRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ hf2 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(hf2 hf2) {
            super(0);
            this.this$0 = hf2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "stopPresent. isSupportBrightenUniformity=" + this.this$0.V();
        }
    }

    public hf2() {
        throw null;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public hf2(android.content.Context r3, boolean r4, boolean r5, boolean r6, int r7) {
        /*
            r2 = this;
            r0 = r7 & 4
            r1 = 0
            if (r0 == 0) goto L_0x0006
            r5 = r1
        L_0x0006:
            r0 = r7 & 8
            if (r0 == 0) goto L_0x000b
            r6 = r1
        L_0x000b:
            r7 = r7 & 16
            if (r7 == 0) goto L_0x0015
            com.oplus.aiunit.vision.ek r7 = new com.oplus.aiunit.vision.ek
            r7.<init>(r3)
            goto L_0x0016
        L_0x0015:
            r7 = 0
        L_0x0016:
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "wrappedRenderer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r2.<init>(r7)
            r2.j = r3
            r2.k = r4
            r2.l = r5
            r2.m = r6
            com.oplus.aiunit.vision.lsi r3 = new com.oplus.aiunit.vision.lsi
            r3.<init>(r7)
            r2.n = r3
            r2.o = r7
            android.view.SurfaceView r3 = r7.m
            r4 = 4
            r3.setVisibility(r4)
            r2.p = r3
            com.oplus.aiunit.vision.z11 r3 = new com.oplus.aiunit.vision.z11
            r4 = 1
            r3.<init>(r2, r4)
            r2.q = r3
            r3 = -1
            r2.w = r3
            r5 = 0
            java.lang.String r3 = "video_screen_burn_in_warn_duration"
            long r5 = com.oplus.aiunit.vision.bq4.g(r3, r5)
            com.oplus.aiunit.vision.kf2 r3 = new com.oplus.aiunit.vision.kf2
            r3.<init>(r2, r5)
            r2.z = r3
            com.oplus.aiunit.vision.if2 r3 = new com.oplus.aiunit.vision.if2
            r3.<init>(r2)
            r2.A = r3
            r2.B = r4
            com.oplus.aiunit.vision.ff2 r3 = new com.oplus.aiunit.vision.ff2
            r3.<init>(r2)
            r2.D = r3
            android.view.SurfaceView r3 = r2.T()
            if (r3 == 0) goto L_0x0077
            android.view.SurfaceHolder r3 = r3.getHolder()
            if (r3 == 0) goto L_0x0077
            r3.addCallback(r2)
        L_0x0077:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hf2.<init>(android.content.Context, boolean, boolean, boolean, int):void");
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.zv5
    public final void M(Function1<? super Boolean, Unit> function1) {
        SurfaceView T;
        IBrightenSession iBrightenSession;
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.v = true;
        super.M(function1);
        kg8.i(U(), new d(this), 2);
        if (this.r != null) {
            EdrFlags S = S(false, true);
            if (!(S == null || (iBrightenSession = this.r) == null)) {
                iBrightenSession.K2(S);
            }
            SurfaceView T2 = T();
            z11 z11 = this.q;
            if (T2 != null) {
                T2.postDelayed(z11, 600);
            }
            if (!V() && (T = T()) != null) {
                T.postDelayed(z11, 600);
            }
        }
        this.z.e();
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.zv5
    public final void N(Function1<? super Boolean, Unit> function1) {
        SurfaceView T;
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.v = false;
        super.N(function1);
        kg8.i(U(), new e(this), 2);
        this.z.d();
        if (!V() && (T = T()) != null) {
            T.removeCallbacks(this.q);
        }
    }

    @Override // com.oplus.aiunit.vision.dw5
    public final void O(int i, View view, tx0 tx0) {
        BaseActivity baseActivity;
        Intrinsics.checkNotNullParameter(view, "parent");
        Intrinsics.checkNotNullParameter(tx0, "animationControl");
        super.O(i, view, tx0);
        this.w = i;
        Context context = view.getContext();
        if (context instanceof BaseActivity) {
            baseActivity = (BaseActivity) context;
        } else {
            baseActivity = null;
        }
        this.y = baseActivity;
    }

    /* JADX INFO: finally extract failed */
    public final void P() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Unit unit;
        Unit unit2;
        SurfaceControl surfaceControl;
        Unit unit3;
        kg8.e("BrightenVideoRenderer", "brightVideo.", null);
        Context applicationContext = this.j.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(pba.class);
        } else {
            autoCloseable = null;
        }
        pba pba = (pba) autoCloseable;
        if (pba != null) {
            try {
                f v5 = pba.v5();
                if (v5 != null) {
                    xe2 a2 = v5.a(IScreen.BrightenScene.PHOTO_PAGE_DOLBY);
                    SurfaceView T = T();
                    if (T != null) {
                        surfaceControl = wx6.b(T);
                    } else {
                        surfaceControl = null;
                    }
                    if (surfaceControl != null) {
                        a2.Y6(surfaceControl, new v4a(a2) { // from class: com.oplus.aiunit.vision.ef2
                            public final /* synthetic */ IBrightenSession b;

                            {
                                this.b = r2;
                            }

                            @Override // com.oplus.aiunit.vision.v4a
                            public final void a(boolean z) {
                                hf2 hf2 = hf2.this;
                                Intrinsics.checkNotNullParameter(hf2, "this$0");
                                IBrightenSession iBrightenSession = this.b;
                                Intrinsics.checkNotNullParameter(iBrightenSession, "$session");
                                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new hf2.a(hf2, iBrightenSession, null), 2, null);
                            }
                        });
                        unit3 = Unit.INSTANCE;
                    } else {
                        unit3 = null;
                    }
                    if (unit3 == null) {
                        kg8.o("BrightenVideoRenderer", "surfaceCreated. surfaceControl is null", null);
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.o("BrightenVideoRenderer", "surfaceCreated. session is null", null);
                }
                Unit unit4 = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(pba, null);
                unit2 = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(pba, th);
                    throw th2;
                }
            }
        } else {
            unit2 = null;
        }
        if (unit2 == null) {
            kg8.o("BrightenVideoRenderer", "surfaceCreated. IHardwareAbility is remove", null);
        }
    }

    public final void Q() {
        boolean z;
        kg8.c(U(), 3, new b(this));
        if (!this.v) {
            SurfaceView T = T();
            if (T != null) {
                T.postDelayed(new bm2(this, 2), 100);
                return;
            }
            return;
        }
        AVPlayer R = R();
        if (R != null) {
            z = R.isPlaying();
        } else {
            z = false;
        }
        if (z) {
            this.z.a();
        }
    }

    public final AVPlayer R() {
        mcn mcn = (mcn) super.k();
        if (mcn == null) {
            return null;
        }
        if (mcn instanceof oj) {
            return ((oj) mcn).b;
        }
        String U = U();
        kg8.o(U, "getAvPlayer. " + mcn.getClass().getSimpleName() + " is unsupported contentSource type!", null);
        return null;
    }

    public final EdrFlags S(boolean z, boolean z2) {
        boolean z3;
        kg8.c("BrightenVideoRenderer", 3, new c(this, z, z2));
        if (!z2 || !this.B) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3 && this.l) {
            return EdrFlags.ENABLE_HDR_VISION_EDR_ANIMATED;
        }
        if (!z3 && this.l && z) {
            return EdrFlags.DISABLE_HDR_VISION_EDR_ANIMATED;
        }
        if (!z3 && this.l && !z) {
            return EdrFlags.DISABLE_HDR_VISION_EDR;
        }
        boolean z4 = this.k;
        if (z2 && z4) {
            return EdrFlags.ENABLE_DOLBY_EDR_ANIMATED;
        }
        if (z2 || !z4) {
            return null;
        }
        return EdrFlags.DISABLE_DOLBY_EDR_ANIMATED;
    }

    public final SurfaceView T() {
        SurfaceView surfaceView = this.p;
        if (surfaceView instanceof SurfaceView) {
            return surfaceView;
        }
        return null;
    }

    public final String U() {
        return "BrightenVideoRenderer#" + this.w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public final boolean V() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        boolean z;
        f v5;
        IScreen.IBrightenUniformityOperator i;
        Context applicationContext = this.j.getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            autoCloseable = galleryApplication.a(pba.class);
        } else {
            autoCloseable = th;
        }
        try {
            pba pba = (pba) autoCloseable;
            if (pba == null || (v5 = pba.v5()) == null || (i = v5.i()) == null) {
                z = false;
            } else {
                z = i.a();
            }
            return z;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final void W() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        if (this.l && this.m) {
            this.B = bq4.e("local_hdr_switch_read", false, 6);
            Context applicationContext = this.j.getApplicationContext();
            h7a h7a = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(h7a.class);
            } else {
                autoCloseable = null;
            }
            h7a h7a2 = (h7a) autoCloseable;
            if (h7a2 != null) {
                h7a2.Y7("local_hdr_switch", this.D);
                h7a = h7a2;
            }
            this.C = h7a;
        }
    }

    @Override // com.oplus.aiunit.vision.qha
    public final void d() {
        k3c.a(new StringBuilder("onPageBrightenValidChange. isHasSetHDRBright="), this.l, "BrightenVideoRenderer", null);
        if (!this.l) {
            this.l = true;
            W();
            P();
        }
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void e() {
        this.n.e();
    }

    @Override // com.oplus.aiunit.vision.sha
    public final void i(int i) {
        SurfaceView surfaceView = this.p;
        if (surfaceView.getVisibility() != i) {
            surfaceView.setVisibility(i);
        }
    }

    @Override // com.oplus.aiunit.vision.yba
    public final void j(String str) {
        yba yba;
        Intrinsics.checkNotNullParameter(str, "reason");
        Object obj = this.g;
        if (obj instanceof yba) {
            yba = (yba) obj;
        } else {
            yba = null;
        }
        if (yba != null) {
            yba.j(str);
        }
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.p7a
    public final Object k() {
        return (mcn) super.k();
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void m() {
        this.n.m();
    }

    @Override // com.oplus.aiunit.vision.tha
    public final void onPageScrollStateChanged(int i) {
        boolean z;
        sum.a("onPageScrollStateChanged. state=", i, U(), null);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Q();
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        IBrightenSession iBrightenSession;
        k3c.a(ddo.a("onWindowFocusChanged ", z, ", "), this.s, U(), null);
        if (z && this.s) {
            kg8.A("BrightenVideoRenderer", "Renderer index " + this.w + ", onWindowFocusChanged should enable edr for recent apps or menu key pressed.");
            this.s = false;
            EdrFlags S = S(false, true);
            if (S != null && (iBrightenSession = this.r) != null) {
                iBrightenSession.K2(S);
            }
        }
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.a
    public final void p(IBrightenSession.ChannelState channelState) {
        Intrinsics.checkNotNullParameter(channelState, "state");
        String U = U();
        kg8.e(U, "onChannelStateChanged. state=" + channelState, null);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity.b
    public final void q(BaseActivity.InteractionType interactionType) {
        Intrinsics.checkNotNullParameter(interactionType, "type");
        if (interactionType == BaseActivity.InteractionType.TOUCH) {
            this.z.a();
        }
    }

    @Override // com.oplus.aiunit.vision.k8a
    public final void r(Boolean bool) {
        k8a k8a = this.o;
        if (k8a != null) {
            k8a.r(bool);
        }
    }

    @Override // com.oplus.aiunit.vision.qda
    public final void s(String str) {
        IBrightenSession iBrightenSession;
        Intrinsics.checkNotNullParameter(str, "reason");
        this.s = true;
        EdrFlags S = S(false, false);
        if (S != null && (iBrightenSession = this.r) != null) {
            iBrightenSession.K2(S);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        gf2.a(bl2.a("surfaceChanged. format ", i, ", width ", i2, ", height "), i3, U(), null);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        kg8.e(U(), "surfaceCreated.", null);
        P();
        if (!this.t) {
            kg8.i("BrightenVideoRenderer", jf2.INSTANCE, 2);
            this.t = true;
            ViewTreeObserver viewTreeObserver = this.p.getViewTreeObserver();
            if (viewTreeObserver != null) {
                this.x = viewTreeObserver;
                viewTreeObserver.addOnWindowFocusChangeListener(this);
            }
            this.z.e();
            BaseActivity baseActivity = this.y;
            if (baseActivity != null) {
                baseActivity.L(this);
            }
        }
        W();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        IBrightenSession iBrightenSession;
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        EdrFlags S = S(true, false);
        if (!(S == null || (iBrightenSession = this.r) == null)) {
            iBrightenSession.K2(S);
        }
        IBrightenSession iBrightenSession2 = this.r;
        if (iBrightenSession2 != null) {
            iBrightenSession2.close();
        }
        AVPlayer R = R();
        if (R != null) {
            R.i(this.A);
        }
        if (this.t) {
            kg8.i("BrightenVideoRenderer", lf2.INSTANCE, 2);
            this.t = false;
            ViewTreeObserver viewTreeObserver = this.x;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    viewTreeObserver = null;
                }
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnWindowFocusChangeListener(this);
                }
            }
            this.x = null;
            this.z.d();
            BaseActivity baseActivity = this.y;
            if (baseActivity != null) {
                baseActivity.c0(this);
            }
        }
        h7a h7a = this.C;
        if (h7a != null) {
            h7a.i8("local_hdr_switch", this.D);
        }
        h7a h7a2 = this.C;
        if (h7a2 != null) {
            h7a2.close();
        }
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.p7a
    public final void t(Object obj) {
        mcn mcn = (mcn) obj;
        if (!Intrinsics.areEqual(super.k(), mcn)) {
            AVPlayer R = R();
            if2 if2 = this.A;
            if (R != null) {
                R.i(if2);
            }
            super.t(mcn);
            AVPlayer R2 = R();
            if (R2 != null) {
                AVController.b.a(R2, if2, 6);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void u(boolean z) {
        this.n.u(z);
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.p7a
    public final Object v() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.k8a
    public final Boolean w() {
        k8a k8a = this.o;
        if (k8a != null) {
            return k8a.w();
        }
        return null;
    }
}
