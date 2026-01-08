package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.eraser.client.AutoCorrectionCallback;
import com.oplus.aiunit.eraser.client.AutoCorrectionClient;
import com.oplus.aiunit.eraser.data.AutoCorrectionResult;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: AutoCorrectionProxyImpl.kt */
@SourceDebugExtension({"SMAP\nAutoCorrectionProxyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoCorrectionProxyImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/transform/autocorrection/proxy/AutoCorrectionProxyImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,423:1\n1#2:424\n*E\n"})
/* loaded from: classes10.dex */
public final class gf1 implements x3a {
    public final EditingVM b;
    public final Application c;
    public final xpa d;
    public final qlc e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public com.oplus.gallery.framework.abilities.editing.sink.a j;
    public boolean k;
    public boolean l;
    public AutoCorrectionResult m;
    public k8i<AutoCorrectionResult> n;
    public final b9 o;

    /* compiled from: AutoCorrectionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<AutoCorrectionCallback> {
        final /* synthetic */ gf1 this$0;

        /* compiled from: AutoCorrectionProxyImpl.kt */
        /* renamed from: com.oplus.aiunit.vision.gf1$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0214a extends Lambda implements Function0<String> {
            final /* synthetic */ AutoCorrectionResult $result;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0214a(AutoCorrectionResult autoCorrectionResult) {
                super(0);
                this.$result = autoCorrectionResult;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "autoCorrectionCallback, result: " + this.$result;
            }
        }

        /* compiled from: AutoCorrectionProxyImpl.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "autoCorrectionCallback, algo is fail.";
            }
        }

        /* compiled from: AutoCorrectionProxyImpl.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "autoCorrectionCallback Failed to report exception because media is null.";
            }
        }

        /* compiled from: AutoCorrectionProxyImpl.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "autoCorrectionCallback, Failed to report because result is null.";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gf1 gf1) {
            super(0);
            this.this$0 = gf1;
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x00d5, code lost:
            if (r0 > 0) goto L_0x00d7;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static final void invoke$lambda$3(com.oplus.aiunit.vision.gf1 r10, com.oplus.aiunit.eraser.data.AutoCorrectionResult r11) {
            /*
                java.lang.String r0 = "this$0"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                com.oplus.aiunit.vision.gf1$a$a r0 = new com.oplus.aiunit.vision.gf1$a$a
                r0.<init>(r11)
                java.lang.String r1 = "AutoCorrectionProxy"
                r2 = 3
                com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
                if (r11 == 0) goto L_0x001a
                double r3 = r11.getRotationZ()
                double r3 = -r3
                r11.setRotationZ(r3)
            L_0x001a:
                r10.getClass()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r3 = "onEnd, result: "
                r0.<init>(r3)
                r0.append(r11)
                java.lang.String r3 = ", abandoneAutoCorrectionResult: "
                r0.append(r3)
                boolean r3 = r10.l
                com.oplus.aiunit.vision.al2.b(r0, r3, r1, r2)
                r0 = 0
                r10.k = r0
                r10.m = r11
                boolean r0 = r10.l
                if (r0 != 0) goto L_0x0044
                com.oplus.aiunit.vision.if1 r0 = new com.oplus.aiunit.vision.if1
                r0.<init>(r11, r10)
                com.oplus.gallery.photoeditor.editingvvm.EditingVM r3 = r10.b
                com.oplus.aiunit.vision.fw4.a(r3, r0)
            L_0x0044:
                r10.c()
                r0 = 0
                if (r11 == 0) goto L_0x00e7
                boolean r3 = com.oplus.aiunit.vision.x16.m(r11)
                if (r3 == 0) goto L_0x009d
                long r3 = com.oplus.aiunit.vision.of1.f8019a
                long r5 = java.lang.System.currentTimeMillis()
                long r5 = r5 - r3
                com.oplus.aiunit.vision.of1.b = r5
                java.lang.Boolean r10 = r11.getOutOfRange()
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
                if (r10 == 0) goto L_0x006f
                r10 = 2147483647(0x7fffffff, float:NaN)
                com.oplus.aiunit.vision.of1.c = r10
                com.oplus.aiunit.vision.of1.d = r10
                com.oplus.aiunit.vision.of1.e = r10
                goto L_0x008d
            L_0x006f:
                double r3 = r11.getRotationX()
                int r10 = kotlin.math.MathKt.roundToInt(r3)
                com.oplus.aiunit.vision.of1.c = r10
                double r3 = r11.getRotationY()
                int r10 = kotlin.math.MathKt.roundToInt(r3)
                com.oplus.aiunit.vision.of1.d = r10
                double r10 = r11.getRotationZ()
                int r10 = kotlin.math.MathKt.roundToInt(r10)
                com.oplus.aiunit.vision.of1.e = r10
            L_0x008d:
                java.lang.String r4 = "2006025046"
                com.oplus.aiunit.vision.pf1 r8 = com.oplus.aiunit.vision.pf1.INSTANCE
                com.oplus.aiunit.vision.ynm r3 = com.oplus.aiunit.vision.kom.b
                java.lang.String r5 = "2006025"
                r6 = 0
                r7 = 0
                r9 = 12
                com.oplus.aiunit.vision.ynm.c(r3, r4, r5, r6, r7, r8, r9)
                goto L_0x00e5
            L_0x009d:
                com.oplus.aiunit.vision.gf1$a$b r3 = com.oplus.aiunit.vision.gf1.a.b.INSTANCE
                com.oplus.aiunit.vision.kg8.c(r1, r2, r3)
                com.oplus.aiunit.vision.qlc r10 = r10.e
                if (r10 == 0) goto L_0x00de
                java.lang.String r0 = "mediaItem"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                java.lang.String r0 = "result"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                int r0 = r11.getCode()
                int r3 = r11.getSpecificCode()
                java.lang.String r11 = r11.getMessage()
                if (r11 != 0) goto L_0x00c0
                java.lang.String r11 = ""
            L_0x00c0:
                if (r3 <= 0) goto L_0x00c9
                com.oplus.gallery.photoeditor.track.EditExceptionType r4 = com.oplus.gallery.photoeditor.track.EditExceptionType.CLOUD_EXCEPTION
                int r4 = r4.ordinal()
                goto L_0x00d1
            L_0x00c9:
                if (r0 <= 0) goto L_0x00dc
                com.oplus.gallery.photoeditor.track.EditExceptionType r4 = com.oplus.gallery.photoeditor.track.EditExceptionType.AIUNIT_EXCEPTION
                int r4 = r4.ordinal()
            L_0x00d1:
                if (r3 <= 0) goto L_0x00d5
                r0 = r3
                goto L_0x00d7
            L_0x00d5:
                if (r0 <= 0) goto L_0x00dc
            L_0x00d7:
                int r3 = com.oplus.gallery.photoeditor.R$id.strategy_ai_composition
                com.oplus.aiunit.vision.sh6.a(r4, r0, r11, r3, r10)
            L_0x00dc:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
            L_0x00de:
                if (r0 != 0) goto L_0x00e5
                com.oplus.aiunit.vision.gf1$a$c r10 = com.oplus.aiunit.vision.gf1.a.c.INSTANCE
                com.oplus.aiunit.vision.kg8.c(r1, r2, r10)
            L_0x00e5:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
            L_0x00e7:
                if (r0 != 0) goto L_0x00ee
                com.oplus.aiunit.vision.gf1$a$d r10 = com.oplus.aiunit.vision.gf1.a.d.INSTANCE
                com.oplus.aiunit.vision.kg8.c(r1, r2, r10)
            L_0x00ee:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gf1.a.invoke$lambda$3(com.oplus.aiunit.vision.gf1, com.oplus.aiunit.eraser.data.AutoCorrectionResult):void");
        }

        @Override // kotlin.jvm.functions.Function0
        public final AutoCorrectionCallback invoke() {
            return new ff1(this.this$0);
        }
    }

    /* compiled from: AutoCorrectionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<AutoCorrectionClient> {
        final /* synthetic */ gf1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(gf1 gf1) {
            super(0);
            this.this$0 = gf1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final AutoCorrectionClient invoke() {
            return new AutoCorrectionClient(this.this$0.c);
        }
    }

    /* compiled from: AutoCorrectionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<lf1> {
        final /* synthetic */ gf1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(gf1 gf1) {
            super(0);
            this.this$0 = gf1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final lf1 invoke() {
            return new lf1(this.this$0.e);
        }
    }

    /* compiled from: AutoCorrectionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ gf1 this$0;

        /* compiled from: AutoCorrectionProxyImpl.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $support;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$support = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "execute, checkSupportability = " + this.$support;
            }
        }

        /* compiled from: AutoCorrectionProxyImpl.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.transform.autocorrection.proxy.AutoCorrectionProxyImpl$execute$3$2", f = "AutoCorrectionProxyImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ gf1 this$0;

            /* compiled from: AutoCorrectionProxyImpl.kt */
            /* loaded from: classes10.dex */
            public static final class a extends Lambda implements Function1<Bitmap, Unit> {
                final /* synthetic */ gf1 this$0;

                /* compiled from: AutoCorrectionProxyImpl.kt */
                /* renamed from: com.oplus.aiunit.vision.gf1$d$b$a$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C0215a extends Lambda implements Function0<String> {
                    public static final C0215a INSTANCE = new C0215a();

                    public C0215a() {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "execute. Start auto correction...";
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(gf1 gf1) {
                    super(1);
                    this.this$0 = gf1;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                    invoke(bitmap);
                    return Unit.INSTANCE;
                }

                public final void invoke(Bitmap bitmap) {
                    Intrinsics.checkNotNullParameter(bitmap, "currentBitmap");
                    kg8.c("AutoCorrectionProxy", 3, C0215a.INSTANCE);
                    ((AutoCorrectionClient) this.this$0.h.getValue()).process(bitmap, (AutoCorrectionCallback) this.this$0.i.getValue(), 1, true, true);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(gf1 gf1, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = gf1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    gf1 gf1 = this.this$0;
                    a aVar = new a(gf1);
                    gf1.getClass();
                    kg8.c("AutoCorrectionProxy", 3, jf1.INSTANCE);
                    long currentTimeMillis = System.currentTimeMillis();
                    int i = wp4.b.d;
                    com.oplus.gallery.framework.abilities.editing.sink.a aVar2 = new com.oplus.gallery.framework.abilities.editing.sink.a(i, i, new kf1(aVar, gf1, currentTimeMillis));
                    gf1.b.b.c(IAvSink.AvSinkType.BITMAP, aVar2);
                    gf1.j = aVar2;
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(gf1 gf1) {
            super(1);
            this.this$0 = gf1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            kg8.c("AutoCorrectionProxy", 3, new a(z));
            if (z) {
                this.this$0.d();
                of1.f8019a = System.currentTimeMillis();
                gf1 gf1 = this.this$0;
                Job unused = BuildersKt__Builders_commonKt.launch$default(gf1.b, null, null, new b(gf1, null), 3, null);
            }
        }
    }

    /* compiled from: AutoCorrectionProxyImpl.kt */
    /* loaded from: classes10.dex */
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

    /* compiled from: AutoCorrectionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCreate.";
        }
    }

    /* compiled from: AutoCorrectionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDestroy.";
        }
    }

    /* compiled from: AutoCorrectionProxyImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.transform.autocorrection.proxy.AutoCorrectionProxyImpl$onDestroy$2", f = "AutoCorrectionProxyImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ gf1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(gf1 gf1, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = gf1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ((AutoCorrectionClient) this.this$0.h.getValue()).destroy();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AutoCorrectionProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ gf1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(gf1 gf1) {
            super(0);
            this.this$0 = gf1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "timeoutRunnable, autoCorrection is timeout: " + this.this$0.k;
        }
    }

    public gf1(EditingVM editingVM) {
        qlc qlc;
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        this.b = editingVM;
        this.c = editingVM.getApplication();
        xpa xpa = editingVM.x;
        this.d = xpa;
        if (xpa != null) {
            qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem");
        } else {
            qlc = null;
        }
        this.e = qlc;
        this.f = LazyKt.lazy(e.INSTANCE);
        this.g = LazyKt.lazy(new c(this));
        this.h = LazyKt.lazy(new b(this));
        this.i = LazyKt.lazy(new a(this));
        this.o = new b9(this, 6);
    }

    @Override // com.oplus.aiunit.vision.x3a
    public final void a(int i2, int i3, int i4) {
        AutoCorrectionResult autoCorrectionResult = new AutoCorrectionResult();
        autoCorrectionResult.setCode(ErrorCode.kErrorNone.value());
        autoCorrectionResult.setRotationX((double) i2);
        autoCorrectionResult.setRotationY((double) i3);
        autoCorrectionResult.setRotationZ((double) i4);
        this.m = autoCorrectionResult;
    }

    public final void b() {
        Lazy lazy = this.f;
        b9 b9Var = this.o;
        if (((Handler) lazy.getValue()).hasCallbacks(b9Var)) {
            ((Handler) lazy.getValue()).removeCallbacks(b9Var);
        }
    }

    public final void c() {
        xpa xpa = this.d;
        if (xpa != null) {
            han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.f(null, false, false, 0, 1000, null, null, null, false, 4015));
        }
        b();
    }

    public final void d() {
        RectF rectF;
        kg8.b("AutoCorrectionProxy", 3, "autoCorrectionListener.onStart.");
        this.k = true;
        this.l = false;
        xpa xpa = this.d;
        if (xpa != null) {
            Object[] objArr = new Object[1];
            mth mth = (mth) han.b(xpa, "PreviewVM/PreviewAnimationProperties");
            if (mth != null) {
                rectF = mth.i;
            } else {
                rectF = null;
            }
            objArr[0] = new NotificationAction.f(null, false, true, 300, 0, rectF, null, null, false, 3917);
            han.e(xpa, "NotificationVM/NotificationAction", objArr);
        }
        b();
        ((Handler) this.f.getValue()).postDelayed(this.o, SDKConfig.CWR_TIME);
    }

    @Override // com.oplus.aiunit.vision.x3a
    public final void execute() {
        AutoCorrectionResult autoCorrectionResult = this.m;
        if (autoCorrectionResult != null) {
            if (!x16.m(autoCorrectionResult)) {
                autoCorrectionResult = null;
            }
            if (autoCorrectionResult != null) {
                kg8.b("AutoCorrectionProxy", 3, "openAutoCorrection, Re-use valid auto correction result: " + autoCorrectionResult);
                fw4.a(this.b, new if1(autoCorrectionResult, this));
                return;
            }
        }
        if (this.k) {
            kg8.b("AutoCorrectionProxy", 3, "openAutoCorrection, Already doing auto correction now, just show the loading.");
            d();
            return;
        }
        ((lf1) this.g.getValue()).a(this.c, new d(this), new hf1(this));
    }

    @Override // com.oplus.aiunit.vision.x3a
    public final void onCreate() {
        kg8.c("AutoCorrectionProxy", 3, f.INSTANCE);
        k8i k8i = null;
        y4a y4a = this.d;
        if (y4a != null) {
            k8i = y4a.j(null, "TransformVM/AutoCorrectionDone");
        }
        this.n = k8i;
    }

    @Override // com.oplus.aiunit.vision.x3a
    public final void onDestroy() {
        kg8.c("AutoCorrectionProxy", 3, g.INSTANCE);
        xpa xpa = this.d;
        if (xpa != null) {
            han.p(xpa, "TransformVM/AutoCorrectionDone", this.n);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.b, null, null, new h(this, null), 3, null);
        ((lf1) this.g.getValue()).b();
        b();
    }
}
