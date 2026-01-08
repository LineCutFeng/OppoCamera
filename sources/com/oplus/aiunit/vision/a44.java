package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.hardware.SyncFenceCompat;
import com.oplus.aiunit.vision.asi;
import com.oplus.aiunit.vision.vj9;
import com.oplus.aiunit.vision.vyl;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.cobox.systemdependencies.task.TaskManager;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CoBoxRenderingManager.kt */
@SourceDebugExtension({"SMAP\nCoBoxRenderingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxRenderingManager.kt\ncom/oplus/gallery/cobox/systemdependencies/rendering/CoBoxRenderingManager\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n*L\n1#1,502:1\n41#2,5:503\n41#2,5:508\n41#2,5:513\n41#2,5:518\n41#2,5:523\n*S KotlinDebug\n*F\n+ 1 CoBoxRenderingManager.kt\ncom/oplus/gallery/cobox/systemdependencies/rendering/CoBoxRenderingManager\n*L\n111#1:503,5\n115#1:508,5\n278#1:513,5\n333#1:518,5\n370#1:523,5\n*E\n"})
/* loaded from: classes8.dex */
public final class a44 extends b16 implements msi {
    public static final vyl.b.a j;
    public static final vyl.b.a k;
    public static final vyl.b.o l = vyl.b.o.d;
    public static final vj9.c m = new vj9.c(true, 2816);
    public final Lazy c;
    public y9c h;
    public final String b = "rendering";
    public final Lazy d = LazyKt.lazy(new f(this));
    public final Lazy e = LazyKt.lazy(new a(this));
    public final LinkedList f = new LinkedList();
    public final LinkedList g = new LinkedList();
    public final ReentrantLock i = new ReentrantLock();

    /* compiled from: CoBoxRenderingManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<jk9> {
        final /* synthetic */ a44 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(a44 a44) {
            super(0);
            this.this$0 = a44;
        }

