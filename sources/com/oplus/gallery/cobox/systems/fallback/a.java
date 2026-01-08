package com.oplus.gallery.cobox.systems.fallback;

import androidx.core.util.Pools;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.cj;
import com.oplus.aiunit.vision.clb;
import com.oplus.aiunit.vision.e54;
import com.oplus.aiunit.vision.e6l;
import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.gj;
import com.oplus.aiunit.vision.h3b;
import com.oplus.aiunit.vision.ipm;
import com.oplus.aiunit.vision.jcc;
import com.oplus.aiunit.vision.m54;
import com.oplus.aiunit.vision.m9i;
import com.oplus.aiunit.vision.mh5;
import com.oplus.aiunit.vision.n9i;
import com.oplus.aiunit.vision.op7;
import com.oplus.aiunit.vision.pp7;
import com.oplus.aiunit.vision.pz9;
import com.oplus.aiunit.vision.q38;
import com.oplus.aiunit.vision.qed;
import com.oplus.aiunit.vision.qkm;
import com.oplus.aiunit.vision.qp7;
import com.oplus.aiunit.vision.ra7;
import com.oplus.aiunit.vision.rp7;
import com.oplus.aiunit.vision.sp7;
import com.oplus.aiunit.vision.szk;
import com.oplus.aiunit.vision.t71;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.tp7;
import com.oplus.aiunit.vision.uol;
import com.oplus.aiunit.vision.xi7;
import com.oplus.aiunit.vision.y06;
import com.oplus.aiunit.vision.yk7;
import com.oplus.aiunit.vision.zri;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.cobox.systemdependencies.config.s1;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systems.fallback.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FallbackSystem.kt */
@SourceDebugExtension({"SMAP\nFallbackSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FallbackSystem.kt\ncom/oplus/gallery/cobox/systems/fallback/FallbackSystem\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n41#2,5:367\n1855#3,2:372\n1855#3,2:375\n1855#3,2:377\n1#4:374\n*S KotlinDebug\n*F\n+ 1 FallbackSystem.kt\ncom/oplus/gallery/cobox/systems/fallback/FallbackSystem\n*L\n103#1:367,5\n157#1:372,2\n236#1:375,2\n241#1:377,2\n*E\n"})
/* loaded from: classes8.dex */
public final class a extends e6l {
    public zri i;
    public yk7 l;
    public final Lazy g = LazyKt.lazy(new pp7(this));
    public final e54 h = c(tp7.INSTANCE);
    public final e54 j = c(rp7.INSTANCE);
    public final e54 k = c(qp7.INSTANCE);
    public final ArrayList m = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final q38 o = new q38();
    public final q38 p = new q38();
    public final C0729a q = new C0729a();

    /* compiled from: FallbackSystem.kt */
    @SourceDebugExtension({"SMAP\nFallbackSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FallbackSystem.kt\ncom/oplus/gallery/cobox/systems/fallback/FallbackSystem$LayoutRemember\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,366:1\n1855#2,2:367\n*S KotlinDebug\n*F\n+ 1 FallbackSystem.kt\ncom/oplus/gallery/cobox/systems/fallback/FallbackSystem$LayoutRemember\n*L\n305#1:367,2\n*E\n"})
    /* renamed from: com.oplus.gallery.cobox.systems.fallback.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0729a {
        public szk d;
        public boolean e;

        /* renamed from: a  reason: collision with root package name */
        public final LinkedHashMap f13824a = new LinkedHashMap();
        public final LinkedHashSet b = new LinkedHashSet();
        public final g38 c = new g38();
        public final b f = new b();

        /* compiled from: FallbackSystem.kt */
        /* renamed from: com.oplus.gallery.cobox.systems.fallback.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public interface AbstractC0730a {
            void a(Object obj, float f, float f2, float f3, float f4, Function0<Unit> function0);
        }

        /* compiled from: FallbackSystem.kt */
        /* renamed from: com.oplus.gallery.cobox.systems.fallback.a$a$b */
        /* loaded from: classes8.dex */
        public final class b implements AbstractC0730a {
            /* JADX WARN: Incorrect args count in method signature: ()V */
            public b() {
            }

