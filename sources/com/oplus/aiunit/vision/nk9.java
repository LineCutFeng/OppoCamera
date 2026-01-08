package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import android.opengl.GLES20;
import android.opengl.GLES30;
import androidx.hardware.DataSpace;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.vision.b3b;
import com.oplus.aiunit.vision.bs7;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.vj9;
import com.oplus.aiunit.vision.vyl;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GxTextureWorkerImpl.kt */
@SourceDebugExtension({"SMAP\nGxTextureWorkerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GxTextureWorkerImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxTextureWorkerImpl\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,546:1\n41#2,5:547\n41#2,5:553\n1#3:552\n*S KotlinDebug\n*F\n+ 1 GxTextureWorkerImpl.kt\ncom/oplus/gallery/cobox/gfx/runtime/impl/worker/GxTextureWorkerImpl\n*L\n127#1:547,5\n333#1:553,5\n*E\n"})
/* loaded from: classes8.dex */
public final class nk9 implements mk9 {
    public static final Set<Integer> e = SetsKt.setOf((Object[]) new Integer[]{1, 22, 43, 2, 3, 4});

    /* renamed from: a  reason: collision with root package name */
    public final fh9 f7627a;
    public final ji9 b;
    public final qzl c = new qzl();
    public final Lazy d = LazyKt.lazy(h.INSTANCE);

