package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.task.a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CoBoxTaskManager.kt */
/* loaded from: classes8.dex */
public final class sy3<R> implements ysl, Runnable, rd8<R> {

    /* renamed from: a  reason: collision with root package name */
    public final tsl<R> f10131a;
    public final Function1<rd8<R>, Unit> b;
    public boolean c;
    public R d;
    public final Object e = new Object();

    /* compiled from: CoBoxTaskManager.kt */
    @SourceDebugExtension({"SMAP\nCoBoxTaskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxTaskManager.kt\ncom/oplus/gallery/cobox/systemdependencies/task/CoBoxExecutor$run$3$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $err;
        final /* synthetic */ sy3<R> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(sy3<R> sy3, Throwable th) {
            super(0);
            this.this$0 = sy3;
            this.$err = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str = "[run] an error occurred during task preparing, task: " + this.this$0.f10131a;
            this.$err.printStackTrace();
            return str;
        }
    }

    /* compiled from: CoBoxTaskManager.kt */
    @SourceDebugExtension({"SMAP\nCoBoxTaskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxTaskManager.kt\ncom/oplus/gallery/cobox/systemdependencies/task/CoBoxExecutor$run$5$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $err;
        final /* synthetic */ sy3<R> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(sy3<R> sy3, Throwable th) {
            super(0);
            this.this$0 = sy3;
            this.$err = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str = "[run] an error occurred during task executing, task: " + this.this$0.f10131a;
            this.$err.printStackTrace();
            return str;
        }
    }

    /* compiled from: CoBoxTaskManager.kt */
    @SourceDebugExtension({"SMAP\nCoBoxTaskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxTaskManager.kt\ncom/oplus/gallery/cobox/systemdependencies/task/CoBoxExecutor$run$8$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $err;
        final /* synthetic */ sy3<R> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(sy3<R> sy3, Throwable th) {
            super(0);
            this.this$0 = sy3;
            this.$err = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str = "[run] an error occurred during task releasing, task: " + this.this$0.f10131a;
            this.$err.printStackTrace();
            return str;
        }
    }

    public sy3(a.b bVar, Function1 function1) {
        Intrinsics.checkNotNullParameter(bVar, "task");
        Intrinsics.checkNotNullParameter(function1, "onFinish");
        this.f10131a = bVar;
        this.b = function1;
    }

    @Override // com.oplus.aiunit.vision.rd8
    public final R a() {
        if (!this.c) {
            synchronized (this.e) {
                if (!this.c) {
                    this.e.wait();
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        return this.d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Boolean bool;
        R r;
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            this.f10131a.a();
            bool = Result.m99constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(bool);
        if (r1 == null) {
            Boolean bool2 = Boolean.FALSE;
            if (Result.m105isFailureimpl(bool)) {
                bool = bool2;
            }
            if (((Boolean) bool).booleanValue()) {
                try {
                    r = (R) Result.m99constructorimpl(this.f10131a.b(this));
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.Companion;
                    r = (R) Result.m99constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable r12 = Result.m102exceptionOrNullimpl(r);
                if (r12 == null) {
                    if (Result.m106isSuccessimpl(r)) {
                        this.d = r;
                    }
                    try {
                        this.f10131a.onRelease();
                        obj = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion4 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th3));
                    }
                    Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                    if (r0 != null) {
                        cj.d("CoBoxExecutor", null, new c(this, r0), 2);
                        throw r0;
                    }
                } else {
                    cj.c("CoBoxExecutor", r12, new b(this, r12));
                    throw r12;
                }
            }
            this.c = true;
            synchronized (this.e) {
                this.e.notifyAll();
                Unit unit = Unit.INSTANCE;
            }
            this.b.invoke(this);
            return;
        }
        cj.c("CoBoxExecutor", r1, new a(this, r1));
        throw r1;
    }
}
