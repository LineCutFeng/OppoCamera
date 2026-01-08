package com.baidu.mapauto.auth.org.spongycastle.asn1;

/* loaded from: classes.dex */
public final class e1 extends w {
    public e1(boolean z, int i, d dVar) {
        super(z, i, dVar);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        r g = this.c.c().g();
        int i = 160;
        if (this.b) {
            pVar.a(160, this.f846a);
            pVar.b(g.e());
            pVar.a((d) g);
            return;
        }
        if (!g.f()) {
            i = 128;
        }
        pVar.a(i, this.f846a);
        pVar.a(g);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        int e = this.c.c().g().e();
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
