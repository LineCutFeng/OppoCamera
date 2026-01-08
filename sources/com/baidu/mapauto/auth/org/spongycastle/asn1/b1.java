package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.util.Enumeration;

/* loaded from: classes.dex */
public final class b1 extends u {
    public int c = -1;

    public b1() {
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        x0 a2 = pVar.a();
        if (this.c < 0) {
            Enumeration elements = this.f842a.elements();
            int i = 0;
            while (elements.hasMoreElements()) {
                i += ((d) elements.nextElement()).c().g().e();
            }
            this.c = i;
        }
        int i2 = this.c;
        pVar.a(49);
        pVar.b(i2);
        Enumeration elements2 = this.f842a.elements();
        while (elements2.hasMoreElements()) {
            a2.a((d) elements2.nextElement());
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        if (this.c < 0) {
            Enumeration elements = this.f842a.elements();
            int i = 0;
            while (elements.hasMoreElements()) {
                i += ((d) elements.nextElement()).c().g().e();
            }
            this.c = i;
        }
        int i2 = this.c;
        return u1.a(i2) + 1 + i2;
    }

    public b1(e eVar) {
        super(eVar);
    }
}
