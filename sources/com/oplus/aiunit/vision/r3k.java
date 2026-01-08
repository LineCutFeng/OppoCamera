package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r3k;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import com.oplus.gallery.cobox.systemdependencies.task.TaskManager;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SetupSystem.kt */
@SourceDebugExtension({"SMAP\nSetupSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetupSystem.kt\ncom/oplus/gallery/cobox/systems/setup/SetupSystem\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,659:1\n41#2,5:660\n1#3:665\n1855#4,2:666\n*S KotlinDebug\n*F\n+ 1 SetupSystem.kt\ncom/oplus/gallery/cobox/systems/setup/SetupSystem\n*L\n156#1:660,5\n411#1:666,2\n*E\n"})
/* loaded from: classes8.dex */
public final class r3k extends e6l {
    public static final k38 r = new k38(2160, 3840);
    public final Lazy g = LazyKt.lazy(new z3k(this));
    public final Lazy h = LazyKt.lazy(new s3k(this));
    public final Lazy i = LazyKt.lazy(new d4k(this));
    public final Lazy j = LazyKt.lazy(new x3k(this));
    public final Lazy k = LazyKt.lazy(new j4k(this));
    public final Lazy l = LazyKt.lazy(new g4k(this));
    public final Lazy m = LazyKt.lazy(new c4k(this));
    public final Lazy n = LazyKt.lazy(new v3k(this));
    public final Lazy o = LazyKt.lazy(new w3k(this));
    public h3b p = h3b.c;
    public final a q = new a();

