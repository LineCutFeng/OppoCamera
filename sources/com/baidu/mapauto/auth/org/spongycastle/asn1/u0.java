package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.a;
import com.baidu.mapauto.auth.org.spongycastle.util.d;

/* loaded from: classes.dex */
public final class u0 extends r {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f843a;

    public u0(byte[] bArr) {
        this.f843a = bArr;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        pVar.a(this.f843a, 18);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        return u1.a(this.f843a.length) + 1 + this.f843a.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        return a.b(this.f843a);
    }

    public final String toString() {
        return d.a(this.f843a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof u0)) {
            return false;
        }
        return a.a(this.f843a, ((u0) rVar).f843a);
    }
}
