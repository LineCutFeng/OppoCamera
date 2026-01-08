package com.oplus.aiunit.vision;

import android.os.HandlerThread;
import com.oplus.aiunit.vision.d6l;
import com.oplus.aiunit.vision.n6l;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StagingPipesII.kt */
@SourceDebugExtension({"SMAP\nStagingPipesII.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StagingPipesII.kt\ncom/oplus/gallery/cobox/ecs/scheduler/staging/StagingPipesII\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,194:1\n13309#2,2:195\n*S KotlinDebug\n*F\n+ 1 StagingPipesII.kt\ncom/oplus/gallery/cobox/ecs/scheduler/staging/StagingPipesII\n*L\n73#1:195,2\n*E\n"})
/* loaded from: classes8.dex */
public final class j6l {

    /* renamed from: a  reason: collision with root package name */
    public final Map<d6l, List<String>> f5782a;
    public final kpl b;
    public final g6l d;
    public final g6l e;
    public final g6l f;
    public final LinkedList c = new LinkedList();
    public final x0m g = new x0m(new HandlerThread("staging:dispatcher"));
    public final v3c h = new v3c(this, 2);

    /* compiled from: StagingPipesII.kt */
    /* loaded from: classes8.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f5783a;
        public final Function0<Unit> b;
        public final d6l[] c;

        /* compiled from: StagingPipesII.kt */
        /* renamed from: com.oplus.aiunit.vision.j6l$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0267a extends a {
            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public C0267a(long r5) {
                /*
                    r4 = this;
                    com.oplus.aiunit.vision.i6l r0 = com.oplus.aiunit.vision.i6l.INSTANCE
                    java.lang.String r1 = "onFinished"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                    r1 = 4
                    com.oplus.aiunit.vision.d6l[] r1 = new com.oplus.aiunit.vision.d6l[r1]
                    r2 = 0
                    com.oplus.aiunit.vision.d6l$f r3 = com.oplus.aiunit.vision.d6l.f.f3136a
                    r1[r2] = r3
                    r2 = 1
                    com.oplus.aiunit.vision.d6l$c r3 = com.oplus.aiunit.vision.d6l.c.f3133a
                    r1[r2] = r3
                    com.oplus.aiunit.vision.d6l$b r2 = com.oplus.aiunit.vision.d6l.b.f3132a
                    r3 = 2
                    r1[r3] = r2
                    r2 = 3
                    com.oplus.aiunit.vision.d6l$a r3 = com.oplus.aiunit.vision.d6l.a.f3131a
                    r1[r2] = r3
                    r4.<init>(r5, r0, r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j6l.a.C0267a.<init>(long):void");
            }
        }

        /* compiled from: StagingPipesII.kt */
        /* loaded from: classes8.dex */
        public static final class b extends a {
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(n6l.b bVar) {
                super(Long.MAX_VALUE, bVar, new d6l[]{d6l.d.f3134a});
                Intrinsics.checkNotNullParameter(bVar, "onFinished");
            }
        }

        /* compiled from: StagingPipesII.kt */
        /* loaded from: classes8.dex */
        public static final class c extends a {
            /* JADX WARNING: Illegal instructions before constructor call */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public c() {
                /*
                    r4 = this;
                    com.oplus.aiunit.vision.k6l r0 = com.oplus.aiunit.vision.k6l.INSTANCE
                    java.lang.String r1 = "onFinished"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                    r1 = 1
                    com.oplus.aiunit.vision.d6l[] r1 = new com.oplus.aiunit.vision.d6l[r1]
                    r2 = 0
                    com.oplus.aiunit.vision.d6l$e r3 = com.oplus.aiunit.vision.d6l.e.f3135a
                    r1[r2] = r3
                    r2 = 0
                    r4.<init>(r2, r0, r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j6l.a.c.<init>():void");
            }
        }

        public a() {
            throw null;
        }

        public a(long j, Function0 function0, d6l[] d6lArr) {
            this.f5783a = j;
            this.b = function0;
            this.c = d6lArr;
        }
    }

    public j6l(Map map, kpl kpl, p6l p6l, q6l q6l, r6l r6l) {
        Intrinsics.checkNotNullParameter(map, "stagingSpecs");
        Intrinsics.checkNotNullParameter(kpl, "systemsCtrl");
        Intrinsics.checkNotNullParameter(p6l, "onCreateMainPipe");
        Intrinsics.checkNotNullParameter(q6l, "onCreateRenderingPipe");
        Intrinsics.checkNotNullParameter(r6l, "onCreateOutputPipe");
        this.f5782a = map;
        this.b = kpl;
        this.d = p6l.invoke();
        this.e = q6l.invoke();
        this.f = r6l.invoke();
    }

    public final void a() {
        x0m x0m = this.g;
        v3c v3c = this.h;
        if (!x0m.hasCallbacks(v3c)) {
            x0m.post(v3c);
        }
    }
}
