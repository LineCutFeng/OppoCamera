package com.oplus.aiunit.vision;

import android.view.animation.AnimationUtils;
import androidx.core.util.Pools;
import com.oplus.aiunit.vision.m54;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.cobox.systemdependencies.config.s1;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import com.oplus.gallery.cobox.systems.animating.AnimatingSystem$onUpdateEntities$lambda$1$$inlined$obtain$libcobox_release$1;
import com.oplus.gallery.cobox.systems.animating.AnimatingSystem$onUpdateEntities$lambda$1$$inlined$obtain$libcobox_release$2;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: AnimatingSystem.kt */
@SourceDebugExtension({"SMAP\nAnimatingSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatingSystem.kt\ncom/oplus/gallery/cobox/systems/animating/AnimatingSystem\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,197:1\n41#2,3:198\n45#2:226\n41#2,5:227\n41#2,5:232\n41#2,5:237\n1855#3,2:201\n191#4,2:203\n193#4,2:208\n195#4,2:214\n243#4,8:216\n198#4:225\n372#5,3:205\n375#5,4:210\n1#6:224\n*S KotlinDebug\n*F\n+ 1 AnimatingSystem.kt\ncom/oplus/gallery/cobox/systems/animating/AnimatingSystem\n*L\n61#1:198,3\n61#1:226\n73#1:227,5\n118#1:232,5\n163#1:237,5\n64#1:201,2\n70#1:203,2\n70#1:208,2\n70#1:214,2\n70#1:216,8\n70#1:225\n70#1:205,3\n70#1:210,4\n70#1:224\n*E\n"})
/* loaded from: classes8.dex */
public final class ix0 extends e6l {
    public final Lazy g = LazyKt.lazy(new jx0(this));
    public final Lazy h = LazyKt.lazy(new hx0(this));

