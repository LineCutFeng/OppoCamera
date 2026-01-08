package com.oplus.aiunit.vision;

import androidx.core.util.Pools;
import com.oplus.aiunit.vision.m54;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.cobox.systemdependencies.config.s1;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import com.oplus.gallery.cobox.systems.layout.LayoutSystem$onUpdateEntities$lambda$8$lambda$7$$inlined$obtain$libcobox_release$1;
import com.oplus.gallery.cobox.systems.layout.LayoutSystem$onUpdateEntities$lambda$8$lambda$7$$inlined$obtain$libcobox_release$2;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LayoutSystem.kt */
@SourceDebugExtension({"SMAP\nLayoutSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutSystem.kt\ncom/oplus/gallery/cobox/systems/layout/LayoutSystem\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 System.kt\ncom/oplus/gallery/cobox/ecs/system/EcsSystem\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,156:1\n41#2,3:157\n45#2:161\n41#2,5:162\n41#2,3:167\n45#2:172\n69#3:160\n1855#4,2:170\n191#5,2:173\n193#5,2:178\n195#5,2:184\n243#5,8:186\n198#5:195\n372#6,3:175\n375#6,4:180\n1#7:194\n*S KotlinDebug\n*F\n+ 1 LayoutSystem.kt\ncom/oplus/gallery/cobox/systems/layout/LayoutSystem\n*L\n63#1:157,3\n63#1:161\n84#1:162,5\n93#1:167,3\n93#1:172\n65#1:160\n94#1:170,2\n121#1:173,2\n121#1:178,2\n121#1:184,2\n121#1:186,8\n121#1:195\n121#1:175,3\n121#1:180,4\n121#1:194\n*E\n"})
/* loaded from: classes8.dex */
public final class olb extends e6l {
    public final Lazy g = LazyKt.lazy(new plb(this));
    public final e54 h = c(vlb.INSTANCE);
    public final e54 i = c(qlb.INSTANCE);

