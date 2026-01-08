package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.a;
import com.baidu.mapauto.auth.org.spongycastle.util.d;

/* loaded from: classes.dex */
public final class q0 extends r {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f835a;

    public q0(byte[] bArr) {
        this.f835a = bArr;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        pVar.a(this.f835a, 27);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        return u1.a(this.f835a.length) + 1 + this.f835a.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        return a.b(this.f835a);
    }

    public final String toString() {
        return d.a(this.f835a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof q0)) {
            return false;
        }
        return a.a(this.f835a, ((q0) rVar).f835a);
    }
}
