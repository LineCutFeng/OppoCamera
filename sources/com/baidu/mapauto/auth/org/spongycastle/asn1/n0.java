package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.oplus.aiunit.vision.bic;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public final class n0 extends r {

    /* renamed from: a  reason: collision with root package name */
    public m f829a;
    public j b;
    public r c;
    public int d;
    public r e;

    public n0(e eVar) {
        int i = 0;
        r a2 = a(0, eVar);
        if (a2 instanceof m) {
            this.f829a = (m) a2;
            a2 = a(1, eVar);
            i = 1;
        }
        if (a2 instanceof j) {
            this.b = (j) a2;
            i++;
            a2 = a(i, eVar);
        }
        if (!(a2 instanceof w)) {
            this.c = a2;
            i++;
            a2 = a(i, eVar);
        }
        if (eVar.a() != i + 1) {
            throw new IllegalArgumentException("input vector too large");
        } else if (a2 instanceof w) {
            w wVar = (w) a2;
            a(wVar.j());
            this.e = wVar.i();
        } else {
            throw new IllegalArgumentException("No tagged object found in vector. Structure doesn't seem to be of type External");
        }
    }

    public final void a(int i) {
        if (i < 0 || i > 2) {
            throw new IllegalArgumentException(bic.a("invalid encoding value: ", i));
        }
        this.d = i;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        return d().length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return true;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        int i;
        m mVar = this.f829a;
        if (mVar != null) {
            i = mVar.f826a.hashCode();
        } else {
            i = 0;
        }
        j jVar = this.b;
        if (jVar != null) {
            i ^= jVar.hashCode();
        }
        r rVar = this.c;
        if (rVar != null) {
            i ^= rVar.hashCode();
        }
        return this.e.hashCode() ^ i;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        r rVar2;
        j jVar;
        m mVar;
        if (!(rVar instanceof n0)) {
            return false;
        }
        if (this == rVar) {
            return true;
        }
        n0 n0Var = (n0) rVar;
        m mVar2 = this.f829a;
        if (mVar2 != null && ((mVar = n0Var.f829a) == null || !mVar.equals(mVar2))) {
            return false;
        }
        j jVar2 = this.b;
        if (jVar2 != null && ((jVar = n0Var.b) == null || !jVar.equals(jVar2))) {
            return false;
        }
        r rVar3 = this.c;
        if (rVar3 == null || ((rVar2 = n0Var.c) != null && rVar2.equals(rVar3))) {
            return this.e.equals(n0Var.e);
        }
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m mVar = this.f829a;
        if (mVar != null) {
            byteArrayOutputStream.write(mVar.a("DER"));
        }
        j jVar = this.b;
        if (jVar != null) {
            byteArrayOutputStream.write(jVar.a("DER"));
        }
        r rVar = this.c;
        if (rVar != null) {
            byteArrayOutputStream.write(rVar.a("DER"));
        }
        byteArrayOutputStream.write(new e1(true, this.d, this.e).a("DER"));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        pVar.a(32, 8);
        pVar.b(byteArray.length);
        pVar.f831a.write(byteArray);
    }

    public static r a(int i, e eVar) {
        if (eVar.f811a.size() > i) {
            return eVar.a(i).c();
        }
        throw new IllegalArgumentException("too few objects in input vector");
    }
}