    /* compiled from: SetupSystem.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final AtomicInteger f9265a = new AtomicInteger(0);
        public final AtomicBoolean b = new AtomicBoolean(false);
    }

    /* compiled from: SetupSystem.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9266a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[LayoutManager.LayoutClassification.values().length];
            try {
                iArr[LayoutManager.LayoutClassification.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutManager.LayoutClassification.RESIZEABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LayoutManager.LayoutClassification.HORIZONTAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LayoutManager.LayoutClassification.VERTICAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f9266a = iArr;
            int[] iArr2 = new int[Configs.WorkflowMode.values().length];
            try {
                iArr2[Configs.WorkflowMode.EXPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Configs.WorkflowMode.PREVIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
        }
    }

    /* compiled from: SetupSystem.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $canEnableImageHdr;
        final /* synthetic */ boolean $hasImageHdrAsset;
        final /* synthetic */ boolean $isImageHdrExportingSupported;
        final /* synthetic */ boolean $isImageHdrPresentationSupported;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, boolean z2, boolean z3, boolean z4) {
            super(0);
            this.$canEnableImageHdr = z;
            this.$hasImageHdrAsset = z2;
            this.$isImageHdrPresentationSupported = z3;
            this.$isImageHdrExportingSupported = z4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            boolean z = this.$canEnableImageHdr;
            boolean z2 = this.$hasImageHdrAsset;
            boolean z3 = this.$isImageHdrPresentationSupported;
            boolean z4 = this.$isImageHdrExportingSupported;
            StringBuilder b = nx9.b("[::canEnableImageHdr] canEnableImageHdr=", z, ", hasImageHdrAsset=", z2, ", isImageHdrPresentationSupported=");
            b.append(z3);
            b.append(", isImageHdrExportingSupported=");
            b.append(z4);
            return b.toString();
        }
    }

    /* compiled from: SetupSystem.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $canEnableVideoHdr;
        final /* synthetic */ boolean $hasNoneLiveImageHdrAsset;
        final /* synthetic */ boolean $hasVideoHdrAsset;
        final /* synthetic */ boolean $isVideoHdrExportingSupported;
        final /* synthetic */ boolean $isVideoHdrPresentationSupported;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            super(0);
            this.$canEnableVideoHdr = z;
            this.$hasNoneLiveImageHdrAsset = z2;
            this.$hasVideoHdrAsset = z3;
            this.$isVideoHdrPresentationSupported = z4;
            this.$isVideoHdrExportingSupported = z5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            boolean z = this.$canEnableVideoHdr;
            boolean z2 = this.$hasNoneLiveImageHdrAsset;
            boolean z3 = this.$hasVideoHdrAsset;
            boolean z4 = this.$isVideoHdrPresentationSupported;
            boolean z5 = this.$isVideoHdrExportingSupported;
            StringBuilder b = nx9.b("[::canEnableVideoHdr] canEnableVideoHdr=", z, ", hasNoneLiveImageHdrAsset=", z2, ", hasVideoHdrAsset=");
            cm0.b(b, z3, ", isVideoHdrPresentationSupported=", z4, ", isVideoHdrExportingSupported=");
            b.append(z5);
            return b.toString();
        }
    }

    /* compiled from: SetupSystem.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[configureRequirementsIfNeed] config requirement is preparing";
        }
    }

    /* compiled from: SetupSystem.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[configureRequirementsIfNeed] config requirement call prepare";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r3k() {
        super("setup", p3k.INSTANCE);
        Intrinsics.checkNotNullParameter("setup", "name");
    }

    public static k38 i(k38 k38, y61 y61, LayoutManager.LayoutClassification layoutClassification, int i) {
        k38 k382;
        int i2 = b.f9266a[layoutClassification.ordinal()];
        if (i2 == 1 || i2 == 2) {
            float f2 = y61.f12422a;
            if (f2 > k38.b() / k38.a()) {
                k382 = new k38(k38.b(), k38.b() / f2);
            } else {
                k382 = new k38(k38.a() * f2, k38.a());
            }
            return k382;
        } else if (i2 == 3) {
            return p(new k38(k38.a() * y61.f12422a, k38.a()), i);
        } else {
            if (i2 == 4) {
                return p(new k38(k38.b(), k38.b() / y61.f12422a), i);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public static k38 p(k38 k38, int i) {
        float f2 = (float) i;
        float f3 = k38.f6138a;
        int i2 = (f3 > f2 ? 1 : (f3 == f2 ? 0 : -1));
        float f4 = k38.b;
        if (i2 < 0 && f4 < f2) {
            return k38;
        }
        float max = f2 / Math.max(f3, f4);
        return new k38(f3 * max, f4 * max);
    }

    @Override // com.oplus.aiunit.vision.e6l
    public final void h(e54 e54, long j) {
        Intrinsics.checkNotNullParameter(e54, AIAskManager.KEY_QUERY);
        gj.a("SetupSystem.setup");
        try {
            cj.e("SetupSystem", new a4k(j));
            if (!j()) {
                cj.a("SetupSystem", b4k.INSTANCE);
                g();
            } else {
                t1 t1Var = (t1) this.n.getValue();
                if (t1Var != null) {
                    t1Var.M0(new Function1<t1, Unit>(this, j, t1Var) { // from class: com.oplus.gallery.cobox.systems.setup.SetupSystem$onUpdateEntities$1$3$1
                        final /* synthetic */ t1 $configs;
                        final /* synthetic */ long $timestampNanos;
                        final /* synthetic */ r3k this$0;

                        {
                            this.this$0 = r2;
                            this.$timestampNanos = r3;
                            this.$configs = r5;
                        }

                        /* JADX INFO: finally extract failed */
                        /* JADX WARNING: Removed duplicated region for block: B:203:0x0601  */
                        /* JADX WARNING: Removed duplicated region for block: B:227:0x064f  */
                        /* JADX WARNING: Removed duplicated region for block: B:235:0x0665  */
                        /* JADX WARNING: Removed duplicated region for block: B:303:0x0814  */
                        /* JADX WARNING: Removed duplicated region for block: B:304:0x081a  */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        public final kotlin.Unit invoke(com.oplus.gallery.cobox.systemdependencies.config.t1 r23) {
                            /*
                            // Method dump skipped, instructions count: 2640
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cobox.systems.setup.SetupSystem$onUpdateEntities$1$3$1.invoke(com.oplus.gallery.cobox.systemdependencies.config.t1):kotlin.Unit");
                        }
                    });
                }
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    public final boolean j() {
        TaskManager taskManager;
        boolean z;
        t1 t1Var = (t1) this.n.getValue();
        if (t1Var == null || (taskManager = (TaskManager) this.k.getValue()) == null) {
            return false;
        }
        if (t1Var.X().f13803a > 0) {
            return true;
        }
        a aVar = this.q;
        if (aVar.f9265a.get() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            t1Var.X().f13803a = aVar.f9265a.get();
            return false;
        }
        AtomicBoolean atomicBoolean = aVar.b;
        if (atomicBoolean.get()) {
            cj.a("SetupSystem", e.INSTANCE);
            return false;
        }
        cj.a("SetupSystem", f.INSTANCE);
        Intrinsics.checkNotNullParameter(taskManager, "taskManager");
        if (!atomicBoolean.getAndSet(true) && taskManager.G0(TaskManager.Pipe.Rendering, false, new q3k(aVar)) == null) {
            atomicBoolean.set(false);
            Unit unit = Unit.INSTANCE;
        }
        return false;
    }

    public final m71 k() {
        return (m71) this.h.getValue();
    }

    public final boolean l() {
        boolean z;
        boolean z2;
        boolean z3;
        m71 k = k();
        boolean z4 = false;
        if (k != null) {
            z = k.q0();
        } else {
            z = false;
        }
        nph nph = (nph) this.i.getValue();
        if (nph != null) {
            z2 = nph.g();
        } else {
            z2 = true;
        }
        ji7 ji7 = (ji7) this.j.getValue();
        if (ji7 != null) {
            z3 = ji7.g();
        } else {
            z3 = true;
        }
        if (z && z2 && z3) {
            z4 = true;
        }
        cj.f("SetupSystem", new c(z4, z, z2, z3));
        return z4;
    }

    public final boolean m() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        m71 k = k();
        boolean z5 = false;
        if (k != null) {
            z = k.s();
        } else {
            z = false;
        }
        m71 k2 = k();
        if (k2 != null) {
            z2 = k2.T();
        } else {
            z2 = false;
        }
        nph nph = (nph) this.i.getValue();
        if (nph != null) {
            z3 = nph.a();
        } else {
            z3 = true;
        }
        ji7 ji7 = (ji7) this.j.getValue();
        if (ji7 != null) {
            z4 = ji7.a();
        } else {
            z4 = true;
        }
        if ((z || z2) && z3 && z4) {
            z5 = true;
        }
        cj.f("SetupSystem", new d(z5, z, z2, z3, z4));
        return z5;
    }

    public final void n() {
        boolean z;
        int i;
        m71 k = k();
        int i2 = 0;
        if (k != null) {
            z = k.q0();
        } else {
            z = false;
        }
        m71 k2 = k();
        if (k2 != null) {
            i = k2.L();
        } else {
            i = 0;
        }
        if (z) {
            i2 = i;
        }
        cj.f("SetupSystem", new y3k(i2, z, i));
    }

    public final void o() {
        for (pt4 pt4 : d().b().a(pt4.n)) {
            pt4.j = Float.NaN;
        }
    }
}