            @Override // com.oplus.gallery.cobox.systems.fallback.a.C0729a.AbstractC0730a
            public final void a(Object obj, float f, float f2, float f3, float f4, Function0<Unit> function0) {
                boolean z;
                boolean z2;
                Intrinsics.checkNotNullParameter(obj, "key");
                Intrinsics.checkNotNullParameter(function0, "onChange");
                C0729a aVar = C0729a.this;
                aVar.b.remove(obj);
                LinkedHashMap linkedHashMap = aVar.f13824a;
                c cVar = (c) linkedHashMap.get(obj);
                if (!aVar.e && cVar != null) {
                    float[] fArr = cVar.f13826a.f8797a;
                    boolean z3 = false;
                    if (fArr[0] == f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (fArr[1] == f2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            if (fArr[3] == f4) {
                                z3 = true;
                            }
                            if (z3) {
                                return;
                            }
                        }
                    }
                }
                if (cVar != null) {
                    cVar.f13826a.q3(f, f2, f3, f4);
                } else {
                    LinkedList linkedList = tii.d;
                    cVar = new c(tii.b.c(f, f2, f3, f4));
                }
                linkedHashMap.put(obj, cVar);
                function0.invoke();
            }
        }

        /* compiled from: FallbackSystem.kt */
        /* renamed from: com.oplus.gallery.cobox.systems.fallback.a$a$c */
        /* loaded from: classes8.dex */
        public static final class c {

            /* renamed from: a  reason: collision with root package name */
            public final tii f13826a;

            public c(tii tii) {
                Intrinsics.checkNotNullParameter(tii, "layout");
                this.f13826a = tii;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof c) && Intrinsics.areEqual(this.f13826a, ((c) obj).f13826a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f13826a.hashCode();
            }

