package com.oplus.aiunit.vision;

import androidx.core.util.Pools;
import java.io.Closeable;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CoboxSystemLifeEvent.kt */
@SourceDebugExtension({"SMAP\nCoboxSystemLifeEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent\n+ 2 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n*L\n1#1,252:1\n204#2,3:253\n*S KotlinDebug\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent\n*L\n41#1:253,3\n*E\n"})
/* loaded from: classes8.dex */
public abstract class m54 implements Closeable {
    public static final LinkedHashMap c = new LinkedHashMap();
    public static final LinkedHashMap d = new LinkedHashMap();
    public static final ReentrantLock e = new ReentrantLock();

    /* renamed from: a  reason: collision with root package name */
    public final String f7047a;
    public final ghm b = new ghm(0);

    /* compiled from: CoboxSystemLifeEvent.kt */
    @SourceDebugExtension({"SMAP\nCoboxSystemLifeEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$AnimatingEvent\n+ 2 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n*L\n1#1,252:1\n235#2,2:253\n*S KotlinDebug\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$AnimatingEvent\n*L\n96#1:253,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends m54 {
        public static final /* synthetic */ int f = 0;

        /* compiled from: CoboxSystemLifeEvent.kt */
        /* renamed from: com.oplus.aiunit.vision.m54$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public /* synthetic */ class C0323a extends FunctionReferenceImpl implements Function0<a> {
            public static final C0323a INSTANCE = new C0323a();

            public C0323a() {
                super(0, a.class, "<init>", "<init>()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final a invoke() {
                return new a();
            }
        }

        static {
            m54.d.put(a.class, C0323a.INSTANCE);
        }

        public a() {
            super("AnimatingEvent");
        }
    }

    /* compiled from: CoboxSystemLifeEvent.kt */
    @SourceDebugExtension({"SMAP\nCoboxSystemLifeEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$AudioMixEvent\n+ 2 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n*L\n1#1,252:1\n235#2,2:253\n*S KotlinDebug\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$AudioMixEvent\n*L\n151#1:253,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends m54 {
        public static final /* synthetic */ int f = 0;

        /* compiled from: CoboxSystemLifeEvent.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<b> {
            public static final a INSTANCE = new a();

            public a() {
                super(0, b.class, "<init>", "<init>()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final b invoke() {
                return new b();
            }
        }

        static {
            m54.d.put(b.class, a.INSTANCE);
        }

        public b() {
            super("AudioMixEvent");
        }
    }

    /* compiled from: CoboxSystemLifeEvent.kt */
    @SourceDebugExtension({"SMAP\nCoboxSystemLifeEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$ExportEvent\n+ 2 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n*L\n1#1,252:1\n235#2,2:253\n*S KotlinDebug\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$ExportEvent\n*L\n129#1:253,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c extends m54 {
        public static final /* synthetic */ int f = 0;

        /* compiled from: CoboxSystemLifeEvent.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<c> {
            public static final a INSTANCE = new a();

            public a() {
                super(0, c.class, "<init>", "<init>()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final c invoke() {
                return new c();
            }
        }

        static {
            m54.d.put(c.class, a.INSTANCE);
        }

        public c() {
            super("ExportEvent");
        }
    }

    /* compiled from: CoboxSystemLifeEvent.kt */
    @SourceDebugExtension({"SMAP\nCoboxSystemLifeEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$FallbackEvent\n+ 2 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n*L\n1#1,252:1\n235#2,2:253\n*S KotlinDebug\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$FallbackEvent\n*L\n162#1:253,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class d extends m54 {
        public static final /* synthetic */ int f = 0;

        /* compiled from: CoboxSystemLifeEvent.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<d> {
            public static final a INSTANCE = new a();

            public a() {
                super(0, d.class, "<init>", "<init>()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final d invoke() {
                return new d();
            }
        }

        static {
            m54.d.put(d.class, a.INSTANCE);
        }

        public d() {
            super("FallbackEvent");
        }
    }

    /* compiled from: CoboxSystemLifeEvent.kt */
    @SourceDebugExtension({"SMAP\nCoboxSystemLifeEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$LayoutEvent\n+ 2 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n*L\n1#1,252:1\n235#2,2:253\n*S KotlinDebug\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$LayoutEvent\n*L\n74#1:253,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e extends m54 {
        public static final /* synthetic */ int f = 0;

        /* compiled from: CoboxSystemLifeEvent.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<e> {
            public static final a INSTANCE = new a();

            public a() {
                super(0, e.class, "<init>", "<init>()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final e invoke() {
                return new e();
            }
        }

        static {
            m54.d.put(e.class, a.INSTANCE);
        }

        public e() {
            super("LayoutEvent");
        }
    }

    /* compiled from: CoboxSystemLifeEvent.kt */
    @SourceDebugExtension({"SMAP\nCoboxSystemLifeEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$PlaybackEvent\n+ 2 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n*L\n1#1,252:1\n235#2,2:253\n*S KotlinDebug\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$PlaybackEvent\n*L\n140#1:253,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class f extends m54 {
        public static final /* synthetic */ int f = 0;

        /* compiled from: CoboxSystemLifeEvent.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<f> {
            public static final a INSTANCE = new a();

            public a() {
                super(0, f.class, "<init>", "<init>()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final f invoke() {
                return new f();
            }
        }

        static {
            m54.d.put(f.class, a.INSTANCE);
        }

        public f() {
            super("PlaybackEvent");
        }
    }

    /* compiled from: CoboxSystemLifeEvent.kt */
    @SourceDebugExtension({"SMAP\nCoboxSystemLifeEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$PresentationEvent\n+ 2 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n*L\n1#1,252:1\n235#2,2:253\n*S KotlinDebug\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$PresentationEvent\n*L\n118#1:253,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class g extends m54 {
        public static final /* synthetic */ int f = 0;

        /* compiled from: CoboxSystemLifeEvent.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<g> {
            public static final a INSTANCE = new a();

            public a() {
                super(0, g.class, "<init>", "<init>()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final g invoke() {
                return new g();
            }
        }

        static {
            m54.d.put(g.class, a.INSTANCE);
        }

        public g() {
            super("PresentationEvent");
        }
    }

    /* compiled from: CoboxSystemLifeEvent.kt */
    @SourceDebugExtension({"SMAP\nCoboxSystemLifeEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$RenderingEvent\n+ 2 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n*L\n1#1,252:1\n235#2,2:253\n*S KotlinDebug\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$RenderingEvent\n*L\n107#1:253,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h extends m54 {
        public static final /* synthetic */ int f = 0;

        /* compiled from: CoboxSystemLifeEvent.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<h> {
            public static final a INSTANCE = new a();

            public a() {
                super(0, h.class, "<init>", "<init>()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final h invoke() {
                return new h();
            }
        }

        static {
            m54.d.put(h.class, a.INSTANCE);
        }

        public h() {
            super("RenderingEvent");
        }
    }

    /* compiled from: CoboxSystemLifeEvent.kt */
    @SourceDebugExtension({"SMAP\nCoboxSystemLifeEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$SetupEvent\n+ 2 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n*L\n1#1,252:1\n235#2,2:253\n*S KotlinDebug\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$SetupEvent\n*L\n63#1:253,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class i extends m54 {
        public static final /* synthetic */ int f = 0;

        /* compiled from: CoboxSystemLifeEvent.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<i> {
            public static final a INSTANCE = new a();

            public a() {
                super(0, i.class, "<init>", "<init>()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final i invoke() {
                return new i();
            }
        }

        static {
            m54.d.put(i.class, a.INSTANCE);
        }

        public i() {
            super("SetupEvent");
        }
    }

    /* compiled from: CoboxSystemLifeEvent.kt */
    @SourceDebugExtension({"SMAP\nCoboxSystemLifeEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$ShutdownEvent\n+ 2 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n*L\n1#1,252:1\n235#2,2:253\n*S KotlinDebug\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$ShutdownEvent\n*L\n173#1:253,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class j extends m54 {
        public static final /* synthetic */ int f = 0;

        /* compiled from: CoboxSystemLifeEvent.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<j> {
            public static final a INSTANCE = new a();

            public a() {
                super(0, j.class, "<init>", "<init>()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final j invoke() {
                return new j();
            }
        }

        static {
            m54.d.put(j.class, a.INSTANCE);
        }

        public j() {
            super("ShutdownEvent");
        }
    }

    /* compiled from: CoboxSystemLifeEvent.kt */
    @SourceDebugExtension({"SMAP\nCoboxSystemLifeEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$SpawnEvent\n+ 2 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n*L\n1#1,252:1\n235#2,2:253\n*S KotlinDebug\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$SpawnEvent\n*L\n52#1:253,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class k extends m54 {
        public static final /* synthetic */ int f = 0;

        /* compiled from: CoboxSystemLifeEvent.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<k> {
            public static final a INSTANCE = new a();

            public a() {
                super(0, k.class, "<init>", "<init>()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final k invoke() {
                return new k();
            }
        }

        static {
            m54.d.put(k.class, a.INSTANCE);
        }

        public k() {
            super("SpawnEvent");
        }
    }

    /* compiled from: CoboxSystemLifeEvent.kt */
    @SourceDebugExtension({"SMAP\nCoboxSystemLifeEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$TransformEvent\n+ 2 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n*L\n1#1,252:1\n235#2,2:253\n*S KotlinDebug\n*F\n+ 1 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$TransformEvent\n*L\n85#1:253,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class l extends m54 {
        public static final /* synthetic */ int f = 0;

        /* compiled from: CoboxSystemLifeEvent.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<l> {
            public static final a INSTANCE = new a();

            public a() {
                super(0, l.class, "<init>", "<init>()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final l invoke() {
                return new l();
            }
        }

        static {
            m54.d.put(l.class, a.INSTANCE);
        }

        public l() {
            super("TransformEvent");
        }
    }

    static {
        int i2 = k.f;
        int i3 = i.f;
        int i4 = e.f;
        int i5 = l.f;
        int i6 = a.f;
        int i7 = h.f;
        int i8 = g.f;
        int i9 = f.f;
        int i10 = c.f;
        int i11 = b.f;
        int i12 = d.f;
        int i13 = j.f;
    }

    public m54(String str) {
        this.f7047a = str;
        jhm jhm = hhm.f5082a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Pools.SimplePool simplePool;
        ReentrantLock reentrantLock = e;
        reentrantLock.lock();
        try {
            Object obj = c.get(getClass());
            if (obj instanceof Pools.SimplePool) {
                simplePool = (Pools.SimplePool) obj;
            } else {
                simplePool = null;
            }
            if (simplePool != null) {
                simplePool.release(this);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.lang.Object
    public final String toString() {
        int hashCode = hashCode();
        StringBuilder sb = new StringBuilder();
        q2o.a(sb, this.f7047a, "@", hashCode, "(");
        sb.append(this.b);
        sb.append(")");
        return sb.toString();
    }
}
