package com.oplus.aiunit.vision;

import android.util.Size;
import com.oplus.aiunit.aikit.base.utils.BitmapUtil;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.editingvvm.olive.OLiveSlowMotionState;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.slowmotion.statemachine.Event;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.slowmotion.statemachine.State;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SlowMotionImpl.kt */
@SourceDebugExtension({"SMAP\nSlowMotionImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlowMotionImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/SlowMotionImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n1#2:215\n*E\n"})
/* loaded from: classes10.dex */
public final class cyk implements CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    public final com.oplus.gallery.photoeditor.editingvvm.olive.h f3047a;
    public final xpa b;
    public final syk c;
    public final h d = new h(this);

    /* compiled from: SlowMotionImpl.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3048a;

        static {
            int[] iArr = new int[OLiveSlowMotionState.values().length];
            try {
                iArr[OLiveSlowMotionState.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OLiveSlowMotionState.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OLiveSlowMotionState.OPENING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f3048a = iArr;
        }
    }

    /* compiled from: SlowMotionImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ OLiveSlowMotionState $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(OLiveSlowMotionState oLiveSlowMotionState) {
            super(0);
            this.$state = oLiveSlowMotionState;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "start: " + this.$state;
        }
    }

    /* compiled from: SlowMotionImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ cyk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(cyk cyk) {
            super(0);
            this.this$0 = cyk;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            cyk.h(this.this$0);
            cyk cyk = this.this$0;
            xpa xpa = cyk.b;
            if (xpa != null) {
                han.l(xpa, "VideoEditVM/SlowMotion", cyk.d);
            }
            xpa xpa2 = this.this$0.b;
            if (xpa2 != null) {
                han.e(xpa2, "VideoEditVM/SlowMotion", Boolean.TRUE);
            }
        }
    }

    /* compiled from: SlowMotionImpl.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ cyk this$0;

        /* compiled from: SlowMotionImpl.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ cyk this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(cyk cyk) {
                super(0);
                this.this$0 = cyk;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "MARKED_ERROR " + this.this$0.d();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(cyk cyk) {
            super(0);
            this.this$0 = cyk;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("SlowMotionPipelineImpl", 3, new a(this.this$0));
            cyk.f(this.this$0);
            cyk cyk = this.this$0;
            xpa xpa = cyk.b;
            if (xpa != null) {
                xpa.h("VideoEditVM/SlowMotion", cyk.d);
            }
            xpa xpa2 = this.this$0.b;
            if (xpa2 != null) {
                han.e(xpa2, "VideoEditVM/SlowMotion", Boolean.FALSE);
            }
        }
    }

    /* compiled from: SlowMotionImpl.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ cyk this$0;

        /* compiled from: SlowMotionImpl.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ cyk this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(cyk cyk) {
                super(0);
                this.this$0 = cyk;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "MARKED_SUCCESS " + this.this$0.d();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(cyk cyk) {
            super(0);
            this.this$0 = cyk;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            w3e w3e;
            long j;
            Size size;
            mpa mpa;
            e1b k;
            gh1 k2;
            kg8.c("SlowMotionPipelineImpl", 3, new a(this.this$0));
            cyk cyk = this.this$0;
            ryk d = cyk.d();
            if (d != null) {
                xpa xpa = cyk.b;
                if (xpa == null || (w3e = (w3e) han.b(xpa, "OliveVM/UiState")) == null) {
                    w3e = new w3e(null, 0, false, false, null, 0, 0, -1);
                }
                String str = d.g;
                if (str == null) {
                    str = d.f;
                }
                w3e.w = str;
                com.oplus.gallery.photoeditor.editingvvm.olive.h hVar = cyk.f3047a;
                fgn fgn = (str == null || (mpa = (mpa) hVar.o.getValue()) == null || (k = mpa.k()) == null || (k2 = k.k(str)) == null) ? null : k2.f4582a;
                if (fgn != null) {
                    j = fgn.f4127a;
                } else {
                    j = w3e.y;
                }
                w3e.y = j;
                w3e.z = RangesKt.coerceIn(MathKt.roundToLong((((float) (w3e.b - 500)) / ((float) w3e.g)) * ((float) j)), 0L, w3e.y);
                w3e.A = RangesKt.coerceIn(MathKt.roundToLong((((float) (w3e.b + 500)) / ((float) w3e.g)) * ((float) w3e.y)), 0L, w3e.y);
                w3e.x = ((float) w3e.y) / ((float) TimeUnit.MILLISECONDS.toMicros(w3e.g));
                k8i<w3e> k8i = hVar.h;
                if (k8i != null) {
                    k8i.a(w3e);
                }
                if (fgn == null) {
                    size = new Size(0, 0);
                } else {
                    Size size2 = fgn.b;
                    int i = fgn.c;
                    size = (i == 1 || i == 3) ? xsk.f(size2) : size2;
                }
                AvEffect.a0.f14093a.getClass();
                t6e t6e = (t6e) hVar.y(AvEffect.a0.b);
                if (t6e == null) {
                    t6e = new t6e(0, 0, false, false, 0, 0, false, 0.0f, 0, 0, 0, 0, 0, BitmapUtil.kMaxChannelValue);
                }
                s96.g(cyk.f3047a, t6e.o(t6e, 0, 0, false, false, false, false, false, 0, 0, true, w3e.w, w3e.x, w3e.z, w3e.A, size.getWidth(), size.getHeight(), w3e.y, 511), null, false, null, 14);
            }
            cyk.g(this.this$0);
            cyk cyk2 = this.this$0;
            xpa xpa2 = cyk2.b;
            if (xpa2 != null) {
                xpa2.h("VideoEditVM/SlowMotion", cyk2.d);
            }
        }
    }

    /* compiled from: SlowMotionImpl.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ cyk this$0;

        /* compiled from: SlowMotionImpl.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ cyk this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(cyk cyk) {
                super(0);
                this.this$0 = cyk;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "USER_CANCEL " + this.this$0.d();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(cyk cyk) {
            super(0);
            this.this$0 = cyk;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("SlowMotionPipelineImpl", 3, new a(this.this$0));
            cyk.f(this.this$0);
            cyk cyk = this.this$0;
            xpa xpa = cyk.b;
            if (xpa != null) {
                xpa.h("VideoEditVM/SlowMotion", cyk.d);
            }
            xpa xpa2 = this.this$0.b;
            if (xpa2 != null) {
                han.e(xpa2, "VideoEditVM/SlowMotion", Boolean.FALSE);
            }
        }
    }

    /* compiled from: SlowMotionImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.SlowMotionImpl$migrateState$1", f = "SlowMotionImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Event $event;
        int label;
        final /* synthetic */ cyk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(cyk cyk, Event event, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = cyk;
            this.$event = event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.this$0, this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.c.a(this.$event);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public cyk(com.oplus.gallery.photoeditor.editingvvm.olive.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "oliveVM");
        this.f3047a = hVar;
        this.b = hVar.f9810a.x;
        State state = State.IDLE;
        syk syk = new syk(state);
        State state2 = State.PROCESS;
        syk.d(new s7l<>(state, state2, Event.BEGIN_PROCESS, new c(this)));
        syk.d(new s7l<>(state2, state, Event.MARKED_ERROR, new d(this)));
        syk.d(new s7l<>(state2, state, Event.MARKED_SUCCESS, new e(this)));
        syk.d(new s7l<>(state2, state, Event.USER_CANCEL, new f(this)));
        this.c = syk;
    }

    public static final void a(cyk cyk, w3e w3e, ryk ryk) {
        cyk.getClass();
        if (ryk != null) {
            w3e.v = (int) ryk.d;
            w3e.B = ryk.f9697a;
            w3e.C = ryk.b;
        }
    }

    public static void f(cyk cyk) {
        ryk d2 = cyk.d();
        cyk.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(cyk, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new dyk(cyk, d2, null), 2, null);
    }

    public static void g(cyk cyk) {
        ryk d2 = cyk.d();
        cyk.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(cyk, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new eyk(cyk, d2, null), 2, null);
    }

    public static void h(cyk cyk) {
        ryk d2 = cyk.d();
        cyk.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(cyk, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new fyk(cyk, d2, null), 2, null);
    }

    public final void b(OLiveSlowMotionState oLiveSlowMotionState) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(oLiveSlowMotionState, "state");
        kg8.c("SlowMotionPipelineImpl", 3, new b(oLiveSlowMotionState));
        AvEffect.a0.f14093a.getClass();
        t6e t6e = (t6e) this.f3047a.y(AvEffect.a0.b);
        if (t6e != null) {
            str = t6e.u;
        } else {
            str = null;
        }
        if (str != null) {
            if (oLiveSlowMotionState == OLiveSlowMotionState.OPEN) {
                z = true;
            } else {
                z = false;
            }
            s96.g(this.f3047a, t6e.o(t6e, 0, 0, false, false, false, false, false, 0, 0, z, null, 0.0f, 0, 0, 0, 0, 0, 130559), null, false, null, 14);
            int i = a.f3048a[oLiveSlowMotionState.ordinal()];
            if (i == 1) {
                g(this);
            } else if (i == 2) {
                f(this);
            }
        } else {
            int i2 = a.f3048a[oLiveSlowMotionState.ordinal()];
            if (i2 == 1) {
                e(Event.BEGIN_PROCESS);
            } else if (i2 == 2) {
                e(Event.USER_CANCEL);
            } else if (i2 == 3) {
                e(Event.USER_CANCEL);
            }
        }
    }

    public final ryk d() {
        xpa xpa = this.b;
        if (xpa != null) {
            return (ryk) han.b(xpa, "VideoEditVM/SlowMotion");
        }
        return null;
    }

    public final void e(Event event) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new g(this, event, null), 2, null);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f3047a.getCoroutineContext();
    }

    /* compiled from: SlowMotionImpl.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<ryk, Unit> {
        final /* synthetic */ cyk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(cyk cyk) {
            super(1);
            this.this$0 = cyk;
        }

        public final void invoke(ryk ryk) {
            if (ryk != null) {
                if (ryk.c == 1) {
                    cyk.h(this.this$0);
                } else if (ryk.f9697a == 0) {
                    this.this$0.e(Event.MARKED_SUCCESS);
                } else {
                    this.this$0.e(Event.MARKED_ERROR);
                }
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ryk ryk) {
            invoke(ryk);
            return Unit.INSTANCE;
        }
    }
}