    /* compiled from: LayoutSystem.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8103a;

        static {
            int[] iArr = new int[LayoutManager.LayoutClassification.values().length];
            try {
                iArr[LayoutManager.LayoutClassification.VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutManager.LayoutClassification.HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LayoutManager.LayoutClassification.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LayoutManager.LayoutClassification.RESIZEABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f8103a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public olb() {
        super("layout", nlb.INSTANCE);
        Intrinsics.checkNotNullParameter("layout", "name");
    }

    @Override // com.oplus.aiunit.vision.e6l, com.oplus.aiunit.vision.a16
    public final void e(y06 y06, uol uol) {
        Intrinsics.checkNotNullParameter(y06, "context");
        Intrinsics.checkNotNullParameter(uol, "dependencies");
        super.e(y06, uol);
        this.h.c(n9i.INSTANCE);
        this.i.c(n9i.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.e6l, com.oplus.aiunit.vision.a16
    public final void f() {
        super.f();
        this.h.d();
        this.i.d();
    }

    @Override // com.oplus.aiunit.vision.e6l
    public final void h(e54 e54, long j) {
        s1 E0;
        m54 m54;
        k38 k38;
        Intrinsics.checkNotNullParameter(e54, AIAskManager.KEY_QUERY);
        gj.a("LayoutSystem.layout");
        try {
            cj.e("LayoutSystem", new rlb(j));
            LayoutManager layoutManager = (LayoutManager) a16.b(this).get("layout");
            if (layoutManager != null) {
                e54 e542 = this.h;
                if (e542.b.isEmpty()) {
                    layoutManager.reset();
                } else {
                    ra7 ra7 = (ra7) CollectionsKt.firstOrNull(this.i.b);
                    if (ra7 != null) {
                        hlb hlb = (hlb) pz9.b(ra7, hlb.g);
                        ra7 ra72 = (ra7) CollectionsKt.firstOrNull(e542.b);
                        if (ra72 != null) {
                            zri zri = (zri) pz9.b(ra72, zri.w);
                            gj.a("LayoutSystem.layout.calcLayoutSize");
                            int i = a.f8103a[hlb.b.ordinal()];
                            if (i == 1 || i == 2) {
                                k38 = new k38(zri.b, zri.c);
                            } else {
                                if (!(i == 3 || i == 4)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                y61 y61 = hlb.c;
                                float f = zri.b;
                                float f2 = zri.c;
                                float f3 = y61.f12422a;
                                if (f / f2 > f3) {
                                    k38 = new k38(f3 * f2, f2);
                                } else {
                                    k38 = new k38(f, f / f3);
                                }
                            }
                            layoutManager.z(k38);
                            Unit unit = Unit.INSTANCE;
                            gj.c();
                            gj.a("LayoutSystem.layout.updateCoordinates");
                            for (ra7 ra73 : e54.b) {
                                clb clb = (clb) pz9.b(ra73, clb.t);
                                dlb dlb = (dlb) pz9.c(ra73, dlb.r);
                                if (dlb != null) {
                                    if (Float.isNaN(dlb.i)) {
                                        dlb.i = clb.g;
                                    }
                                    if (Float.isNaN(dlb.k)) {
                                        dlb.k = clb.h;
                                    }
                                    if (Float.isNaN(dlb.m)) {
                                        dlb.m = clb.i;
                                    }
                                    if (Float.isNaN(dlb.o)) {
                                        dlb.o = clb.j;
                                    }
                                    if (Float.isNaN(dlb.j)) {
                                        dlb.j = clb.g;
                                    }
                                    if (Float.isNaN(dlb.l)) {
                                        dlb.l = clb.h;
                                    }
                                    if (Float.isNaN(dlb.n)) {
                                        dlb.n = clb.i;
                                    }
                                    if (Float.isNaN(dlb.p)) {
                                        dlb.p = clb.j;
                                    }
                                } else {
                                    dlb = null;
                                }
                                layoutManager.o(clb, dlb, (jcc) pz9.b(ra73, jcc.l), new slb(this, ra73));
                            }
                            Unit unit2 = Unit.INSTANCE;
                            gj.c();
                        } else {
                            cj.d("LayoutSystem", null, ulb.INSTANCE, 2);
                            return;
                        }
                    } else {
                        cj.d("LayoutSystem", null, tlb.INSTANCE, 2);
                        return;
                    }
                }
                t1 t1Var = (t1) this.g.getValue();
                if (!(t1Var == null || (E0 = t1Var.E0()) == null)) {
                    ReentrantLock reentrantLock = m54.e;
                    reentrantLock.lock();
                    LinkedHashMap linkedHashMap = m54.c;
                    Object obj = linkedHashMap.get(m54.e.class);
                    if (obj == null) {
                        cj.a("CoboxSystemLifeEvent", LayoutSystem$onUpdateEntities$lambda$8$lambda$7$$inlined$obtain$libcobox_release$1.INSTANCE);
                        obj = new Pools.SimplePool(32);
                        linkedHashMap.put(m54.e.class, obj);
                    }
                    m54 m542 = (m54) ((Pools.SimplePool) obj).acquire();
                    if (m542 == null) {
                        Function0 function0 = (Function0) m54.d.get(m54.e.class);
                        if (function0 != null) {
                            m54 = (m54) function0.invoke();
                        } else {
                            m54 = null;
                        }
                        if (!(m54 instanceof m54.e)) {
                            m54 = null;
                        }
                        m542 = (m54.e) m54;
                        if (m542 == null) {
                            cj.g("CoboxSystemLifeEvent", null, LayoutSystem$onUpdateEntities$lambda$8$lambda$7$$inlined$obtain$libcobox_release$2.INSTANCE);
                            m542 = (m54) m54.e.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        }
                    }
                    Intrinsics.checkNotNull(m542);
                    m542.b.a(j);
                    m54.e eVar = (m54.e) m542;
                    reentrantLock.unlock();
                    E0.d(eVar);
                }
            }
            Unit unit3 = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }
}
