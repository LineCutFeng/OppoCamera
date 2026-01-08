package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HandlerThreadScheduler.kt */
/* loaded from: classes7.dex */
public final class jn9 implements AppAbilityBrokerImpl.d {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f5963a = LazyKt.lazy(b.INSTANCE);
    public final Lazy b = LazyKt.lazy(new a(this));

    /* compiled from: HandlerThreadScheduler.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Handler> {
        final /* synthetic */ jn9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(jn9 jn9) {
            super(0);
            this.this$0 = jn9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(((HandlerThread) this.this$0.f5963a.getValue()).getLooper());
        }
    }

    /* compiled from: HandlerThreadScheduler.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<HandlerThread> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerThread invoke() {
            return de3.a("HandlerThreadScheduler");
        }
    }

    @Override // com.oplus.appability.impl.AppAbilityBrokerImpl.d
    public final void a(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ((Handler) this.b.getValue()).removeCallbacks(runnable);
    }

    @Override // com.oplus.appability.impl.AppAbilityBrokerImpl.d
    public final void b(long j, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ((Handler) this.b.getValue()).postDelayed(runnable, j);
    }

    @Override // com.oplus.appability.impl.AppAbilityBrokerImpl.d
    public final void schedule(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ((Handler) this.b.getValue()).post(runnable);
    }
}
