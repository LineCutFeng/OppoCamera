package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.org.spongycastle.util.a;
import com.baidu.mapauto.auth.org.spongycastle.util.c;

/* loaded from: classes.dex */
public final class f extends r {
    public static f[] b = new f[12];

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f813a;

    public f(byte[] bArr) {
        if (c.a() || !j.b(bArr)) {
            this.f813a = a.a(bArr);
            return;
        }
        throw new IllegalArgumentException("malformed enumerated");
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        pVar.a(this.f813a, 10);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        return u1.a(this.f813a.length) + 1 + this.f813a.length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        return a.b(this.f813a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof f)) {
            return false;
        }
        return a.a(this.f813a, ((f) rVar).f813a);
    }
}
