package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.sig;
import com.oplus.gallery.framework.abilities.cast.action.PlayerOperation;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CastServiceOs12.kt */
/* loaded from: classes9.dex */
public final class v73 extends un1 {
    public final boolean g = ps7.h();
    public final Lazy h = LazyKt.lazy(d.INSTANCE);
    public y5a i;

    /* compiled from: CastServiceOs12.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11119a;

        static {
            int[] iArr = new int[PlayerOperation.values().length];
            try {
                iArr[PlayerOperation.SEEK_TO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerOperation.PLAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayerOperation.PAUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlayerOperation.STOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11119a = iArr;
        }
    }

    /* compiled from: CastServiceOs12.kt */
    /* loaded from: classes9.dex */
    public static final class b extends b77 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ v73 f11120a;

        public b(v73 v73) {
            this.f11120a = v73;
        }

        @Override // com.oplus.aiunit.vision.b77
        public final void c() {
            this.f11120a.e.f();
        }

        @Override // com.oplus.aiunit.vision.b77
        public final void d(int i) {
            this.f11120a.e.onError(i);
        }

        @Override // com.oplus.aiunit.vision.b77
        public final void f() {
            this.f11120a.e.onLoading();
        }

        @Override // com.oplus.aiunit.vision.b77
        public final void g() {
            this.f11120a.e.g();
        }

        @Override // com.oplus.aiunit.vision.b77
        public final void i(int i, int i2) {
            this.f11120a.e.c((long) i, (long) i2, false);
        }

        @Override // com.oplus.aiunit.vision.b77
        public final void k() {
            this.f11120a.e.d();
        }

        @Override // com.oplus.aiunit.vision.b77
        public final void l() {
            this.f11120a.e.a();
        }
    }

    /* compiled from: CastServiceOs12.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.cast.CastServiceOs12$sendAction$1", f = "CastServiceOs12.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ r5a $action;
        final /* synthetic */ Function3<Integer, r5a, String, Unit> $actionStateCallback;
        int label;
        final /* synthetic */ v73 this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super com.oplus.aiunit.vision.r5a, ? super java.lang.String, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(v73 v73, r5a r5a, Function3<? super Integer, ? super r5a, ? super String, Unit> function3, Continuation<? super c> continuation) {
            super(1, continuation);
            this.this$0 = v73;
            this.$action = r5a;
            this.$actionStateCallback = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.this$0, this.$action, this.$actionStateCallback, continuation);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: com.oplus.aiunit.vision.o1l */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x007f  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0083  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x009f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
            // Method dump skipped, instructions count: 246
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v73.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CastServiceOs12.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<e2l> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final e2l invoke() {
            return new e2l();
        }
    }

    public v73() {
        new b(this);
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void C6(r5a r5a, Function3<? super Integer, ? super r5a, ? super String, Unit> function3) {
        Intrinsics.checkNotNullParameter(r5a, TrackHelper.KEY_ACTION_NAME);
        cw4.a(new c(this, r5a, function3, null));
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final void M(sig.g gVar) {
        this.i = gVar;
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final boolean m5(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "featureName");
        if (Intrinsics.areEqual(str, "feature_intercept_on_keycode_volume_down_when_video")) {
            z = true;
        } else {
            z = Intrinsics.areEqual(str, "feature_intercept_on_keycode_volume_up_when_video");
        }
        if (z) {
            return false;
        }
        kg8.e("CastServiceOs12", "getFeature not implemented featureName=".concat(str), null);
        return false;
    }

    @Override // com.oplus.aiunit.vision.x5a
    public final boolean w5() {
        return this.g;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
