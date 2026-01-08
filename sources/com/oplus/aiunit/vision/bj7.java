package com.oplus.aiunit.vision;

import androidx.core.util.Pools;
import com.oplus.aiunit.vision.m54;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.cobox.systemdependencies.config.s1;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systems.export.ExportSystem$onUpdateEntities$lambda$4$$inlined$obtain$libcobox_release$1;
import com.oplus.gallery.cobox.systems.export.ExportSystem$onUpdateEntities$lambda$4$$inlined$obtain$libcobox_release$2;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* compiled from: ExportSystem.kt */
@SourceDebugExtension({"SMAP\nExportSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportSystem.kt\ncom/oplus/gallery/cobox/systems/export/ExportSystem\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,156:1\n41#2,5:157\n191#3,2:162\n193#3,2:167\n195#3,2:173\n243#3,8:175\n198#3:184\n372#4,3:164\n375#4,4:169\n1#5:183\n1855#6,2:185\n*S KotlinDebug\n*F\n+ 1 ExportSystem.kt\ncom/oplus/gallery/cobox/systems/export/ExportSystem\n*L\n87#1:157,5\n121#1:162,2\n121#1:167,2\n121#1:173,2\n121#1:175,8\n121#1:184\n121#1:164,3\n121#1:169,4\n121#1:183\n128#1:185,2\n*E\n"})
/* loaded from: classes8.dex */
public final class bj7 extends e6l {
    public static final /* synthetic */ KProperty<Object>[] o = {it1.a(bj7.class, "eventExportReply", "getEventExportReply()Lcom/oplus/gallery/cobox/workflow/ExportReply;", 0)};
    public gch l;
    public yk7 m;
    public final Lazy g = LazyKt.lazy(new ej7(this));
    public final Lazy h = LazyKt.lazy(new mj7(this));
    public final Lazy i = LazyKt.lazy(new cj7(this));
    public final e54 j = c(lj7.INSTANCE);
    public final e54 k = c(fj7.INSTANCE);
    public final yfb n = zfb.a(null, new Function1<xi7, Unit>(this) { // from class: com.oplus.aiunit.vision.dj7
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(xi7 xi7) {
            invoke(xi7);
            return Unit.INSTANCE;
        }

        public final void invoke(xi7 xi7) {
            KProperty<Object>[] kPropertyArr = bj7.o;
            ji7 ji7 = (ji7) ((bj7) this.receiver).g.getValue();
            if (ji7 != null) {
                ji7.y();
                if (xi7 != null) {
                    ji7.J(xi7);
                }
            }
        }
    });

    /* compiled from: ExportSystem.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<m9i, Unit> {
        final /* synthetic */ bj7 this$0;

        /* compiled from: ExportSystem.kt */
        /* renamed from: com.oplus.aiunit.vision.bj7$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0120a extends Lambda implements Function0<String> {
            final /* synthetic */ bj7 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0120a(bj7 bj7) {
                super(0);
                this.this$0 = bj7;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                gch gch = this.this$0.l;
                return "[9][Export][attach] playbackCtrlQuery query changed playbackCtrl: " + gch;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(bj7 bj7) {
            super(1);
            this.this$0 = bj7;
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
            this.this$0.l = (gch) mh5.a(m9i, gch.g);
            cj.e("ExportSystem", new C0120a(this.this$0));
        }
    }

    /* compiled from: ExportSystem.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<m9i, Unit> {
        final /* synthetic */ bj7 this$0;

