package com.baidu.mapauto.auth.org.spongycastle.asn1;

/* loaded from: classes.dex */
public final class n1 extends w {
    public n1(boolean z, int i, d dVar) {
        super(z, i, dVar);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        r h = this.c.c().h();
        int i = 160;
        if (this.b) {
            pVar.a(160, this.f846a);
            pVar.b(h.e());
            pVar.a((d) h);
            return;
        }
        if (!h.f()) {
            i = 128;
        }
        pVar.a(i, this.f846a);
        pVar.a(h);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        int e = this.c.c().h().e();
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
        return this.c.c().h().f();
    }
}