    /* compiled from: GxTextureWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends bh9 implements vyl.c {
        public final vyl d;
        public final p38 e;
        public final p38 f;
        public final p38 g;
        public final p38 h;
        public final p38 i;
        public float j;
        public float k;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, p38 p38, p38 p382, p38 p383, p38 p384, p38 p385, float f, float f2) {
            super(cVar.u());
            Intrinsics.checkNotNullParameter(cVar, "content");
            Intrinsics.checkNotNullParameter(p38, "gamma");
            Intrinsics.checkNotNullParameter(p382, "ratioMax");
            Intrinsics.checkNotNullParameter(p383, "ratioMin");
            Intrinsics.checkNotNullParameter(p384, "epsilonHdr");
            Intrinsics.checkNotNullParameter(p385, "epsilonSdr");
            this.d = cVar;
            this.e = p38;
            this.f = p382;
            this.g = p383;
            this.h = p384;
            this.i = p385;
            this.j = f;
            this.k = f2;
        }

        public final void A(float f) {
            this.j = f;
        }

        public final void B(float f) {
            this.k = f;
        }

        @Override // com.oplus.aiunit.vision.vyl.c
        public final p38 g() {
            return this.e;
        }

        @Override // com.oplus.aiunit.vision.vyl.c
        public final vyl getContent() {
            return this.d;
        }

        @Override // com.oplus.aiunit.vision.vyl.c
        public final p38 j() {
            return this.i;
        }

        @Override // com.oplus.aiunit.vision.vyl.c
        public final p38 k() {
            return this.f;
        }

        @Override // com.oplus.aiunit.vision.vyl.c
        public final p38 l() {
            return this.g;
        }

        @Override // com.oplus.aiunit.vision.vyl.c
        public final float n() {
            return this.k;
        }

        @Override // com.oplus.aiunit.vision.vyl.c
        public final float p() {
            return this.j;
        }

        @Override // com.oplus.aiunit.vision.vyl.c
        public final p38 q() {
            return this.h;
        }

        public final String toString() {
            int u = u();
            float f = this.j;
            float f2 = this.k;
            StringBuilder a2 = be8.a("GainmapImpl(handle=", u, ", content=");
            a2.append(this.d);
            a2.append(", gamma=");
            a2.append(this.e);
            a2.append(", ratioMax=");
            a2.append(this.f);
            a2.append(", ratioMin=");
            a2.append(this.g);
            a2.append(", epsilonHdr=");
            a2.append(this.h);
            a2.append(", epsilonSdr=");
            a2.append(this.i);
            a2.append(", displayRatioForFullHdr=");
            a2.append(f);
            a2.append(", minDisplayRatioForHdrTransition=");
            return j61.a(a2, f2, ")");
        }
    }

    /* compiled from: GxTextureWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b<V0, V1, V2, V3> {

        /* renamed from: a  reason: collision with root package name */
        public final V0 f7628a;
        public final V1 b;
        public final V2 c;
        public final V3 d;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Integer */
        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Integer */
        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Integer */
        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: android.graphics.Bitmap$Config */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Integer num, Integer num2, Integer num3, Bitmap.Config config) {
            this.f7628a = num;
            this.b = num2;
            this.c = num3;
            this.d = config;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f7628a, bVar.f7628a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int i4 = 0;
            V0 v0 = this.f7628a;
            if (v0 == null) {
                i = 0;
            } else {
                i = v0.hashCode();
            }
            int i5 = i * 31;
            V1 v1 = this.b;
            if (v1 == null) {
                i2 = 0;
            } else {
                i2 = v1.hashCode();
            }
            int i6 = (i5 + i2) * 31;
            V2 v2 = this.c;
            if (v2 == null) {
                i3 = 0;
            } else {
                i3 = v2.hashCode();
            }
            int i7 = (i6 + i3) * 31;
            V3 v3 = this.d;
            if (v3 != null) {
                i4 = v3.hashCode();
            }
            return i7 + i4;
        }

        public final String toString() {
            return "Quadruple(v0=" + this.f7628a + ", v1=" + this.b + ", v2=" + this.c + ", v3=" + this.d + ")";
        }
    }

    /* compiled from: GxTextureWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class c extends bh9 implements vyl {
        public final int d;
        public final int e;
        public final vyl.e f;
        public final vyl.b g;
        public final boolean h;
        public tii i;
        public final vyl.a j;
        public final vyl.a k;
        public final vyl.f l;
        public final vyl.f m;
        public final vyl.f n;
        public float o = 1.0f;
        public int p = DataSpace.DATASPACE_SRGB;
        public float q = 1.0f;
        public vyl.c r = null;
        public HardwareBuffer s = null;
        public boolean t = false;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2, vyl.e eVar, vyl.b bVar, boolean z, int i3) {
            super(i3);
            LinkedList linkedList = tii.d;
            tii a2 = tii.b.a();
            vyl.a.C0522a aVar = vyl.a.C0522a.f11482a;
            vyl.f.a aVar2 = vyl.f.a.f11486a;
            Intrinsics.checkNotNullParameter(eVar, "type");
            Intrinsics.checkNotNullParameter(bVar, "format");
            Intrinsics.checkNotNullParameter(a2, "contentCrop");
            Intrinsics.checkNotNullParameter(aVar, "minFilter");
            Intrinsics.checkNotNullParameter(aVar, "magFilter");
            Intrinsics.checkNotNullParameter(aVar2, "wrapR");
            Intrinsics.checkNotNullParameter(aVar2, "wrapS");
            Intrinsics.checkNotNullParameter(aVar2, "wrapT");
            this.d = i;
            this.e = i2;
            this.f = eVar;
            this.g = bVar;
            this.h = z;
            this.i = a2;
            this.j = aVar;
            this.k = aVar;
            this.l = aVar2;
            this.m = aVar2;
            this.n = aVar2;
        }

        public final void A(a aVar) {
            this.r = aVar;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final void b(float f) {
            this.o = f;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final float c() {
            return this.o;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final int d() {
            return this.p;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final vyl.b getFormat() {
            return this.g;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final HardwareBuffer getHardwareBuffer() {
            return this.s;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final int getHeight() {
            return this.e;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final vyl.e getType() {
            return this.f;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final int getWidth() {
            return this.d;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final vyl.c i() {
            return this.r;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final tii o() {
            return this.i;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final void r(float f) {
            this.q = f;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final float s() {
            return this.q;
        }

        public final String toString() {
            int u = u();
            tii tii = this.i;
            float f = this.o;
            f65 f65 = f65.f4006a;
            String a2 = f65.a(this.p);
            vyl.c cVar = this.r;
            StringBuilder a3 = be8.a("TextureImpl(handle=", u, ", width=");
            a3.append(this.d);
            a3.append(", height=");
            a3.append(this.e);
            a3.append(", contentCrop=");
            a3.append(tii);
            a3.append(", isImmutableStorage=");
            a3.append(this.h);
            a3.append(", type=");
            a3.append(this.f);
            a3.append(", format=");
            a3.append(this.g);
            a3.append(", minFilter=");
            a3.append(this.j);
            a3.append(", magFilter=");
            a3.append(this.k);
            a3.append(", wrapR=");
            a3.append(this.l);
            a3.append(", wrapS=");
            a3.append(this.m);
            a3.append(", wrapT=");
            a3.append(this.n);
            a3.append(", alpha=");
            a3.append(f);
            a3.append(", dataSpace=");
            a3.append(a2);
            a3.append(", gainmap=");
            a3.append(cVar);
            a3.append(")");
            return a3.toString();
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final void v(int i) {
            this.p = i;
        }

        @Override // com.oplus.aiunit.vision.vyl
        public final void y(tii tii) {
            Intrinsics.checkNotNullParameter(tii, "<set-?>");
            this.i = tii;
        }
    }

    /* compiled from: GxTextureWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $error;
        final /* synthetic */ c $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(c cVar, int i) {
            super(0);
            this.$this_apply = cVar;
            this.$error = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            c cVar = this.$this_apply;
            int i = this.$error;
            return "[createTexture] Failed to create " + cVar + ", gxError=" + i;
        }
    }

    /* compiled from: GxTextureWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ vyl $texture;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(vyl vyl) {
            super(0);
            this.$texture = vyl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            vyl vyl = this.$texture;
            return "[fetchTexture] failed to convert " + vyl + " to bitmap, not supported";
        }
    }

    /* compiled from: GxTextureWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ vyl $texture;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(vyl vyl) {
            super(0);
            this.$texture = vyl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            vyl vyl = this.$texture;
            return "[fetchTexture] failed to convert " + vyl + " to bitmap, because failed to create fbo";
        }
    }

    /* compiled from: GxTextureWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ vyl $texture;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(vyl vyl) {
            super(0);
            this.$texture = vyl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            vyl vyl = this.$texture;
            return "[fetchTexture] failed to convert " + vyl + " to bitmap, because failed to allocate pixelBuffer";
        }
    }

    /* compiled from: GxTextureWorkerImpl.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Integer> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        /* compiled from: GxTextureWorkerImpl.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<b3b, Unit> {
            public static final a INSTANCE = new a();

            public a() {
                super(1);
            }

            public final void invoke(b3b b3b) {
                Intrinsics.checkNotNullParameter(b3b, "accessor");
                GLES20.glGetIntegerv(34930, b3b.f2203a, 0);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(b3b b3b) {
                invoke(b3b);
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            LinkedList<b3b> linkedList = b3b.b;
            return Integer.valueOf(b3b.a.a(0, a.INSTANCE));
        }
    }

    public nk9(fh9 fh9, ji9 ji9) {
        Intrinsics.checkNotNullParameter(fh9, "gxDispensers");
        Intrinsics.checkNotNullParameter(ji9, "fboWorker");
        this.f7627a = fh9;
        this.b = ji9;
    }

    public final void a(vyl.c cVar) {
        a aVar;
        if (cVar instanceof a) {
            aVar = (a) cVar;
        } else {
            aVar = null;
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Gainmap(" + cVar + ") not controlled by GLTextureWorker, Check coding");
        } else if (aVar.z() != 0) {
            h(((a) cVar).d);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0041  */
    @Override // com.oplus.aiunit.vision.mk9
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap b(com.oplus.aiunit.vision.vyl r17) {
        /*
        // Method dump skipped, instructions count: 572
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nk9.b(com.oplus.aiunit.vision.vyl):android.graphics.Bitmap");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:48:0x01f2, code lost:
        if (r0.isValid() == true) goto L_0x0204;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x01e2  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x01ed  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c(com.oplus.aiunit.vision.nk9.c r26, android.graphics.Bitmap r27) {
        /*
        // Method dump skipped, instructions count: 518
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nk9.c(com.oplus.aiunit.vision.nk9$c, android.graphics.Bitmap):boolean");
    }

    @Override // com.oplus.aiunit.vision.mk9
    public final boolean d(vyl vyl, vj9.d<?> dVar) {
        c cVar;
        boolean z;
        Intrinsics.checkNotNullParameter(vyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(dVar, "texSource");
        gj.a("updateTexture");
        try {
            if (vyl.isValid()) {
                if (vyl instanceof c) {
                    cVar = (c) vyl;
                } else {
                    cVar = null;
                }
                if (cVar != null) {
                    GLES20.glBindTexture(vyl.getType().f11485a, vyl.u());
                    int d2 = dVar.d();
                    boolean z2 = dVar instanceof vj9.d.a;
                    qzl qzl = this.c;
                    boolean z3 = false;
                    if (z2) {
                        Bitmap bitmap = ((vj9.d.a) dVar).f11290a;
                        qzl.getClass();
                        if (!qzl.a(vyl, bitmap, d2) || !c((c) vyl, ((vj9.d.a) dVar).f11290a)) {
                            z = false;
                        } else {
                            z = true;
                        }
                    } else if (dVar instanceof vj9.d.b) {
                        HardwareBuffer hardwareBuffer = ((vj9.d.b) dVar).f11291a;
                        qzl.getClass();
                        z = qzl.c(vyl, hardwareBuffer, d2);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    GLES20.glBindTexture(vyl.getType().f11485a, 0);
                    if (!z) {
                        return false;
                    }
                    if (dVar instanceof vj9.d.a) {
                        if (dVar.e()) {
                            ((vj9.d.a) dVar).f11290a.recycle();
                        }
                    } else if (dVar instanceof vj9.d.b) {
                        HardwareBuffer hardwareBuffer2 = ((c) vyl).s;
                        HardwareBuffer hardwareBuffer3 = ((vj9.d.b) dVar).f11291a;
                        if (((c) vyl).t && !Intrinsics.areEqual(hardwareBuffer2, hardwareBuffer3)) {
                            z3 = true;
                        }
                        if (z3 && hardwareBuffer2 != null) {
                            this.f7627a.getHardwareBuffer().b(hardwareBuffer2);
                        }
                        ((c) vyl).s = hardwareBuffer3;
                        ((c) vyl).t = dVar.e();
                    }
                    return true;
                }
                throw new IllegalArgumentException("GLTexture(" + vyl + ") not controlled by GLTextureWorker, Check coding");
            }
            throw new IllegalStateException("Released GLTexture(" + vyl + ") can't be updated again, check coding");
        } finally {
            gj.c();
        }
    }

    @Override // com.oplus.aiunit.vision.mk9
    public final vyl g(int i, int i2, vyl.b bVar, vyl.e eVar, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(bVar, "format");
        Intrinsics.checkNotNullParameter(eVar, "type");
        GLES20.glGetError();
        fh9 fh9 = this.f7627a;
        int intValue = ((Number) fh9.k().b()).intValue();
        GLES20.glBindTexture(eVar.f11485a, intValue);
        int i3 = eVar.f11485a;
        GLES20.glTexParameteri(i3, 32882, 33071);
        GLES20.glTexParameteri(i3, 10242, 33071);
        GLES20.glTexParameteri(i3, 10243, 33071);
        GLES20.glTexParameteri(i3, 10241, 9729);
        GLES20.glTexParameteri(i3, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        if (!(bVar instanceof vyl.b.j)) {
            boolean z3 = true;
            if (z) {
                GLES30.glTexStorage2D(i3, 1, bVar.a(), i, i2);
            } else {
                Intrinsics.checkNotNullParameter(bVar, "<this>");
                if (Intrinsics.areEqual(bVar, vyl.b.a.b) || Intrinsics.areEqual(bVar, vyl.b.c.d)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    GLES20.glTexImage2D(eVar.f11485a, 0, bVar.a(), i, i2, 0, 6403, 5121, null);
                } else {
                    Intrinsics.checkNotNullParameter(bVar, "<this>");
                    if (!Intrinsics.areEqual(bVar, vyl.b.w.b) && !Intrinsics.areEqual(bVar, vyl.b.n.d)) {
                        z3 = false;
                    }
                    if (z3) {
                        GLES20.glTexImage2D(eVar.f11485a, 0, bVar.a(), i, i2, 0, 6408, 5131, null);
                    } else {
                        GLES20.glTexImage2D(eVar.f11485a, 0, bVar.a(), i, i2, 0, 6408, 5121, null);
                    }
                }
            }
        }
        GLES20.glBindTexture(i3, 0);
        int glGetError = GLES20.glGetError();
        if (glGetError == 0) {
            return new c(i, i2, eVar, bVar, z, intValue);
        }
        fh9.k().e(Integer.valueOf(glGetError));
        c cVar = new c(i, i2, eVar, bVar, z, 0);
        cj.d("GxTextureWorkerImpl", null, new d(cVar, glGetError), 2);
        return cVar;
    }

    @Override // com.oplus.aiunit.vision.mk9
    public final void h(vyl vyl) {
        vyl.d dVar;
        c cVar;
        Intrinsics.checkNotNullParameter(vyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        if (vyl instanceof vyl.d) {
            dVar = (vyl.d) vyl;
        } else {
            dVar = null;
        }
        if (dVar == null) {
            if (vyl instanceof c) {
                cVar = (c) vyl;
            } else {
                cVar = null;
            }
            if (cVar != null) {
                int z = cVar.z();
                if (z != 0) {
                    LinkedList linkedList = tii.d;
                    tii.b.e(vyl.o());
                    vyl.y(tii.b.a());
                    fh9 fh9 = this.f7627a;
                    fh9.k().e(Integer.valueOf(z));
                    if (cVar.t) {
                        cVar.t = false;
                        HardwareBuffer hardwareBuffer = cVar.s;
                        if (hardwareBuffer != null) {
                            fh9.getHardwareBuffer().b(hardwareBuffer);
                        }
                        cVar.s = null;
                    }
                    vyl.c cVar2 = ((c) vyl).r;
                    if (cVar2 != null) {
                        a(cVar2);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("GLTexture(" + vyl + ") not controlled by GLTextureWorker, Check coding");
        }
    }

    @Override // com.oplus.aiunit.vision.mk9
    public final int n() {
        return ((Number) this.d.getValue()).intValue();
    }

    @Override // com.oplus.aiunit.vision.mk9
    public final int p(int i, int i2, vyl vyl) {
        b bVar;
        ji9 ji9 = this.b;
        Intrinsics.checkNotNullParameter(vyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        gj.a("fetchAlphaColor");
        try {
            vyl.b format = vyl.getFormat();
            if (format instanceof vyl.b.a) {
                bVar = new b(1, 6403, 5121, Bitmap.Config.ALPHA_8);
            } else if (format instanceof vyl.b.t) {
                bVar = new b(4, 6407, 5121, Bitmap.Config.ARGB_8888);
            } else if (format instanceof vyl.b.v) {
                bVar = new b(4, 6408, 5121, Bitmap.Config.ARGB_8888);
            } else if (format instanceof vyl.b.w) {
                bVar = new b(8, 6408, 5131, Bitmap.Config.RGBA_F16);
            } else if (format instanceof vyl.b.u) {
                bVar = new b(4, 6408, 33640, Bitmap.Config.RGBA_1010102);
            } else if (format instanceof vyl.b.c) {
                bVar = new b(1, 6403, 5121, Bitmap.Config.ALPHA_8);
            } else if (format instanceof vyl.b.o) {
                bVar = new b(4, 6408, 5121, Bitmap.Config.ARGB_8888);
            } else if (format instanceof vyl.b.n) {
                bVar = new b(8, 6408, 5131, Bitmap.Config.RGBA_F16);
            } else if (format instanceof vyl.b.m) {
                bVar = new b(4, 6408, 33640, Bitmap.Config.RGBA_1010102);
            } else if (format instanceof vyl.b.p) {
                bVar = new b(4, 6407, 5121, Bitmap.Config.ARGB_8888);
            } else if (format instanceof vyl.b.l) {
                bVar = new b(4, 6407, 5121, Bitmap.Config.ARGB_8888);
            } else if (format instanceof vyl.b.k) {
                bVar = new b(4, 6407, 5121, Bitmap.Config.ARGB_8888);
            } else {
                cj.d("GxTextureWorkerImpl", null, new qk9(vyl), 2);
                return -1;
            }
            int intValue = ((Number) bVar.f7628a).intValue();
            int intValue2 = ((Number) bVar.b).intValue();
            int intValue3 = ((Number) bVar.c).intValue();
            Bitmap.Config config = (Bitmap.Config) bVar.d;
            bs7 l = ji9.l(MapsKt.mapOf(TuplesKt.to(bs7.a.C0121a.b, CollectionsKt.listOf(vyl))));
            if (!l.isValid()) {
                cj.d("GxTextureWorkerImpl", null, new rk9(vyl), 2);
                return -1;
            }
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(1 * intValue);
            allocateDirect.order(ByteOrder.nativeOrder());
            GLES20.glBindFramebuffer(36160, l.u());
            GLES20.glPixelStorei(3333, intValue);
            GLES20.glReadPixels(i, i2, 1, 1, intValue2, intValue3, allocateDirect);
            GLES20.glBindFramebuffer(36160, 0);
            ji9.v(l);
            Lazy lazy = fl4.f4182a;
            ColorSpace d2 = fl4.d(vyl.d());
            if (d2 == null) {
                d2 = (ColorSpace.Rgb) fl4.f4182a.getValue();
            }
            Bitmap createBitmap = Bitmap.createBitmap(1, 1, config, true, d2);
            createBitmap.copyPixelsFromBuffer(allocateDirect);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "apply(...)");
            return createBitmap.getPixel(0, 0);
        } finally {
            gj.c();
        }
    }
}
