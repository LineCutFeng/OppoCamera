package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import com.oplus.gallery.foundation.gstartup.task.ExecutePriority;
import com.oplus.gallery.foundation.gstartup.task.RunMode;
import com.oplus.gallery.foundation.gstartup.task.ThreadPriority;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: Task.kt */
/* loaded from: classes9.dex */
public class ssl {
    public static final Handler m = new Handler(Looper.getMainLooper());

    /* renamed from: a  reason: collision with root package name */
    public final ThreadPriority f10063a;
    public final ExecutePriority b;
    public final String[] c;
    public final RunMode d;
    public ff e;
    public final ArrayList f;
    public volatile int g;
    public final ArrayList h;
    public final HashSet i;
    public kd7 j;
    public final Function0<Unit> k;
    public String l;

    /* compiled from: Task.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Result<? extends Unit>> {
        final /* synthetic */ ssl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ssl ssl) {
            super(0);
            this.this$0 = ssl;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Result<? extends Unit> invoke() {
            return Result.m98boximpl(m55invoked1pmJ48());
        }

        /* renamed from: invoke-d1pmJ48  reason: not valid java name */
        public final Object m55invoked1pmJ48() {
            Object obj;
            ssl ssl = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                ssl.h();
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            ssl ssl2 = this.this$0;
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.o("GStartup", "Error when task[" + ssl2.l + "] running, error info: ", r1);
            }
            return obj;
        }
    }

    /* compiled from: Task.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ssl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ssl ssl) {
            super(0);
            this.this$0 = ssl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("Task[");
            sb.append(this.this$0.l);
            sb.append("] run in wrong process, skip, current=");
            sb.append(i5i.a());
            sb.append(", available=");
            String arrays = Arrays.toString(this.this$0.c);
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
            sb.append(arrays);
            return sb.toString();
        }
    }

    /* compiled from: Task.kt */
    /* loaded from: classes9.dex */
    public interface c {
        void a(String str);
    }

    /* compiled from: Task.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10064a;

        static {
            int[] iArr = new int[RunMode.values().length];
            try {
                iArr[RunMode.IMMEDIATELY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RunMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10064a = iArr;
        }
    }

    public ssl() {
        throw null;
    }

    public ssl(String str, String[] strArr, RunMode runMode) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(strArr, "executeProcesses");
        Intrinsics.checkNotNullParameter(runMode, "runMode");
        this.f10063a = ThreadPriority.DEFAULT;
        this.b = ExecutePriority.DEFAULT;
        this.d = RunMode.EXECUTOR;
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.i = new HashSet();
        this.l = str;
        this.c = strArr;
        this.d = runMode;
        this.k = null;
    }

    public void d(c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "listener");
        ArrayList arrayList = this.f;
        if (!arrayList.contains(cVar)) {
            arrayList.add(cVar);
        }
    }

    public void e(ssl ssl) {
        Intrinsics.checkNotNullParameter(ssl, "task");
        if (ssl != this) {
            ssl.getClass();
            Intrinsics.checkNotNullParameter(this, "task");
            ssl.i.add(this);
            this.h.add(ssl);
            return;
        }
        throw new IllegalStateException("A task should not after itself.");
    }

    public final void f(long j) {
        kd7 kd7 = this.j;
        if (kd7 != null) {
            String str = this.l;
            synchronized (kd7) {
                Intrinsics.checkNotNullParameter(str, "taskName");
                kg8.i("GStartup", new id7(str, j), 2);
                kd7.f6268a.put(str, Long.valueOf(j));
            }
        }
    }

    public void g() {
        this.h.clear();
        this.f.clear();
    }

    public void h() {
        Function0<Unit> function0 = this.k;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public synchronized void i() {
        if (this.g == 0) {
            this.g = 3;
            if (this.e == null) {
                this.e = new ff(this, 1);
            }
            int i = d.f10064a[this.d.ordinal()];
            if (i == 1) {
                ff ffVar = this.e;
                if (ffVar != null) {
                    ffVar.run();
                }
            } else if (i != 2) {
                ((ExecutorService) li8.c.getValue()).execute(this.e);
            } else {
                Handler handler = m;
                ff ffVar2 = this.e;
                Intrinsics.checkNotNull(ffVar2);
                handler.post(ffVar2);
            }
        } else {
            throw new IllegalStateException("You try to run task " + this.l + " twice, is there a circular dependency?");
        }
    }

    public /* synthetic */ ssl(String str, ThreadPriority threadPriority, ExecutePriority executePriority, String[] strArr, Function0 function0, int i) {
        this(str, (i & 2) != 0 ? ThreadPriority.DEFAULT : threadPriority, (i & 4) != 0 ? ExecutePriority.DEFAULT : executePriority, (i & 8) != 0 ? new String[]{i5i.a()} : strArr, (i & 16) != 0 ? null : function0);
    }

    @JvmOverloads
    public ssl(String str, ThreadPriority threadPriority, ExecutePriority executePriority, String[] strArr, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(threadPriority, "threadPriority");
        Intrinsics.checkNotNullParameter(executePriority, "executePriority");
        Intrinsics.checkNotNullParameter(strArr, "executeProcesses");
        this.f10063a = ThreadPriority.DEFAULT;
        this.b = ExecutePriority.DEFAULT;
        RunMode runMode = RunMode.EXECUTOR;
        this.d = runMode;
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.i = new HashSet();
        this.l = str;
        this.f10063a = threadPriority;
        this.b = executePriority;
        this.c = strArr;
        this.d = runMode;
        this.k = function0;
    }
}
