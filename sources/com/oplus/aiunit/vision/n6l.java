package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.j6l;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: StagingScheduler.kt */
/* loaded from: classes8.dex */
public final class n6l implements rfj {

    /* renamed from: a  reason: collision with root package name */
    public final y06 f7463a;
    public final kpl b;
    public final vol c;
    public final s6l d;
    public final j6l f;
    public final lb3 e = new lb3(new o6l(this));
    public final a g = new a(0);
    public final ghm h = new ghm(0);

    /* compiled from: StagingScheduler.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f7464a;
        public boolean b;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f7464a == aVar.f7464a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f7464a) * 31);
        }

        public final String toString() {
            boolean z = this.f7464a;
            boolean z2 = this.b;
            return "StagingScheduleStatus(isStartupStagePerformed=" + z + ", isShutdownStagePerformed=" + z2 + ")";
        }

        public a(int i) {
            this.f7464a = false;
            this.b = false;
        }
    }

    /* compiled from: StagingScheduler.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ n6l this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(n6l n6l) {
            super(0);
            this.this$0 = n6l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.b.a();
            this.this$0.b.release();
            this.this$0.c.release();
            j6l j6l = this.this$0.f;
            j6l.g.b();
            j6l.e.b();
            j6l.f.b();
        }
    }

    public n6l(v44 v44, bx3 bx3, Map map) {
        Intrinsics.checkNotNullParameter(v44, "context");
        Intrinsics.checkNotNullParameter(bx3, "onSchedulerConfig");
        Intrinsics.checkNotNullParameter(map, "stagingSpecs");
        this.f7463a = v44;
        h54 h54 = v44.b;
        Intrinsics.checkNotNull(h54, "null cannot be cast to non-null type com.oplus.gallery.cobox.ecs.system.SystemsCtrl");
        this.b = h54;
        g54 g54 = v44.c;
        Intrinsics.checkNotNull(g54, "null cannot be cast to non-null type com.oplus.gallery.cobox.ecs.systemdependency.SystemDependenciesCtrl");
        this.c = g54;
        s6l s6l = new s6l();
        bx3.invoke((bx3) s6l);
        this.d = s6l;
        this.f = new j6l(map, h54, new p6l(this), new q6l(this), new r6l(this));
        jhm jhm = hhm.f5082a;
    }

    @Override // com.oplus.aiunit.vision.rfj
    public final void a() {
        this.c.a(new f6l(this.f7463a, this));
        this.b.b();
        j6l j6l = this.f;
        j6l.getClass();
        j6l.a.c cVar = new j6l.a.c();
        synchronized (j6l.c) {
            j6l.c.offer(cVar);
        }
        j6l.a();
        Unit unit = Unit.INSTANCE;
        this.g.f7464a = true;
        this.e.a();
    }

    public final void b() {
        if (this.g.f7464a) {
            j6l j6l = this.f;
            j6l.getClass();
            j6l.a.c cVar = new j6l.a.c();
            synchronized (j6l.c) {
                j6l.c.offer(cVar);
            }
            j6l.a();
            this.e.a();
        }
    }

    @Override // com.oplus.aiunit.vision.rfj
    public final String getName() {
        return "staging";
    }

    @Override // com.oplus.aiunit.vision.rfj
    public final void release() {
        b bVar = new b(this);
        j6l j6l = this.f;
        j6l.getClass();
        Intrinsics.checkNotNullParameter(bVar, "onFinished");
        j6l.a.b bVar2 = new j6l.a.b(bVar);
        synchronized (j6l.c) {
            j6l.c.offer(bVar2);
        }
        j6l.a();
        Unit unit = Unit.INSTANCE;
        this.g.b = true;
    }
}
