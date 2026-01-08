package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.PointF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import java.util.concurrent.CancellationException;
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
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: PhotoLnSTouchEventHandler.kt */
/* loaded from: classes9.dex */
public final class h0g {
    public static final long o = bq4.g("lns_short_long_press_time_out_in_ms", 0);
    public static final long p = (long) ViewConfiguration.getLongPressTimeout();
    public static final long q = (long) ViewConfiguration.getDoubleTapTimeout();

    /* renamed from: a  reason: collision with root package name */
    public final Context f4880a;
    public final PhotoViewModel b;
    public boolean c;
    public Function1<? super PointF, Unit> d;
    public Function0<Unit> e;
    public Function0<Unit> f;
    public boolean g;
    public jxf h;
    public Long i;
    public boolean j;
    public boolean m;
    public final Lazy k = LazyKt.lazy(new c(this));
    public final Lazy l = LazyKt.lazy(new b(this));
    public final PointF n = new PointF(0.0f, 0.0f);

    /* compiled from: PhotoLnSTouchEventHandler.kt */
    /* loaded from: classes9.dex */
    public final class a implements Function1<MotionEvent, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final Function1<Boolean, Unit> f4881a;
        public final Function1<PointF, Unit> b;
        public Job c;
        public final /* synthetic */ h0g d;

        /* compiled from: PhotoLnSTouchEventHandler.kt */
        /* renamed from: com.oplus.aiunit.vision.h0g$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0224a extends Lambda implements Function0<String> {
            public static final C0224a INSTANCE = new C0224a();

            public C0224a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[OnShortLongPressListener] invoke ACTION_DOWN ";
            }
        }

        /* compiled from: PhotoLnSTouchEventHandler.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSTouchEventHandler$OnShortLongPressListener$invoke$2", f = "PhotoLnSTouchEventHandler.kt", i = {}, l = {373, 375}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ PointF $touchPosition;
            int label;
            final /* synthetic */ a this$0;

            /* compiled from: PhotoLnSTouchEventHandler.kt */
            @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSTouchEventHandler$OnShortLongPressListener$invoke$2$1", f = "PhotoLnSTouchEventHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.h0g$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0225a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PointF $touchPosition;
                int label;
                final /* synthetic */ a this$0;