        /* compiled from: ExportSystem.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ bj7 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(bj7 bj7) {
                super(0);
                this.this$0 = bj7;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                yk7 yk7 = this.this$0.m;
                return "[9][Export][attach] exportableQuery query changed exportable: " + yk7;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(bj7 bj7) {
            super(1);
            this.this$0 = bj7;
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
            this.this$0.m = (yk7) mh5.a(m9i, yk7.s);
            cj.e("ExportSystem", new a(this.this$0));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bj7() {
        super("export", aj7.INSTANCE);
        Intrinsics.checkNotNullParameter("export", "name");
    }

    public static void i(e54 e54, jj7 jj7) {
        zri zri = null;
        yc1 yc1 = null;
        yk7 yk7 = null;
        for (ra7 ra7 : e54.b) {
            if (zri == null) {
                zri = (zri) pz9.c(ra7, zri.w);
            }
            if (yc1 == null) {
                yc1 = (yc1) pz9.c(ra7, yc1.i);
            }
            if (yk7 == null) {
                yk7 = (yk7) pz9.c(ra7, yk7.s);
            }
        }
        jj7.invoke((jj7) zri, (zri) yc1, (yc1) yk7);
    }

    @Override // com.oplus.aiunit.vision.a16, com.oplus.aiunit.vision.pol
    public final void a(y06 y06, uol uol) {
        Intrinsics.checkNotNullParameter(y06, "context");
        Intrinsics.checkNotNullParameter(uol, "dependencies");
        super.a(y06, uol);
        this.j.c(new a(this));
        this.k.c(new b(this));
    }

    @Override // com.oplus.aiunit.vision.a16, com.oplus.aiunit.vision.pol
    public final void detach() {
        super.detach();
        this.j.d();
        this.k.d();
        this.l = null;
        this.m = null;
    }

    @Override // com.oplus.aiunit.vision.e6l
    public final void h(e54 e54, long j) {
        xi7 xi7;
        Unit unit;
        s1 E0;
        m54 m54;
        Intrinsics.checkNotNullParameter(e54, AIAskManager.KEY_QUERY);
        gj.a("ExportSystem.export");
        try {
            yk7 yk7 = this.m;
            if (yk7 != null) {
                xi7 = yk7.n;
            } else {
                xi7 = null;
            }
            this.n.setValue(this, o[0], xi7);
            if (this.m != null) {
                cj.e("ExportSystem", new gj7(j));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                cj.e("ExportSystem", new hj7(j));
            } else if (this.l == null) {
                cj.f("ExportSystem", ij7.INSTANCE);
            } else {
                ji7 ji7 = (ji7) this.g.getValue();
                if (ji7 == null) {
                    cj.f("ExportSystem", kj7.INSTANCE);
                    return;
                }
                i(e54, new jj7(ji7));
                t1 t1Var = (t1) this.i.getValue();
                if (!(t1Var == null || (E0 = t1Var.E0()) == null)) {
                    ReentrantLock reentrantLock = m54.e;
                    reentrantLock.lock();
                    LinkedHashMap linkedHashMap = m54.c;
                    Object obj = linkedHashMap.get(m54.c.class);
                    if (obj == null) {
                        cj.a("CoboxSystemLifeEvent", ExportSystem$onUpdateEntities$lambda$4$$inlined$obtain$libcobox_release$1.INSTANCE);
                        obj = new Pools.SimplePool(32);
                        linkedHashMap.put(m54.c.class, obj);
                    }
                    m54 m542 = (m54) ((Pools.SimplePool) obj).acquire();
                    if (m542 == null) {
                        Function0 function0 = (Function0) m54.d.get(m54.c.class);
                        if (function0 != null) {
                            m54 = (m54) function0.invoke();
                        } else {
                            m54 = null;
                        }
                        if (!(m54 instanceof m54.c)) {
                            m54 = null;
                        }
                        m542 = (m54.c) m54;
                        if (m542 == null) {
                            cj.g("CoboxSystemLifeEvent", null, ExportSystem$onUpdateEntities$lambda$4$$inlined$obtain$libcobox_release$2.INSTANCE);
                            m542 = (m54) m54.c.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        }
                    }
                    Intrinsics.checkNotNull(m542);
                    m542.b.a(j);
                    m54.c cVar = (m54.c) m542;
                    reentrantLock.unlock();
                    E0.d(cVar);
                }
                Unit unit2 = Unit.INSTANCE;
            }
        } finally {
            gj.c();
        }
    }
}
