package com.oplus.gallery.pictureeditorpage.app.blur;

import com.oplus.aiunit.vision.c82;
import com.oplus.aiunit.vision.pe6;
import com.oplus.aiunit.vision.u72;
import com.oplus.aiunit.vision.xri;
import com.oplus.aiunit.vision.ye6;
import com.oplus.aiunit.vision.yri;
import com.oplus.aiunit.vision.yyl;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.editingvvm.blur.BlurEntry;
import com.oplus.gallery.pictureeditorpage.app.blur.b;

/* compiled from: BlurSheet.java */
/* loaded from: classes10.dex */
public final class a extends xri<u72> {
    public BlurEntry t;

    /* compiled from: BlurSheet.java */
    /* renamed from: com.oplus.gallery.pictureeditorpage.app.blur.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public class C0984a implements b.c {
        public C0984a() {
        }
    }

    /* compiled from: BlurSheet.java */
    /* loaded from: classes10.dex */
    public class b implements b.d {
        public b() {
        }
    }

    public a() {
        this.h = true;
    }

    @Override // com.oplus.aiunit.vision.xri, com.oplus.aiunit.vision.ljk
    public final void F() {
        super.F();
        zd6 zd6 = this.e;
        if (zd6 instanceof ye6) {
            pe6 pe6 = zd6.h;
            if (pe6 instanceof b) {
                b bVar = (b) pe6;
                bVar.G = new C0984a();
                BlurView blurView = bVar.B;
                if (!(blurView == null || bVar.n == null)) {
                    bVar.C.a(blurView.getBlurRadius(), bVar.B.getCenterX(), bVar.B.getCenterY(), bVar.B.getRotatedAngle(), bVar.B.getImageDrawingBound(), bVar.n.getCurrentValue());
                    b.c cVar = bVar.G;
                    BlurEntry blurEntry = bVar.C;
                    a aVar = a.this;
                    aVar.t = blurEntry;
                    u72 u72 = (u72) aVar.r;
                    u72.i(new c82(aVar.g, u72.i, blurEntry));
                }
                bVar.H = new b();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        return super.L(bVar);
    }

    @Override // com.oplus.aiunit.vision.xri
    public final boolean a0(yyl yyl, yri yri) {
        BlurEntry blurEntry = this.t;
        if (blurEntry == null) {
            return false;
        }
        u72 u72 = (u72) this.r;
        u72.d();
        u72.c.b(new c82(yyl, u72.i, blurEntry, 0), yri);
        return true;
    }

    @Override // com.oplus.aiunit.vision.xri
    public final void b0() {
        this.r = new u72(this.f);
    }

    @Override // com.oplus.aiunit.vision.xri
    public final void c0() {
        BlurEntry blurEntry;
        yyl yyl = this.g;
        if (yyl != null && (blurEntry = this.t) != null) {
            u72 u72 = (u72) this.r;
            u72.i(new c82(yyl, u72.i, blurEntry));
        }
    }

    @Override // com.oplus.aiunit.vision.xri, com.oplus.aiunit.vision.ljk
    public final String x() {
        return "BlurSheet";
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        BlurEntry blurEntry = this.t;
        if (blurEntry == null || blurEntry.h != 0) {
            return true;
        }
        return false;
    }
}