                /* compiled from: PhotoLnSTouchEventHandler.kt */
                /* renamed from: com.oplus.aiunit.vision.h0g$a$b$a$a  reason: collision with other inner class name */
                /* loaded from: classes9.dex */
                public static final class C0226a extends Lambda implements Function0<Unit> {
                    final /* synthetic */ PointF $touchPosition;
                    final /* synthetic */ a this$0;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0226a(a aVar, PointF pointF) {
                        super(0);
                        this.this$0 = aVar;
                        this.$touchPosition = pointF;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final void invoke() {
                        this.this$0.b.invoke(this.$touchPosition);
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0225a(a aVar, PointF pointF, Continuation<? super C0225a> continuation) {
                    super(2, continuation);
                    this.this$0 = aVar;
                    this.$touchPosition = pointF;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0225a(this.this$0, this.$touchPosition, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        qi8.b("PhotoLnSTouchEventHandler.shortLongPressCallback", new C0226a(this.this$0, this.$touchPosition));
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0225a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(a aVar, PointF pointF, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = aVar;
                this.$touchPosition = pointF;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, this.$touchPosition, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    qi8.d("PhotoLnSTouchEventHandler.shortLongPressJob");
                    long coerceAtMost = RangesKt.coerceAtMost(h0g.o, h0g.p);
                    this.label = 1;
                    if (DelayKt.delay(coerceAtMost, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qi8.g();
                MainCoroutineDispatcher immediate = tfj.i(Dispatchers.INSTANCE).getImmediate();
                C0225a aVar = new C0225a(this.this$0, this.$touchPosition, null);
                this.label = 2;
                if (BuildersKt.withContext(immediate, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public a(h0g h0g, b.a aVar, b.C0227b bVar) {
            Intrinsics.checkNotNullParameter(aVar, "actionDownCallback");
            Intrinsics.checkNotNullParameter(bVar, "shortLongPressCallback");
            this.d = h0g;
            this.f4881a = aVar;
            this.b = bVar;
        }

        public final void a() {
            Job job = this.c;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0018, code lost:
            if (r0 != 5) goto L_0x0097;
         */
        /* renamed from: b */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke(android.view.MotionEvent r12) {
            /*
                r11 = this;
                java.lang.String r0 = "event"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                int r0 = r12.getActionMasked()
                r1 = 0
                r2 = 2
                r3 = 1
                com.oplus.aiunit.vision.h0g r4 = r11.d
                if (r0 == 0) goto L_0x0049
                if (r0 == r3) goto L_0x0045
                if (r0 == r2) goto L_0x001c
                r12 = 3
                if (r0 == r12) goto L_0x0045
                r12 = 5
                if (r0 == r12) goto L_0x0045
                goto L_0x0097
            L_0x001c:
                android.graphics.PointF r0 = r4.n
                float r2 = r0.x
                float r0 = r0.y
                float r3 = r12.getX()
                float r12 = r12.getY()
                float r12 = com.oplus.aiunit.vision.rgc.a(r2, r0, r3, r12)
                kotlin.Lazy r0 = r4.k
                java.lang.Object r0 = r0.getValue()
                android.view.ViewConfiguration r0 = (android.view.ViewConfiguration) r0
                if (r0 == 0) goto L_0x003c
                int r1 = r0.getScaledTouchSlop()
            L_0x003c:
                float r0 = (float) r1
                int r12 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
                if (r12 < 0) goto L_0x0097
                r11.a()
                goto L_0x0097
            L_0x0045:
                r11.a()
                goto L_0x0097
            L_0x0049:
                com.oplus.aiunit.vision.h0g$a$a r0 = com.oplus.aiunit.vision.h0g.a.C0224a.INSTANCE
                java.lang.String r5 = "PhotoLnSTouchEventHandler"
                com.oplus.aiunit.vision.kg8.i(r5, r0, r2)
                long r6 = android.os.SystemClock.uptimeMillis()
                long r8 = r12.getDownTime()
                long r6 = r6 - r8
                long r8 = com.oplus.aiunit.vision.h0g.p
                int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r0 <= 0) goto L_0x0060
                r1 = r3
            L_0x0060:
                kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r0 = r11.f4881a
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
                r0.invoke(r2)
                r0 = 0
                if (r1 == 0) goto L_0x0074
                java.lang.String r11 = "[OnShortLongPressListener] intercept ACTION_DOWN is true!"
                com.oplus.aiunit.vision.kg8.K(r5, r11, r0)
                java.lang.Boolean r11 = java.lang.Boolean.TRUE
                return r11
            L_0x0074:
                android.graphics.PointF r1 = new android.graphics.PointF
                float r2 = r12.getX()
                float r12 = r12.getY()
                r1.<init>(r2, r12)
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r5 = r4.b
                kotlinx.coroutines.Dispatchers r12 = kotlinx.coroutines.Dispatchers.INSTANCE
                kotlinx.coroutines.CoroutineDispatcher r6 = com.oplus.aiunit.vision.tfj.b(r12)
                r7 = 0
                com.oplus.aiunit.vision.h0g$a$b r8 = new com.oplus.aiunit.vision.h0g$a$b
                r8.<init>(r11, r1, r0)
                r9 = 2
                r10 = 0
                kotlinx.coroutines.Job r12 = kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
                r11.c = r12
            L_0x0097:
                java.lang.Boolean r11 = java.lang.Boolean.FALSE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.h0g.a.invoke(android.view.MotionEvent):java.lang.Boolean");
        }
    }

    /* compiled from: PhotoLnSTouchEventHandler.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<a> {
        final /* synthetic */ h0g this$0;

        /* compiled from: PhotoLnSTouchEventHandler.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<Boolean, Unit> {
            final /* synthetic */ h0g this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(h0g h0g) {
                super(1);
                this.this$0 = h0g;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                this.this$0.j = z;
            }
        }

        /* compiled from: PhotoLnSTouchEventHandler.kt */
        /* renamed from: com.oplus.aiunit.vision.h0g$b$b  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0227b extends Lambda implements Function1<PointF, Unit> {
            final /* synthetic */ h0g this$0;

            /* compiled from: PhotoLnSTouchEventHandler.kt */
            /* renamed from: com.oplus.aiunit.vision.h0g$b$b$a */
            /* loaded from: classes9.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ h0g this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(h0g h0g) {
                    super(0);
                    this.this$0 = h0g;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "shortLongPressCallback shortLongPressTimeout=" + h0g.o + " shortLongPressed Time=" + this.this$0.i;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0227b(h0g h0g) {
                super(1);
                this.this$0 = h0g;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PointF pointF) {
                invoke(pointF);
                return Unit.INSTANCE;
            }

            public final void invoke(PointF pointF) {
                Intrinsics.checkNotNullParameter(pointF, "touchPosition");
                this.this$0.i = Long.valueOf(SystemClock.uptimeMillis());
                kg8.i("PhotoLnSTouchEventHandler", new a(this.this$0), 2);
                Function1<? super PointF, Unit> function1 = this.this$0.d;
                if (function1 != null) {
                    function1.invoke(pointF);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(h0g h0g) {
            super(0);
            this.this$0 = h0g;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            h0g h0g = this.this$0;
            return new a(h0g, new a(h0g), new C0227b(this.this$0));
        }
    }

    /* compiled from: PhotoLnSTouchEventHandler.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<ViewConfiguration> {
        final /* synthetic */ h0g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(h0g h0g) {
            super(0);
            this.this$0 = h0g;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ViewConfiguration invoke() {
            Context context = this.this$0.f4880a;
            if (context != null) {
                return ViewConfiguration.get(context);
            }
            return null;
        }
    }

    public h0g(Context context, PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        this.f4880a = context;
        this.b = photoViewModel;
    }

    public final a a() {
        return (a) this.l.getValue();
    }
}
