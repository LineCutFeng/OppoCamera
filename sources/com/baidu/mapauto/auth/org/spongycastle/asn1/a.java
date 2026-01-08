package com.baidu.mapauto.auth.org.spongycastle.asn1;

/* loaded from: classes.dex */
public abstract class a extends r {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f802a;
    public final int b;
    public final byte[] c;

    public a(boolean z, int i, byte[] bArr) {
        this.f802a = z;
        this.b = i;
        this.c = com.baidu.mapauto.auth.org.spongycastle.util.a.a(bArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof a)) {
            return false;
        }
        a aVar = (a) rVar;
        return this.f802a == aVar.f802a && this.b == aVar.b && com.baidu.mapauto.auth.org.spongycastle.util.a.a(this.c, aVar.c);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        return u1.a(this.c.length) + u1.b(this.b) + this.c.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return this.f802a;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        boolean z = this.f802a;
        int i = this.b;
        return com.baidu.mapauto.auth.org.spongycastle.util.a.b(this.c) ^ ((z ? 1 : 0) ^ i);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public void a(p pVar) {
        int i = this.f802a ? 96 : 64;
        int i2 = this.b;
        byte[] bArr = this.c;
        pVar.a(i, i2);
        pVar.b(bArr.length);
        pVar.f831a.write(bArr);
    }
}
