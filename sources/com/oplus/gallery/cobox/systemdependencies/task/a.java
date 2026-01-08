package com.oplus.gallery.cobox.systemdependencies.task;

import android.os.Looper;
import com.oplus.aiunit.vision.b16;
import com.oplus.aiunit.vision.c07;
import com.oplus.aiunit.vision.d07;
import com.oplus.aiunit.vision.dik;
import com.oplus.aiunit.vision.e07;
import com.oplus.aiunit.vision.ig4;
import com.oplus.aiunit.vision.in9;
import com.oplus.aiunit.vision.ly3;
import com.oplus.aiunit.vision.o44;
import com.oplus.aiunit.vision.p44;
import com.oplus.aiunit.vision.qim;
import com.oplus.aiunit.vision.rd8;
import com.oplus.aiunit.vision.sy3;
import com.oplus.aiunit.vision.tsl;
import com.oplus.aiunit.vision.ui9;
import com.oplus.aiunit.vision.uk9;
import com.oplus.aiunit.vision.x0m;
import com.oplus.aiunit.vision.xj9;
import com.oplus.aiunit.vision.ysl;
import com.oplus.gallery.cobox.systemdependencies.task.TaskManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.ThreadPoolDispatcherKt;

/* compiled from: CoBoxTaskManager.kt */
/* loaded from: classes8.dex */
public final class a extends b16 implements TaskManager {
    public static final int m = RangesKt.coerceIn(Runtime.getRuntime().availableProcessors() * 2, 4, 8);
    public final String b = "tasks";
    public final d07 c;
    public final ui9 d;
    public final ui9 e;
    public final in9 f;
    public final x0m g;
    public final x0m h;
    public final Lazy i;
    public final Lazy j;
    public final ExecutorCoroutineDispatcher k;
    public final CoroutineScope l;

    /* compiled from: CoBoxTaskManager.kt */
    /* renamed from: com.oplus.gallery.cobox.systemdependencies.task.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public /* synthetic */ class C0728a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13822a;

        static {
            int[] iArr = new int[TaskManager.Pipe.values().length];
            try {
                iArr[TaskManager.Pipe.Main.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TaskManager.Pipe.Rendering.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TaskManager.Pipe.Output.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13822a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(ly3 ly3, ig4 ig4) {
        super(ly3.b());
        d07 d07;
        Intrinsics.checkNotNullParameter(ly3, "context");
        Intrinsics.checkNotNullParameter(ig4, "sharedEgl");
        Intrinsics.checkNotNullParameter(ig4, "sharedEgl");
        d07.a.f3068a.getClass();
        Intrinsics.checkNotNullParameter(ig4, "eglContextGetter");
        c07 c07 = new c07(ig4);
        Intrinsics.checkNotNullParameter(c07, "sharedEgl");
        if (uk9.a(c07.b)) {
            d07 = new dik(c07);
        } else {
            d07 = new e07();
        }
        this.c = d07;
        ui9 ui9 = new ui9("staging:pipe:output", d07.a());
        this.d = ui9;
        ui9 ui92 = new ui9("staging:pipe:rendering", d07.a());
        this.e = ui92;
        Looper mainLooper = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(mainLooper, "getMainLooper(...)");
        this.f = new in9(mainLooper);
        this.g = new x0m(ui9);
        this.h = new x0m(ui92);
        this.i = LazyKt.lazy(new o44(this));
        this.j = LazyKt.lazy(new p44(this));
        this.k = ThreadPoolDispatcherKt.newFixedThreadPoolContext(m, "staging:pipe:asset");
        this.l = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.task.TaskManager
    public final MainCoroutineDispatcher B() {
        return Dispatchers.getMain();
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.task.TaskManager
    public final Job D0(CoroutineDispatcher coroutineDispatcher, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(function2, "block");
        return BuildersKt__Builders_commonKt.launch$default(this.l, coroutineDispatcher, null, function2, 2, null);
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.task.TaskManager
    public final <R> rd8<R> G0(TaskManager.Pipe pipe, boolean z, Function0<? extends R> function0) {
        Intrinsics.checkNotNullParameter(pipe, "pipe");
        Intrinsics.checkNotNullParameter(function0, "onRun");
        return V0(pipe, new b(function0), z, e.INSTANCE);
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.task.TaskManager
    public final CoroutineDispatcher O0() {
        return Dispatchers.getDefault();
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.task.TaskManager
    public final ExecutorCoroutineDispatcher R0() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.b16
    public final void U0() {
        qim qim = new qim(this.c, 3);
        x0m x0m = this.g;
        x0m.post(qim);
        CoroutineScopeKt.cancel$default(this.l, null, 1, null);
        this.f.removeCallbacksAndMessages(null);
        this.h.b();
        x0m.b();
        this.k.close();
    }

    public final sy3 V0(TaskManager.Pipe pipe, b bVar, boolean z, Function1 function1) {
        boolean z2;
        Intrinsics.checkNotNullParameter(pipe, "pipe");
        Intrinsics.checkNotNullParameter(bVar, "task");
        Intrinsics.checkNotNullParameter(function1, "onFinished");
        sy3 sy3 = new sy3(bVar, function1);
        int i = C0728a.f13822a[pipe.ordinal()];
        if (i == 1) {
            z2 = this.f.a(new Function0<Unit>(sy3) { // from class: com.oplus.gallery.cobox.systemdependencies.task.b
                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    ((sy3) this.receiver).run();
                }
            }, z);
        } else if (i == 2) {
            z2 = this.h.a(new Function0<Unit>(sy3) { // from class: com.oplus.gallery.cobox.systemdependencies.task.c
                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    ((sy3) this.receiver).run();
                }
            }, z);
        } else if (i == 3) {
            z2 = this.g.a(new Function0<Unit>(sy3) { // from class: com.oplus.gallery.cobox.systemdependencies.task.d
                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    ((sy3) this.receiver).run();
                }
            }, z);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (z2) {
            return sy3;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.wol
    public final String getName() {
        return this.b;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.task.TaskManager
    public final xj9 p() {
        return (xj9) this.i.getValue();
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.task.TaskManager
    public final xj9 r() {
        return (xj9) this.j.getValue();
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.task.TaskManager
    public final <T> Deferred<T> s0(CoroutineDispatcher coroutineDispatcher, Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(function2, "block");
        return BuildersKt__Builders_commonKt.async$default(this.l, coroutineDispatcher, null, function2, 2, null);
    }

    /* compiled from: CoBoxTaskManager.kt */
    /* loaded from: classes8.dex */
    public static final class b implements tsl<R> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function0<R> f13823a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function0<? extends R> */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function0<? extends R> function0) {
            this.f13823a = function0;
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [R, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.tsl
        public final R b(ysl ysl) {
            Intrinsics.checkNotNullParameter(ysl, "context");
            return this.f13823a.invoke();
        }

        @Override // com.oplus.aiunit.vision.tsl
        public final void a() {
        }

        @Override // com.oplus.aiunit.vision.tsl
        public final void onRelease() {
        }
    }
}
