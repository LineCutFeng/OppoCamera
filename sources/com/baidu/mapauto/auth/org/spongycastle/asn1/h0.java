package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.b;
import java.util.Enumeration;

/* loaded from: classes.dex */
public final class h0 extends w {
    public h0(boolean z, int i, d dVar) {
        super(z, i, dVar);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        Enumeration enumeration;
        pVar.a(160, this.f846a);
        pVar.a(128);
        if (!this.b) {
            d dVar = this.c;
            if (dVar instanceof n) {
                if (dVar instanceof b0) {
                    enumeration = ((b0) dVar).j();
                } else {
                    enumeration = new b0(((n) dVar).i()).j();
                }
            } else if (dVar instanceof s) {
                enumeration = ((s) dVar).i();
            } else if (dVar instanceof u) {
                enumeration = ((u) dVar).f842a.elements();
            } else {
                StringBuilder a2 = b.a("not implemented: ");
                a2.append(this.c.getClass().getName());
                throw new g(a2.toString());
            }
            while (enumeration.hasMoreElements()) {
                pVar.a((d) enumeration.nextElement());
            }
        } else {
            pVar.a(this.c);
        }
        pVar.a(0);
        pVar.a(0);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        int e = this.c.c().e();
        if (this.b) {
            return u1.a(e) + u1.b(this.f846a) + e;
        }
        return u1.b(this.f846a) + (e - 1);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        if (this.b) {
            return true;
        }
        return this.c.c().g().f();
    }
}
