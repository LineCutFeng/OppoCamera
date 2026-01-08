package com.oplus.aiunit.vision;

import kotlin.UInt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* compiled from: Layout.kt */
@SourceDebugExtension({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\ncom/oplus/gallery/cobox/components/Layout\n+ 2 Component.kt\ncom/oplus/gallery/cobox/ecs/compenent/Component\n*L\n1#1,67:1\n80#2:68\n80#2:69\n80#2:70\n80#2:71\n80#2:72\n80#2:73\n80#2:74\n80#2:75\n*S KotlinDebug\n*F\n+ 1 Layout.kt\ncom/oplus/gallery/cobox/components/Layout\n*L\n37#1:68\n39#1:69\n40#1:70\n41#1:71\n42#1:72\n47#1:73\n51#1:74\n56#1:75\n*E\n"})
/* loaded from: classes8.dex */
public final class clb extends nn4<clb> {
    public int b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public final ao4 l;
    public final ao4 m;
    public final ao4 n;
    public final ao4 o;
    public final ao4 p;
    public final ao4 q;
    public final ao4 r;
    public static final /* synthetic */ KProperty<Object>[] u = {it1.a(clb.class, "overlayLayer", "getOverlayLayer-pVg5ArA()I", 0), it1.a(clb.class, "overlayLeft", "getOverlayLeft()F", 0), it1.a(clb.class, "overlayTop", "getOverlayTop()F", 0), it1.a(clb.class, "overlayRight", "getOverlayRight()F", 0), it1.a(clb.class, "overlayBottom", "getOverlayBottom()F", 0), it1.a(clb.class, "inset", "getInset()F", 0), it1.a(clb.class, "spacing", "getSpacing()F", 0), it1.a(clb.class, "cornerRadius", "getCornerRadius()F", 0)};
    public static final a t = new a();
    public final ao4 k = new ao4(this, UInt.m188boximpl(0));
    public final a s = t;

    /* compiled from: Layout.kt */
    /* loaded from: classes8.dex */
    public static final class a implements co4<clb> {
    }

    public clb() {
        Float valueOf = Float.valueOf(0.0f);
        this.l = new ao4(this, valueOf);
        this.m = new ao4(this, valueOf);
        this.n = new ao4(this, valueOf);
        this.o = new ao4(this, valueOf);
        Float valueOf2 = Float.valueOf(-1.0f);
        this.p = new ao4(this, valueOf2);
        this.q = new ao4(this, valueOf2);
        this.r = new ao4(this, valueOf2);
    }

    @Override // com.oplus.aiunit.vision.nn4
    public final co4<clb> a() {
        return this.s;
    }

    public final float b() {
        return ((Number) this.r.a(u[7])).floatValue();
    }

    public final float c() {
        return ((Number) this.p.a(u[5])).floatValue();
    }

    public final float d() {
        return ((Number) this.q.a(u[6])).floatValue();
    }

    public final String toString() {
        float f = this.c;
        float f2 = this.d;
        float f3 = this.e;
        float f4 = this.f;
        float f5 = this.g;
        float f6 = this.h;
        float f7 = this.i;
        float f8 = this.j;
        String r8 = UInt.m240toStringimpl(this.b);
        float c = c();
        float d = d();
        float b = b();
        StringBuilder a2 = d0f.a("Component<Layout> : real: [", f, ", ", f2, ", ");
        zl2.a(a2, f3, ", ", f4, "], percent: [");
        zl2.a(a2, f5, ", ", f6, ", ");
        zl2.a(a2, f7, ", ", f8, "], layer:");
        a2.append(r8);
        a2.append(", inset:");
        a2.append(c);
        a2.append(", spacing:");
        a2.append(d);
        a2.append(", cornerRadius:");
        a2.append(b);
        return a2.toString();
    }
}