            public final String toString() {
                return "SnapState(layout=" + this.f13826a + ")";
            }
        }
    }

    /* compiled from: FallbackSystem.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<m9i, Unit> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(1);
            this.this$0 = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(m9i m9i) {
            invoke(m9i);
            return Unit.INSTANCE;
        }

        public final void invoke(m9i m9i) {
            Intrinsics.checkNotNullParameter(m9i, AIAskManager.KEY_QUERY);
            this.this$0.i = (zri) mh5.a(m9i, zri.w);
        }
    }

    /* compiled from: FallbackSystem.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<m9i, Unit> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(a aVar) {
            super(1);
            this.this$0 = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(m9i m9i) {
            invoke(m9i);
            return Unit.INSTANCE;
        }

        public final void invoke(m9i m9i) {
            Intrinsics.checkNotNullParameter(m9i, AIAskManager.KEY_QUERY);
            this.this$0.l = (yk7) mh5.a(m9i, yk7.s);
        }
    }

    /* compiled from: FallbackSystem.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onAttach] Config manager no found, is it registered?";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a() {
        super("fallback", op7.INSTANCE);
        Intrinsics.checkNotNullParameter("fallback", "name");
    }

    public static void i(qed qed, int i, Object obj) {
        boolean z;
        if (i < 0 || i >= qed.getCount()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            qed.set(i, obj);
        }
    }

    @Override // com.oplus.aiunit.vision.e6l, com.oplus.aiunit.vision.a16
    public final void e(y06 y06, uol uol) {
        Intrinsics.checkNotNullParameter(y06, "context");
        Intrinsics.checkNotNullParameter(uol, "dependencies");
        super.e(y06, uol);
        this.h.c(new b(this));
        this.j.c(n9i.INSTANCE);
        this.k.c(new c(this));
        if (((t1) this.g.getValue()) == null) {
            cj.d("FallbackSystem", null, d.INSTANCE, 2);
        }
    }

    @Override // com.oplus.aiunit.vision.e6l, com.oplus.aiunit.vision.a16
    public final void f() {
        super.f();
        this.h.d();
        this.j.d();
        this.k.d();
        this.i = null;
    }

    @Override // com.oplus.aiunit.vision.e6l
    public final void h(e54 e54, long j) {
        Intrinsics.checkNotNullParameter(e54, AIAskManager.KEY_QUERY);
        gj.a("FallbackSystem.Fallback");
        try {
            cj.e("FallbackSystem", new sp7(j));
            t1 t1Var = (t1) this.g.getValue();
            if (t1Var != null) {
                Unit unit = (Unit) t1Var.M0(new Function1<t1, Unit>(j, e54) { // from class: com.oplus.gallery.cobox.systems.fallback.FallbackSystem$onUpdateEntities$1$2
                    final /* synthetic */ m9i $query;
                    final /* synthetic */ long $timestampNanos;

                    /* compiled from: FallbackSystem.kt */
                    @SourceDebugExtension({"SMAP\nFallbackSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FallbackSystem.kt\ncom/oplus/gallery/cobox/systems/fallback/FallbackSystem$onUpdateEntities$1$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
                    /* loaded from: classes8.dex */
                    public static final class a extends Lambda implements Function1<a.C0729a.AbstractC0730a, Unit> {
                        final /* synthetic */ m9i $query;
                        final /* synthetic */ t1 $this_lock;
                        final /* synthetic */ a this$0;

                        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                        public a(a aVar, m9i m9i, t1 t1Var) {
                            super(1);
                            this.this$0 = aVar;
                            this.$query = m9i;
                            this.$this_lock = t1Var;
                        }

                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(a.C0729a.AbstractC0730a aVar) {
                            invoke(aVar);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(a.C0729a.AbstractC0730a aVar) {
                            a aVar2;
                            int i;
                            Configs.b bVar;
                            clb clb;
                            Intrinsics.checkNotNullParameter(aVar, "$this$withLayoutRemember");
                            a aVar3 = this.this$0;
                            LinkedHashSet<ra7> a2 = this.$query.a();
                            zri zri = this.this$0.i;
                            t1 t1Var = this.$this_lock;
                            ArrayList arrayList = aVar3.m;
                            arrayList.clear();
                            ArrayList arrayList2 = aVar3.n;
                            arrayList2.clear();
                            for (ra7 ra7 : a2) {
                                t71 t71 = (t71) pz9.c(ra7, t71.d);
                                if (t71 != null) {
                                    int i2 = t71.b;
                                    if (zri == null || (clb = (clb) pz9.c(ra7, clb.t)) == null) {
                                        aVar2 = aVar3;
                                        i = i2;
                                    } else {
                                        q38 q38 = aVar3.o;
                                        q38.n(clb.c, clb.d, 0.0f, 1.0f);
                                        ipm ipm = zri.s;
                                        g38.t0(ipm.f, q38);
                                        q38 q382 = aVar3.p;
                                        q382.n(clb.e, clb.f, 0.0f, 1.0f);
                                        g38.t0(ipm.f, q382);
                                        Integer valueOf = Integer.valueOf(i2);
                                        float f = clb.c;
                                        float f2 = clb.d;
                                        float f3 = clb.e;
                                        float f4 = clb.f;
                                        b bVar2 = new b(aVar3, t1Var, i2);
                                        aVar2 = aVar3;
                                        i = i2;
                                        aVar.a(valueOf, f, f2, f3, f4, bVar2);
                                    }
                                    jcc jcc = (jcc) pz9.c(ra7, jcc.l);
                                    if (!(jcc == null || ((bVar = t1Var.k().j.get(i)) != null && bVar.c() == jcc.g && bVar.d() == jcc.h && bVar.b() == jcc.i && bVar.a() == jcc.j))) {
                                        c.e<Configs.b> eVar = t1Var.k().j;
                                        Configs.b.a aVar4 = Configs.b.f13784a;
                                        boolean z = jcc.g;
                                        boolean z2 = jcc.h;
                                        boolean z3 = jcc.i;
                                        boolean z4 = jcc.j;
                                        aVar4.getClass();
                                        a.i(eVar, i, new Configs.b.C0717b(z, z2, z3, z4));
                                    }
                                    qkm qkm = (qkm) pz9.c(ra7, qkm.f);
                                    if (qkm != null ? qkm.b : false) {
                                        arrayList.add(Integer.valueOf(i));
                                    } else {
                                        arrayList2.add(Integer.valueOf(i));
                                    }
                                    aVar3 = aVar2;
                                }
                            }
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                a.i(t1Var.k().h, ((Number) it.next()).intValue(), Configs.SelectedState.UNSELECTED);
                            }
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                a.i(t1Var.k().h, ((Number) it2.next()).intValue(), Configs.SelectedState.SELECTED);
                            }
                            if (zri == null) {
                                cj.d("FallbackSystem", null, c.INSTANCE, 2);
                            }
                            a aVar5 = this.this$0;
                            zri zri2 = aVar5.i;
                            if (zri2 != null) {
                                t1 t1Var2 = this.$this_lock;
                                ra7 ra72 = (ra7) CollectionsKt.firstOrNull(aVar5.j.b);
                                if (ra72 != null) {
                                    clb.a aVar6 = clb.t;
                                    clb clb2 = (clb) pz9.c(ra72, aVar6);
                                    if (clb2 != null) {
                                        aVar.a(bic.a("Layout", aVar6.hashCode()), clb2.c, clb2.d, clb2.e, clb2.f, new d(aVar5, clb2, zri2, t1Var2));
                                    }
                                }
                            }
                        }
                    }

                    {
                        this.$timestampNanos = r2;
                        this.$query = r4;
                    }

                    /* Return type fixed from 'java.lang.Object' to match base method */
                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(t1 t1Var2) {
                        invoke(t1Var2);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: finally extract failed */
                    public final void invoke(t1 t1Var2) {
                        h3b h3b;
                        xi7 xi7;
                        ipm ipm;
                        Intrinsics.checkNotNullParameter(t1Var2, "$this$lock");
                        a aVar = a.this;
                        a.C0729a aVar2 = aVar.q;
                        zri zri = aVar.i;
                        g38 g38 = (zri == null || (ipm = zri.s) == null) ? null : ipm.f;
                        szk i = t1Var2.Q0().i();
                        a aVar3 = new a(a.this, this.$query, t1Var2);
                        aVar2.getClass();
                        Intrinsics.checkNotNullParameter(aVar3, "scope");
                        LinkedHashSet<Object> linkedHashSet = aVar2.b;
                        LinkedHashMap linkedHashMap = aVar2.f13824a;
                        linkedHashSet.addAll(linkedHashMap.keySet());
                        if (g38 != null) {
                            g38 g382 = aVar2.c;
                            if (!Intrinsics.areEqual(g38, g382)) {
                                aVar2.e = true;
                                g382.m(g38);
                            }
                        }
                        if (!Intrinsics.areEqual(aVar2.d, i)) {
                            aVar2.e = true;
                            aVar2.d = i;
                        }
                        aVar3.invoke((a) aVar2.f);
                        for (Object obj : linkedHashSet) {
                            linkedHashMap.remove(obj);
                        }
                        linkedHashSet.clear();
                        aVar2.e = false;
                        yk7 yk7 = a.this.l;
                        c.h c2 = t1Var2.c();
                        if (yk7 == null || (h3b = yk7.b) == null) {
                            h3b = h3b.c;
                        }
                        c2.o(h3b);
                        t1Var2.c().n((yk7 == null || (xi7 = yk7.n) == null) ? 0.0f : xi7.getProgress());
                        s1 E0 = t1Var2.E0();
                        LinkedHashMap linkedHashMap2 = m54.c;
                        long j2 = this.$timestampNanos;
                        ReentrantLock reentrantLock = m54.e;
                        reentrantLock.lock();
                        try {
                            LinkedHashMap linkedHashMap3 = m54.c;
                            Object obj2 = linkedHashMap3.get(m54.d.class);
                            if (obj2 == null) {
                                cj.a("CoboxSystemLifeEvent", FallbackSystem$onUpdateEntities$1$2$invoke$$inlined$obtain$libcobox_release$1.INSTANCE);
                                obj2 = new Pools.SimplePool(32);
                                linkedHashMap3.put(m54.d.class, obj2);
                            }
                            m54 m54 = (m54) ((Pools.SimplePool) obj2).acquire();
                            if (m54 == null) {
                                Function0 function0 = (Function0) m54.d.get(m54.d.class);
                                m54 m542 = function0 != null ? (m54) function0.invoke() : null;
                                if (!(m542 instanceof m54.d)) {
                                    m542 = null;
                                }
                                m54 = (m54.d) m542;
                                if (m54 == null) {
                                    cj.g("CoboxSystemLifeEvent", null, FallbackSystem$onUpdateEntities$1$2$invoke$$inlined$obtain$libcobox_release$2.INSTANCE);
                                    m54 = (m54) m54.d.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                                }
                            }
                            Intrinsics.checkNotNull(m54);
                            m54.b.a(j2);
                            m54.d dVar = (m54.d) m54;
                            reentrantLock.unlock();
                            E0.d(dVar);
                        } catch (Throwable th) {
                            reentrantLock.unlock();
                            throw th;
                        }
                    }
                });
            }
            Unit unit2 = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }
}
