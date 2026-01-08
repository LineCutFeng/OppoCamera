package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.f38;
import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.lyc;
import com.oplus.aiunit.vision.pri;
import com.oplus.aiunit.vision.xtl;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* compiled from: MaskContentPass.kt */
@SourceDebugExtension({"SMAP\nMaskContentPass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaskContentPass.kt\ncom/oplus/gallery/cobox/technologies/MaskContentPass\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,283:1\n1#2:284\n*E\n"})
/* loaded from: classes8.dex */
public final class bac extends pri {
    public final yfb u;
    public final yfb v;
    public static final /* synthetic */ KProperty<Object>[] A = {it1.a(bac.class, "drawViewport", "getDrawViewport()Lcom/oplus/gallery/cobox/math3d/geometry/Rect;", 0), it1.a(bac.class, "drawBound", "getDrawBound()Lcom/oplus/gallery/cobox/math3d/geometry/Rect;", 0), it1.a(bac.class, "depth", "getDepth()I", 0), it1.a(bac.class, "maskId", "getMaskId()I", 0), it1.a(bac.class, "mask", "getMask()Lcom/oplus/gallery/cobox/gfx/runtime/res/Texture;", 0)};
    public static final a z = new a();
    public static final y4k B = new y4k("#version 300 es\n                #line 153 1\n                layout (location = 0) in vec3 aPos;\n                layout (location = 2) in vec2 aUv;\n\n                uniform highp mat4 u_mvp;\n                uniform highp mat3 uTexMainUvTransform;\n\n                out vec3 vMainUv;\n\n                void main() {\n                    gl_Position = u_mvp * vec4(aPos, 1.0);\n                    vMainUv     = uTexMainUvTransform * vec3(aUv, 1.0);\n                }\n            ", "#version 300 es\n                #line 168 2\n                #extension GL_OES_EGL_image_external_essl3 : require\n\n                precision highp float;\n\n                uniform bool                     u_is_oes_mask;\n                uniform highp sampler2D          u_mask;\n                uniform highp samplerExternalOES u_mask_oes;\n                uniform highp int                u_mask_id;\n\n                in      vec3                     vMainUv;\n                out     vec4                     fragColor;\n\n                void main() {\n                    // 蒙版\n                    vec2  mainUv    = vMainUv.xy / vMainUv.z;\n                    vec4  maskColor = u_is_oes_mask ? texture(u_mask_oes, mainUv) : texture(u_mask, mainUv);\n                    float maskValue = step(0.5, maskColor.a);\n                    if (maskValue <= 0.5) {\n                        discard;\n                    }\n                    float c = float(u_mask_id) / 255.0;\n                    fragColor = vec4(c, c, c, 1.0);\n                }\n            ");
    public final g38 p = g38.a.a();
    public final g38 q = g38.a.a();
    public final f38 r = f38.a.a();
    public final bzl s = new bzl();
    public final String t = "MaskContent";
    public final yfb w = a.a(0, new Function1<Integer, Unit>(this) { // from class: com.oplus.aiunit.vision.bac.b
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            a aVar = bac.z;
            ((bac) this.receiver).getClass();
            if (!(i >= 0 && i < 256)) {
                throw new IllegalArgumentException(onb.a("depth(", i, ") must be in [0, 255]"));
            }
        }
    });
    public final yfb x = a.a(0, new Function1<Integer, Unit>(this) { // from class: com.oplus.aiunit.vision.bac.d
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            bac bac = (bac) this.receiver;
            a aVar = bac.z;
            bac.getClass();
            if (i >= 0 && i < 256) {
                bac.k(i, "u_mask_id");
                return;
            }
            throw new IllegalArgumentException(onb.a("maskId(", i, ") must be in [0, 255]"));
        }
    });
    public final yfb y = a.a(null, new Function1<vyl, Unit>(this) { // from class: com.oplus.aiunit.vision.bac.c
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(vyl vyl) {
            invoke(vyl);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0029, code lost:
            if (com.oplus.aiunit.vision.vyl.e.b.b(r5.getType()) != false) goto L_0x002d;
         */
        /* JADX WARNING: Removed duplicated region for block: B:9:0x001f  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.vyl r5) {
            /*
                r4 = this;
                java.lang.Object r4 = r4.receiver
                com.oplus.aiunit.vision.bac r4 = (com.oplus.aiunit.vision.bac) r4
                com.oplus.aiunit.vision.bac$a r0 = com.oplus.aiunit.vision.bac.z
                r4.getClass()
                r0 = 1
                r1 = 0
                if (r5 == 0) goto L_0x001c
                kotlin.Lazy<java.util.List<com.oplus.aiunit.vision.vyl$e>> r2 = com.oplus.aiunit.vision.vyl.e.b
                com.oplus.aiunit.vision.vyl$e r2 = r5.getType()
                boolean r2 = com.oplus.aiunit.vision.vyl.e.b.b(r2)
                r2 = r2 ^ r0
                if (r2 == 0) goto L_0x001c
                r2 = r5
                goto L_0x001d
            L_0x001c:
                r2 = r1
            L_0x001d:
                if (r5 == 0) goto L_0x002c
                kotlin.Lazy<java.util.List<com.oplus.aiunit.vision.vyl$e>> r3 = com.oplus.aiunit.vision.vyl.e.b
                com.oplus.aiunit.vision.vyl$e r3 = r5.getType()
                boolean r3 = com.oplus.aiunit.vision.vyl.e.b.b(r3)
                if (r3 == 0) goto L_0x002c
                goto L_0x002d
            L_0x002c:
                r5 = r1
            L_0x002d:
                if (r5 == 0) goto L_0x0036
                boolean r1 = r5.isValid()
                if (r1 != r0) goto L_0x0036
                goto L_0x0037
            L_0x0036:
                r0 = 0
            L_0x0037:
                java.lang.String r1 = "u_is_oes_mask"
                r4.p(r1, r0)
                java.lang.String r0 = "u_mask_oes"
                r4.o(r0, r5)
                java.lang.String r5 = "u_mask"
                r4.o(r5, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bac.c.invoke(com.oplus.aiunit.vision.vyl):void");
        }
    });

    /* compiled from: MaskContentPass.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static yfb a(Object obj, Function1 function1) {
            return zfb.c(obj, new aac(function1), true, true);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bac(xj9 xj9) {
        super(xj9);
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        LinkedList linkedList = g38.g;
        LinkedList linkedList2 = f38.f;
        tii tii = new tii();
        z9c z9c = z9c.INSTANCE;
        z.getClass();
        this.u = a.a(tii, z9c);
        this.v = a.a(new tii(), z9c);
    }

    @Override // com.oplus.aiunit.vision.pri
    public final String a() {
        return this.t;
    }

    @Override // com.oplus.aiunit.vision.pri
    public final void d(xtl.a aVar) {
        pri.c cVar;
        pri.l lVar;
        Intrinsics.checkNotNullParameter(aVar, "drawContext");
        Intrinsics.checkNotNullParameter(aVar, "drawContext");
        pri.h.a aVar2 = pri.h.a.b;
        Intrinsics.checkNotNullParameter(aVar2, "<set-?>");
        this.i = aVar2;
        pri.d.a aVar3 = pri.d.a.c;
        Intrinsics.checkNotNullParameter(aVar3, "<set-?>");
        this.e = aVar3;
        pri.e.a aVar4 = pri.e.a.b;
        Intrinsics.checkNotNullParameter(aVar4, "<set-?>");
        this.f = aVar4;
        KProperty<?>[] kPropertyArr = A;
        pri.j.a aVar5 = new pri.j.a(((Number) this.x.getValue(this, kPropertyArr[3])).intValue());
        Intrinsics.checkNotNullParameter(aVar5, "<set-?>");
        this.g = aVar5;
        pri.a.C0396a aVar6 = pri.a.C0396a.d;
        Intrinsics.checkNotNullParameter(aVar6, "<set-?>");
        this.h = aVar6;
        pri.b.a aVar7 = pri.b.a.f8640a;
        Intrinsics.checkNotNullParameter(aVar7, "<set-?>");
        this.d = aVar7;
        if (q().u2()) {
            cVar = pri.c.a.f8642a;
        } else {
            cVar = new pri.c.C0398c(q());
        }
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.c = cVar;
        KProperty<?> kProperty = kPropertyArr[0];
        yfb yfb = this.u;
        if (((tii) yfb.getValue(this, kProperty)).u2()) {
            lVar = pri.l.b.f8658a;
        } else {
            lVar = new pri.l.a((tii) yfb.getValue(this, kPropertyArr[0]));
        }
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.b = lVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0061 A[RETURN] */
    @Override // com.oplus.aiunit.vision.pri
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(com.oplus.aiunit.vision.xtl.a r5) {
        /*
            r4 = this;
            java.lang.String r0 = "drawContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 3
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.oplus.aiunit.vision.bac.A
            r0 = r1[r0]
            com.oplus.aiunit.vision.yfb r2 = r4.x
            java.lang.Object r0 = r2.getValue(r4, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2 = 0
            if (r0 != 0) goto L_0x001a
            return r2
        L_0x001a:
            r0 = 4
            r0 = r1[r0]
            com.oplus.aiunit.vision.yfb r1 = r4.y
            java.lang.Object r4 = r1.getValue(r4, r0)
            com.oplus.aiunit.vision.vyl r4 = (com.oplus.aiunit.vision.vyl) r4
            if (r4 != 0) goto L_0x0028
            return r2
        L_0x0028:
            boolean r0 = r4.isValid()
            r1 = 0
            java.lang.String r3 = "MaskContentPass"
            if (r0 != 0) goto L_0x003a
            com.oplus.aiunit.vision.cac r5 = new com.oplus.aiunit.vision.cac
            r5.<init>(r4)
            com.oplus.aiunit.vision.cj.g(r3, r1, r5)
            return r2
        L_0x003a:
            com.oplus.aiunit.vision.asi r4 = r5.b
            com.oplus.aiunit.vision.asi$b$a r5 = com.oplus.aiunit.vision.asi.b.a.c
            r0 = 1
            if (r4 == r5) goto L_0x0055
            com.oplus.aiunit.vision.jfi r5 = r4.w()
            if (r5 == 0) goto L_0x004f
            boolean r5 = r5.isValid()
            if (r5 != r0) goto L_0x004f
            r5 = r0
            goto L_0x0050
        L_0x004f:
            r5 = r2
        L_0x0050:
            if (r5 == 0) goto L_0x0053
            goto L_0x0055
        L_0x0053:
            r5 = r2
            goto L_0x0056
        L_0x0055:
            r5 = r0
        L_0x0056:
            if (r5 != 0) goto L_0x0061
            com.oplus.aiunit.vision.dac r5 = new com.oplus.aiunit.vision.dac
            r5.<init>(r4)
            com.oplus.aiunit.vision.cj.g(r3, r1, r5)
            return r2
        L_0x0061:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bac.e(com.oplus.aiunit.vision.xtl$a):boolean");
    }

    @Override // com.oplus.aiunit.vision.pri
    public final void f(xtl.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "drawContext");
        Intrinsics.checkNotNullParameter(aVar, "drawContext");
    }

    @Override // com.oplus.aiunit.vision.pri
    public final lyc g() {
        return lyc.b.a();
    }

    @Override // com.oplus.aiunit.vision.pri
    public final y4k h() {
        return B;
    }

    @Override // com.oplus.aiunit.vision.pri
    public final void i(xtl.a aVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(aVar, "drawContext");
        g38 g38 = this.p;
        g38.s();
        g38.G0((float) i, (float) i2);
        g38 g382 = this.q;
        g382.s();
        g382.L1(0.5f, 0.5f, 0.0f);
        g382.a1(q().m2(), q().L1(), 1.0f);
        float f = q().f8797a[0];
        float f2 = q().f8797a[1];
        KProperty<?>[] kPropertyArr = A;
        g382.L1(f, f2, ((float) ((Number) this.w.getValue(this, kPropertyArr[2])).intValue()) / 256.0f);
        g382.U0(g38);
        m("u_mvp", g382);
        vyl vyl = (vyl) this.y.getValue(this, kPropertyArr[4]);
        f38 f38 = this.r;
        if (vyl != null) {
            this.s.getClass();
            f38 = bzl.a(vyl, f38);
        } else {
            f38.k();
        }
        l("uTexMainUvTransform", f38);
    }

    public final tii q() {
        return (tii) this.v.getValue(this, A[1]);
    }
}
