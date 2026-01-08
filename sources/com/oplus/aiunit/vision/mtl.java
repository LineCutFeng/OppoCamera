package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ssl;
import com.oplus.gallery.foundation.gstartup.task.ExecutePriority;
import com.oplus.gallery.foundation.gstartup.task.RunMode;
import com.oplus.gallery.foundation.gstartup.task.ThreadPriority;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TaskGroup.kt */
@SourceDebugExtension({"SMAP\nTaskGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskGroup.kt\ncom/oplus/gallery/foundation/gstartup/task/TaskGroup\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,351:1\n1855#2,2:352\n*S KotlinDebug\n*F\n+ 1 TaskGroup.kt\ncom/oplus/gallery/foundation/gstartup/task/TaskGroup\n*L\n51#1:352,2\n*E\n"})
/* loaded from: classes9.dex */
public final class mtl extends ssl implements gae {
    public final a n;
    public final a o;
    public final ArrayList p = new ArrayList();
    public kd7 q = new kd7();
    public final ArrayList r = new ArrayList();

    /* compiled from: TaskGroup.kt */
    /* loaded from: classes9.dex */
    public static final class a extends ssl {
        public final boolean n;
        public gae o;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, String str) {
            super(str, null, null, null, null, 30);
            Intrinsics.checkNotNullParameter(str, "name");
            this.n = z;
        }

