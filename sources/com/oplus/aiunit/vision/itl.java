package com.oplus.aiunit.vision;

import android.os.Handler;
import com.oplus.aiunit.vision.coa;
import com.oplus.aiunit.vision.qtl;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TaskDispatcher.kt */
/* loaded from: classes8.dex */
public abstract class itl<Task extends coa> implements qtl.a {

    /* renamed from: a */
    public final String f5633a;
    public qtl<Task> b;
    public final Handler c;
    public volatile boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public StringBuilder g = new StringBuilder();
    public final Lazy h = LazyKt.lazy(new b(this));

    /* compiled from: TaskDispatcher.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "freeze";
        }
    }

    /* compiled from: TaskDispatcher.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Runnable> {
        final /* synthetic */ itl<Task> this$0;

        /* compiled from: TaskDispatcher.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ itl<Task> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(itl<Task> itl) {
                super(0);
                this.this$0 = itl;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "run:unable to start next! skip[" + ((Object) this.this$0.g) + ']';
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(itl<Task> itl) {
            super(0);
            this.this$0 = itl;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.oplus.aiunit.vision.itl */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: boolean : 0x0031: IGET  (r3v0 boolean A[REMOVE]) = (r5v0 com.oplus.aiunit.vision.itl) com.oplus.aiunit.vision.itl.f boolean), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: int : 0x003d: INVOKE  (r4v1 int A[REMOVE]) = 
          (wrap: com.oplus.aiunit.vision.qtl<Task extends com.oplus.aiunit.vision.coa> : 0x003b: IGET  (r4v0 com.oplus.aiunit.vision.qtl<Task extends com.oplus.aiunit.vision.coa> A[REMOVE]) = (r5v0 com.oplus.aiunit.vision.itl) com.oplus.aiunit.vision.itl.b com.oplus.aiunit.vision.qtl)
         type: INTERFACE call: com.oplus.aiunit.vision.foa.size():int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (wrap: long : 0x0047: INVOKE  (r3v2 long A[REMOVE]) =  type: STATIC call: java.lang.System.currentTimeMillis():long), (';' char)] */
        public static final void invoke$lambda$1(itl itl) {
            boolean z;
            Intrinsics.checkNotNullParameter(itl, "this$0");
            itl.d = false;
            itl.e = true;
            while (itl.b()) {
                try {
                    Task c = itl.b.c();
                    if (c == 0) {
                        itl.g = new StringBuilder();
                        itl.e = false;
                        return;
                    }
                    itl.g(c);
                } catch (Throwable th) {
                    itl.e = false;
                    throw th;
                }
            }
            boolean z2 = bi8.f2380a;
            if (bi8.f2380a) {
                z = ((Boolean) ci8.p2.getValue()).booleanValue();
            } else {
                z = false;
            }
            if (z) {
                StringBuilder sb = itl.g;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(itl.f);
                sb2.append(FileHighlighter.PARAMS_DIVIDER);
                sb2.append(itl.b.size());
                sb2.append(FileHighlighter.PARAMS_DIVIDER);
                sb2.append(System.currentTimeMillis());
                sb2.append(';');
                sb.append(sb2.toString());
                if (itl.g.length() > 800) {
                    kg8.c(itl.f5633a, 3, new a(itl));
                    itl.g = new StringBuilder();
                }
            }
            itl.e = false;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Runnable invoke() {
            return new kf8(this.this$0, 2);
        }
    }

    public itl(String str, qtl<Task> qtl, Handler handler) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(qtl, "taskManager");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f5633a = str;
        this.b = qtl;
        this.c = handler;
        this.b.b = this;
    }

    @Override // com.oplus.aiunit.vision.qtl.a
    public final void a() {
        c(0);
    }

    public abstract boolean b();

    public void c(long j) {
        if (!this.f) {
            e(j);
        }
    }

    public final void d() {
        kg8.c(this.f5633a, 3, a.INSTANCE);
        this.f = true;
        this.c.removeCallbacksAndMessages(null);
    }

    public final void e(long j) {
        if (!this.d || !this.e) {
            this.c.removeCallbacks((Runnable) this.h.getValue());
            this.c.postDelayed((Runnable) this.h.getValue(), j);
            this.d = true;
        }
    }

    public abstract void g(Task task);
}
