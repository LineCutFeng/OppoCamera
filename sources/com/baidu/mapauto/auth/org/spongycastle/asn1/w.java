package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.b;

/* loaded from: classes.dex */
public abstract class w extends r implements p1 {

    /* renamed from: a  reason: collision with root package name */
    public int f846a;
    public boolean b;
    public d c;

    public w(boolean z, int i, d dVar) {
        this.c = null;
        this.b = z;
        this.f846a = i;
        if (!z) {
            boolean z2 = dVar.c() instanceof u;
        }
        this.c = dVar;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.p1
    public final r a() {
        return this;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final r g() {
        return new e1(this.b, this.f846a, this.c);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final r h() {
        return new n1(this.b, this.f846a, this.c);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        int i = this.f846a;
        d dVar = this.c;
        if (dVar != null) {
            return i ^ dVar.hashCode();
        }
        return i;
    }

    public final r i() {
        d dVar = this.c;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    public final int j() {
        return this.f846a;
    }

    public final String toString() {
        StringBuilder a2 = b.a("[");
        a2.append(this.f846a);
        a2.append("]");
        a2.append(this.c);
        return a2.toString();
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (!(rVar instanceof w)) {
            return false;
        }
        w wVar = (w) rVar;
        if (this.f846a != wVar.f846a || this.b != wVar.b) {
            return false;
        }
        d dVar = this.c;
        return dVar == null ? wVar.c == null : dVar.c().equals(wVar.c.c());
    }
}