        @Override // com.oplus.aiunit.vision.ssl
        public final void h() {
            gae gae = this.o;
            if (gae == null) {
                return;
            }
            if (this.n) {
                gae.c();
            } else {
                gae.b();
            }
        }
    }

    /* compiled from: TaskGroup.kt */
    /* loaded from: classes9.dex */
    public static final class b implements wsl {

        /* renamed from: a  reason: collision with root package name */
        public final mtl f7330a;
        public ssl b = null;
        public boolean c = true;
        public final kd7 d;

        /* compiled from: TaskGroup.kt */
        /* loaded from: classes9.dex */
        public static final class a extends ssl {
            public final /* synthetic */ Runnable n;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, ThreadPriority threadPriority, ExecutePriority executePriority, String[] strArr, Runnable runnable) {
                super(str, threadPriority, executePriority, strArr, null, 16);
                this.n = runnable;
            }

            @Override // com.oplus.aiunit.vision.ssl
            public final void h() {
                this.n.run();
            }
        }

        public b() {
            mtl mtl = new mtl();
            this.f7330a = mtl;
            kd7 kd7 = new kd7();
            this.d = kd7;
            Intrinsics.checkNotNullParameter(kd7, "monitor");
            mtl.q = kd7;
            mtl.n.j = kd7;
            mtl.o.j = kd7;
        }

        @Override // com.oplus.aiunit.vision.wsl
        public final /* bridge */ /* synthetic */ b a(ssl ssl) {
            d(ssl);
            return this;
        }

        @Override // com.oplus.aiunit.vision.wsl
        public final b b(String str, ThreadPriority threadPriority, ExecutePriority executePriority, String[] strArr, Runnable runnable) {
            Intrinsics.checkNotNullParameter(str, "taskName");
            Intrinsics.checkNotNullParameter(threadPriority, "threadPriority");
            Intrinsics.checkNotNullParameter(executePriority, "executePriority");
            Intrinsics.checkNotNullParameter(strArr, "executeProcesses");
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            d(new a(str, threadPriority, executePriority, strArr, runnable));
            return this;
        }

        public final b c(String str, String[] strArr, RunMode runMode, ct ctVar) {
            Intrinsics.checkNotNullParameter(str, "taskName");
            Intrinsics.checkNotNullParameter(strArr, "executeProcesses");
            Intrinsics.checkNotNullParameter(runMode, "runMode");
            Intrinsics.checkNotNullParameter(ctVar, "runnable");
            d(new ntl(str, strArr, runMode, ctVar));
            return this;
        }

        public final void d(ssl ssl) {
            Intrinsics.checkNotNullParameter(ssl, "task");
            e();
            RunMode runMode = RunMode.IMMEDIATELY;
            RunMode runMode2 = ssl.d;
            kd7 kd7 = this.d;
            mtl mtl = this.f7330a;
            if (runMode2 == runMode) {
                this.b = null;
                ssl.j = kd7;
                ssl.d(new c(mtl));
                Intrinsics.checkNotNullParameter(ssl, "task");
                mtl.r.add(ssl);
                return;
            }
            ssl.j = kd7;
            ssl.d(new c(mtl));
            ssl.e(mtl.o);
            this.b = ssl;
            this.c = false;
        }

        public final void e() {
            ssl ssl;
            if (!this.c && (ssl = this.b) != null) {
                a aVar = this.f7330a.n;
                Intrinsics.checkNotNull(ssl);
                aVar.e(ssl);
            }
        }

        public final b f(ssl ssl) {
            Intrinsics.checkNotNullParameter(ssl, "task");
            ssl ssl2 = this.b;
            if (ssl2 != null) {
                Intrinsics.checkNotNull(ssl2);
                ssl.e(ssl2);
                a aVar = this.f7330a.o;
                aVar.getClass();
                Intrinsics.checkNotNullParameter(ssl, "task");
                aVar.i.remove(ssl);
                this.c = true;
                return this;
            }
            throw new IllegalStateException("Must have a cache task.");
        }

        public final void g(String str) {
            Intrinsics.checkNotNullParameter(str, "name");
            mtl mtl = this.f7330a;
            mtl.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            mtl.l = str;
        }
    }

    /* compiled from: TaskGroup.kt */
    /* loaded from: classes9.dex */
    public static final class c implements ssl.c {

        /* renamed from: a  reason: collision with root package name */
        public final mtl f7331a;

        public c(mtl mtl) {
            Intrinsics.checkNotNullParameter(mtl, "taskGroup");
            this.f7331a = mtl;
        }

        @Override // com.oplus.aiunit.vision.ssl.c
        public final void a(String str) {
            Intrinsics.checkNotNullParameter(str, "taskName");
            this.f7331a.a(str);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mtl() {
        super("TaskGroup", null, null, null, null, 30);
        Intrinsics.checkNotNullParameter("TaskGroup", "name");
        a aVar = new a(true, "TaskGroup".concat(".Start"));
        aVar.o = this;
        this.n = aVar;
        a aVar2 = new a(false, "TaskGroup".concat(".End"));
        aVar2.o = this;
        this.o = aVar2;
    }

    @Override // com.oplus.aiunit.vision.gae
    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "taskName");
        Iterator it = this.p.iterator();
        while (it.hasNext()) {
            ((gae) it.next()).a(str);
        }
    }

    @Override // com.oplus.aiunit.vision.gae
    public final void b() {
        kd7 kd7 = this.q;
        String str = this.l;
        kd7.getClass();
        Intrinsics.checkNotNullParameter(str, "groupName");
        kd7.c = System.currentTimeMillis() - kd7.b;
        kg8.i("GStartup", new jd7(str, kd7), 2);
        f(this.q.c);
        Iterator it = this.p.iterator();
        while (it.hasNext()) {
            ((gae) it.next()).b();
        }
    }

    @Override // com.oplus.aiunit.vision.gae
    public final void c() {
        kd7 kd7 = this.q;
        kd7.getClass();
        kd7.b = System.currentTimeMillis();
        Iterator it = this.p.iterator();
        while (it.hasNext()) {
            ((gae) it.next()).c();
        }
    }

    @Override // com.oplus.aiunit.vision.ssl
    public final void d(ssl.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "listener");
        this.o.d(new ssl.c(this) { // from class: com.oplus.aiunit.vision.ltl
            public final /* synthetic */ mtl b;

            {
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.ssl.c
            public final void a(String str) {
                ssl.c cVar2 = ssl.c.this;
                Intrinsics.checkNotNullParameter(cVar2, "$listener");
                mtl mtl = this.b;
                Intrinsics.checkNotNullParameter(mtl, "this$0");
                Intrinsics.checkNotNullParameter(str, "it");
                cVar2.a(mtl.l);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ssl
    public final synchronized void e(ssl ssl) {
        Intrinsics.checkNotNullParameter(ssl, "task");
        this.o.e(ssl);
    }

    @Override // com.oplus.aiunit.vision.ssl
    public final void g() {
        super.g();
        this.p.clear();
    }

    @Override // com.oplus.aiunit.vision.ssl
    public final void i() {
        a aVar = this.n;
        if (!(!aVar.h.isEmpty())) {
            aVar.e(this.o);
        }
        aVar.i();
        Iterator it = this.r.iterator();
        while (it.hasNext()) {
            ((ssl) it.next()).i();
        }
    }

    @Override // com.oplus.aiunit.vision.ssl
    public final void h() {
    }
}