    /* compiled from: AnimatingSystem.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<Boolean, Boolean, Unit> {
        final /* synthetic */ ra7 $entity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ra7 ra7) {
            super(2);
            this.$entity = ra7;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
            invoke(bool.booleanValue(), bool2.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, boolean z2) {
            pt4 pt4;
            if (z && (pt4 = (pt4) pz9.c(this.$entity, pt4.n)) != null) {
                pt4.j = Float.NaN;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ix0() {
        super("animating", gx0.INSTANCE);
        Intrinsics.checkNotNullParameter("animating", "name");
    }

    @Override // com.oplus.aiunit.vision.e6l
    public final void h(e54 e54, long j) {
        s1 E0;
        m54 m54;
        Intrinsics.checkNotNullParameter(e54, AIAskManager.KEY_QUERY);
        gj.a("AnimatingSystem.animating");
        try {
            cj.e("AnimatingSystem", new kx0(j));
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            for (ra7 ra7 : e54.b) {
                i(ra7, currentAnimationTimeMillis);
                j(ra7, currentAnimationTimeMillis);
                k(ra7, currentAnimationTimeMillis);
            }
            t1 t1Var = (t1) this.h.getValue();
            if (!(t1Var == null || (E0 = t1Var.E0()) == null)) {
                ReentrantLock reentrantLock = m54.e;
                reentrantLock.lock();
                LinkedHashMap linkedHashMap = m54.c;
                Object obj = linkedHashMap.get(m54.a.class);
                if (obj == null) {
                    cj.a("CoboxSystemLifeEvent", AnimatingSystem$onUpdateEntities$lambda$1$$inlined$obtain$libcobox_release$1.INSTANCE);
                    obj = new Pools.SimplePool(32);
                    linkedHashMap.put(m54.a.class, obj);
                }
                m54 m542 = (m54) ((Pools.SimplePool) obj).acquire();
                if (m542 == null) {
                    Function0 function0 = (Function0) m54.d.get(m54.a.class);
                    if (function0 != null) {
                        m54 = (m54) function0.invoke();
                    } else {
                        m54 = null;
                    }
                    if (!(m54 instanceof m54.a)) {
                        m54 = null;
                    }
                    m542 = (m54.a) m54;
                    if (m542 == null) {
                        cj.g("CoboxSystemLifeEvent", null, AnimatingSystem$onUpdateEntities$lambda$1$$inlined$obtain$libcobox_release$2.INSTANCE);
                        m542 = (m54) m54.a.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    }
                }
                Intrinsics.checkNotNull(m542);
                m542.b.a(j);
                m54.a aVar = (m54.a) m542;
                reentrantLock.unlock();
                E0.d(aVar);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    public final void i(ra7 ra7, long j) {
        float f;
        gj.a("AnimatingSystem.animating.interpolateContent");
        try {
            fs4 fs4 = (fs4) pz9.c(ra7, fs4.s);
            if (fs4 != null) {
                pt4 pt4 = (pt4) pz9.b(ra7, pt4.n);
                long j2 = j - fs4.g;
                if (j2 <= fs4.h) {
                    g();
                    f = (float) RangesKt___RangesKt.coerceIn(((double) j2) / ((double) fs4.h), 0.0d, 1.0d);
                } else {
                    f = 1.0f;
                }
                float interpolation = fs4.i.getInterpolation(f);
                g38 g38 = fs4.m;
                g38 g382 = fs4.l;
                g38 g383 = pt4.h;
                g38 g384 = pt4.i;
                imb.b(g38, g382, g383, interpolation);
                imb.b(fs4.o, fs4.n, g384, interpolation);
                g38 g385 = pt4.g;
                ht4 ht4 = pt4.l;
                g385.s();
                g385.U0(pt4.h);
                g385.U0(g384);
                ht4.a();
                it4.a(ht4, g385);
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            gj.c();
        }
    }

    public final void j(ra7 ra7, long j) {
        float f;
        gj.a("AnimatingSystem.animating.interpolateLayout");
        try {
            dlb dlb = (dlb) pz9.c(ra7, dlb.r);
            if (dlb != null) {
                clb clb = (clb) pz9.b(ra7, clb.t);
                jcc jcc = (jcc) pz9.b(ra7, jcc.l);
                long j2 = j - dlb.b;
                if (j2 <= dlb.c) {
                    g();
                    f = (float) RangesKt___RangesKt.coerceIn(((double) j2) / ((double) dlb.c), 0.0d, 1.0d);
                } else {
                    f = 1.0f;
                }
                float interpolation = dlb.d.getInterpolation(f);
                float f2 = dlb.j;
                float a2 = kw5.a(dlb.i, f2, interpolation, f2);
                clb.g = a2;
                float f3 = dlb.l;
                clb.h = kw5.a(dlb.k, f3, interpolation, f3);
                float f4 = dlb.n;
                clb.i = kw5.a(dlb.m, f4, interpolation, f4);
                float f5 = dlb.p;
                clb.j = kw5.a(dlb.o, f5, interpolation, f5);
                if (!Float.isNaN(a2) && !Float.isNaN(clb.h) && !Float.isNaN(clb.i) && !Float.isNaN(clb.j)) {
                    LayoutManager layoutManager = (LayoutManager) this.g.getValue();
                    Boolean bool = null;
                    if (layoutManager != null) {
                        bool = Boolean.valueOf(layoutManager.o(clb, null, jcc, new a(ra7)));
                    }
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        g();
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        } finally {
            gj.c();
        }
    }

    public final void k(ra7 ra7, long j) {
        float f;
        boolean z;
        gj.a("AnimatingSystem.animating.interpolateMaterial");
        try {
            kcc kcc = (kcc) pz9.c(ra7, kcc.h);
            if (kcc != null) {
                jcc jcc = (jcc) pz9.b(ra7, jcc.l);
                long j2 = j - kcc.b;
                if (j2 <= kcc.c) {
                    g();
                    f = (float) RangesKt___RangesKt.coerceIn(((double) j2) / ((double) kcc.c), 0.0d, 1.0d);
                } else {
                    f = 1.0f;
                }
                float interpolation = kcc.d.getInterpolation(f);
                float f2 = kcc.f;
                float a2 = kw5.a(kcc.e, f2, interpolation, f2);
                if (a2 == jcc.f) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    jcc.f = a2;
                    g();
                }
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            gj.c();
        }
    }
}
