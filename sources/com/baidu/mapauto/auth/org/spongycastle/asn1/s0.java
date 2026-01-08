package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.a;
import com.baidu.mapauto.auth.org.spongycastle.util.d;

/* loaded from: classes.dex */
public final class s0 extends r {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f839a;

    public s0(byte[] bArr) {
        this.f839a = bArr;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        pVar.a(this.f839a, 22);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        return u1.a(this.f839a.length) + 1 + this.f839a.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        return a.b(this.f839a);
    }

    public final String toString() {
        return d.a(this.f839a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof s0)) {
            return false;
        }
        return a.a(this.f839a, ((s0) rVar).f839a);
    }
}
