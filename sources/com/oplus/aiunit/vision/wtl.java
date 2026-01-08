package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pri;
import com.oplus.aiunit.vision.wtl.a;
import com.oplus.aiunit.vision.xtl;
import com.oplus.channel.client.utils.Constants;
import java.time.Duration;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: Technology.kt */
/* loaded from: classes8.dex */
public abstract class wtl<T extends a> implements AutoCloseable {
    public static final Duration d;

    /* renamed from: a */
    public final xj9 f11856a;
    public final Lazy b = LazyKt.lazy(new d(this));
    public final Lazy c = LazyKt.lazy(new c(this));

    /* compiled from: Technology.kt */
    /* loaded from: classes8.dex */
    public interface a {

        /* compiled from: Technology.kt */
        /* renamed from: com.oplus.aiunit.vision.wtl$a$a */
        /* loaded from: classes8.dex */
        public static final class C0541a {
        }

        pri.i r(Duration duration);

        pri.i y(asi asi);
    }

    /* compiled from: Technology.kt */
    /* loaded from: classes8.dex */
    public interface b extends AutoCloseable {
        void g8(e eVar);
    }

    /* compiled from: Technology.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<List<? extends pri>> {
        final /* synthetic */ wtl<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(wtl<T> wtl) {
            super(0);
            this.this$0 = wtl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<? extends pri> invoke() {
            return this.this$0.a();
        }
    }

    /* compiled from: Technology.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<xtl> {
        final /* synthetic */ wtl<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(wtl<T> wtl) {
            super(0);
            this.this$0 = wtl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final xtl invoke() {
            return new xtl(this.this$0);
        }
    }

    /* compiled from: Technology.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ Function1<T, Unit> $callback;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super T extends com.oplus.aiunit.vision.wtl$a, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function1<? super T, Unit> function1) {
            super(1);
            this.$callback = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "$this$render");
            this.$callback.invoke(aVar);
        }
    }

    static {
        Duration ofNanos = Duration.ofNanos(Long.MAX_VALUE);
        Intrinsics.checkNotNullExpressionValue(ofNanos, "ofNanos(...)");
        d = ofNanos;
    }

    public wtl(xj9 xj9) {
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        this.f11856a = xj9;
    }

    public abstract List<pri> a();

    public abstract a c(xtl.c cVar);

    @Override // java.lang.AutoCloseable
    public final void close() {
        ((b) this.b.getValue()).close();
    }

    public final void k(Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        ((b) this.b.getValue()).g8(new e(function1));
    }
}