        @Override // kotlin.jvm.functions.Function0
        public final jk9 invoke() {
            return new jk9(this.this$0.r().J4());
        }
    }

    /* compiled from: CoBoxRenderingManager.kt */
    @SourceDebugExtension({"SMAP\nCoBoxRenderingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxRenderingManager.kt\ncom/oplus/gallery/cobox/systemdependencies/rendering/CoBoxRenderingManager$onRelease$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,502:1\n1855#2,2:503\n1855#2,2:505\n*S KotlinDebug\n*F\n+ 1 CoBoxRenderingManager.kt\ncom/oplus/gallery/cobox/systemdependencies/rendering/CoBoxRenderingManager$onRelease$1\n*L\n102#1:503,2\n105#1:505,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ a44 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a44 a44) {
            super(0);
            this.this$0 = a44;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            a44 a44 = this.this$0;
            synchronized (a44.f) {
                y9c y9c = a44.h;
                if (y9c != null) {
                    y9c.close();
                }
                a44.h = null;
                for (com.oplus.gallery.cobox.technologies.i iVar : a44.f) {
                    iVar.close();
                }
                a44.f.clear();
                for (pac pac : a44.g) {
                    pac.close();
                }
                a44.g.clear();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* compiled from: CoBoxRenderingManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ float $bufferHeight;
        final /* synthetic */ float $bufferWidth;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f, float f2) {
            super(0);
            this.$bufferWidth = f;
            this.$bufferHeight = f2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            float f = this.$bufferWidth;
            float f2 = this.$bufferHeight;
            return "[prepareRenderingBuffer] skip, invalid contentTarget size(" + f + ", " + f2 + ")";
        }
    }

    /* compiled from: CoBoxRenderingManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ a44 this$0;

        /* compiled from: CoBoxRenderingManager.kt */
        /* loaded from: classes8.dex */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function5<Integer, Integer, List<? extends vyl.b>, asi.a, vj9.c, asi> {
            public a(Object obj) {
                super(5, obj, vj9.class, "createRenderTarget", "createRenderTarget(IILjava/util/List;Lcom/oplus/gallery/cobox/gfx/runtime/res/RenderTarget$DepthStencilFormat;Lcom/oplus/gallery/cobox/gfx/runtime/GxResources$RenderTargetHint;)Lcom/oplus/gallery/cobox/gfx/runtime/res/RenderTarget;", 0);
            }

            public final asi invoke(int i, int i2, List<? extends vyl.b> list, asi.a aVar, vj9.c cVar) {
                Intrinsics.checkNotNullParameter(list, "p2");
                return ((vj9) this.receiver).k(i, i2, list, aVar, cVar);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ asi invoke(Integer num, Integer num2, List<? extends vyl.b> list, asi.a aVar, vj9.c cVar) {
                return invoke(num.intValue(), num2.intValue(), list, aVar, cVar);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(a44 a44) {
            super(0);
            this.this$0 = a44;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            a44 a44 = this.this$0;
            vyl.b.a aVar = a44.j;
            a aVar2 = new a(a44.W0());
            return "[prepareRenderingBuffer] failed to create renderTarget, check error in " + aVar2;
        }
    }

    /* compiled from: CoBoxRenderingManager.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ asi $newRenderingBuffer;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(asi asi) {
            super(0);
            this.$newRenderingBuffer = asi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            asi asi = this.$newRenderingBuffer;
            return "[prepareRenderingBuffer] prepared, newRenderingBuffer=" + asi;
        }
    }

    /* compiled from: CoBoxRenderingManager.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<xj9> {
        final /* synthetic */ a44 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(a44 a44) {
            super(0);
            this.this$0 = a44;
        }

        @Override // kotlin.jvm.functions.Function0
        public final xj9 invoke() {
            a44 a44 = this.this$0;
            vyl.b.a aVar = a44.j;
            return ((TaskManager) a44.c.getValue()).r();
        }
    }

    /* compiled from: CoBoxRenderingManager.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<TaskManager> {
        final /* synthetic */ ly3 $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ly3 ly3) {
            super(0);
            this.$context = ly3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TaskManager invoke() {
            wol wol = this.$context.b().c.get("tasks");
            Intrinsics.checkNotNull(wol, "null cannot be cast to non-null type com.oplus.gallery.cobox.systemdependencies.task.TaskManager");
            return (TaskManager) wol;
        }
    }

    /* compiled from: CoBoxRenderingManager.kt */
    @SourceDebugExtension({"SMAP\nCoBoxRenderingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxRenderingManager.kt\ncom/oplus/gallery/cobox/systemdependencies/rendering/CoBoxRenderingManager$updateRenderingBufferDataSpace$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,502:1\n1#2:503\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ vyl $colorBuffer;
        final /* synthetic */ vyl $gainBuffer;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(vyl vyl, vyl vyl2) {
            super(0);
            this.$colorBuffer = vyl;
            this.$gainBuffer = vyl2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            f65 f65 = f65.f4006a;
            String a2 = f65.a(this.$colorBuffer.d());
            vyl vyl = this.$gainBuffer;
            return k03.b("[updateRenderingBufferDataSpace] colorBuffer.dataSpace=", a2, ", gainBuffer.dataSpace=", vyl != null ? f65.a(vyl.d()) : null);
        }
    }

    /* compiled from: CoBoxRenderingManager.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ vyl $colorBuffer;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(vyl vyl) {
            super(0);
            this.$colorBuffer = vyl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            float s = this.$colorBuffer.s();
            return "[updateRenderingBufferHdrSdrRatio] colorBuffer.hdrSdrRatio=" + s;
        }
    }

    static {
        vyl.b.a aVar = vyl.b.a.b;
        j = aVar;
        k = aVar;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a44(ly3 ly3) {
        super(ly3.b());
        Intrinsics.checkNotNullParameter(ly3, "context");
        this.c = LazyKt.lazy(new g(ly3));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0068, code lost:
        if (com.oplus.gallery.cobox.systemdependencies.playback.FrameType.a.b(r2) != false) goto L_0x006a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0075  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Z0(com.oplus.aiunit.vision.zri r6) {
        /*
            com.oplus.aiunit.vision.asi r0 = r6.i
            if (r0 == 0) goto L_0x0084
            java.util.List r0 = r0.x()
            if (r0 == 0) goto L_0x0084
            r1 = 0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            com.oplus.aiunit.vision.vyl r0 = (com.oplus.aiunit.vision.vyl) r0
            if (r0 != 0) goto L_0x0015
            goto L_0x0084
        L_0x0015:
            com.oplus.aiunit.vision.asi r1 = r6.i
            if (r1 == 0) goto L_0x0027
            java.util.List r1 = r1.x()
            if (r1 == 0) goto L_0x0027
            r2 = 1
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r1, r2)
            com.oplus.aiunit.vision.vyl r1 = (com.oplus.aiunit.vision.vyl) r1
            goto L_0x0028
        L_0x0027:
            r1 = 0
        L_0x0028:
            com.oplus.gallery.cobox.systemdependencies.playback.FrameType r2 = com.oplus.aiunit.vision.zri.a.b(r6)
            boolean r3 = r6.q
            boolean r4 = r6.k
            boolean r5 = r6.l
            boolean r6 = com.oplus.aiunit.vision.zri.a.a(r6)
            if (r3 != 0) goto L_0x0039
            goto L_0x006d
        L_0x0039:
            com.oplus.gallery.cobox.systemdependencies.playback.FrameType$a r3 = com.oplus.gallery.cobox.systemdependencies.playback.FrameType.Companion
            r3.getClass()
            boolean r3 = com.oplus.gallery.cobox.systemdependencies.playback.FrameType.a.a(r2)
            if (r3 == 0) goto L_0x0047
            if (r6 == 0) goto L_0x0047
            goto L_0x006a
        L_0x0047:
            boolean r6 = com.oplus.gallery.cobox.systemdependencies.playback.FrameType.a.a(r2)
            if (r6 == 0) goto L_0x0052
            if (r4 == 0) goto L_0x0052
            int r6 = com.oplus.aiunit.vision.f65.d
            goto L_0x006f
        L_0x0052:
            boolean r6 = com.oplus.gallery.cobox.systemdependencies.playback.FrameType.a.a(r2)
            if (r6 == 0) goto L_0x0059
            goto L_0x006a
        L_0x0059:
            boolean r6 = com.oplus.gallery.cobox.systemdependencies.playback.FrameType.a.b(r2)
            if (r6 == 0) goto L_0x0064
            if (r5 == 0) goto L_0x0064
            int r6 = com.oplus.aiunit.vision.f65.g
            goto L_0x006f
        L_0x0064:
            boolean r6 = com.oplus.gallery.cobox.systemdependencies.playback.FrameType.a.b(r2)
            if (r6 == 0) goto L_0x006d
        L_0x006a:
            r6 = 143261696(0x88a0000, float:8.305573E-34)
            goto L_0x006f
        L_0x006d:
            r6 = 142671872(0x8810000, float:7.763905E-34)
        L_0x006f:
            r0.v(r6)
            if (r1 != 0) goto L_0x0075
            goto L_0x007a
        L_0x0075:
            r6 = 138477568(0x8410000, float:5.8078825E-34)
            r1.v(r6)
        L_0x007a:
            com.oplus.aiunit.vision.a44$h r6 = new com.oplus.aiunit.vision.a44$h
            r6.<init>(r0, r1)
            java.lang.String r0 = "CoBoxRenderingManager"
            com.oplus.aiunit.vision.cj.f(r0, r6)
        L_0x0084:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a44.Z0(com.oplus.aiunit.vision.zri):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0072  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a1(com.oplus.aiunit.vision.zri r8) {
        /*
            com.oplus.aiunit.vision.asi r0 = r8.i
            if (r0 == 0) goto L_0x007f
            java.util.List r0 = r0.x()
            if (r0 == 0) goto L_0x007f
            r1 = 0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            com.oplus.aiunit.vision.vyl r0 = (com.oplus.aiunit.vision.vyl) r0
            if (r0 != 0) goto L_0x0015
            goto L_0x007f
        L_0x0015:
            com.oplus.aiunit.vision.asi r1 = r8.i
            r2 = 1
            if (r1 == 0) goto L_0x0027
            java.util.List r1 = r1.x()
            if (r1 == 0) goto L_0x0027
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r1, r2)
            com.oplus.aiunit.vision.vyl r1 = (com.oplus.aiunit.vision.vyl) r1
            goto L_0x0028
        L_0x0027:
            r1 = 0
        L_0x0028:
            com.oplus.gallery.cobox.systemdependencies.playback.FrameType r3 = com.oplus.aiunit.vision.zri.a.b(r8)
            boolean r4 = r8.k
            boolean r5 = r8.l
            boolean r6 = com.oplus.aiunit.vision.zri.a.a(r8)
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r7 = com.oplus.aiunit.vision.g06.f4356a
            int r7 = r0.d()
            boolean r7 = com.oplus.aiunit.vision.g06.c(r7)
            r2 = r2 ^ r7
            r7 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L_0x0044
            goto L_0x006b
        L_0x0044:
            com.oplus.gallery.cobox.systemdependencies.playback.FrameType$a r2 = com.oplus.gallery.cobox.systemdependencies.playback.FrameType.Companion
            r2.getClass()
            boolean r2 = com.oplus.gallery.cobox.systemdependencies.playback.FrameType.a.a(r3)
            if (r2 == 0) goto L_0x0056
            if (r4 == 0) goto L_0x0056
            if (r6 != 0) goto L_0x0056
            float r8 = r8.n
            goto L_0x006c
        L_0x0056:
            boolean r2 = com.oplus.gallery.cobox.systemdependencies.playback.FrameType.a.a(r3)
            if (r2 == 0) goto L_0x005d
            goto L_0x006b
        L_0x005d:
            boolean r2 = com.oplus.gallery.cobox.systemdependencies.playback.FrameType.a.b(r3)
            if (r2 == 0) goto L_0x0068
            if (r5 == 0) goto L_0x0068
            float r8 = r8.o
            goto L_0x006c
        L_0x0068:
            com.oplus.gallery.cobox.systemdependencies.playback.FrameType.a.b(r3)
        L_0x006b:
            r8 = r7
        L_0x006c:
            r0.r(r8)
            if (r1 != 0) goto L_0x0072
            goto L_0x0075
        L_0x0072:
            r1.r(r7)
        L_0x0075:
            com.oplus.aiunit.vision.a44$i r8 = new com.oplus.aiunit.vision.a44$i
            r8.<init>(r0)
            java.lang.String r0 = "CoBoxRenderingManager"
            com.oplus.aiunit.vision.cj.f(r0, r8)
        L_0x007f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a44.a1(com.oplus.aiunit.vision.zri):void");
    }

    @Override // com.oplus.aiunit.vision.msi
    public final void E(gti gti) {
        com.oplus.gallery.cobox.technologies.i iVar;
        Intrinsics.checkNotNullParameter(gti, "renderingScope");
        synchronized (this.f) {
            iVar = (com.oplus.gallery.cobox.technologies.i) this.f.poll();
            if (iVar == null) {
                iVar = new com.oplus.gallery.cobox.technologies.i(r());
            } else {
                Intrinsics.checkNotNull(iVar);
            }
        }
        try {
            Intrinsics.checkNotNullParameter(gti, Constants.METHOD_CALLBACK);
            iVar.k(gti);
        } finally {
            X0(iVar);
        }
    }

    @Override // com.oplus.aiunit.vision.msi
    public final void H(zri zri) {
        Intrinsics.checkNotNullParameter(zri, "contentTarget");
        y9c y9c = zri.r;
        if (y9c != null) {
            zri.r = null;
            asi asi = zri.i;
            if (asi != null) {
                W0().i(asi, false, true, true);
            }
            y9c.close();
        }
    }

    @Override // com.oplus.aiunit.vision.msi
    public final void K0(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "scope");
        ReentrantLock reentrantLock = this.i;
        reentrantLock.lock();
        try {
            Result.Companion companion = Result.Companion;
            function0.invoke();
            Result.m99constructorimpl(Unit.INSTANCE);
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.msi
    public final void R(zri zri) {
        Intrinsics.checkNotNullParameter(zri, "contentTarget");
        ReentrantLock reentrantLock = this.i;
        reentrantLock.lock();
        try {
            asi asi = zri.j;
            if (asi != null) {
                zri.j = null;
                W0().i(asi, false, true, true);
                W0().u(asi);
                this.h = null;
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.b16
    public final void U0() {
        rd8 unused = ((TaskManager) this.c.getValue()).G0(TaskManager.Pipe.Rendering, false, new b(this));
    }

    public final y9c V0(int i2, boolean z, zri zri, fti fti) {
        gwh gwh;
        List<vyl> x;
        gj.a("updateMaskContent");
        try {
            asi b2 = vj9.a.b(r().getResources(), h19.k(zri.d), h19.k(zri.e), CollectionsKt.listOf(j), asi.a.d.f2062a, null, 16);
            vyl vyl = null;
            if (!b2.isValid()) {
                cj.d("CoBoxRenderingManager", null, new u34(zri), 2);
                return null;
            }
            vyl h2 = b2.h();
            if (h2 == null) {
                cj.d("CoBoxRenderingManager", null, new v34(b2, this), 2);
                r().getResources().u(b2);
                return null;
            } else if (b2.w() == null) {
                cj.d("CoBoxRenderingManager", null, new w34(b2, this), 2);
                r().getResources().u(b2);
                return null;
            } else {
                lac lac = new lac();
                LinkedHashMap linkedHashMap = lac.d;
                b1(new x34(fti, b2, lac));
                if (z) {
                    gj.a("fetchMaskContent");
                    Bitmap b3 = r().getResources().b(h2);
                    gj.c();
                    if (b3 == null) {
                        cj.d("CoBoxRenderingManager", null, new y34(h2, this), 2);
                        r().getResources().u(b2);
                        return null;
                    }
                    gwh = new s42(r().getResources(), i2, b2, b3, linkedHashMap, lac.b);
                } else {
                    gwh = new mni(r().getResources(), i2, b2, (int) lac.e.f10039a.get(), lac.f6681a, lac.c, linkedHashMap, lac.b);
                }
                asi asi = zri.i;
                if (!(asi == null || (x = asi.x()) == null)) {
                    vyl = (vyl) CollectionsKt.getOrNull(x, 2);
                }
                if (vyl != null) {
                    gwh = new gwh(new rj9((TaskManager) this.c.getValue(), r().getResources(), gwh.B4(), gwh.n1(), vyl, linkedHashMap, lac.b), gwh);
                }
                return gwh;
            }
        } finally {
            gj.c();
        }
    }

    public final vj9 W0() {
        return r().getResources();
    }

    public final void X0(com.oplus.gallery.cobox.technologies.i iVar) {
        synchronized (this.f) {
            if (this.f.size() < 1) {
                this.f.offer(iVar);
                return;
            }
            iVar.close();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void Y0(pac pac) {
        synchronized (this.g) {
            if (this.g.size() < 1) {
                this.g.offer(pac);
                return;
            }
            pac.close();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.msi
    public final String b0(float f2, float f3) {
        String str;
        gj.a("rayCast");
        try {
            y9c y9c = this.h;
            if (y9c != null) {
                str = y9c.a3(f2, f3);
            } else {
                str = null;
            }
            return str;
        } finally {
            gj.c();
        }
    }

    public final void b1(x34 x34) {
        pac pac;
        synchronized (this.g) {
            pac = (pac) this.g.poll();
            if (pac == null) {
                pac = new pac(r());
            } else {
                Intrinsics.checkNotNull(pac);
            }
        }
        try {
            Intrinsics.checkNotNullParameter(x34, Constants.METHOD_CALLBACK);
            pac.k(x34);
        } finally {
            Y0(pac);
        }
    }

    @Override // com.oplus.aiunit.vision.wol
    public final String getName() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.msi
    public final void p0(zri zri) {
        Intrinsics.checkNotNullParameter(zri, "contentTarget");
        asi asi = zri.i;
        if (asi != null) {
            zri.i = null;
            W0().i(asi, false, true, true);
            W0().u(asi);
            this.h = null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x0078 A[Catch: all -> 0x00f0, TryCatch #0 {all -> 0x00f0, blocks: (B:3:0x0011, B:5:0x0016, B:8:0x0025, B:10:0x0029, B:12:0x002f, B:15:0x0036, B:17:0x003b, B:22:0x0046, B:24:0x004a, B:27:0x0050, B:32:0x005a, B:34:0x0066, B:36:0x0072, B:38:0x0078, B:40:0x007e, B:42:0x008c, B:44:0x0092, B:46:0x0098, B:48:0x009e, B:50:0x00a4, B:52:0x00aa, B:54:0x00b0, B:56:0x00b6, B:62:0x00c6, B:66:0x00d3), top: B:72:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x008c A[Catch: all -> 0x00f0, TryCatch #0 {all -> 0x00f0, blocks: (B:3:0x0011, B:5:0x0016, B:8:0x0025, B:10:0x0029, B:12:0x002f, B:15:0x0036, B:17:0x003b, B:22:0x0046, B:24:0x004a, B:27:0x0050, B:32:0x005a, B:34:0x0066, B:36:0x0072, B:38:0x0078, B:40:0x007e, B:42:0x008c, B:44:0x0092, B:46:0x0098, B:48:0x009e, B:50:0x00a4, B:52:0x00aa, B:54:0x00b0, B:56:0x00b6, B:62:0x00c6, B:66:0x00d3), top: B:72:0x0011 }] */
    @Override // com.oplus.aiunit.vision.msi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q(int r9, boolean r10, com.oplus.aiunit.vision.zri r11, com.oplus.aiunit.vision.fti r12) {
        /*
        // Method dump skipped, instructions count: 245
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a44.q(int, boolean, com.oplus.aiunit.vision.zri, com.oplus.aiunit.vision.fti):void");
    }

    public final xj9 r() {
        return (xj9) this.d.getValue();
    }

    @Override // com.oplus.aiunit.vision.msi
    public final SyncFenceCompat t() {
        if (!((jk9) this.e.getValue()).f5930a) {
            return null;
        }
        return SyncFenceCompat.Companion.createNativeSyncFence();
    }

    /* JADX WARNING: Removed duplicated region for block: B:61:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00e0  */
    @Override // com.oplus.aiunit.vision.msi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.asi t0(com.oplus.aiunit.vision.zri r23) {
        /*
        // Method dump skipped, instructions count: 329
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a44.t0(com.oplus.aiunit.vision.zri):com.oplus.aiunit.vision.asi");
    }

    @Override // com.oplus.aiunit.vision.msi
    public final int u(String str) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "name");
        gj.a("findMaskIdByName");
        try {
            y9c y9c = this.h;
            if (y9c != null) {
                i2 = y9c.Q1(str);
            } else {
                i2 = 0;
            }
            return i2;
        } finally {
            gj.c();
        }
    }
}
