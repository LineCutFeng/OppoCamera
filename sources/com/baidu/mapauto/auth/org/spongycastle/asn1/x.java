package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.a;
import com.baidu.mapauto.auth.org.spongycastle.util.d;

/* loaded from: classes.dex */
public final class x extends r {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f848a;

    public x(byte[] bArr) {
        this.f848a = bArr;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        pVar.a(23);
        int length = this.f848a.length;
        pVar.b(length);
        for (int i = 0; i != length; i++) {
            pVar.a(this.f848a[i]);
        }
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        int length = this.f848a.length;
        return u1.a(length) + 1 + length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        return a.b(this.f848a);
    }

    public final String toString() {
        return d.a(this.f848a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof x)) {
            return false;
        }
        return a.a(this.f848a, ((x) rVar).f848a);
    }
}
